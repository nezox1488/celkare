package org.apache.commons.io.output;

// Декомпилировано с демаппингом из: org/apache/commons/io/output/TeeOutputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class TeeOutputStream extends org.apache.commons.io.output.ProxyOutputStream {

    // ========== ПОЛЯ ==========
    protected java.io.OutputStream branch;

    // ========== МЕТОДЫ ==========

    public TeeOutputStream(java.io.OutputStream arg0, java.io.OutputStream arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.output.ProxyOutputStream.<init>
        // Доступ к полям: org.apache.commons.io.output.TeeOutputStream.branch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.io.output.ProxyOutputStream.write, java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.io.output.TeeOutputStream.branch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.io.output.ProxyOutputStream.write, java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.io.output.TeeOutputStream.branch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.io.output.ProxyOutputStream.write, java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.io.output.TeeOutputStream.branch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.output.ProxyOutputStream.flush, java.io.OutputStream.flush
        // Доступ к полям: org.apache.commons.io.output.TeeOutputStream.branch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.io.output.ProxyOutputStream.close, java.io.OutputStream.close
        // Доступ к полям: org.apache.commons.io.output.TeeOutputStream.branch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
