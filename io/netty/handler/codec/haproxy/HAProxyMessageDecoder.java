package io.netty.handler.codec.haproxy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/haproxy/HAProxyMessageDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HAProxyMessageDecoder extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== ПОЛЯ ==========
    private static final int V1_MAX_LENGTH = 108;
    private static final int V2_MAX_LENGTH = 65551;
    private static final int V2_MIN_LENGTH = 232;
    private static final int V2_MAX_TLV = 65319;
    private static final int DELIMITER_LENGTH = 2;
    private static final byte[] BINARY_PREFIX;
    private static final byte[] TEXT_PREFIX;
    private static final int BINARY_PREFIX_LENGTH;
    private static final io.netty.handler.codec.ProtocolDetectionResult DETECTION_RESULT_V1;
    private static final io.netty.handler.codec.ProtocolDetectionResult DETECTION_RESULT_V2;
    private boolean discarding;
    private int discardedBytes;
    private boolean finished;
    private int version;
    private final int v2MaxHeaderSize;

    // ========== МЕТОДЫ ==========

    public HAProxyMessageDecoder() {
        // Байткод инструкций: 9
        // Числовые константы: 65551
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessageDecoder.version, io.netty.handler.codec.haproxy.HAProxyMessageDecoder.v2MaxHeaderSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HAProxyMessageDecoder(int arg0) {
        // Байткод инструкций: 38
        // Числовые константы: 65319, 65551, 65551, 65551
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessageDecoder.version, io.netty.handler.codec.haproxy.HAProxyMessageDecoder.v2MaxHeaderSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int findVersion(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readerIndex, io.netty.handler.codec.haproxy.HAProxyMessageDecoder.match, io.netty.buffer.ByteBuf.getByte
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessageDecoder.BINARY_PREFIX, io.netty.handler.codec.haproxy.HAProxyMessageDecoder.BINARY_PREFIX_LENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int findEndOfHeader(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.getUnsignedShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int findEndOfLine(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isSingleDecode() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.channelRead, io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.remove
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessageDecoder.finished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 65
        // Вызовы методов: io.netty.handler.codec.haproxy.HAProxyMessageDecoder.findVersion, io.netty.handler.codec.haproxy.HAProxyMessageDecoder.decodeLine, io.netty.handler.codec.haproxy.HAProxyMessageDecoder.decodeStruct, io.netty.buffer.ByteBuf.toString, io.netty.handler.codec.haproxy.HAProxyMessage.decodeHeader и другие...
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessageDecoder.version, io.netty.handler.codec.haproxy.HAProxyMessageDecoder.finished, io.netty.util.CharsetUtil.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.buffer.ByteBuf decodeStruct(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 92
        // Строковые константы: "over "
        // Вызовы методов: io.netty.handler.codec.haproxy.HAProxyMessageDecoder.findEndOfHeader, io.netty.buffer.ByteBuf.readerIndex, io.netty.handler.codec.haproxy.HAProxyMessageDecoder.failOverLimit, io.netty.buffer.ByteBuf.readSlice, io.netty.buffer.ByteBuf.readableBytes и другие...
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessageDecoder.discarding, io.netty.handler.codec.haproxy.HAProxyMessageDecoder.v2MaxHeaderSize, io.netty.handler.codec.haproxy.HAProxyMessageDecoder.discardedBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.buffer.ByteBuf decodeLine(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 111
        // Строковые константы: "over "
        // Вызовы методов: io.netty.handler.codec.haproxy.HAProxyMessageDecoder.findEndOfLine, io.netty.buffer.ByteBuf.readerIndex, io.netty.handler.codec.haproxy.HAProxyMessageDecoder.failOverLimit, io.netty.buffer.ByteBuf.readSlice, io.netty.buffer.ByteBuf.skipBytes и другие...
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessageDecoder.discarding, io.netty.handler.codec.haproxy.HAProxyMessageDecoder.discardedBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void failOverLimit(io.netty.channel.ChannelHandlerContext arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, io.netty.handler.codec.haproxy.HAProxyMessageDecoder.failOverLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void failOverLimit(io.netty.channel.ChannelHandlerContext arg0, java.lang.String arg1) {
        // Байткод инструкций: 30
        // Строковые константы: "header length (", ") exceeds the allowed maximum ..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.haproxy.HAProxyMessageDecoder.fail
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessageDecoder.version, io.netty.handler.codec.haproxy.HAProxyMessageDecoder.v2MaxHeaderSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fail(io.netty.channel.ChannelHandlerContext arg0, java.lang.String arg1, java.lang.Exception arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.close, io.netty.handler.codec.haproxy.HAProxyProtocolException.<init>
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessageDecoder.finished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.handler.codec.ProtocolDetectionResult detectProtocol(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.ProtocolDetectionResult.needsMoreData, io.netty.buffer.ByteBuf.readerIndex, io.netty.handler.codec.haproxy.HAProxyMessageDecoder.match, io.netty.handler.codec.ProtocolDetectionResult.invalid
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessageDecoder.BINARY_PREFIX, io.netty.handler.codec.haproxy.HAProxyMessageDecoder.DETECTION_RESULT_V2, io.netty.handler.codec.haproxy.HAProxyMessageDecoder.TEXT_PREFIX, io.netty.handler.codec.haproxy.HAProxyMessageDecoder.DETECTION_RESULT_V1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean match(byte[] arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.buffer.ByteBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
