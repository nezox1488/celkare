package org.apache.commons.io.output;

// Декомпилировано с демаппингом из: org/apache/commons/io/output/ProxyWriter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ProxyWriter extends java.io.FilterWriter {

    // ========== МЕТОДЫ ==========

    public ProxyWriter(java.io.Writer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.FilterWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.Writer append(char arg0) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.commons.io.output.ProxyWriter.beforeWrite, java.io.Writer.append, org.apache.commons.io.output.ProxyWriter.afterWrite, org.apache.commons.io.output.ProxyWriter.handleIOException
        // Доступ к полям: org.apache.commons.io.output.ProxyWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.Writer append(java.lang.CharSequence arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.commons.io.output.ProxyWriter.beforeWrite, java.io.Writer.append, org.apache.commons.io.output.ProxyWriter.afterWrite, org.apache.commons.io.output.ProxyWriter.handleIOException
        // Доступ к полям: org.apache.commons.io.output.ProxyWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.Writer append(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.CharSequence.length, org.apache.commons.io.output.ProxyWriter.beforeWrite, java.io.Writer.append, org.apache.commons.io.output.ProxyWriter.afterWrite, org.apache.commons.io.output.ProxyWriter.handleIOException
        // Доступ к полям: org.apache.commons.io.output.ProxyWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.io.output.ProxyWriter.beforeWrite, java.io.Writer.write, org.apache.commons.io.output.ProxyWriter.afterWrite, org.apache.commons.io.output.ProxyWriter.handleIOException
        // Доступ к полям: org.apache.commons.io.output.ProxyWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(char[] arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.commons.io.output.ProxyWriter.beforeWrite, java.io.Writer.write, org.apache.commons.io.output.ProxyWriter.afterWrite, org.apache.commons.io.output.ProxyWriter.handleIOException
        // Доступ к полям: org.apache.commons.io.output.ProxyWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(char[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.commons.io.output.ProxyWriter.beforeWrite, java.io.Writer.write, org.apache.commons.io.output.ProxyWriter.afterWrite, org.apache.commons.io.output.ProxyWriter.handleIOException
        // Доступ к полям: org.apache.commons.io.output.ProxyWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.String.length, org.apache.commons.io.output.ProxyWriter.beforeWrite, java.io.Writer.write, org.apache.commons.io.output.ProxyWriter.afterWrite, org.apache.commons.io.output.ProxyWriter.handleIOException
        // Доступ к полям: org.apache.commons.io.output.ProxyWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(java.lang.String arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.commons.io.output.ProxyWriter.beforeWrite, java.io.Writer.write, org.apache.commons.io.output.ProxyWriter.afterWrite, org.apache.commons.io.output.ProxyWriter.handleIOException
        // Доступ к полям: org.apache.commons.io.output.ProxyWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.Writer.flush, org.apache.commons.io.output.ProxyWriter.handleIOException
        // Доступ к полям: org.apache.commons.io.output.ProxyWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.Writer.close, org.apache.commons.io.output.ProxyWriter.handleIOException
        // Доступ к полям: org.apache.commons.io.output.ProxyWriter.out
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

    public java.lang.Appendable append(char arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.output.ProxyWriter.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable append(java.lang.CharSequence arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.output.ProxyWriter.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable append(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.output.ProxyWriter.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
