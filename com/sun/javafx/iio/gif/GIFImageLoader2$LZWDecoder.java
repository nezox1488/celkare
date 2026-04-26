package com.sun.javafx.iio.gif;

// Декомпилировано с демаппингом из: com/sun/javafx/iio/gif/GIFImageLoader2$LZWDecoder.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class GIFImageLoader2$LZWDecoder {

    // ========== ПОЛЯ ==========
    private final int initCodeSize;
    private final int clearCode;
    private final int eofCode;
    private int codeSize;
    private int codeMask;
    private int tableIndex;
    private int oldCode;
    private int blockLength;
    private int blockPos;
    private byte[] block;
    private int inData;
    private int inBits;
    private int[] prefix;
    private byte[] suffix;
    private byte[] initial;
    private int[] length;
    private byte[] string;
    final com.sun.javafx.iio.gif.GIFImageLoader2 this$0;

    // ========== МЕТОДЫ ==========

    public GIFImageLoader2$LZWDecoder(com.sun.javafx.iio.gif.GIFImageLoader2 arg0) throws java.io.IOException {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.iio.gif.GIFImageLoader2.readByte, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.initTable и другие...
        // Доступ к полям: com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.this$0, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.blockLength, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.blockPos, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.block, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.inData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int readString() throws java.io.IOException {
        // Байткод инструкций: 155
        // Строковые константы: "Bad GIF LZW: Out-of-sequence c..."
        // Вызовы методов: com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.getCode, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.initTable, java.io.IOException.<init> и другие...
        // Доступ к полям: com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.eofCode, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.clearCode, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.tableIndex, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.oldCode, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.prefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final byte[] getString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void waitForTerminator() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.iio.gif.GIFImageLoader2.consumeAnExtension
        // Доступ к полям: com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initTable() {
        // Байткод инструкций: 78
        // Доступ к полям: com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.initCodeSize, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.prefix, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.suffix, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.initial, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getCode() throws java.io.IOException {
        // Байткод инструкций: 46
        // Вызовы методов: com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.nextByte
        // Доступ к полям: com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.inBits, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.codeSize, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.inData, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.codeMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int nextByte() throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.readData
        // Доступ к полям: com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.blockPos, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.blockLength, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.block
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void readData() throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.javafx.iio.gif.GIFImageLoader2.readByte, com.sun.javafx.iio.gif.GIFImageLoader2.readBytes, java.io.EOFException.<init>
        // Доступ к полям: com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.blockPos, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.this$0, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.blockLength, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.block
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
