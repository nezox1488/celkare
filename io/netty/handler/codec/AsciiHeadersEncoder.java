package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/AsciiHeadersEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class AsciiHeadersEncoder {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.ByteBuf buf;
    private final io.netty.handler.codec.AsciiHeadersEncoder$SeparatorType separatorType;
    private final io.netty.handler.codec.AsciiHeadersEncoder$NewlineType newlineType;

    // ========== МЕТОДЫ ==========

    public AsciiHeadersEncoder(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.AsciiHeadersEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.AsciiHeadersEncoder$SeparatorType.COLON_SPACE, io.netty.handler.codec.AsciiHeadersEncoder$NewlineType.CRLF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AsciiHeadersEncoder(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.AsciiHeadersEncoder$SeparatorType arg1, io.netty.handler.codec.AsciiHeadersEncoder$NewlineType arg2) {
        // Байткод инструкций: 36
        // Строковые константы: "buf", "separatorType", "newlineType"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.AsciiHeadersEncoder.buf, io.netty.handler.codec.AsciiHeadersEncoder.separatorType, io.netty.handler.codec.AsciiHeadersEncoder.newlineType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void encode(java.util.Map$Entry arg0) {
        // Байткод инструкций: 119
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, java.lang.CharSequence.length, io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.ensureWritable и другие...
        // Доступ к полям: io.netty.handler.codec.AsciiHeadersEncoder.buf, io.netty.handler.codec.AsciiHeadersEncoder$1.$SwitchMap$io$netty$handler$codec$AsciiHeadersEncoder$SeparatorType, io.netty.handler.codec.AsciiHeadersEncoder.separatorType, io.netty.handler.codec.AsciiHeadersEncoder$1.$SwitchMap$io$netty$handler$codec$AsciiHeadersEncoder$NewlineType, io.netty.handler.codec.AsciiHeadersEncoder.newlineType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeAscii(io.netty.buffer.ByteBuf arg0, int arg1, java.lang.CharSequence arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.CharSequence.length, io.netty.buffer.ByteBufUtil.copy, io.netty.buffer.ByteBuf.setCharSequence
        // Доступ к полям: io.netty.util.CharsetUtil.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
