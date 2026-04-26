package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/AutoCloseInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class AutoCloseInputStream extends org.apache.commons.io.input.ProxyInputStream {

    // ========== МЕТОДЫ ==========

    public AutoCloseInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.input.ProxyInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.InputStream.close, org.apache.commons.io.input.ClosedInputStream.<init>
        // Доступ к полям: org.apache.commons.io.input.AutoCloseInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void afterRead(int arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.input.AutoCloseInputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void finalize() throws java.lang.Throwable {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.input.AutoCloseInputStream.close, java.lang.Object.finalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
