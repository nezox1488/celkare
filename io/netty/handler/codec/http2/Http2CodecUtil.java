package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2CodecUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Http2CodecUtil {

    // ========== ПОЛЯ ==========
    public static final int CONNECTION_STREAM_ID = 0;
    public static final int HTTP_UPGRADE_STREAM_ID = 1;
    public static final java.lang.CharSequence HTTP_UPGRADE_SETTINGS_HEADER;
    public static final java.lang.CharSequence HTTP_UPGRADE_PROTOCOL_NAME;
    public static final java.lang.CharSequence TLS_UPGRADE_PROTOCOL_NAME;
    public static final int PING_FRAME_PAYLOAD_LENGTH = 8;
    public static final short MAX_UNSIGNED_BYTE = 255;
    public static final int MAX_PADDING = 256;
    public static final long MAX_UNSIGNED_INT = 4294967295;
    public static final int FRAME_HEADER_LENGTH = 9;
    public static final int SETTING_ENTRY_LENGTH = 6;
    public static final int PRIORITY_ENTRY_LENGTH = 5;
    public static final int INT_FIELD_LENGTH = 4;
    public static final short MAX_WEIGHT = 256;
    public static final short MIN_WEIGHT = 1;
    private static final io.netty.buffer.ByteBuf CONNECTION_PREFACE;
    private static final io.netty.buffer.ByteBuf EMPTY_PING;
    private static final int MAX_PADDING_LENGTH_LENGTH = 1;
    public static final int DATA_FRAME_HEADER_LENGTH = 10;
    public static final int HEADERS_FRAME_HEADER_LENGTH = 15;
    public static final int PRIORITY_FRAME_LENGTH = 14;
    public static final int RST_STREAM_FRAME_LENGTH = 13;
    public static final int PUSH_PROMISE_FRAME_HEADER_LENGTH = 14;
    public static final int GO_AWAY_FRAME_HEADER_LENGTH = 17;
    public static final int WINDOW_UPDATE_FRAME_LENGTH = 13;
    public static final int CONTINUATION_FRAME_HEADER_LENGTH = 10;
    public static final char SETTINGS_HEADER_TABLE_SIZE = 1;
    public static final char SETTINGS_ENABLE_PUSH = 2;
    public static final char SETTINGS_MAX_CONCURRENT_STREAMS = 3;
    public static final char SETTINGS_INITIAL_WINDOW_SIZE = 4;
    public static final char SETTINGS_MAX_FRAME_SIZE = 5;
    public static final char SETTINGS_MAX_HEADER_LIST_SIZE = 6;
    public static final int NUM_STANDARD_SETTINGS = 6;
    public static final long MAX_HEADER_TABLE_SIZE = 4294967295;
    public static final long MAX_CONCURRENT_STREAMS = 4294967295;
    public static final int MAX_INITIAL_WINDOW_SIZE = 2147483647;
    public static final int MAX_FRAME_SIZE_LOWER_BOUND = 16384;
    public static final int MAX_FRAME_SIZE_UPPER_BOUND = 16777215;
    public static final long MAX_HEADER_LIST_SIZE = 4294967295;
    public static final long MIN_HEADER_TABLE_SIZE = 0;
    public static final long MIN_CONCURRENT_STREAMS = 0;
    public static final int MIN_INITIAL_WINDOW_SIZE = 0;
    public static final long MIN_HEADER_LIST_SIZE = 0;
    public static final int DEFAULT_WINDOW_SIZE = 65535;
    public static final short DEFAULT_PRIORITY_WEIGHT = 16;
    public static final int DEFAULT_HEADER_TABLE_SIZE = 4096;
    public static final long DEFAULT_HEADER_LIST_SIZE = 8192;
    public static final int DEFAULT_MAX_FRAME_SIZE = 16384;
    public static final int SMALLEST_MAX_CONCURRENT_STREAMS = 100;
    static final int DEFAULT_MAX_RESERVED_STREAMS = 100;
    static final int DEFAULT_MIN_ALLOCATION_CHUNK = 1024;
    static final int DEFAULT_INITIAL_HUFFMAN_DECODE_CAPACITY = 32;
    public static final long DEFAULT_GRACEFUL_SHUTDOWN_TIMEOUT_MILLIS;

    // ========== МЕТОДЫ ==========

    public static long calculateMaxHeaderListSizeGoAway(long arg0) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean isOutboundStream(boolean arg0, int arg1) {
        // Байткод инструкций: 21
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isStreamIdValid(int arg0) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isMaxFrameSizeValid(int arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 16777215
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static io.netty.buffer.ByteBuf connectionPrefaceBuf() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.ByteBuf.retainedDuplicate
        // Доступ к полям: io.netty.handler.codec.http2.Http2CodecUtil.CONNECTION_PREFACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf emptyPingBuf() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.ByteBuf.retainedDuplicate
        // Доступ к полям: io.netty.handler.codec.http2.Http2CodecUtil.EMPTY_PING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http2.Http2Exception getEmbeddedHttp2Exception(java.lang.Throwable arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Throwable.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf toByteBuf(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Throwable.getMessage, io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufUtil.writeUtf8
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int readUnsignedInt(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.ByteBuf.readInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void writeFrameHeader(io.netty.buffer.ByteBuf arg0, int arg1, byte arg2, io.netty.handler.codec.http2.Http2Flags arg3, int arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.ByteBuf.ensureWritable, io.netty.handler.codec.http2.Http2CodecUtil.writeFrameHeaderInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int streamableBytes(io.netty.handler.codec.http2.StreamByteDistributor$StreamState arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http2.StreamByteDistributor$StreamState.pendingBytes, io.netty.handler.codec.http2.StreamByteDistributor$StreamState.windowSize, java.lang.Math.min, java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void headerListSizeExceeded(int arg0, long arg1, boolean arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 13
        // Строковые константы: "Header size exceeded max allow..."
        // Вызовы методов: java.lang.Long.valueOf, io.netty.handler.codec.http2.Http2Exception.headerListSizeError
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void headerListSizeExceeded(long arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 11
        // Строковые константы: "Header size exceeded max allow..."
        // Вызовы методов: java.lang.Long.valueOf, io.netty.handler.codec.http2.Http2Exception.connectionError
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void writeFrameHeaderInternal(io.netty.buffer.ByteBuf arg0, int arg1, byte arg2, io.netty.handler.codec.http2.Http2Flags arg3, int arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.ByteBuf.writeMedium, io.netty.buffer.ByteBuf.writeByte, io.netty.handler.codec.http2.Http2Flags.value, io.netty.buffer.ByteBuf.writeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void verifyPadding(int arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "Invalid padding '%d'. Padding ..."
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Http2CodecUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
