package io.netty.handler.codec.marshalling;

// Декомпилировано с демаппингом из: io/netty/handler/codec/marshalling/ChannelBufferByteInput.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class ChannelBufferByteInput implements org.jboss.marshalling.ByteInput {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.ByteBuf buffer;

    // ========== МЕТОДЫ ==========

    ChannelBufferByteInput(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.marshalling.ChannelBufferByteInput.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes
        // Доступ к полям: io.netty.handler.codec.marshalling.ChannelBufferByteInput.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.readByte
        // Доступ к полям: io.netty.handler.codec.marshalling.ChannelBufferByteInput.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.marshalling.ChannelBufferByteInput.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.marshalling.ChannelBufferByteInput.available, java.lang.Math.min, io.netty.buffer.ByteBuf.readBytes
        // Доступ к полям: io.netty.handler.codec.marshalling.ChannelBufferByteInput.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readerIndex
        // Доступ к полям: io.netty.handler.codec.marshalling.ChannelBufferByteInput.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
