package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/LocaleDisplayNames.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class LocaleDisplayNames {

    // ========== ПОЛЯ ==========
    private static final java.lang.reflect.Method FACTORY_DIALECTHANDLING;
    private static final java.lang.reflect.Method FACTORY_DISPLAYCONTEXT;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.text.LocaleDisplayNames getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.LocaleDisplayNames.getInstance
        // Доступ к полям: com.ibm.icu.text.LocaleDisplayNames$DialectHandling.STANDARD_NAMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.LocaleDisplayNames getInstance(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.LocaleDisplayNames.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.LocaleDisplayNames getInstance(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.LocaleDisplayNames$DialectHandling arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.reflect.Method.invoke, com.ibm.icu.text.LocaleDisplayNames$LastResortLocaleDisplayNames.<init>
        // Доступ к полям: com.ibm.icu.text.LocaleDisplayNames.FACTORY_DIALECTHANDLING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.LocaleDisplayNames getInstance(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.DisplayContext[] arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.reflect.Method.invoke, com.ibm.icu.text.LocaleDisplayNames$LastResortLocaleDisplayNames.<init>
        // Доступ к полям: com.ibm.icu.text.LocaleDisplayNames.FACTORY_DISPLAYCONTEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.LocaleDisplayNames getInstance(java.util.Locale arg0, com.ibm.icu.text.DisplayContext[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.LocaleDisplayNames.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.ibm.icu.util.ULocale getLocale();

    public abstract com.ibm.icu.text.LocaleDisplayNames$DialectHandling getDialectHandling();

    public abstract com.ibm.icu.text.DisplayContext getContext(com.ibm.icu.text.DisplayContext$Type arg0);

    public abstract java.lang.String localeDisplayName(com.ibm.icu.util.ULocale arg0);

    public abstract java.lang.String localeDisplayName(java.util.Locale arg0);

    public abstract java.lang.String localeDisplayName(java.lang.String arg0);

    public abstract java.lang.String languageDisplayName(java.lang.String arg0);

    public abstract java.lang.String scriptDisplayName(java.lang.String arg0);

    public java.lang.String scriptDisplayNameInContext(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.LocaleDisplayNames.scriptDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.String scriptDisplayName(int arg0);

    public abstract java.lang.String regionDisplayName(java.lang.String arg0);

    public abstract java.lang.String variantDisplayName(java.lang.String arg0);

    public abstract java.lang.String keyDisplayName(java.lang.String arg0);

    public abstract java.lang.String keyValueDisplayName(java.lang.String arg0, java.lang.String arg1);

    public java.util.List getUiList(java.util.Set arg0, boolean arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.LocaleDisplayNames$UiListItem.getComparator, com.ibm.icu.text.LocaleDisplayNames.getUiListCompareWholeItems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.util.List getUiListCompareWholeItems(java.util.Set arg0, java.util.Comparator arg1);

    protected LocaleDisplayNames() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
