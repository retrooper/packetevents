package com.github.retrooper.packetevents.exception;

import org.jspecify.annotations.NullMarked;

@NullMarked
public class InvalidHandshakeException extends PacketProcessException {

    public InvalidHandshakeException() {
        super((Throwable) null);
    }
}
