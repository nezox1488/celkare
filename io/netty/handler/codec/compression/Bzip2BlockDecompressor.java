package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/Bzip2BlockDecompressor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Bzip2BlockDecompressor {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.compression.Bzip2BitReader reader;
    private final io.netty.handler.codec.compression.Crc32 crc;
    private final int blockCRC;
    private final boolean blockRandomised;
    int huffmanEndOfBlockSymbol;
    int huffmanInUse16;
    final byte[] huffmanSymbolMap;
    private final int[] bwtByteCounts;
    private final byte[] bwtBlock;
    private final int bwtStartPointer;
    private int[] bwtMergedPointers;
    private int bwtCurrentMergedPointer;
    private int bwtBlockLength;
    private int bwtBytesDecoded;
    private int rleLastDecodedByte;
    private int rleAccumulator;
    private int rleRepeat;
    private int randomIndex;
    private int randomCount;
    private final io.netty.handler.codec.compression.Bzip2MoveToFrontTable symbolMTF;
    private int repeatCount;
    private int repeatIncrement;
    private int mtfValue;

    // ========== МЕТОДЫ ==========

    Bzip2BlockDecompressor(int arg0, int arg1, boolean arg2, int arg3, io.netty.handler.codec.compression.Bzip2BitReader arg4) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.compression.Crc32.<init>, io.netty.handler.codec.compression.Bzip2Rand.rNums, io.netty.handler.codec.compression.Bzip2MoveToFrontTable.<init>
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BlockDecompressor.crc, io.netty.handler.codec.compression.Bzip2BlockDecompressor.huffmanSymbolMap, io.netty.handler.codec.compression.Bzip2BlockDecompressor.bwtByteCounts, io.netty.handler.codec.compression.Bzip2BlockDecompressor.rleLastDecodedByte, io.netty.handler.codec.compression.Bzip2BlockDecompressor.randomCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean decodeHuffmanData(io.netty.handler.codec.compression.Bzip2HuffmanStageDecoder arg0) {
        // Байткод инструкций: 176
        // Строковые константы: "block exceeds declared block s...", "block exceeds declared block s..."
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2BitReader.hasReadableBits, io.netty.handler.codec.compression.Bzip2HuffmanStageDecoder.nextSymbol, io.netty.handler.codec.compression.DecompressionException.<init>, io.netty.handler.codec.compression.Bzip2MoveToFrontTable.indexToFront, io.netty.handler.codec.compression.Bzip2BlockDecompressor.initialiseInverseBWT и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BlockDecompressor.reader, io.netty.handler.codec.compression.Bzip2BlockDecompressor.bwtBlock, io.netty.handler.codec.compression.Bzip2BlockDecompressor.huffmanSymbolMap, io.netty.handler.codec.compression.Bzip2BlockDecompressor.huffmanEndOfBlockSymbol, io.netty.handler.codec.compression.Bzip2BlockDecompressor.bwtByteCounts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void initialiseInverseBWT() {
        // Байткод инструкций: 93
        // Строковые константы: "start pointer invalid"
        // Вызовы методов: io.netty.handler.codec.compression.DecompressionException.<init>, java.lang.System.arraycopy и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BlockDecompressor.bwtStartPointer, io.netty.handler.codec.compression.Bzip2BlockDecompressor.bwtBlock, io.netty.handler.codec.compression.Bzip2BlockDecompressor.bwtBlockLength, io.netty.handler.codec.compression.Bzip2BlockDecompressor.bwtByteCounts, io.netty.handler.codec.compression.Bzip2BlockDecompressor.bwtMergedPointers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() {
        // Байткод инструкций: 81
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2BlockDecompressor.decodeNextBWTByte, io.netty.handler.codec.compression.Crc32.updateCRC и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BlockDecompressor.rleRepeat, io.netty.handler.codec.compression.Bzip2BlockDecompressor.bwtBytesDecoded, io.netty.handler.codec.compression.Bzip2BlockDecompressor.bwtBlockLength, io.netty.handler.codec.compression.Bzip2BlockDecompressor.rleLastDecodedByte, io.netty.handler.codec.compression.Bzip2BlockDecompressor.rleAccumulator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int decodeNextBWTByte() {
        // Байткод инструкций: 52
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2Rand.rNums и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BlockDecompressor.bwtCurrentMergedPointer, io.netty.handler.codec.compression.Bzip2BlockDecompressor.bwtMergedPointers, io.netty.handler.codec.compression.Bzip2BlockDecompressor.blockRandomised, io.netty.handler.codec.compression.Bzip2BlockDecompressor.randomCount, io.netty.handler.codec.compression.Bzip2BlockDecompressor.randomIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int blockLength() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BlockDecompressor.bwtBlockLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int checkCRC() {
        // Байткод инструкций: 16
        // Строковые константы: "block CRC error"
        // Вызовы методов: io.netty.handler.codec.compression.Crc32.getCRC, io.netty.handler.codec.compression.DecompressionException.<init>
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2BlockDecompressor.crc, io.netty.handler.codec.compression.Bzip2BlockDecompressor.blockCRC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
