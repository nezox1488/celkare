package org.apache.commons.io.output;

// Декомпилировано с демаппингом из: org/apache/commons/io/output/DemuxOutputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DemuxOutputStream extends java.io.OutputStream {

    // ========== ПОЛЯ ==========
    private final java.lang.InheritableThreadLocal outputStreamThreadLocal;

    // ========== МЕТОДЫ ==========

    public DemuxOutputStream() {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.OutputStream.<init>, java.lang.InheritableThreadLocal.<init>
        // Доступ к полям: org.apache.commons.io.output.DemuxOutputStream.outputStreamThreadLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.OutputStream bindStream(java.io.OutputStream arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.InheritableThreadLocal.get, java.lang.InheritableThreadLocal.set
        // Доступ к полям: org.apache.commons.io.output.DemuxOutputStream.outputStreamThreadLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.InheritableThreadLocal.get, java.io.OutputStream.close
        // Доступ к полям: org.apache.commons.io.output.DemuxOutputStream.outputStreamThreadLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.InheritableThreadLocal.get, java.io.OutputStream.flush
        // Доступ к полям: org.apache.commons.io.output.DemuxOutputStream.outputStreamThreadLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.InheritableThreadLocal.get, java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.io.output.DemuxOutputStream.outputStreamThreadLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
