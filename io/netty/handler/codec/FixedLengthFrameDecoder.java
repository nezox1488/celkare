package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/FixedLengthFrameDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FixedLengthFrameDecoder extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final int frameLength;

    // ========== МЕТОДЫ ==========

    public FixedLengthFrameDecoder(int arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "frameLength must be a positive..."
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.FixedLengthFrameDecoder.frameLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.FixedLengthFrameDecoder.decode, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readRetainedSlice
        // Доступ к полям: io.netty.handler.codec.FixedLengthFrameDecoder.frameLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
