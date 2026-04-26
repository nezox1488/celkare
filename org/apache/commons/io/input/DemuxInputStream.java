package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/DemuxInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DemuxInputStream extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    private final java.lang.InheritableThreadLocal m_streams;

    // ========== МЕТОДЫ ==========

    public DemuxInputStream() {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.InputStream.<init>, java.lang.InheritableThreadLocal.<init>
        // Доступ к полям: org.apache.commons.io.input.DemuxInputStream.m_streams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.InputStream bindStream(java.io.InputStream arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.InheritableThreadLocal.get, java.lang.InheritableThreadLocal.set
        // Доступ к полям: org.apache.commons.io.input.DemuxInputStream.m_streams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.InheritableThreadLocal.get, java.io.InputStream.close
        // Доступ к полям: org.apache.commons.io.input.DemuxInputStream.m_streams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.InheritableThreadLocal.get, java.io.InputStream.read
        // Доступ к полям: org.apache.commons.io.input.DemuxInputStream.m_streams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
