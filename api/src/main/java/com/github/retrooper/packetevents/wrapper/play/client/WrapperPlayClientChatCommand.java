package com.github.retrooper.packetevents.wrapper.play.client;

import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.chat.LastSeenMessages;
import com.github.retrooper.packetevents.protocol.chat.SignedCommandArgument;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.util.crypto.MessageSignData;
import com.github.retrooper.packetevents.util.crypto.SaltSignature;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import org.jetbrains.annotations.Nullable;

import java.time.Instant;
import java.util.BitSet;
import java.util.List;

public class WrapperPlayClientChatCommand extends PacketWrapper<WrapperPlayClientChatCommand> {
    private String command;
    private MessageSignData messageSignData;
    private List<SignedCommandArgument> signedArguments;
    private @Nullable LastSeenMessages.Update lastSeenMessages;
    private @Nullable LastSeenMessages.LegacyUpdate legacyLastSeenMessages;

    public WrapperPlayClientChatCommand(PacketReceiveEvent event) {
        super(event);
    }

    public WrapperPlayClientChatCommand(String command, MessageSignData messageSignData, List<SignedCommandArgument> signedArguments, @Nullable LastSeenMessages.LegacyUpdate lastSeenMessages) {
        super(PacketType.Play.Client.CHAT_COMMAND);
        this.command = command;
        this.messageSignData = messageSignData;
        this.signedArguments = signedArguments;
        this.legacyLastSeenMessages = lastSeenMessages;
    }

    public WrapperPlayClientChatCommand(String command, MessageSignData messageSignData, List<SignedCommandArgument> signedArguments, @Nullable LastSeenMessages.Update lastSeenMessages) {
        super(PacketType.Play.Client.CHAT_COMMAND);
        this.command = command;
        this.messageSignData = messageSignData;
        this.signedArguments = signedArguments;
        this.lastSeenMessages = lastSeenMessages;
    }

    @Override
    public void read() {
        this.command = this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_20_5)
                ? this.readString() : this.readString(256);
        Instant timestamp = readTimestamp();
        long salt = readLong();
        this.messageSignData = new MessageSignData(new SaltSignature(salt, new byte[0]), timestamp);
        this.signedArguments = readSignedCommandArguments();

        if (serverVersion.isNewerThanOrEquals(ServerVersion.V_1_19_3)) {
            this.lastSeenMessages = readLastSeenMessagesUpdate();
        } else {
            boolean signedPreview = readBoolean();
            this.messageSignData.setSignedPreview(signedPreview);

            if (serverVersion.isNewerThanOrEquals(ServerVersion.V_1_19_1)) {
                this.legacyLastSeenMessages = readLegacyLastSeenMessagesUpdate();
            }
        }
    }

    @Override
    public void write() {
        if (this.serverVersion.isNewerThanOrEquals(ServerVersion.V_1_20_5)) {
            this.writeString(this.command);
        } else {
            this.writeString(this.command, 256);
        }
        writeTimestamp(messageSignData.getTimestamp());
        writeLong(messageSignData.getSaltSignature().getSalt());
        writeSignedCommandArguments(signedArguments);

        if (serverVersion.isNewerThanOrEquals(ServerVersion.V_1_19_3)) {
            // always write the message count/acknowledged/checksum tail,
            // otherwise the packet is malformed for vanilla servers
            writeLastSeenMessagesUpdate(lastSeenMessages != null
                    ? lastSeenMessages : new LastSeenMessages.Update(0, new BitSet(), (byte) 0));
        } else {
            writeBoolean(messageSignData.isSignedPreview());

            if (serverVersion.isNewerThanOrEquals(ServerVersion.V_1_19_1)) {
                writeLegacyLastSeenMessagesUpdate(legacyLastSeenMessages != null
                        ? legacyLastSeenMessages : new LastSeenMessages.LegacyUpdate(LastSeenMessages.EMPTY, null));
            }
        }
    }

    @Override
    public void copy(WrapperPlayClientChatCommand wrapper) {
        this.command = wrapper.command;
        this.messageSignData = wrapper.messageSignData;
        this.signedArguments = wrapper.signedArguments;
        this.lastSeenMessages = wrapper.lastSeenMessages;
        this.legacyLastSeenMessages = wrapper.legacyLastSeenMessages;
    }

    public String getCommand() {
        return command;
    }

    public void setCommand(String command) {
        this.command = command;
    }

    public MessageSignData getMessageSignData() {
        return messageSignData;
    }

    public void setMessageSignData(MessageSignData messageSignData) {
        this.messageSignData = messageSignData;
    }

    public List<SignedCommandArgument> getSignedArguments() {
        return signedArguments;
    }

    public void setSignedArguments(List<SignedCommandArgument> signedArguments) {
        this.signedArguments = signedArguments;
    }

    public LastSeenMessages.@Nullable Update getLastSeenMessages() {
        return lastSeenMessages;
    }

    public void setLastSeenMessages(LastSeenMessages.@Nullable Update lastSeenMessages) {
        this.lastSeenMessages = lastSeenMessages;
    }

    public @Nullable LastSeenMessages.LegacyUpdate getLegacyLastSeenMessages() {
        return legacyLastSeenMessages;
    }

    public void setLegacyLastSeenMessages(@Nullable LastSeenMessages.LegacyUpdate lastSeenMessages) {
        this.legacyLastSeenMessages = lastSeenMessages;
    }
}
