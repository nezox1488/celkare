package com.ibm.icu.impl.locale;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/locale/LocaleValidityChecker.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class LocaleValidityChecker {

    // ========== ПОЛЯ ==========
    private final java.util.Set datasubtypes;
    private final boolean allowsDeprecated;
    static java.util.regex.Pattern SEPARATOR;
    private static final java.util.regex.Pattern VALID_X;
    static final java.util.Set REORDERING_INCLUDE;
    static final java.util.Set REORDERING_EXCLUDE;
    static final java.util.Set REGULAR_ONLY;

    // ========== МЕТОДЫ ==========

    public LocaleValidityChecker(java.util.Set arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, java.util.EnumSet.copyOf, java.util.Set.contains
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleValidityChecker.datasubtypes, com.ibm.icu.impl.ValidIdentifiers$Datasubtype.deprecated, com.ibm.icu.impl.locale.LocaleValidityChecker.allowsDeprecated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocaleValidityChecker(com.ibm.icu.impl.ValidIdentifiers$Datasubtype[] arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, java.util.Arrays.asList, java.util.EnumSet.copyOf, java.util.Set.contains
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleValidityChecker.datasubtypes, com.ibm.icu.impl.ValidIdentifiers$Datasubtype.deprecated, com.ibm.icu.impl.locale.LocaleValidityChecker.allowsDeprecated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set getDatasubtypes() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.EnumSet.copyOf
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleValidityChecker.datasubtypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isValid(com.ibm.icu.util.ULocale arg0, com.ibm.icu.impl.locale.LocaleValidityChecker$Where arg1) {
        // Байткод инструкций: 157
        // Строковые константы: "x", "", ""
        // Вызовы методов: com.ibm.icu.impl.locale.LocaleValidityChecker$Where.set, com.ibm.icu.util.ULocale.getLanguage, com.ibm.icu.util.ULocale.getScript, com.ibm.icu.util.ULocale.getCountry, com.ibm.icu.util.ULocale.getVariant и другие...
        // Доступ к полям: com.ibm.icu.impl.ValidIdentifiers$Datatype.language, com.ibm.icu.impl.ValidIdentifiers$Datatype.script, com.ibm.icu.impl.ValidIdentifiers$Datatype.region, com.ibm.icu.impl.locale.LocaleValidityChecker.SEPARATOR, com.ibm.icu.impl.ValidIdentifiers$Datatype.variant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isValidU(com.ibm.icu.util.ULocale arg0, com.ibm.icu.impl.ValidIdentifiers$Datatype arg1, java.lang.String arg2, com.ibm.icu.impl.locale.LocaleValidityChecker$Where arg3) {
        // Байткод инструкций: 380
        // Строковые константы: "", "-", "-" и еще 8
        // Числовые константы: 1114111
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.HashSet.<init>, java.util.regex.Pattern.split, java.lang.String.length, java.lang.String.charAt и другие...
        // Доступ к полям: com.ibm.icu.impl.ValidIdentifiers$Datatype.t, com.ibm.icu.impl.locale.LocaleValidityChecker.SEPARATOR, com.ibm.icu.impl.locale.LocaleValidityChecker.allowsDeprecated, com.ibm.icu.impl.locale.LocaleValidityChecker$1.$SwitchMap$com$ibm$icu$impl$locale$KeyTypeData$ValueType, com.ibm.icu.impl.locale.LocaleValidityChecker$1.$SwitchMap$com$ibm$icu$impl$locale$LocaleValidityChecker$SpecialCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isSubdivision(com.ibm.icu.util.ULocale arg0, java.lang.String arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.String.substring, com.ibm.icu.impl.ValidIdentifiers.isValid, com.ibm.icu.util.ULocale.getCountry и другие...
        // Доступ к полям: com.ibm.icu.impl.ValidIdentifiers$Datatype.subdivision, com.ibm.icu.impl.locale.LocaleValidityChecker.datasubtypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isScriptReorder(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.impl.locale.AsciiUtil.toLowerString, java.util.Set.contains, com.ibm.icu.impl.ValidIdentifiers.isValid
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleValidityChecker.REORDERING_INCLUDE, com.ibm.icu.impl.locale.LocaleValidityChecker.REORDERING_EXCLUDE, com.ibm.icu.impl.ValidIdentifiers$Datatype.script, com.ibm.icu.impl.locale.LocaleValidityChecker.REGULAR_ONLY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isValidLocale(java.lang.String arg0, com.ibm.icu.impl.locale.LocaleValidityChecker$Where arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: com.ibm.icu.util.ULocale$Builder.<init>, com.ibm.icu.util.ULocale$Builder.setLanguageTag, com.ibm.icu.util.ULocale$Builder.build, com.ibm.icu.impl.locale.LocaleValidityChecker.isValid, com.ibm.icu.util.IllformedLocaleException.getErrorIndex
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleValidityChecker.SEPARATOR, com.ibm.icu.impl.ValidIdentifiers$Datatype.t
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isValid(com.ibm.icu.impl.ValidIdentifiers$Datatype arg0, java.lang.String arg1, com.ibm.icu.impl.locale.LocaleValidityChecker$Where arg2) {
        // Байткод инструкций: 36
        // Строковые константы: "posix"
        // Вызовы методов: java.lang.String.isEmpty, java.lang.String.equalsIgnoreCase, com.ibm.icu.impl.ValidIdentifiers.isValid, com.ibm.icu.impl.locale.LocaleValidityChecker$Where.set
        // Доступ к полям: com.ibm.icu.impl.ValidIdentifiers$Datatype.variant, com.ibm.icu.impl.locale.LocaleValidityChecker.datasubtypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
