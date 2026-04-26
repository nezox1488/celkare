package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/BoundedInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class BoundedInputStream extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    private final java.io.InputStream field42;
    private final long max;
    private long pos;
    private long mark;
    private boolean propagateClose;

    // ========== МЕТОДЫ ==========

    public BoundedInputStream(java.io.InputStream arg0, long arg1) {
        // Байткод инструкций: 18
        // Числовые константы: -1
        // Вызовы методов: java.io.InputStream.<init>
        // Доступ к полям: org.apache.commons.io.input.BoundedInputStream.pos, org.apache.commons.io.input.BoundedInputStream.mark, org.apache.commons.io.input.BoundedInputStream.propagateClose, org.apache.commons.io.input.BoundedInputStream.max, org.apache.commons.io.input.BoundedInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BoundedInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 5
        // Числовые константы: -1
        // Вызовы методов: org.apache.commons.io.input.BoundedInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: java.io.InputStream.read
        // Доступ к полям: org.apache.commons.io.input.BoundedInputStream.max, org.apache.commons.io.input.BoundedInputStream.pos, org.apache.commons.io.input.BoundedInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.input.BoundedInputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 56
        // Вызовы методов: java.lang.Math.min, java.io.InputStream.read и другие...
        // Доступ к полям: org.apache.commons.io.input.BoundedInputStream.max, org.apache.commons.io.input.BoundedInputStream.pos, org.apache.commons.io.input.BoundedInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Math.min, java.io.InputStream.skip
        // Доступ к полям: org.apache.commons.io.input.BoundedInputStream.max, org.apache.commons.io.input.BoundedInputStream.pos, org.apache.commons.io.input.BoundedInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.InputStream.available
        // Доступ к полям: org.apache.commons.io.input.BoundedInputStream.max, org.apache.commons.io.input.BoundedInputStream.pos, org.apache.commons.io.input.BoundedInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: org.apache.commons.io.input.BoundedInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.InputStream.close
        // Доступ к полям: org.apache.commons.io.input.BoundedInputStream.propagateClose, org.apache.commons.io.input.BoundedInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void reset() throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.InputStream.reset
        // Доступ к полям: org.apache.commons.io.input.BoundedInputStream.in, org.apache.commons.io.input.BoundedInputStream.mark, org.apache.commons.io.input.BoundedInputStream.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void mark(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.InputStream.mark
        // Доступ к полям: org.apache.commons.io.input.BoundedInputStream.in, org.apache.commons.io.input.BoundedInputStream.pos, org.apache.commons.io.input.BoundedInputStream.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean markSupported() {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.InputStream.markSupported
        // Доступ к полям: org.apache.commons.io.input.BoundedInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isPropagateClose() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.BoundedInputStream.propagateClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setPropagateClose(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.io.input.BoundedInputStream.propagateClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
