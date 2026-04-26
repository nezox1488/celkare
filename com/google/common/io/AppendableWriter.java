package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/AppendableWriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class AppendableWriter extends java.io.Writer {

    // ========== ПОЛЯ ==========
    private final java.lang.Appendable target;
    private boolean closed;

    // ========== МЕТОДЫ ==========

    AppendableWriter(java.lang.Appendable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.Writer.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.io.AppendableWriter.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(char[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.io.AppendableWriter.checkNotClosed, java.lang.String.<init>, java.lang.Appendable.append
        // Доступ к полям: com.google.common.io.AppendableWriter.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.io.AppendableWriter.checkNotClosed, java.io.Flushable.flush
        // Доступ к полям: com.google.common.io.AppendableWriter.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.Closeable.close
        // Доступ к полям: com.google.common.io.AppendableWriter.closed, com.google.common.io.AppendableWriter.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.io.AppendableWriter.checkNotClosed, java.lang.Appendable.append
        // Доступ к полям: com.google.common.io.AppendableWriter.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.io.AppendableWriter.checkNotClosed, java.lang.Appendable.append
        // Доступ к полям: com.google.common.io.AppendableWriter.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(java.lang.String arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.io.AppendableWriter.checkNotClosed, java.lang.Appendable.append
        // Доступ к полям: com.google.common.io.AppendableWriter.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.Writer append(char arg0) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.io.AppendableWriter.checkNotClosed, java.lang.Appendable.append
        // Доступ к полям: com.google.common.io.AppendableWriter.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.Writer append(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.io.AppendableWriter.checkNotClosed, java.lang.Appendable.append
        // Доступ к полям: com.google.common.io.AppendableWriter.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.Writer append(java.lang.CharSequence arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.io.AppendableWriter.checkNotClosed, java.lang.Appendable.append
        // Доступ к полям: com.google.common.io.AppendableWriter.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkNotClosed() throws java.io.IOException {
        // Байткод инструкций: 10
        // Строковые константы: "Cannot write to a closed write..."
        // Вызовы методов: java.io.IOException.<init>
        // Доступ к полям: com.google.common.io.AppendableWriter.closed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Appendable append(char arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.io.AppendableWriter.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable append(java.lang.CharSequence arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.AppendableWriter.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable append(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.io.AppendableWriter.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
