package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/CodePointMap.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class CodePointMap implements java.lang.Iterable {

    // ========== ПОЛЯ ==========
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected CodePointMap() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int get(int arg0);

    public abstract boolean getRange(int arg0, com.ibm.icu.util.CodePointMap$ValueFilter arg1, com.ibm.icu.util.CodePointMap$Range arg2);

    public boolean getRange(int arg0, com.ibm.icu.util.CodePointMap$RangeOption arg1, int arg2, com.ibm.icu.util.CodePointMap$ValueFilter arg3, com.ibm.icu.util.CodePointMap$Range arg4) {
        // Байткод инструкций: 113
        // Числовые константы: 57343, 56319, 55295, 55295, 55295
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.util.CodePointMap.getRange, com.ibm.icu.util.CodePointMap$Range.access$000, com.ibm.icu.util.CodePointMap$Range.access$100, com.ibm.icu.util.CodePointMap$Range.access$002 и другие...
        // Доступ к полям: com.ibm.icu.util.CodePointMap.$assertionsDisabled, com.ibm.icu.util.CodePointMap$RangeOption.NORMAL, com.ibm.icu.util.CodePointMap$RangeOption.FIXED_ALL_SURROGATES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.CodePointMap$RangeIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.CodePointMap$StringIterator stringIterator(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.CodePointMap$StringIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
