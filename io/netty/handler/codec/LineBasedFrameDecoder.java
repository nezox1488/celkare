package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/LineBasedFrameDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class LineBasedFrameDecoder extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final int maxLength;
    private final boolean failFast;
    private final boolean stripDelimiter;
    private boolean discarding;
    private int discardedBytes;
    private int offset;

    // ========== МЕТОДЫ ==========

    public LineBasedFrameDecoder(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.LineBasedFrameDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LineBasedFrameDecoder(int arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.LineBasedFrameDecoder.maxLength, io.netty.handler.codec.LineBasedFrameDecoder.failFast, io.netty.handler.codec.LineBasedFrameDecoder.stripDelimiter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.LineBasedFrameDecoder.decode, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 163
        // Строковые константы: "over "
        // Вызовы методов: io.netty.handler.codec.LineBasedFrameDecoder.findEndOfLine, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.getByte, io.netty.handler.codec.LineBasedFrameDecoder.fail, io.netty.buffer.ByteBuf.readRetainedSlice и другие...
        // Доступ к полям: io.netty.handler.codec.LineBasedFrameDecoder.discarding, io.netty.handler.codec.LineBasedFrameDecoder.maxLength, io.netty.handler.codec.LineBasedFrameDecoder.stripDelimiter, io.netty.handler.codec.LineBasedFrameDecoder.discardedBytes, io.netty.handler.codec.LineBasedFrameDecoder.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void fail(io.netty.channel.ChannelHandlerContext arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, io.netty.handler.codec.LineBasedFrameDecoder.fail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fail(io.netty.channel.ChannelHandlerContext arg0, java.lang.String arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "frame length (", ") exceeds the allowed maximum ..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.TooLongFrameException.<init>, io.netty.channel.ChannelHandlerContext.fireExceptionCaught
        // Доступ к полям: io.netty.handler.codec.LineBasedFrameDecoder.maxLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int findEndOfLine(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.forEachByte, io.netty.buffer.ByteBuf.getByte
        // Доступ к полям: io.netty.handler.codec.LineBasedFrameDecoder.offset, io.netty.util.ByteProcessor.FIND_LF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
