package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/CollationFCD.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CollationFCD {

    // ========== ПОЛЯ ==========
    private static final byte[] lcccIndex;
    private static final byte[] tcccIndex;
    private static final int[] lcccBits;
    private static final int[] tcccBits;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public CollationFCD() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean hasLccc(int arg0) {
        // Байткод инструкций: 37
        // Числовые константы: 65535
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFCD.$assertionsDisabled, com.ibm.icu.impl.coll.CollationFCD.lcccIndex, com.ibm.icu.impl.coll.CollationFCD.lcccBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean hasTccc(int arg0) {
        // Байткод инструкций: 37
        // Числовые константы: 65535
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFCD.$assertionsDisabled, com.ibm.icu.impl.coll.CollationFCD.tcccIndex, com.ibm.icu.impl.coll.CollationFCD.tcccBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean mayHaveLccc(int arg0) {
        // Байткод инструкций: 37
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.text.UTF16.getLeadSurrogate
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFCD.lcccIndex, com.ibm.icu.impl.coll.CollationFCD.lcccBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean maybeTibetanCompositeVowel(int arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 2096897
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isFCD16OfTibetanCompositeVowel(int arg0) {
        // Байткод инструкций: 13
        // Числовые константы: 33154, 33156
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
