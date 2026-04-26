package io.netty.handler.codec.marshalling;

// Декомпилировано с демаппингом из: io/netty/handler/codec/marshalling/ChannelBufferByteOutput.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class ChannelBufferByteOutput implements org.jboss.marshalling.ByteOutput {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.ByteBuf buffer;

    // ========== МЕТОДЫ ==========

    ChannelBufferByteOutput(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.marshalling.ChannelBufferByteOutput.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.writeByte
        // Доступ к полям: io.netty.handler.codec.marshalling.ChannelBufferByteOutput.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.writeBytes
        // Доступ к полям: io.netty.handler.codec.marshalling.ChannelBufferByteOutput.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.ByteBuf.writeBytes
        // Доступ к полям: io.netty.handler.codec.marshalling.ChannelBufferByteOutput.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.buffer.ByteBuf getBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.marshalling.ChannelBufferByteOutput.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
