package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/ULocale$JDKLocaleHelper.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class ULocale$JDKLocaleHelper {

    // ========== ПОЛЯ ==========
    private static boolean hasLocaleCategories;
    private static java.lang.reflect.Method mGetDefault;
    private static java.lang.reflect.Method mSetDefault;
    private static java.lang.Object eDISPLAY;
    private static java.lang.Object eFORMAT;

    // ========== МЕТОДЫ ==========

    private ULocale$JDKLocaleHelper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean hasLocaleCategories() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.util.ULocale$JDKLocaleHelper.hasLocaleCategories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.ibm.icu.util.ULocale toULocale(java.util.Locale arg0) {
        // Байткод инструкций: 342
        // Строковые константы: "", "va", "_" и еще 7
        // Вызовы методов: java.util.Locale.getLanguage, java.util.Locale.getCountry, java.util.Locale.getVariant, java.util.Locale.getScript, java.util.Locale.getExtensionKeys и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Locale toLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "@"
        // Вызовы методов: com.ibm.icu.util.ULocale.getName, com.ibm.icu.util.ULocale.getScript, java.lang.String.length, java.lang.String.contains, com.ibm.icu.util.ULocale.toLanguageTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Locale getDefault(com.ibm.icu.util.ULocale$Category arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: com.ibm.icu.util.ULocale$Category.ordinal, java.lang.reflect.Method.invoke, java.util.Locale.getDefault
        // Доступ к полям: com.ibm.icu.util.ULocale$JDKLocaleHelper.hasLocaleCategories, com.ibm.icu.util.ULocale$3.$SwitchMap$com$ibm$icu$util$ULocale$Category, com.ibm.icu.util.ULocale$JDKLocaleHelper.eDISPLAY, com.ibm.icu.util.ULocale$JDKLocaleHelper.eFORMAT, com.ibm.icu.util.ULocale$JDKLocaleHelper.mGetDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setDefault(com.ibm.icu.util.ULocale$Category arg0, java.util.Locale arg1) {
        // Байткод инструкций: 46
        // Вызовы методов: com.ibm.icu.util.ULocale$Category.ordinal, java.lang.reflect.Method.invoke
        // Доступ к полям: com.ibm.icu.util.ULocale$JDKLocaleHelper.hasLocaleCategories, com.ibm.icu.util.ULocale$3.$SwitchMap$com$ibm$icu$util$ULocale$Category, com.ibm.icu.util.ULocale$JDKLocaleHelper.eDISPLAY, com.ibm.icu.util.ULocale$JDKLocaleHelper.eFORMAT, com.ibm.icu.util.ULocale$JDKLocaleHelper.mSetDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
