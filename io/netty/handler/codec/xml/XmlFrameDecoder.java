package io.netty.handler.codec.xml;

// Декомпилировано с демаппингом из: io/netty/handler/codec/xml/XmlFrameDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class XmlFrameDecoder extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final int maxFrameLength;

    // ========== МЕТОДЫ ==========

    public XmlFrameDecoder(int arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "maxFrameLength must be a posit..."
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.xml.XmlFrameDecoder.maxFrameLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 303
        // Вызовы методов: io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.skipBytes, io.netty.handler.codec.xml.XmlFrameDecoder.fail, io.netty.buffer.ByteBuf.readerIndex и другие...
        // Доступ к полям: io.netty.handler.codec.xml.XmlFrameDecoder.maxFrameLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fail(long arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "frame length exceeds ", ": ", " - discarded" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.TooLongFrameException.<init>
        // Доступ к полям: io.netty.handler.codec.xml.XmlFrameDecoder.maxFrameLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void fail(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "frame contains content before ..."
        // Вызовы методов: io.netty.handler.codec.CorruptedFrameException.<init>, io.netty.channel.ChannelHandlerContext.fireExceptionCaught
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.buffer.ByteBuf extractFrame(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBuf.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isValidStartCharForXmlElement(byte arg0) {
        // Байткод инструкций: 27
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isCommentBlockStart(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isCDATABlockStart(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 61
        // Вызовы методов: io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.getByte и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
