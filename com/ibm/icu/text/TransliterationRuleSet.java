package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/TransliterationRuleSet.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class TransliterationRuleSet {

    // ========== ПОЛЯ ==========
    private java.util.List ruleVector;
    private int maxContextLength;
    private com.ibm.icu.text.TransliterationRule[] rules;
    private int[] index;

    // ========== МЕТОДЫ ==========

    public TransliterationRuleSet() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.ibm.icu.text.TransliterationRuleSet.ruleVector, com.ibm.icu.text.TransliterationRuleSet.maxContextLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaximumContextLength() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.TransliterationRuleSet.maxContextLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void addRule(com.ibm.icu.text.TransliterationRule arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.List.add, com.ibm.icu.text.TransliterationRule.getAnteContextLength
        // Доступ к полям: com.ibm.icu.text.TransliterationRuleSet.ruleVector, com.ibm.icu.text.TransliterationRuleSet.maxContextLength, com.ibm.icu.text.TransliterationRuleSet.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void freeze() {
        // Байткод инструкций: 210
        // Строковые константы: "\n", "Rule ", " masks "
        // Вызовы методов: java.util.List.size, java.util.ArrayList.<init>, java.util.List.get, com.ibm.icu.text.TransliterationRule.getIndexValue, java.util.List.add и другие...
        // Доступ к полям: com.ibm.icu.text.TransliterationRuleSet.ruleVector, com.ibm.icu.text.TransliterationRuleSet.index, com.ibm.icu.text.TransliterationRuleSet.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean transliterate(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1, boolean arg2) {
        // Байткод инструкций: 54
        // Вызовы методов: com.ibm.icu.text.Replaceable.char32At, com.ibm.icu.text.TransliterationRule.matchAndReplace, com.ibm.icu.text.UTF16.getCharCount и другие...
        // Доступ к полям: com.ibm.icu.text.Transliterator$Position.start, com.ibm.icu.text.TransliterationRuleSet.index, com.ibm.icu.text.TransliterationRuleSet.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.lang.String toRules(boolean arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.List.size, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.List.get, com.ibm.icu.text.TransliterationRule.toRule
        // Доступ к полям: com.ibm.icu.text.TransliterationRuleSet.ruleVector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void addSourceTargetSet(com.ibm.icu.text.UnicodeSet arg0, com.ibm.icu.text.UnicodeSet arg1, com.ibm.icu.text.UnicodeSet arg2) {
        // Байткод инструкций: 40
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, java.util.List.size, java.util.List.get, com.ibm.icu.text.UnicodeSet.clear, com.ibm.icu.text.TransliterationRule.addSourceTargetSet
        // Доступ к полям: com.ibm.icu.text.TransliterationRuleSet.ruleVector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
