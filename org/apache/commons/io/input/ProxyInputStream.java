package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/ProxyInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class ProxyInputStream extends java.io.FilterInputStream {

    // ========== МЕТОДЫ ==========

    public ProxyInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.FilterInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.commons.io.input.ProxyInputStream.beforeRead, java.io.InputStream.read, org.apache.commons.io.input.ProxyInputStream.afterRead, org.apache.commons.io.input.ProxyInputStream.handleIOException
        // Доступ к полям: org.apache.commons.io.input.ProxyInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.commons.io.input.ProxyInputStream.beforeRead, java.io.InputStream.read, org.apache.commons.io.input.ProxyInputStream.afterRead, org.apache.commons.io.input.ProxyInputStream.handleIOException
        // Доступ к полям: org.apache.commons.io.input.ProxyInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.commons.io.input.ProxyInputStream.beforeRead, java.io.InputStream.read, org.apache.commons.io.input.ProxyInputStream.afterRead, org.apache.commons.io.input.ProxyInputStream.handleIOException
        // Доступ к полям: org.apache.commons.io.input.ProxyInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.InputStream.skip, org.apache.commons.io.input.ProxyInputStream.handleIOException
        // Доступ к полям: org.apache.commons.io.input.ProxyInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.FilterInputStream.available, org.apache.commons.io.input.ProxyInputStream.handleIOException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.InputStream.close, org.apache.commons.io.input.ProxyInputStream.handleIOException
        // Доступ к полям: org.apache.commons.io.input.ProxyInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void mark(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.InputStream.mark
        // Доступ к полям: org.apache.commons.io.input.ProxyInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void reset() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.InputStream.reset, org.apache.commons.io.input.ProxyInputStream.handleIOException
        // Доступ к полям: org.apache.commons.io.input.ProxyInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean markSupported() {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.InputStream.markSupported
        // Доступ к полям: org.apache.commons.io.input.ProxyInputStream.in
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
