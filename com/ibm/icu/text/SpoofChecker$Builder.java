package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/SpoofChecker$Builder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SpoofChecker$Builder {

    // ========== ПОЛЯ ==========
    int fChecks;
    com.ibm.icu.text.SpoofChecker$SpoofData fSpoofData;
    final com.ibm.icu.text.UnicodeSet fAllowedCharsSet;
    final java.util.Set fAllowedLocales;
    private com.ibm.icu.text.SpoofChecker$RestrictionLevel fRestrictionLevel;

    // ========== МЕТОДЫ ==========

    public SpoofChecker$Builder() {
        // Байткод инструкций: 24
        // Числовые константы: 1114111
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.UnicodeSet.<init>, java.util.LinkedHashSet.<init>
        // Доступ к полям: com.ibm.icu.text.SpoofChecker$Builder.fAllowedCharsSet, com.ibm.icu.text.SpoofChecker$Builder.fAllowedLocales, com.ibm.icu.text.SpoofChecker$Builder.fChecks, com.ibm.icu.text.SpoofChecker$Builder.fSpoofData, com.ibm.icu.text.SpoofChecker$RestrictionLevel.HIGHLY_RESTRICTIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SpoofChecker$Builder(com.ibm.icu.text.SpoofChecker arg0) {
        // Байткод инструкций: 39
        // Числовые константы: 1114111
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.UnicodeSet.<init>, java.util.LinkedHashSet.<init>, com.ibm.icu.text.SpoofChecker.access$000, com.ibm.icu.text.SpoofChecker.access$100
        // Доступ к полям: com.ibm.icu.text.SpoofChecker$Builder.fAllowedCharsSet, com.ibm.icu.text.SpoofChecker$Builder.fAllowedLocales, com.ibm.icu.text.SpoofChecker$Builder.fChecks, com.ibm.icu.text.SpoofChecker$Builder.fSpoofData, com.ibm.icu.text.SpoofChecker$Builder.fRestrictionLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.SpoofChecker build() {
        // Байткод инструкций: 49
        // Вызовы методов: com.ibm.icu.text.SpoofChecker$SpoofData.getDefault, com.ibm.icu.text.SpoofChecker.<init>, com.ibm.icu.text.SpoofChecker.access$002, com.ibm.icu.text.SpoofChecker.access$102, com.ibm.icu.text.UnicodeSet.clone
        // Доступ к полям: com.ibm.icu.text.SpoofChecker$Builder.fSpoofData, com.ibm.icu.text.SpoofChecker$Builder.fChecks, com.ibm.icu.text.SpoofChecker$Builder.fAllowedCharsSet, com.ibm.icu.text.SpoofChecker$Builder.fAllowedLocales, com.ibm.icu.text.SpoofChecker$Builder.fRestrictionLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.SpoofChecker$Builder setData(java.io.Reader arg0) throws java.text.ParseException, java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.SpoofChecker$SpoofData.<init>, com.ibm.icu.text.SpoofChecker$Builder$ConfusabledataBuilder.buildConfusableData
        // Доступ к полям: com.ibm.icu.text.SpoofChecker$Builder.fSpoofData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.SpoofChecker$Builder setData(java.io.Reader arg0, java.io.Reader arg1) throws java.text.ParseException, java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.SpoofChecker$Builder.setData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.SpoofChecker$Builder setChecks(int arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "Bad Spoof Checks value."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.SpoofChecker$Builder.fChecks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.SpoofChecker$Builder setAllowedLocales(java.util.Set arg0) {
        // Байткод инструкций: 83
        // Числовые константы: 1114111
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.clear, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.SpoofChecker$Builder.addScriptChars и другие...
        // Доступ к полям: com.ibm.icu.text.SpoofChecker$Builder.fAllowedCharsSet, com.ibm.icu.text.SpoofChecker$Builder.fAllowedLocales, com.ibm.icu.text.SpoofChecker$Builder.fChecks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.SpoofChecker$Builder setAllowedJavaLocales(java.util.Set arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Set.size, java.util.HashSet.<init>, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void addScriptChars(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.UnicodeSet arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: com.ibm.icu.lang.UScript.getCode, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.applyIntPropertyValue, com.ibm.icu.text.UnicodeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.SpoofChecker$Builder setAllowedChars(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.set, java.util.Set.clear
        // Доступ к полям: com.ibm.icu.text.SpoofChecker$Builder.fAllowedCharsSet, com.ibm.icu.text.SpoofChecker$Builder.fAllowedLocales, com.ibm.icu.text.SpoofChecker$Builder.fChecks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.SpoofChecker$Builder setRestrictionLevel(com.ibm.icu.text.SpoofChecker$RestrictionLevel arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.text.SpoofChecker$Builder.fRestrictionLevel, com.ibm.icu.text.SpoofChecker$Builder.fChecks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
