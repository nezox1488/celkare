package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/StaticUnicodeSets.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class StaticUnicodeSets {

    // ========== ПОЛЯ ==========
    private static final java.util.Map unicodeSets;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public StaticUnicodeSets() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.text.UnicodeSet get(com.ibm.icu.impl.StaticUnicodeSets$Key arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.ibm.icu.impl.StaticUnicodeSets.unicodeSets, com.ibm.icu.text.UnicodeSet.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.StaticUnicodeSets$Key chooseFrom(java.lang.String arg0, com.ibm.icu.impl.StaticUnicodeSets$Key arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.StaticUnicodeSets.get, com.ibm.icu.impl.number.parse.ParsingUtils.safeContains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.StaticUnicodeSets$Key chooseFrom(java.lang.String arg0, com.ibm.icu.impl.StaticUnicodeSets$Key arg1, com.ibm.icu.impl.StaticUnicodeSets$Key arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.impl.StaticUnicodeSets.get, com.ibm.icu.impl.number.parse.ParsingUtils.safeContains, com.ibm.icu.impl.StaticUnicodeSets.chooseFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.StaticUnicodeSets$Key chooseCurrency(java.lang.String arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: com.ibm.icu.impl.StaticUnicodeSets.get, com.ibm.icu.text.UnicodeSet.contains
        // Доступ к полям: com.ibm.icu.impl.StaticUnicodeSets$Key.DOLLAR_SIGN, com.ibm.icu.impl.StaticUnicodeSets$Key.POUND_SIGN, com.ibm.icu.impl.StaticUnicodeSets$Key.RUPEE_SIGN, com.ibm.icu.impl.StaticUnicodeSets$Key.YEN_SIGN, com.ibm.icu.impl.StaticUnicodeSets$Key.WON_SIGN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.UnicodeSet computeUnion(com.ibm.icu.impl.StaticUnicodeSets$Key arg0, com.ibm.icu.impl.StaticUnicodeSets$Key arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.impl.StaticUnicodeSets.get, com.ibm.icu.text.UnicodeSet.addAll, com.ibm.icu.text.UnicodeSet.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.UnicodeSet computeUnion(com.ibm.icu.impl.StaticUnicodeSets$Key arg0, com.ibm.icu.impl.StaticUnicodeSets$Key arg1, com.ibm.icu.impl.StaticUnicodeSets$Key arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.impl.StaticUnicodeSets.get, com.ibm.icu.text.UnicodeSet.addAll, com.ibm.icu.text.UnicodeSet.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void saveSet(com.ibm.icu.impl.StaticUnicodeSets$Key arg0, java.lang.String arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Map.get, java.lang.AssertionError.<init>, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.freeze, java.util.Map.put
        // Доступ к полям: com.ibm.icu.impl.StaticUnicodeSets.$assertionsDisabled, com.ibm.icu.impl.StaticUnicodeSets.unicodeSets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$000(com.ibm.icu.impl.StaticUnicodeSets$Key arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.StaticUnicodeSets.saveSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
