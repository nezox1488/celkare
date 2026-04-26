package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/ByteBufProcessor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ByteBufProcessor implements io.netty.util.ByteProcessor {

    // ========== ПОЛЯ ==========
    public static final io.netty.buffer.ByteBufProcessor FIND_NUL;
    public static final io.netty.buffer.ByteBufProcessor FIND_NON_NUL;
    public static final io.netty.buffer.ByteBufProcessor FIND_CR;
    public static final io.netty.buffer.ByteBufProcessor FIND_NON_CR;
    public static final io.netty.buffer.ByteBufProcessor FIND_LF;
    public static final io.netty.buffer.ByteBufProcessor FIND_NON_LF;
    public static final io.netty.buffer.ByteBufProcessor FIND_CRLF;
    public static final io.netty.buffer.ByteBufProcessor FIND_NON_CRLF;
    public static final io.netty.buffer.ByteBufProcessor FIND_LINEAR_WHITESPACE;
    public static final io.netty.buffer.ByteBufProcessor FIND_NON_LINEAR_WHITESPACE;

    // ========== МЕТОДЫ ==========

}
