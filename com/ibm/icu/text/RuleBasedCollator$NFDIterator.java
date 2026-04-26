package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/RuleBasedCollator$NFDIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class RuleBasedCollator$NFDIterator {

    // ========== ПОЛЯ ==========
    private java.lang.String decomp;
    private int index;

    // ========== МЕТОДЫ ==========

    RuleBasedCollator$NFDIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void reset() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator$NFDIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int nextCodePoint() {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.String.length, java.lang.Character.codePointAt, java.lang.Character.charCount, com.ibm.icu.text.RuleBasedCollator$NFDIterator.nextRawCodePoint
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator$NFDIterator.index, com.ibm.icu.text.RuleBasedCollator$NFDIterator.decomp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final int nextDecomposedCodePoint(com.ibm.icu.impl.Normalizer2Impl arg0, int arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.getDecomposition, java.lang.Character.codePointAt, java.lang.Character.charCount
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator$NFDIterator.index, com.ibm.icu.text.RuleBasedCollator$NFDIterator.decomp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract int nextRawCodePoint();

}
