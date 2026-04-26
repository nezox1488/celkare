package io.netty.handler.codec.stomp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/stomp/StompHeaders.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface StompHeaders implements io.netty.handler.codec.Headers {

    // ========== ПОЛЯ ==========
    public static final io.netty.util.AsciiString ACCEPT_VERSION;
    public static final io.netty.util.AsciiString HOST;
    public static final io.netty.util.AsciiString LOGIN;
    public static final io.netty.util.AsciiString PASSCODE;
    public static final io.netty.util.AsciiString HEART_BEAT;
    public static final io.netty.util.AsciiString VERSION;
    public static final io.netty.util.AsciiString SESSION;
    public static final io.netty.util.AsciiString SERVER;
    public static final io.netty.util.AsciiString DESTINATION;
    public static final io.netty.util.AsciiString ID;
    public static final io.netty.util.AsciiString ACK;
    public static final io.netty.util.AsciiString TRANSACTION;
    public static final io.netty.util.AsciiString RECEIPT;
    public static final io.netty.util.AsciiString MESSAGE_ID;
    public static final io.netty.util.AsciiString SUBSCRIPTION;
    public static final io.netty.util.AsciiString RECEIPT_ID;
    public static final io.netty.util.AsciiString MESSAGE;
    public static final io.netty.util.AsciiString CONTENT_LENGTH;
    public static final io.netty.util.AsciiString CONTENT_TYPE;

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getAsString(java.lang.CharSequence arg0);

    public abstract java.util.List getAllAsString(java.lang.CharSequence arg0);

    public abstract java.util.Iterator iteratorAsString();

    public abstract boolean contains(java.lang.CharSequence arg0, java.lang.CharSequence arg1, boolean arg2);

}
