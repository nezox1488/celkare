package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/Snappy.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Snappy {

    // ========== ПОЛЯ ==========
    private static final int MAX_HT_SIZE = 16384;
    private static final int MIN_COMPRESSIBLE_BYTES = 15;
    private static final int PREAMBLE_NOT_FULL = -1;
    private static final int NOT_ENOUGH_INPUT = -1;
    private static final int LITERAL = 0;
    private static final int COPY_1_BYTE_OFFSET = 1;
    private static final int COPY_2_BYTE_OFFSET = 2;
    private static final int COPY_4_BYTE_OFFSET = 3;
    private io.netty.handler.codec.compression.Snappy$State state;
    private byte tag;
    private int written;

    // ========== МЕТОДЫ ==========

    public Snappy() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.compression.Snappy$State.READY, io.netty.handler.codec.compression.Snappy.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.handler.codec.compression.Snappy$State.READY, io.netty.handler.codec.compression.Snappy.state, io.netty.handler.codec.compression.Snappy.tag, io.netty.handler.codec.compression.Snappy.written
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void encode(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 227
        // Вызовы методов: io.netty.buffer.ByteBuf.writeByte, io.netty.buffer.ByteBuf.readerIndex, io.netty.handler.codec.compression.Snappy.getHashTable, java.lang.Integer.numberOfLeadingZeros, io.netty.handler.codec.compression.Snappy.hash и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int hash(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Числовые константы: 506832829
        // Вызовы методов: io.netty.buffer.ByteBuf.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static short[] getHashTable(int arg0) {
        // Байткод инструкций: 18
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int findMatchingLength(io.netty.buffer.ByteBuf arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.buffer.ByteBuf.getInt, io.netty.buffer.ByteBuf.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int bitsToEncode(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Integer.highestOneBit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void encodeLiteral(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 59
        // Вызовы методов: io.netty.buffer.ByteBuf.writeByte, io.netty.handler.codec.compression.Snappy.bitsToEncode, io.netty.buffer.ByteBuf.writeBytes и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void encodeCopyWithOffset(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 56
        // Вызовы методов: io.netty.buffer.ByteBuf.writeByte и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void encodeCopy(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.compression.Snappy.encodeCopyWithOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void decode(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 167
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.handler.codec.compression.Snappy$State.ordinal, io.netty.handler.codec.compression.Snappy.readPreamble, io.netty.buffer.ByteBuf.ensureWritable, io.netty.buffer.ByteBuf.readByte и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Snappy$1.$SwitchMap$io$netty$handler$codec$compression$Snappy$State, io.netty.handler.codec.compression.Snappy.state, io.netty.handler.codec.compression.Snappy$State.READING_PREAMBLE, io.netty.handler.codec.compression.Snappy$State.READY, io.netty.handler.codec.compression.Snappy$State.READING_TAG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int readPreamble(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "Preamble is greater than 4 byt..."
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.readUnsignedByte, io.netty.handler.codec.compression.DecompressionException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int decodeLiteral(byte arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 82
        // Вызовы методов: io.netty.buffer.ByteBuf.markReaderIndex, io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.readUnsignedByte, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readUnsignedShortLE и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int decodeCopyWith1ByteOffset(byte arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2, int arg3) {
        // Байткод инструкций: 95
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.readUnsignedByte, io.netty.handler.codec.compression.Snappy.validateOffset, io.netty.buffer.ByteBuf.markReaderIndex и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int decodeCopyWith2ByteOffset(byte arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2, int arg3) {
        // Байткод инструкций: 88
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.readUnsignedShortLE, io.netty.handler.codec.compression.Snappy.validateOffset, io.netty.buffer.ByteBuf.markReaderIndex и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int decodeCopyWith4ByteOffset(byte arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2, int arg3) {
        // Байткод инструкций: 88
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.readIntLE, io.netty.handler.codec.compression.Snappy.validateOffset, io.netty.buffer.ByteBuf.markReaderIndex и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void validateOffset(int arg0, int arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Offset is less than minimum pe...", "Offset is greater than maximum...", "Offset exceeds size of chunk"
        // Вызовы методов: io.netty.handler.codec.compression.DecompressionException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int calculateChecksum(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.compression.Snappy.calculateChecksum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int calculateChecksum(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.handler.codec.compression.Crc32c.<init>, io.netty.handler.codec.compression.Crc32c.update, io.netty.handler.codec.compression.Crc32c.getValue, io.netty.handler.codec.compression.Snappy.maskChecksum, io.netty.handler.codec.compression.Crc32c.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void validateChecksum(int arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.compression.Snappy.validateChecksum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void validateChecksum(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 30
        // Строковые константы: "mismatching checksum: ", " (expected: "
        // Вызовы методов: io.netty.handler.codec.compression.Snappy.calculateChecksum, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Integer.toHexString, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int maskChecksum(int arg0) {
        // Байткод инструкций: 10
        // Числовые константы: -1568478504
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
