package com.sun.javafx.iio.png;

// Декомпилировано с демаппингом из: com/sun/javafx/iio/png/PNGIDATChunkInputStream.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PNGIDATChunkInputStream extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    static final int IDAT_TYPE = 1229209940;
    private java.io.DataInputStream source;
    private int numBytesAvailable;
    private boolean foundAllIDATChunks;
    private int nextChunkLength;
    private int nextChunkType;

    // ========== МЕТОДЫ ==========

    PNGIDATChunkInputStream(java.io.DataInputStream arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 29
        // Строковые константы: "Invalid chunk length"
        // Вызовы методов: java.io.InputStream.<init>, java.io.IOException.<init>
        // Доступ к полям: com.sun.javafx.iio.png.PNGIDATChunkInputStream.numBytesAvailable, com.sun.javafx.iio.png.PNGIDATChunkInputStream.foundAllIDATChunks, com.sun.javafx.iio.png.PNGIDATChunkInputStream.nextChunkLength, com.sun.javafx.iio.png.PNGIDATChunkInputStream.nextChunkType, com.sun.javafx.iio.png.PNGIDATChunkInputStream.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void nextChunk() throws java.io.IOException {
        // Байткод инструкций: 45
        // Строковые константы: "Invalid chunk length"
        // Числовые константы: 4, 1229209940
        // Вызовы методов: com.sun.javafx.iio.common.ImageTools.skipFully, java.io.DataInputStream.readInt, java.io.IOException.<init>
        // Доступ к полям: com.sun.javafx.iio.png.PNGIDATChunkInputStream.foundAllIDATChunks, com.sun.javafx.iio.png.PNGIDATChunkInputStream.source, com.sun.javafx.iio.png.PNGIDATChunkInputStream.numBytesAvailable, com.sun.javafx.iio.png.PNGIDATChunkInputStream.nextChunkLength, com.sun.javafx.iio.png.PNGIDATChunkInputStream.nextChunkType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isFoundAllIDATChunks() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.iio.png.PNGIDATChunkInputStream.foundAllIDATChunks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int getNextChunkLength() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.iio.png.PNGIDATChunkInputStream.nextChunkLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int getNextChunkType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.iio.png.PNGIDATChunkInputStream.nextChunkType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.iio.png.PNGIDATChunkInputStream.nextChunk, java.io.DataInputStream.read
        // Доступ к полям: com.sun.javafx.iio.png.PNGIDATChunkInputStream.numBytesAvailable, com.sun.javafx.iio.png.PNGIDATChunkInputStream.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 75
        // Вызовы методов: com.sun.javafx.iio.png.PNGIDATChunkInputStream.nextChunk, java.io.DataInputStream.read, java.io.EOFException.<init> и другие...
        // Доступ к полям: com.sun.javafx.iio.png.PNGIDATChunkInputStream.numBytesAvailable, com.sun.javafx.iio.png.PNGIDATChunkInputStream.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
