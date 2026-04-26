package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/TeeInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class TeeInputStream extends org.apache.commons.io.input.ProxyInputStream {

    // ========== ПОЛЯ ==========
    private final java.io.OutputStream branch;
    private final boolean closeBranch;

    // ========== МЕТОДЫ ==========

    public TeeInputStream(java.io.InputStream arg0, java.io.OutputStream arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.input.TeeInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TeeInputStream(java.io.InputStream arg0, java.io.OutputStream arg1, boolean arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.io.input.ProxyInputStream.<init>
        // Доступ к полям: org.apache.commons.io.input.TeeInputStream.branch, org.apache.commons.io.input.TeeInputStream.closeBranch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.commons.io.input.ProxyInputStream.close, java.io.OutputStream.close
        // Доступ к полям: org.apache.commons.io.input.TeeInputStream.closeBranch, org.apache.commons.io.input.TeeInputStream.branch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.io.input.ProxyInputStream.read, java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.io.input.TeeInputStream.branch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.io.input.ProxyInputStream.read, java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.io.input.TeeInputStream.branch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.commons.io.input.ProxyInputStream.read, java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.io.input.TeeInputStream.branch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
