package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/NullReader.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class NullReader extends java.io.Reader {

    // ========== ПОЛЯ ==========
    private final long size;
    private long position;
    private long mark;
    private long readlimit;
    private boolean eof;
    private final boolean throwEofException;
    private final boolean markSupported;

    // ========== МЕТОДЫ ==========

    public NullReader(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.input.NullReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NullReader(long arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 15
        // Числовые константы: -1
        // Вызовы методов: java.io.Reader.<init>
        // Доступ к полям: org.apache.commons.io.input.NullReader.mark, org.apache.commons.io.input.NullReader.size, org.apache.commons.io.input.NullReader.markSupported, org.apache.commons.io.input.NullReader.throwEofException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getPosition() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.NullReader.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getSize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.NullReader.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 10
        // Числовые константы: -1
        // Доступ к полям: org.apache.commons.io.input.NullReader.eof, org.apache.commons.io.input.NullReader.position, org.apache.commons.io.input.NullReader.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void mark(int arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "Mark not supported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: org.apache.commons.io.input.NullReader.markSupported, org.apache.commons.io.input.NullReader.position, org.apache.commons.io.input.NullReader.mark, org.apache.commons.io.input.NullReader.readlimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean markSupported() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.NullReader.markSupported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 28
        // Строковые константы: "Read after end of file"
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.io.input.NullReader.doEndOfFile, org.apache.commons.io.input.NullReader.processChar
        // Доступ к полям: org.apache.commons.io.input.NullReader.eof, org.apache.commons.io.input.NullReader.position, org.apache.commons.io.input.NullReader.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(char[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.input.NullReader.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(char[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 55
        // Строковые константы: "Read after end of file"
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.io.input.NullReader.doEndOfFile, org.apache.commons.io.input.NullReader.processChars и другие...
        // Доступ к полям: org.apache.commons.io.input.NullReader.eof, org.apache.commons.io.input.NullReader.position, org.apache.commons.io.input.NullReader.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void reset() throws java.io.IOException {
        // Байткод инструкций: 58
        // Строковые константы: "Mark not supported", "No position has been marked", "Marked position [" и еще 2
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, java.io.IOException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.commons.io.input.NullReader.markSupported, org.apache.commons.io.input.NullReader.mark, org.apache.commons.io.input.NullReader.position, org.apache.commons.io.input.NullReader.readlimit, org.apache.commons.io.input.NullReader.eof
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 49
        // Строковые константы: "Skip after end of file"
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.io.input.NullReader.doEndOfFile
        // Доступ к полям: org.apache.commons.io.input.NullReader.eof, org.apache.commons.io.input.NullReader.position, org.apache.commons.io.input.NullReader.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected int processChar() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void processChars(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int doEndOfFile() throws java.io.EOFException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.EOFException.<init>
        // Доступ к полям: org.apache.commons.io.input.NullReader.eof, org.apache.commons.io.input.NullReader.throwEofException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
