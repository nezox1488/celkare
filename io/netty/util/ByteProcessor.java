package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/ByteProcessor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ByteProcessor {

    // ========== ПОЛЯ ==========
    public static final io.netty.util.ByteProcessor FIND_NUL;
    public static final io.netty.util.ByteProcessor FIND_NON_NUL;
    public static final io.netty.util.ByteProcessor FIND_CR;
    public static final io.netty.util.ByteProcessor FIND_NON_CR;
    public static final io.netty.util.ByteProcessor FIND_LF;
    public static final io.netty.util.ByteProcessor FIND_NON_LF;
    public static final io.netty.util.ByteProcessor FIND_SEMI_COLON;
    public static final io.netty.util.ByteProcessor FIND_COMMA;
    public static final io.netty.util.ByteProcessor FIND_ASCII_SPACE;
    public static final io.netty.util.ByteProcessor FIND_CRLF;
    public static final io.netty.util.ByteProcessor FIND_NON_CRLF;
    public static final io.netty.util.ByteProcessor FIND_LINEAR_WHITESPACE;
    public static final io.netty.util.ByteProcessor FIND_NON_LINEAR_WHITESPACE;

    // ========== МЕТОДЫ ==========

    public abstract boolean process(byte arg0) throws java.lang.Exception;

}
