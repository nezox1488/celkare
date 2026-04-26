package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/LineBuffer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class LineBuffer {

    // ========== ПОЛЯ ==========
    private java.lang.StringBuilder line;
    private boolean sawReturn;

    // ========== МЕТОДЫ ==========

    LineBuffer() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>
        // Доступ к полям: com.google.common.io.LineBuffer.line
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void add(char[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 111
        // Вызовы методов: com.google.common.io.LineBuffer.finishLine, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.google.common.io.LineBuffer.sawReturn, com.google.common.io.LineBuffer.line
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean finishLine(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 35
        // Строковые константы: "\n", "", "\n" и еще 1
        // Вызовы методов: java.lang.StringBuilder.toString, com.google.common.io.LineBuffer.handleLine, java.lang.StringBuilder.<init>
        // Доступ к полям: com.google.common.io.LineBuffer.sawReturn, com.google.common.io.LineBuffer.line
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void finish() throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.StringBuilder.length, com.google.common.io.LineBuffer.finishLine
        // Доступ к полям: com.google.common.io.LineBuffer.sawReturn, com.google.common.io.LineBuffer.line
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void handleLine(java.lang.String arg0, java.lang.String arg1) throws java.io.IOException;

}
