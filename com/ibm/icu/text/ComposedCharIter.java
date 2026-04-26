package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/ComposedCharIter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ComposedCharIter {

    // ========== ПОЛЯ ==========
    public static final char DONE = 65535;
    private final com.ibm.icu.impl.Normalizer2Impl n2impl;
    private java.lang.String decompBuf;
    private int curChar;
    private int nextChar;

    // ========== МЕТОДЫ ==========

    public ComposedCharIter() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.ComposedCharIter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ComposedCharIter(boolean arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.Norm2AllModes.getNFKCInstance, com.ibm.icu.impl.Norm2AllModes.getNFCInstance
        // Доступ к полям: com.ibm.icu.text.ComposedCharIter.curChar, com.ibm.icu.text.ComposedCharIter.nextChar, com.ibm.icu.impl.Norm2AllModes.impl, com.ibm.icu.text.ComposedCharIter.n2impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.text.ComposedCharIter.findNextChar
        // Доступ к полям: com.ibm.icu.text.ComposedCharIter.nextChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char next() {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.text.ComposedCharIter.findNextChar
        // Доступ к полям: com.ibm.icu.text.ComposedCharIter.nextChar, com.ibm.icu.text.ComposedCharIter.curChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public java.lang.String decomposition() {
        // Байткод инструкций: 9
        // Строковые константы: ""
        // Доступ к полям: com.ibm.icu.text.ComposedCharIter.decompBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void findNextChar() {
        // Байткод инструкций: 34
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.getDecomposition
        // Доступ к полям: com.ibm.icu.text.ComposedCharIter.curChar, com.ibm.icu.text.ComposedCharIter.decompBuf, com.ibm.icu.text.ComposedCharIter.n2impl, com.ibm.icu.text.ComposedCharIter.nextChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
