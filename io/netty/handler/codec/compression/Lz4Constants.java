package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/Lz4Constants.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Lz4Constants {

    // ========== ПОЛЯ ==========
    static final long MAGIC_NUMBER = 5501767354678207339;
    static final int HEADER_LENGTH = 21;
    static final int TOKEN_OFFSET = 8;
    static final int COMPRESSED_LENGTH_OFFSET = 9;
    static final int DECOMPRESSED_LENGTH_OFFSET = 13;
    static final int CHECKSUM_OFFSET = 17;
    static final int COMPRESSION_LEVEL_BASE = 10;
    static final int MIN_BLOCK_SIZE = 64;
    static final int MAX_BLOCK_SIZE = 33554432;
    static final int DEFAULT_BLOCK_SIZE = 65536;
    static final int BLOCK_TYPE_NON_COMPRESSED = 16;
    static final int BLOCK_TYPE_COMPRESSED = 32;
    static final int DEFAULT_SEED = -1756908916;

    // ========== МЕТОДЫ ==========

    private Lz4Constants() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
