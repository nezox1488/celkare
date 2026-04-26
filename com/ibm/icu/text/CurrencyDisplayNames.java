package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/CurrencyDisplayNames.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class CurrencyDisplayNames {

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.text.CurrencyDisplayNames getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.CurrencyData$CurrencyDisplayInfoProvider.getInstance
        // Доступ к полям: com.ibm.icu.impl.CurrencyData.provider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.CurrencyDisplayNames getInstance(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.CurrencyDisplayNames.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.CurrencyDisplayNames getInstance(com.ibm.icu.util.ULocale arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.CurrencyData$CurrencyDisplayInfoProvider.getInstance
        // Доступ к полям: com.ibm.icu.impl.CurrencyData.provider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.CurrencyDisplayNames getInstance(java.util.Locale arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.CurrencyDisplayNames.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean hasData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.CurrencyData$CurrencyDisplayInfoProvider.hasData
        // Доступ к полям: com.ibm.icu.impl.CurrencyData.provider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract com.ibm.icu.util.ULocale getULocale();

    public abstract java.lang.String getSymbol(java.lang.String arg0);

    public abstract java.lang.String getNarrowSymbol(java.lang.String arg0);

    public abstract java.lang.String getName(java.lang.String arg0);

    public abstract java.lang.String getPluralName(java.lang.String arg0, java.lang.String arg1);

    public abstract java.util.Map symbolMap();

    public abstract java.util.Map nameMap();

    protected CurrencyDisplayNames() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
