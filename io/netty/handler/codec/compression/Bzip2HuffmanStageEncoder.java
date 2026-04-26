package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/Bzip2HuffmanStageEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Bzip2HuffmanStageEncoder {

    // ========== ПОЛЯ ==========
    private static final int HUFFMAN_HIGH_SYMBOL_COST = 15;
    private final io.netty.handler.codec.compression.Bzip2BitWriter writer;
    private final char[] mtfBlock;
    private final int mtfLength;
    private final int mtfAlphabetSize;
    private final int[] mtfSymbolFrequencies;
    private final int[][] huffmanCodeLengths;
    private final int[][] huffmanMergedCodeSymbols;
    private final byte[] selectors;

    // ========== МЕТОДЫ ==========

    Bzip2HuffmanStageEncoder(io.netty.handler.codec.compression.Bzip2BitWriter arg0, char[] arg1, int arg2, int arg3, int[] arg4) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.selectTableCount
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.writer, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.mtfBlock, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.mtfLength, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.mtfAlphabetSize, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.mtfSymbolFrequencies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int selectTableCount(int arg0) {
        // Байткод инструкций: 26
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void generateHuffmanCodeLengths(int arg0, int[] arg1, int[] arg2) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.Arrays.sort, io.netty.handler.codec.compression.Bzip2HuffmanAllocator.allocateHuffmanCodeLengths и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void generateHuffmanOptimisationSeeds() {
        // Байткод инструкций: 110
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.huffmanCodeLengths, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.mtfSymbolFrequencies, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.mtfAlphabetSize, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.mtfLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void optimiseSelectorsAndHuffmanTables(boolean arg0) {
        // Байткод инструкций: 160
        // Вызовы методов: java.lang.Math.min, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.generateHuffmanCodeLengths и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.mtfBlock, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.selectors, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.huffmanCodeLengths, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.mtfLength, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.mtfAlphabetSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void assignHuffmanCodeSymbols() {
        // Байткод инструкций: 100
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.huffmanMergedCodeSymbols, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.huffmanCodeLengths, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.mtfAlphabetSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeSelectorsAndHuffmanTables(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 132
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2BitWriter.writeBits, io.netty.handler.codec.compression.Bzip2MoveToFrontTable.<init>, io.netty.handler.codec.compression.Bzip2MoveToFrontTable.valueToFront, io.netty.handler.codec.compression.Bzip2BitWriter.writeUnary, java.lang.Math.abs и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.writer, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.selectors, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.huffmanCodeLengths, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.mtfAlphabetSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeBlockData(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.Math.min, io.netty.handler.codec.compression.Bzip2BitWriter.writeBits и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.writer, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.huffmanMergedCodeSymbols, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.selectors, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.mtfBlock, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.mtfLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void encode(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.generateHuffmanOptimisationSeeds, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.optimiseSelectorsAndHuffmanTables, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.assignHuffmanCodeSymbols, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.writeSelectorsAndHuffmanTables, io.netty.handler.codec.compression.Bzip2HuffmanStageEncoder.writeBlockData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
