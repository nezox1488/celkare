package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/Quantifier.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class Quantifier implements com.ibm.icu.text.UnicodeMatcher {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.text.UnicodeMatcher matcher;
    private int minCount;
    private int maxCount;
    public static final int MAX = 2147483647;

    // ========== МЕТОДЫ ==========

    public Quantifier(com.ibm.icu.text.UnicodeMatcher arg0, int arg1, int arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.Quantifier.matcher, com.ibm.icu.text.Quantifier.minCount, com.ibm.icu.text.Quantifier.maxCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int matches(com.ibm.icu.text.Replaceable arg0, int[] arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 67
        // Вызовы методов: com.ibm.icu.text.UnicodeMatcher.matches и другие...
        // Доступ к полям: com.ibm.icu.text.Quantifier.maxCount, com.ibm.icu.text.Quantifier.matcher, com.ibm.icu.text.Quantifier.minCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toPattern(boolean arg0) {
        // Байткод инструкций: 84
        // Числовые константы: 2147483647, 2147483647, 2147483647
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.text.UnicodeMatcher.toPattern, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.Utility.hex и другие...
        // Доступ к полям: com.ibm.icu.text.Quantifier.matcher, com.ibm.icu.text.Quantifier.minCount, com.ibm.icu.text.Quantifier.maxCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean matchesIndexValue(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.text.UnicodeMatcher.matchesIndexValue
        // Доступ к полям: com.ibm.icu.text.Quantifier.minCount, com.ibm.icu.text.Quantifier.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void addMatchSetTo(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.UnicodeMatcher.addMatchSetTo
        // Доступ к полям: com.ibm.icu.text.Quantifier.maxCount, com.ibm.icu.text.Quantifier.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
