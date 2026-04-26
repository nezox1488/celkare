package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/FastLz.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class FastLz {

    // ========== ПОЛЯ ==========
    private static final int MAX_DISTANCE = 8191;
    private static final int MAX_FARDISTANCE = 73725;
    private static final int HASH_LOG = 13;
    private static final int HASH_SIZE = 8192;
    private static final int HASH_MASK = 8191;
    private static final int MAX_COPY = 32;
    private static final int MAX_LEN = 264;
    private static final int MIN_RECOMENDED_LENGTH_FOR_LEVEL_2 = 65536;
    static final int MAGIC_NUMBER = 4607066;
    static final byte BLOCK_TYPE_NON_COMPRESSED = 0;
    static final byte BLOCK_TYPE_COMPRESSED = 1;
    static final byte BLOCK_WITHOUT_CHECKSUM = 0;
    static final byte BLOCK_WITH_CHECKSUM = 16;
    static final int OPTIONS_OFFSET = 3;
    static final int CHECKSUM_OFFSET = 4;
    static final int MAX_CHUNK_LENGTH = 65535;
    static final int MIN_LENGTH_TO_COMPRESSION = 32;
    static final int LEVEL_AUTO = 0;
    static final int LEVEL_1 = 1;
    static final int LEVEL_2 = 2;

    // ========== МЕТОДЫ ==========

    static int calculateOutputBufferLength(int arg0) {
        // Байткод инструкций: 10
        // Числовые константы: 1.06
        // Вызовы методов: java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int compress(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4, int arg5) {
        // Байткод инструкций: 963
        // Числовые константы: 65536, 8191, 73725, 8191, 8191 и еще 12
        // Вызовы методов: io.netty.handler.codec.compression.FastLz.readU16, io.netty.handler.codec.compression.FastLz.hashFunction и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int decompress(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4, int arg5) {
        // Байткод инструкций: 430
        // Строковые константы: "invalid level: %d (expected: %..."
        // Числовые константы: 31, 32, 6, 7936, 8191 и еще 1
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.String.format, io.netty.handler.codec.compression.DecompressionException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int hashFunction(byte[] arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.handler.codec.compression.FastLz.readU16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int readU16(byte[] arg0, int arg1) {
        // Байткод инструкций: 29
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private FastLz() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
