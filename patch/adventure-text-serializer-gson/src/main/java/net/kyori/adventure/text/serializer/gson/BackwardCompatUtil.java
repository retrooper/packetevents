/*
 * This file is part of packetevents - https://github.com/retrooper/packetevents
 * Copyright (C) 2024 retrooper and contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package net.kyori.adventure.text.serializer.gson;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.api.BinaryTagHolder;
import net.kyori.adventure.text.BuildableComponent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentBuilder;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.object.ObjectContents;
import net.kyori.adventure.util.Codec;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Range;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.UUID;

public final class BackwardCompatUtil {

    public static final boolean IS_4_10_0_OR_NEWER;
    public static final boolean IS_4_13_0_OR_NEWER;
    public static final boolean IS_4_15_0_OR_NEWER;
    public static final boolean IS_4_17_0_OR_NEWER;
    public static final boolean IS_4_18_0_OR_NEWER;
    public static final boolean IS_4_22_0_OR_NEWER;
    public static final boolean IS_4_23_0_OR_NEWER;
    public static final boolean IS_4_25_0_OR_NEWER;
    public static final boolean IS_4_26_0_OR_NEWER;

    static {
        // Component#toBuilder was added in 4.26.0 (must keep Component as the receiver type)
        IS_4_26_0_OR_NEWER = checkIf(() -> {
            Component component = Component.text(42);
            component.toBuilder();
        });
        // object contents support was added in 4.25.0
        // (must stay a lambda, not a method reference, so that it isn't resolved before the try-catch)
        //noinspection Convert2MethodRef
        IS_4_25_0_OR_NEWER = IS_4_26_0_OR_NEWER || checkIf(() -> ObjectContents.playerHead());
        // BinaryTagHolder overload for custom click events was added in 4.23.0
        IS_4_23_0_OR_NEWER = IS_4_25_0_OR_NEWER || checkIf(() -> ClickEvent.custom(Key.key("test"), BinaryTagHolder.binaryTagHolder("{test:true}")));
        // support for 1.21.6+ click event payloads was added in 4.22.0
        // no longer present, per https://github.com/PaperMC/adventure/blob/main/5/api/src/main/java/net/kyori/adventure/text/event/ClickEvent.java#L208
        // custom(Key, String) no longer exists
        IS_4_22_0_OR_NEWER = IS_4_23_0_OR_NEWER || checkIf(() -> ClickEvent.custom(Key.key("test"), "{test:true}"));
        // shadow color support was added in 4.18.0
        IS_4_18_0_OR_NEWER = IS_4_22_0_OR_NEWER || checkIf(() -> Style.empty().shadowColor());
        // data components support was added in 4.17.0
        IS_4_17_0_OR_NEWER = IS_4_18_0_OR_NEWER || checkIf(() -> HoverEvent.ShowItem.showItem(Key.key("air"), 1, Collections.emptyMap()));
        // TranslatableComponent.Builder#arguments was added in 4.15.0
        IS_4_15_0_OR_NEWER = IS_4_17_0_OR_NEWER || checkIf(() -> Component.translatable().arguments(Component.empty()));
        // translatable fallback support was added in 4.13.0
        IS_4_13_0_OR_NEWER = IS_4_15_0_OR_NEWER || checkIf(() -> Component.translatable().fallback(""));
        // some methods were renamed in 4.10.0
        IS_4_10_0_OR_NEWER = IS_4_13_0_OR_NEWER || checkIf(() -> BinaryTagHolder.binaryTagHolder(""));
    }

    private static boolean checkIf(Runnable check) {
        try {
            check.run();
            return true;
        } catch (LinkageError | RuntimeException ignored) {
            return false;
        }
    }

    private BackwardCompatUtil() {
    }

    public interface ShowAchievementToComponent {

        @NotNull
        Component convert(@NotNull String input);

    }

    public static HoverEvent.ShowItem createShowItem(final @NotNull Key item, final @Range(from = 0, to = Integer.MAX_VALUE) int count, final @Nullable BinaryTagHolder nbt) {
        try {
            return HoverEvent.ShowItem.showItem(item, count, nbt);
        } catch (final NoSuchMethodError ignored) {
            return HoverEvent.ShowItem.of(item, count, nbt);
        }
    }

    public static HoverEvent.ShowEntity createShowEntity(final @NotNull Key type, final @NotNull UUID id, final @Nullable Component name) {
        try {
            return HoverEvent.ShowEntity.showEntity(type, id, name);
        } catch (final NoSuchMethodError ignored) {
            return HoverEvent.ShowEntity.of(type, id, name);
        }
    }

    public static <D, E, DX extends Throwable, EX extends Throwable> @NotNull Codec<D, E, DX, EX> createCodec(final @NotNull Codec.Decoder<D, E, DX> decoder, final @NotNull Codec.Encoder<D, E, EX> encoder) {
        try {
            return Codec.codec(decoder, encoder);
        } catch (final NoSuchMethodError ignored) {
            return Codec.of(decoder, encoder);
        }
    }

    public static ComponentBuilder<?, ?> toBuilder(Component component) {
        if (IS_4_26_0_OR_NEWER) {
            return component.toBuilder();
        }
        // safe to cast, every Component impl also implements BuildableComponent
        return ((BuildableComponent<?, ?>) component).toBuilder();
    }

    private static final Method COMPONENT_BUILDER_BUILD;

    static {
        try {
            COMPONENT_BUILDER_BUILD = ComponentBuilder.class.getMethod("build");
        } catch (ReflectiveOperationException exception) {
            throw new RuntimeException(exception);
        }
    }

    public static Component build(ComponentBuilder<?, ?> builder) {
        // signature changed with v5
        try {
            return (Component) COMPONENT_BUILDER_BUILD.invoke(builder);
        } catch (ReflectiveOperationException exception) {
            throw new RuntimeException(exception);
        }
    }
}
