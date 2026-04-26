package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/ReversedLinesFileReader$FilePart.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class ReversedLinesFileReader$FilePart {

    // ========== ПОЛЯ ==========
    private final long field5;
    private final byte[] data;
    private byte[] leftOver;
    private int currentLastBytePos;
    final org.apache.commons.io.input.ReversedLinesFileReader this$0;

    // ========== МЕТОДЫ ==========

    private ReversedLinesFileReader$FilePart(org.apache.commons.io.input.ReversedLinesFileReader arg0, long arg1, int arg2, byte[] arg3) throws java.io.IOException {
        // Байткод инструкций: 78
        // Строковые константы: "Count of requested bytes and a..."
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.io.input.ReversedLinesFileReader.access$300, org.apache.commons.io.input.ReversedLinesFileReader.access$400, java.io.RandomAccessFile.seek, java.io.RandomAccessFile.read и другие...
        // Доступ к полям: org.apache.commons.io.input.ReversedLinesFileReader$FilePart.this$0, org.apache.commons.io.input.ReversedLinesFileReader$FilePart.no, org.apache.commons.io.input.ReversedLinesFileReader$FilePart.data, org.apache.commons.io.input.ReversedLinesFileReader$FilePart.currentLastBytePos, org.apache.commons.io.input.ReversedLinesFileReader$FilePart.leftOver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.commons.io.input.ReversedLinesFileReader$FilePart rollOver() throws java.io.IOException {
        // Байткод инструкций: 64
        // Строковые константы: "Current currentLastCharPos une...", "Unexpected leftover of the las..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>, org.apache.commons.io.input.ReversedLinesFileReader.access$300 и другие...
        // Доступ к полям: org.apache.commons.io.input.ReversedLinesFileReader$FilePart.currentLastBytePos, org.apache.commons.io.input.ReversedLinesFileReader$FilePart.no, org.apache.commons.io.input.ReversedLinesFileReader$FilePart.this$0, org.apache.commons.io.input.ReversedLinesFileReader$FilePart.leftOver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String readLine() throws java.io.IOException {
        // Байткод инструкций: 122
        // Строковые константы: "Unexpected negative line lengt..."
        // Вызовы методов: org.apache.commons.io.input.ReversedLinesFileReader.access$600, org.apache.commons.io.input.ReversedLinesFileReader$FilePart.createLeftOver, org.apache.commons.io.input.ReversedLinesFileReader$FilePart.getNewLineMatchByteCount, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.commons.io.input.ReversedLinesFileReader$FilePart.no, org.apache.commons.io.input.ReversedLinesFileReader$FilePart.currentLastBytePos, org.apache.commons.io.input.ReversedLinesFileReader$FilePart.this$0, org.apache.commons.io.input.ReversedLinesFileReader$FilePart.data, org.apache.commons.io.input.ReversedLinesFileReader$FilePart.leftOver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void createLeftOver() {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.io.input.ReversedLinesFileReader$FilePart.currentLastBytePos, org.apache.commons.io.input.ReversedLinesFileReader$FilePart.leftOver, org.apache.commons.io.input.ReversedLinesFileReader$FilePart.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getNewLineMatchByteCount(byte[] arg0, int arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: org.apache.commons.io.input.ReversedLinesFileReader.access$800 и другие...
        // Доступ к полям: org.apache.commons.io.input.ReversedLinesFileReader$FilePart.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    ReversedLinesFileReader$FilePart(org.apache.commons.io.input.ReversedLinesFileReader arg0, long arg1, int arg2, byte[] arg3, org.apache.commons.io.input.ReversedLinesFileReader$1 arg4) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.input.ReversedLinesFileReader$FilePart.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String access$100(org.apache.commons.io.input.ReversedLinesFileReader$FilePart arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.io.input.ReversedLinesFileReader$FilePart.readLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.commons.io.input.ReversedLinesFileReader$FilePart access$200(org.apache.commons.io.input.ReversedLinesFileReader$FilePart arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.io.input.ReversedLinesFileReader$FilePart.rollOver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
