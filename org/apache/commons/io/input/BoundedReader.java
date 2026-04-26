package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/BoundedReader.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class BoundedReader extends java.io.Reader {

    // ========== ПОЛЯ ==========
    private static final int INVALID = -1;
    private final java.io.Reader target;
    private int charsRead;
    private int markedAt;
    private int readAheadLimit;
    private final int maxCharsFromTargetReader;

    // ========== МЕТОДЫ ==========

    public BoundedReader(java.io.Reader arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: java.io.Reader.<init>
        // Доступ к полям: org.apache.commons.io.input.BoundedReader.charsRead, org.apache.commons.io.input.BoundedReader.markedAt, org.apache.commons.io.input.BoundedReader.target, org.apache.commons.io.input.BoundedReader.maxCharsFromTargetReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.Reader.close
        // Доступ к полям: org.apache.commons.io.input.BoundedReader.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.Reader.reset
        // Доступ к полям: org.apache.commons.io.input.BoundedReader.markedAt, org.apache.commons.io.input.BoundedReader.charsRead, org.apache.commons.io.input.BoundedReader.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void mark(int arg0) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: java.io.Reader.mark
        // Доступ к полям: org.apache.commons.io.input.BoundedReader.charsRead, org.apache.commons.io.input.BoundedReader.readAheadLimit, org.apache.commons.io.input.BoundedReader.markedAt, org.apache.commons.io.input.BoundedReader.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: java.io.Reader.read
        // Доступ к полям: org.apache.commons.io.input.BoundedReader.charsRead, org.apache.commons.io.input.BoundedReader.maxCharsFromTargetReader, org.apache.commons.io.input.BoundedReader.markedAt, org.apache.commons.io.input.BoundedReader.readAheadLimit, org.apache.commons.io.input.BoundedReader.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(char[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.commons.io.input.BoundedReader.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
