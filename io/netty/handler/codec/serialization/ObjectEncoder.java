package io.netty.handler.codec.serialization;

// Декомпилировано с демаппингом из: io/netty/handler/codec/serialization/ObjectEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ObjectEncoder extends io.netty.handler.codec.MessageToByteEncoder {

    // ========== ПОЛЯ ==========
    private static final byte[] LENGTH_PLACEHOLDER;

    // ========== МЕТОДЫ ==========

    public ObjectEncoder() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.io.Serializable arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 62
        // Вызовы методов: io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBufOutputStream.<init>, io.netty.buffer.ByteBufOutputStream.write, io.netty.handler.codec.serialization.CompactObjectOutputStream.<init>, java.io.ObjectOutputStream.writeObject и другие...
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoder.LENGTH_PLACEHOLDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.serialization.ObjectEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
