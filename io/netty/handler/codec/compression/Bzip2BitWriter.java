package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/Bzip2BitWriter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Bzip2BitWriter {

    // ========== ПОЛЯ ==========
    private long bitBuffer;
    private int bitCount;

    // ========== МЕТОДЫ ==========

    Bzip2BitWriter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void writeBits(io.netty.buffer.ByteBuf arg0, int arg1, long arg2) {
        // Байткод инструкций: 62
        // Строковые константы: "count: ", " (expected: 0-32)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, io.netty.buffer.ByteBuf.writeInt и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BitWriter.bitCount, io.netty.handler.codec.compression.Bzip2BitWriter.bitBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void writeBoolean(io.netty.buffer.ByteBuf arg0, boolean arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.buffer.ByteBuf.writeInt
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BitWriter.bitCount, io.netty.handler.codec.compression.Bzip2BitWriter.bitBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void writeUnary(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "value: ", " (expected 0 or more)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, io.netty.handler.codec.compression.Bzip2BitWriter.writeBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void writeInt(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2BitWriter.writeBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void flush(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: io.netty.buffer.ByteBuf.writeByte, io.netty.buffer.ByteBuf.writeShort, io.netty.buffer.ByteBuf.writeMedium, io.netty.buffer.ByteBuf.writeInt и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BitWriter.bitCount, io.netty.handler.codec.compression.Bzip2BitWriter.bitBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
