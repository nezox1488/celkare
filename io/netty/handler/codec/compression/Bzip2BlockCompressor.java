package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/Bzip2BlockCompressor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Bzip2BlockCompressor {

    // ========== ПОЛЯ ==========
    private final io.netty.util.ByteProcessor writeProcessor;
    private final io.netty.handler.codec.compression.Bzip2BitWriter writer;
    private final io.netty.handler.codec.compression.Crc32 crc;
    private final byte[] block;
    private int blockLength;
    private final int blockLengthLimit;
    private final boolean[] blockValuesPresent;
    private final int[] bwtBlock;
    private int rleCurrentValue;
    private int rleLength;

    // ========== МЕТОДЫ ==========

    Bzip2BlockCompressor(io.netty.handler.codec.compression.Bzip2BitWriter arg0, int arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.compression.Bzip2BlockCompressor$1.<init>, io.netty.handler.codec.compression.Crc32.<init>
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BlockCompressor.writeProcessor, io.netty.handler.codec.compression.Bzip2BlockCompressor.crc, io.netty.handler.codec.compression.Bzip2BlockCompressor.blockValuesPresent, io.netty.handler.codec.compression.Bzip2BlockCompressor.rleCurrentValue, io.netty.handler.codec.compression.Bzip2BlockCompressor.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeSymbolMap(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 99
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2BitWriter.writeBoolean и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BlockCompressor.writer, io.netty.handler.codec.compression.Bzip2BlockCompressor.blockValuesPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeRun(int arg0, int arg1) {
        // Байткод инструкций: 115
        // Вызовы методов: io.netty.handler.codec.compression.Crc32.updateCRC и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BlockCompressor.blockLength, io.netty.handler.codec.compression.Bzip2BlockCompressor.block, io.netty.handler.codec.compression.Bzip2BlockCompressor.blockValuesPresent, io.netty.handler.codec.compression.Bzip2BlockCompressor.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean write(int arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2BlockCompressor.writeRun и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BlockCompressor.blockLength, io.netty.handler.codec.compression.Bzip2BlockCompressor.blockLengthLimit, io.netty.handler.codec.compression.Bzip2BlockCompressor.rleCurrentValue, io.netty.handler.codec.compression.Bzip2BlockCompressor.rleLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int write(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.ByteBuf.forEachByte
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BlockCompressor.writeProcessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void close(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 95
        // Числовые константы: 3227993, 2511705
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2BlockCompressor.writeRun, io.netty.handler.codec.compression.Bzip2DivSufSort.<init>, io.netty.handler.codec.compression.Bzip2DivSufSort.bwt, io.netty.handler.codec.compression.Bzip2BitWriter.writeBits, io.netty.handler.codec.compression.Crc32.getCRC и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BlockCompressor.rleLength, io.netty.handler.codec.compression.Bzip2BlockCompressor.rleCurrentValue, io.netty.handler.codec.compression.Bzip2BlockCompressor.block, io.netty.handler.codec.compression.Bzip2BlockCompressor.blockLength, io.netty.handler.codec.compression.Bzip2BlockCompressor.bwtBlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int availableSize() {
        // Байткод инструкций: 17
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BlockCompressor.blockLength, io.netty.handler.codec.compression.Bzip2BlockCompressor.blockLengthLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean isFull() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BlockCompressor.blockLength, io.netty.handler.codec.compression.Bzip2BlockCompressor.blockLengthLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isEmpty() {
        // Байткод инструкций: 12
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BlockCompressor.blockLength, io.netty.handler.codec.compression.Bzip2BlockCompressor.rleLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int crc() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.compression.Crc32.getCRC
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BlockCompressor.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
