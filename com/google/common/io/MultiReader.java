package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/MultiReader.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class MultiReader extends java.io.Reader {

    // ========== ПОЛЯ ==========
    private final java.util.Iterator field41;
    private java.io.Reader current;

    // ========== МЕТОДЫ ==========

    MultiReader(java.util.Iterator arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.Reader.<init>, com.google.common.io.MultiReader.advance
        // Доступ к полям: com.google.common.io.MultiReader.it
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void advance() throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.io.MultiReader.close, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.io.CharSource.openStream
        // Доступ к полям: com.google.common.io.MultiReader.it, com.google.common.io.MultiReader.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read(char[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.Reader.read, com.google.common.io.MultiReader.advance, com.google.common.io.MultiReader.read
        // Доступ к полям: com.google.common.io.MultiReader.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Строковые константы: "n is negative"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, java.io.Reader.skip, com.google.common.io.MultiReader.advance
        // Доступ к полям: com.google.common.io.MultiReader.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean ready() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.Reader.ready
        // Доступ к полям: com.google.common.io.MultiReader.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.Reader.close
        // Доступ к полям: com.google.common.io.MultiReader.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
