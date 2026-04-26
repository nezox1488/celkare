package io.netty.handler.codec.serialization;

// Декомпилировано с демаппингом из: io/netty/handler/codec/serialization/CompatibleObjectEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CompatibleObjectEncoder extends io.netty.handler.codec.MessageToByteEncoder {

    // ========== ПОЛЯ ==========
    private final int resetInterval;
    private int writtenObjects;

    // ========== МЕТОДЫ ==========

    public CompatibleObjectEncoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.serialization.CompatibleObjectEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CompatibleObjectEncoder(int arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "resetInterval: "
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.serialization.CompatibleObjectEncoder.resetInterval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.io.ObjectOutputStream newObjectOutputStream(java.io.OutputStream arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.ObjectOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.io.Serializable arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.buffer.ByteBufOutputStream.<init>, io.netty.handler.codec.serialization.CompatibleObjectEncoder.newObjectOutputStream, java.io.ObjectOutputStream.reset, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.flush
        // Доступ к полям: io.netty.handler.codec.serialization.CompatibleObjectEncoder.resetInterval, io.netty.handler.codec.serialization.CompatibleObjectEncoder.writtenObjects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.serialization.CompatibleObjectEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
