package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/Bzip2HuffmanStageDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Bzip2HuffmanStageDecoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.compression.Bzip2BitReader reader;
    byte[] selectors;
    private final int[] minimumLengths;
    private final int[][] codeBases;
    private final int[][] codeLimits;
    private final int[][] codeSymbols;
    private int currentTable;
    private int groupIndex;
    private int groupPosition;
    final int totalTables;
    final int alphabetSize;
    final io.netty.handler.codec.compression.Bzip2MoveToFrontTable tableMTF;
    int currentSelector;
    final byte[][] tableCodeLengths;
    int currentGroup;
    int currentLength;
    int currentAlpha;
    boolean modifyLength;

    // ========== МЕТОДЫ ==========

    Bzip2HuffmanStageDecoder(io.netty.handler.codec.compression.Bzip2BitReader arg0, int arg1, int arg2) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.compression.Bzip2MoveToFrontTable.<init>
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2HuffmanStageDecoder.groupIndex, io.netty.handler.codec.compression.Bzip2HuffmanStageDecoder.groupPosition, io.netty.handler.codec.compression.Bzip2HuffmanStageDecoder.tableMTF, io.netty.handler.codec.compression.Bzip2HuffmanStageDecoder.currentLength, io.netty.handler.codec.compression.Bzip2HuffmanStageDecoder.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void createHuffmanDecodingTables() {
        // Байткод инструкций: 188
        // Вызовы методов: java.lang.Math.max, java.lang.Math.min и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2HuffmanStageDecoder.alphabetSize, io.netty.handler.codec.compression.Bzip2HuffmanStageDecoder.tableCodeLengths, io.netty.handler.codec.compression.Bzip2HuffmanStageDecoder.codeBases, io.netty.handler.codec.compression.Bzip2HuffmanStageDecoder.codeLimits, io.netty.handler.codec.compression.Bzip2HuffmanStageDecoder.codeSymbols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int nextSymbol() {
        // Байткод инструкций: 102
        // Строковые константы: "error decoding block", "a valid code was not recognise..."
        // Вызовы методов: io.netty.handler.codec.compression.DecompressionException.<init>, io.netty.handler.codec.compression.Bzip2BitReader.readBits и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2HuffmanStageDecoder.groupPosition, io.netty.handler.codec.compression.Bzip2HuffmanStageDecoder.groupIndex, io.netty.handler.codec.compression.Bzip2HuffmanStageDecoder.selectors, io.netty.handler.codec.compression.Bzip2HuffmanStageDecoder.currentTable, io.netty.handler.codec.compression.Bzip2HuffmanStageDecoder.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
