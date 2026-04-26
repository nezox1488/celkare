package io.netty.handler.codec.string;

// Декомпилировано с демаппингом из: io/netty/handler/codec/string/LineEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class LineEncoder extends io.netty.handler.codec.MessageToMessageEncoder {

    // ========== ПОЛЯ ==========
    private final java.nio.charset.Charset charset;
    private final byte[] lineSeparator;

    // ========== МЕТОДЫ ==========

    public LineEncoder() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.string.LineEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.string.LineSeparator.DEFAULT, io.netty.util.CharsetUtil.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LineEncoder(io.netty.handler.codec.string.LineSeparator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.string.LineEncoder.<init>
        // Доступ к полям: io.netty.util.CharsetUtil.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LineEncoder(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.string.LineEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.string.LineSeparator.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LineEncoder(io.netty.handler.codec.string.LineSeparator arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "charset", "lineSeparator"
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.string.LineSeparator.value, java.lang.String.getBytes
        // Доступ к полям: io.netty.handler.codec.string.LineEncoder.charset, io.netty.handler.codec.string.LineEncoder.lineSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.CharSequence arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, java.nio.CharBuffer.wrap, io.netty.buffer.ByteBufUtil.encodeString, io.netty.buffer.ByteBuf.writeBytes, java.util.List.add
        // Доступ к полям: io.netty.handler.codec.string.LineEncoder.charset, io.netty.handler.codec.string.LineEncoder.lineSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.string.LineEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
