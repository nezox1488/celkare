package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/Bzip2BitReader.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class Bzip2BitReader {

    // ========== ПОЛЯ ==========
    private static final int MAX_COUNT_OF_READABLE_BYTES = 268435455;
    private io.netty.buffer.ByteBuf field42;
    private long bitBuffer;
    private int bitCount;

    // ========== МЕТОДЫ ==========

    Bzip2BitReader() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setByteBuf(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BitReader.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int readBits(int arg0) {
        // Байткод инструкций: 109
        // Строковые константы: "count: ", " (expected: 0-32 )"
        // Числовые константы: 4294967295
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, io.netty.buffer.ByteBuf.readableBytes и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BitReader.bitCount, io.netty.handler.codec.compression.Bzip2BitReader.bitBuffer, io.netty.handler.codec.compression.Bzip2BitReader.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean readBoolean() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2BitReader.readBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int readInt() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2BitReader.readBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void refill() {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.buffer.ByteBuf.readUnsignedByte
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BitReader.in, io.netty.handler.codec.compression.Bzip2BitReader.bitBuffer, io.netty.handler.codec.compression.Bzip2BitReader.bitCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isReadable() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BitReader.bitCount, io.netty.handler.codec.compression.Bzip2BitReader.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean hasReadableBits(int arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "count: ", " (expected value greater than ..."
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, io.netty.buffer.ByteBuf.readableBytes
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BitReader.bitCount, io.netty.handler.codec.compression.Bzip2BitReader.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean hasReadableBytes(int arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "count: ", " (expected: 0-"
        // Числовые константы: 268435455, 268435455
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, io.netty.handler.codec.compression.Bzip2BitReader.hasReadableBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
