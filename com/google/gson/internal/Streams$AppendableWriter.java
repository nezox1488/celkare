package com.google.gson.internal;

// Декомпилировано с демаппингом из: com/google/gson/internal/Streams$AppendableWriter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Streams$AppendableWriter extends java.io.Writer {

    // ========== ПОЛЯ ==========
    private final java.lang.Appendable appendable;
    private final com.google.gson.internal.Streams$AppendableWriter$CurrentWrite currentWrite;

    // ========== МЕТОДЫ ==========

    Streams$AppendableWriter(java.lang.Appendable arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.Writer.<init>, com.google.gson.internal.Streams$AppendableWriter$CurrentWrite.<init>
        // Доступ к полям: com.google.gson.internal.Streams$AppendableWriter.currentWrite, com.google.gson.internal.Streams$AppendableWriter.appendable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(char[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Appendable.append
        // Доступ к полям: com.google.gson.internal.Streams$AppendableWriter.currentWrite, com.google.gson.internal.Streams$AppendableWriter$CurrentWrite.chars, com.google.gson.internal.Streams$AppendableWriter.appendable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Appendable.append
        // Доступ к полям: com.google.gson.internal.Streams$AppendableWriter.appendable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
