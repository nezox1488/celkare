package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/Crc32c.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class Crc32c extends io.netty.handler.codec.compression.ByteBufChecksum {

    // ========== ПОЛЯ ==========
    private static final int[] CRC_TABLE;
    private static final long LONG_MASK = 4294967295;
    private static final int BYTE_MASK = 255;
    private int crc;

    // ========== МЕТОДЫ ==========

    Crc32c() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.compression.ByteBufChecksum.<init>
        // Доступ к полям: io.netty.handler.codec.compression.Crc32c.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.compression.Crc32c.crc32c
        // Доступ к полям: io.netty.handler.codec.compression.Crc32c.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.compression.Crc32c.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getValue() {
        // Байткод инструкций: 8
        // Числовые константы: 4294967295, 4294967295
        // Доступ к полям: io.netty.handler.codec.compression.Crc32c.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void reset() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.compression.Crc32c.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int crc32c(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: io.netty.handler.codec.compression.Crc32c.CRC_TABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
