package com.ibm.icu.impl.locale;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/locale/LanguageTag.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class LanguageTag {

    // ========== ПОЛЯ ==========
    private static final boolean JDKIMPL = 0;
    public static final java.lang.String SEP = "-";
    public static final java.lang.String PRIVATEUSE = "x";
    public static java.lang.String UNDETERMINED;
    public static final java.lang.String PRIVUSE_VARIANT_PREFIX = "lvariant";
    private java.lang.String _language;
    private java.lang.String _script;
    private java.lang.String _region;
    private java.lang.String _privateuse;
    private java.util.List _extlangs;
    private java.util.List _variants;
    private java.util.List _extensions;
    private static final java.util.Map GRANDFATHERED;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private LanguageTag() {
        // Байткод инструкций: 24
        // Строковые константы: "", "", "" и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.util.Collections.emptyList
        // Доступ к полям: com.ibm.icu.impl.locale.LanguageTag._language, com.ibm.icu.impl.locale.LanguageTag._script, com.ibm.icu.impl.locale.LanguageTag._region, com.ibm.icu.impl.locale.LanguageTag._privateuse, com.ibm.icu.impl.locale.LanguageTag._extlangs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.impl.locale.LanguageTag parse(java.lang.String arg0, com.ibm.icu.impl.locale.ParseStatus arg1) {
        // Байткод инструкций: 205
        // Строковые константы: "-", "-", "-" и еще 2
        // Вызовы методов: com.ibm.icu.impl.locale.ParseStatus.<init>, com.ibm.icu.impl.locale.ParseStatus.reset, com.ibm.icu.impl.locale.AsciiUtil$CaseInsensitiveKey.<init>, java.util.Map.get, java.lang.String.indexOf и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.LanguageTag.GRANDFATHERED, com.ibm.icu.impl.locale.LanguageTag._language, com.ibm.icu.impl.locale.LanguageTag.$assertionsDisabled, com.ibm.icu.impl.locale.ParseStatus._parseLength, com.ibm.icu.impl.locale.ParseStatus._errorIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean parseLanguage(com.ibm.icu.impl.locale.StringTokenIterator arg0, com.ibm.icu.impl.locale.ParseStatus arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.impl.locale.StringTokenIterator.isDone, com.ibm.icu.impl.locale.ParseStatus.isError, com.ibm.icu.impl.locale.StringTokenIterator.current, com.ibm.icu.impl.locale.LanguageTag.isLanguage, com.ibm.icu.impl.locale.StringTokenIterator.currentEnd
        // Доступ к полям: com.ibm.icu.impl.locale.LanguageTag._language, com.ibm.icu.impl.locale.ParseStatus._parseLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean parseExtlangs(com.ibm.icu.impl.locale.StringTokenIterator arg0, com.ibm.icu.impl.locale.ParseStatus arg1) {
        // Байткод инструкций: 60
        // Вызовы методов: com.ibm.icu.impl.locale.StringTokenIterator.isDone, com.ibm.icu.impl.locale.ParseStatus.isError, com.ibm.icu.impl.locale.StringTokenIterator.current, com.ibm.icu.impl.locale.LanguageTag.isExtlang, java.util.List.isEmpty и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.LanguageTag._extlangs, com.ibm.icu.impl.locale.ParseStatus._parseLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean parseScript(com.ibm.icu.impl.locale.StringTokenIterator arg0, com.ibm.icu.impl.locale.ParseStatus arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.impl.locale.StringTokenIterator.isDone, com.ibm.icu.impl.locale.ParseStatus.isError, com.ibm.icu.impl.locale.StringTokenIterator.current, com.ibm.icu.impl.locale.LanguageTag.isScript, com.ibm.icu.impl.locale.StringTokenIterator.currentEnd
        // Доступ к полям: com.ibm.icu.impl.locale.LanguageTag._script, com.ibm.icu.impl.locale.ParseStatus._parseLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean parseRegion(com.ibm.icu.impl.locale.StringTokenIterator arg0, com.ibm.icu.impl.locale.ParseStatus arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.impl.locale.StringTokenIterator.isDone, com.ibm.icu.impl.locale.ParseStatus.isError, com.ibm.icu.impl.locale.StringTokenIterator.current, com.ibm.icu.impl.locale.LanguageTag.isRegion, com.ibm.icu.impl.locale.StringTokenIterator.currentEnd
        // Доступ к полям: com.ibm.icu.impl.locale.LanguageTag._region, com.ibm.icu.impl.locale.ParseStatus._parseLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean parseVariants(com.ibm.icu.impl.locale.StringTokenIterator arg0, com.ibm.icu.impl.locale.ParseStatus arg1) {
        // Байткод инструкций: 62
        // Вызовы методов: com.ibm.icu.impl.locale.StringTokenIterator.isDone, com.ibm.icu.impl.locale.ParseStatus.isError, com.ibm.icu.impl.locale.StringTokenIterator.current, com.ibm.icu.impl.locale.LanguageTag.isVariant, java.util.List.isEmpty и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.LanguageTag._variants, com.ibm.icu.impl.locale.ParseStatus._parseLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean parseExtensions(com.ibm.icu.impl.locale.StringTokenIterator arg0, com.ibm.icu.impl.locale.ParseStatus arg1) {
        // Байткод инструкций: 139
        // Строковые константы: "-", "Incomplete extension '", "'"
        // Вызовы методов: com.ibm.icu.impl.locale.StringTokenIterator.isDone, com.ibm.icu.impl.locale.ParseStatus.isError, com.ibm.icu.impl.locale.StringTokenIterator.current, com.ibm.icu.impl.locale.LanguageTag.isExtensionSingleton, com.ibm.icu.impl.locale.StringTokenIterator.currentStart и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.ParseStatus._parseLength, com.ibm.icu.impl.locale.ParseStatus._errorIndex, com.ibm.icu.impl.locale.ParseStatus._errorMsg, com.ibm.icu.impl.locale.LanguageTag._extensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean parsePrivateuse(com.ibm.icu.impl.locale.StringTokenIterator arg0, com.ibm.icu.impl.locale.ParseStatus arg1) {
        // Байткод инструкций: 77
        // Строковые константы: "-", "Incomplete privateuse"
        // Вызовы методов: com.ibm.icu.impl.locale.StringTokenIterator.isDone, com.ibm.icu.impl.locale.ParseStatus.isError, com.ibm.icu.impl.locale.StringTokenIterator.current, com.ibm.icu.impl.locale.LanguageTag.isPrivateusePrefix, com.ibm.icu.impl.locale.StringTokenIterator.currentStart и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.ParseStatus._parseLength, com.ibm.icu.impl.locale.ParseStatus._errorIndex, com.ibm.icu.impl.locale.ParseStatus._errorMsg, com.ibm.icu.impl.locale.LanguageTag._privateuse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.ibm.icu.impl.locale.LanguageTag parseLocale(com.ibm.icu.impl.locale.BaseLocale arg0, com.ibm.icu.impl.locale.LocaleExtensions arg1) {
        // Байткод инструкций: 292
        // Строковые константы: "iw", "he", "ji" и еще 12
        // Вызовы методов: com.ibm.icu.impl.locale.LanguageTag.<init>, com.ibm.icu.impl.locale.BaseLocale.getLanguage, com.ibm.icu.impl.locale.BaseLocale.getScript, com.ibm.icu.impl.locale.BaseLocale.getRegion, com.ibm.icu.impl.locale.BaseLocale.getVariant и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.LanguageTag._language, com.ibm.icu.impl.locale.LanguageTag._script, com.ibm.icu.impl.locale.LanguageTag._region, com.ibm.icu.impl.locale.LanguageTag._variants, com.ibm.icu.impl.locale.LanguageTag._extensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLanguage() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.locale.LanguageTag._language
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getExtlangs() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: com.ibm.icu.impl.locale.LanguageTag._extlangs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getScript() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.locale.LanguageTag._script
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getRegion() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.locale.LanguageTag._region
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getVariants() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: com.ibm.icu.impl.locale.LanguageTag._variants
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getExtensions() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: com.ibm.icu.impl.locale.LanguageTag._extensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPrivateuse() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.locale.LanguageTag._privateuse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isLanguage(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.locale.AsciiUtil.isAlphaString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isExtlang(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.locale.AsciiUtil.isAlphaString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isScript(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.locale.AsciiUtil.isAlphaString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isRegion(java.lang.String arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.locale.AsciiUtil.isAlphaString, com.ibm.icu.impl.locale.AsciiUtil.isNumericString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isVariant(java.lang.String arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.locale.AsciiUtil.isAlphaNumericString, java.lang.String.charAt, com.ibm.icu.impl.locale.AsciiUtil.isNumeric, com.ibm.icu.impl.locale.AsciiUtil.isAlphaNumeric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isExtensionSingleton(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "x"
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.locale.AsciiUtil.isAlphaNumericString, com.ibm.icu.impl.locale.AsciiUtil.caseIgnoreMatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isExtensionSingletonChar(char arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.valueOf, com.ibm.icu.impl.locale.LanguageTag.isExtensionSingleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isExtensionSubtag(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.locale.AsciiUtil.isAlphaNumericString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isPrivateusePrefix(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "x"
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.locale.AsciiUtil.caseIgnoreMatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isPrivateusePrefixChar(char arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "x"
        // Вызовы методов: java.lang.String.valueOf, com.ibm.icu.impl.locale.AsciiUtil.caseIgnoreMatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isPrivateuseSubtag(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.locale.AsciiUtil.isAlphaNumericString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String canonicalizeLanguage(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.locale.AsciiUtil.toLowerString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String canonicalizeExtlang(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.locale.AsciiUtil.toLowerString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String canonicalizeScript(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.locale.AsciiUtil.toTitleString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String canonicalizeRegion(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.locale.AsciiUtil.toUpperString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String canonicalizeVariant(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.locale.AsciiUtil.toLowerString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String canonicalizeExtension(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.locale.AsciiUtil.toLowerString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String canonicalizeExtensionSingleton(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.locale.AsciiUtil.toLowerString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String canonicalizeExtensionSubtag(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.locale.AsciiUtil.toLowerString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String canonicalizePrivateuse(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.locale.AsciiUtil.toLowerString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String canonicalizePrivateuseSubtag(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.locale.AsciiUtil.toLowerString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 118
        // Строковые константы: "-", "-", "-" и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.StringBuilder.append, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.LanguageTag._language, com.ibm.icu.impl.locale.LanguageTag._extlangs, com.ibm.icu.impl.locale.LanguageTag._script, com.ibm.icu.impl.locale.LanguageTag._region, com.ibm.icu.impl.locale.LanguageTag._variants
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
