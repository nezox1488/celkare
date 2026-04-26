package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/PluralRules$Factory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class PluralRules$Factory {

    // ========== МЕТОДЫ ==========

    protected PluralRules$Factory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract com.ibm.icu.text.PluralRules forLocale(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.PluralRules$PluralType arg1);

    public final com.ibm.icu.text.PluralRules forLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.PluralRules$Factory.forLocale
        // Доступ к полям: com.ibm.icu.text.PluralRules$PluralType.CARDINAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.ibm.icu.util.ULocale[] getAvailableULocales();

    public abstract com.ibm.icu.util.ULocale getFunctionalEquivalent(com.ibm.icu.util.ULocale arg0, boolean[] arg1);

    public static com.ibm.icu.impl.PluralRulesLoader getDefaultFactory() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.impl.PluralRulesLoader.loader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract boolean hasOverride(com.ibm.icu.util.ULocale arg0);

}
