package org.apache.commons.io.output;

// Декомпилировано с демаппингом из: org/apache/commons/io/output/ProxyOutputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ProxyOutputStream extends java.io.FilterOutputStream {

    // ========== МЕТОДЫ ==========

    public ProxyOutputStream(java.io.OutputStream arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.FilterOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.io.output.ProxyOutputStream.beforeWrite, java.io.OutputStream.write, org.apache.commons.io.output.ProxyOutputStream.afterWrite, org.apache.commons.io.output.ProxyOutputStream.handleIOException
        // Доступ к полям: org.apache.commons.io.output.ProxyOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.commons.io.output.ProxyOutputStream.beforeWrite, java.io.OutputStream.write, org.apache.commons.io.output.ProxyOutputStream.afterWrite, org.apache.commons.io.output.ProxyOutputStream.handleIOException
        // Доступ к полям: org.apache.commons.io.output.ProxyOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.commons.io.output.ProxyOutputStream.beforeWrite, java.io.OutputStream.write, org.apache.commons.io.output.ProxyOutputStream.afterWrite, org.apache.commons.io.output.ProxyOutputStream.handleIOException
        // Доступ к полям: org.apache.commons.io.output.ProxyOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.OutputStream.flush, org.apache.commons.io.output.ProxyOutputStream.handleIOException
        // Доступ к полям: org.apache.commons.io.output.ProxyOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.OutputStream.close, org.apache.commons.io.output.ProxyOutputStream.handleIOException
        // Доступ к полям: org.apache.commons.io.output.ProxyOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void beforeWrite(int arg0) throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void afterWrite(int arg0) throws java.io.IOException {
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
