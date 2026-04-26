package org.apache.commons.io.output;

// Декомпилировано с демаппингом из: org/apache/commons/io/output/ChunkedOutputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ChunkedOutputStream extends java.io.FilterOutputStream {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_CHUNK_SIZE = 4096;
    private final int chunkSize;

    // ========== МЕТОДЫ ==========

    public ChunkedOutputStream(java.io.OutputStream arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.FilterOutputStream.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.io.output.ChunkedOutputStream.chunkSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChunkedOutputStream(java.io.OutputStream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.output.ChunkedOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Math.min, java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.io.output.ChunkedOutputStream.chunkSize, org.apache.commons.io.output.ChunkedOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
