package org.apache.commons.io.output;

// Декомпилировано с демаппингом из: org/apache/commons/io/output/ChunkedWriter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ChunkedWriter extends java.io.FilterWriter {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_CHUNK_SIZE = 4096;
    private final int chunkSize;

    // ========== МЕТОДЫ ==========

    public ChunkedWriter(java.io.Writer arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.FilterWriter.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.io.output.ChunkedWriter.chunkSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChunkedWriter(java.io.Writer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.output.ChunkedWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(char[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Math.min, java.io.Writer.write
        // Доступ к полям: org.apache.commons.io.output.ChunkedWriter.chunkSize, org.apache.commons.io.output.ChunkedWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
