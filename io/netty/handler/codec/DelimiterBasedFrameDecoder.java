package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/DelimiterBasedFrameDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DelimiterBasedFrameDecoder extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.ByteBuf[] delimiters;
    private final int maxFrameLength;
    private final boolean stripDelimiter;
    private final boolean failFast;
    private boolean discardingTooLongFrame;
    private int tooLongFrameLength;
    private final io.netty.handler.codec.LineBasedFrameDecoder lineBasedDecoder;

    // ========== МЕТОДЫ ==========

    public DelimiterBasedFrameDecoder(int arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.DelimiterBasedFrameDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DelimiterBasedFrameDecoder(int arg0, boolean arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.DelimiterBasedFrameDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DelimiterBasedFrameDecoder(int arg0, boolean arg1, boolean arg2, io.netty.buffer.ByteBuf arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.slice, io.netty.handler.codec.DelimiterBasedFrameDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DelimiterBasedFrameDecoder(int arg0, io.netty.buffer.ByteBuf[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.DelimiterBasedFrameDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DelimiterBasedFrameDecoder(int arg0, boolean arg1, io.netty.buffer.ByteBuf[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.DelimiterBasedFrameDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DelimiterBasedFrameDecoder(int arg0, boolean arg1, boolean arg2, io.netty.buffer.ByteBuf[] arg3) {
        // Байткод инструкций: 85
        // Строковые константы: "delimiters", "empty delimiters"
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>, io.netty.handler.codec.DelimiterBasedFrameDecoder.validateMaxFrameLength, java.lang.NullPointerException.<init>, java.lang.IllegalArgumentException.<init>, io.netty.handler.codec.DelimiterBasedFrameDecoder.isLineBased и другие...
        // Доступ к полям: io.netty.handler.codec.DelimiterBasedFrameDecoder.lineBasedDecoder, io.netty.handler.codec.DelimiterBasedFrameDecoder.delimiters, io.netty.handler.codec.DelimiterBasedFrameDecoder.maxFrameLength, io.netty.handler.codec.DelimiterBasedFrameDecoder.stripDelimiter, io.netty.handler.codec.DelimiterBasedFrameDecoder.failFast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isLineBased(io.netty.buffer.ByteBuf[] arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: io.netty.buffer.ByteBuf.capacity, io.netty.buffer.ByteBuf.getByte и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isSubclass() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.DelimiterBasedFrameDecoder.decode, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 166
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.handler.codec.LineBasedFrameDecoder.decode, io.netty.handler.codec.DelimiterBasedFrameDecoder.indexOf, io.netty.buffer.ByteBuf.capacity, io.netty.buffer.ByteBuf.skipBytes, io.netty.handler.codec.DelimiterBasedFrameDecoder.fail и другие...
        // Доступ к полям: io.netty.handler.codec.DelimiterBasedFrameDecoder.lineBasedDecoder, io.netty.handler.codec.DelimiterBasedFrameDecoder.delimiters, io.netty.handler.codec.DelimiterBasedFrameDecoder.discardingTooLongFrame, io.netty.handler.codec.DelimiterBasedFrameDecoder.tooLongFrameLength, io.netty.handler.codec.DelimiterBasedFrameDecoder.failFast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void fail(long arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "frame length exceeds ", ": ", " - discarded" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.TooLongFrameException.<init>
        // Доступ к полям: io.netty.handler.codec.DelimiterBasedFrameDecoder.maxFrameLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int indexOf(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.capacity, io.netty.buffer.ByteBuf.getByte и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void validateDelimiter(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "delimiter", "empty delimiter"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.buffer.ByteBuf.isReadable, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void validateMaxFrameLength(int arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "maxFrameLength must be a posit..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
