package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/ProxyReader.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class ProxyReader extends java.io.FilterReader {

    // ========== МЕТОДЫ ==========

    public ProxyReader(java.io.Reader arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.FilterReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.commons.io.input.ProxyReader.beforeRead, java.io.Reader.read, org.apache.commons.io.input.ProxyReader.afterRead, org.apache.commons.io.input.ProxyReader.handleIOException
        // Доступ к полям: org.apache.commons.io.input.ProxyReader.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(char[] arg0) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.commons.io.input.ProxyReader.beforeRead, java.io.Reader.read, org.apache.commons.io.input.ProxyReader.afterRead, org.apache.commons.io.input.ProxyReader.handleIOException
        // Доступ к полям: org.apache.commons.io.input.ProxyReader.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(char[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.commons.io.input.ProxyReader.beforeRead, java.io.Reader.read, org.apache.commons.io.input.ProxyReader.afterRead, org.apache.commons.io.input.ProxyReader.handleIOException
        // Доступ к полям: org.apache.commons.io.input.ProxyReader.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(java.nio.CharBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: java.nio.CharBuffer.length, org.apache.commons.io.input.ProxyReader.beforeRead, java.io.Reader.read, org.apache.commons.io.input.ProxyReader.afterRead, org.apache.commons.io.input.ProxyReader.handleIOException
        // Доступ к полям: org.apache.commons.io.input.ProxyReader.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.Reader.skip, org.apache.commons.io.input.ProxyReader.handleIOException
        // Доступ к полям: org.apache.commons.io.input.ProxyReader.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean ready() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.Reader.ready, org.apache.commons.io.input.ProxyReader.handleIOException
        // Доступ к полям: org.apache.commons.io.input.ProxyReader.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.Reader.close, org.apache.commons.io.input.ProxyReader.handleIOException
        // Доступ к полям: org.apache.commons.io.input.ProxyReader.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void mark(int arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.Reader.mark, org.apache.commons.io.input.ProxyReader.handleIOException
        // Доступ к полям: org.apache.commons.io.input.ProxyReader.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void reset() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.Reader.reset, org.apache.commons.io.input.ProxyReader.handleIOException
        // Доступ к полям: org.apache.commons.io.input.ProxyReader.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean markSupported() {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.Reader.markSupported
        // Доступ к полям: org.apache.commons.io.input.ProxyReader.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void beforeRead(int arg0) throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void afterRead(int arg0) throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleIOException(java.io.IOException arg0) throws java.io.IOException {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
