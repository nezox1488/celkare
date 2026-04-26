package com.ibm.icu.impl.locale;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/locale/InternalLocaleBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class InternalLocaleBuilder {

    // ========== ПОЛЯ ==========
    private static final boolean JDKIMPL = 0;
    private java.lang.String _language;
    private java.lang.String _script;
    private java.lang.String _region;
    private java.lang.String _variant;
    private static final com.ibm.icu.impl.locale.InternalLocaleBuilder$CaseInsensitiveChar PRIVUSE_KEY;
    private java.util.HashMap _extensions;
    private java.util.HashSet _uattributes;
    private java.util.HashMap _ukeywords;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public InternalLocaleBuilder() {
        // Байткод инструкций: 15
        // Строковые константы: "", "", "" и еще 1
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.locale.InternalLocaleBuilder._language, com.ibm.icu.impl.locale.InternalLocaleBuilder._script, com.ibm.icu.impl.locale.InternalLocaleBuilder._region, com.ibm.icu.impl.locale.InternalLocaleBuilder._variant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.locale.InternalLocaleBuilder setLanguage(java.lang.String arg0) throws com.ibm.icu.impl.locale.LocaleSyntaxException {
        // Байткод инструкций: 34
        // Строковые константы: "", "Ill-formed language: "
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.locale.LanguageTag.isLanguage, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.locale.InternalLocaleBuilder._language
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.locale.InternalLocaleBuilder setScript(java.lang.String arg0) throws com.ibm.icu.impl.locale.LocaleSyntaxException {
        // Байткод инструкций: 34
        // Строковые константы: "", "Ill-formed script: "
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.locale.LanguageTag.isScript, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.locale.InternalLocaleBuilder._script
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.locale.InternalLocaleBuilder setRegion(java.lang.String arg0) throws com.ibm.icu.impl.locale.LocaleSyntaxException {
        // Байткод инструкций: 34
        // Строковые константы: "", "Ill-formed region: "
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.locale.LanguageTag.isRegion, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.locale.InternalLocaleBuilder._region
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.locale.InternalLocaleBuilder setVariant(java.lang.String arg0) throws com.ibm.icu.impl.locale.LocaleSyntaxException {
        // Байткод инструкций: 44
        // Строковые константы: "", "-", "_" и еще 2
        // Вызовы методов: java.lang.String.length, java.lang.String.replaceAll, com.ibm.icu.impl.locale.InternalLocaleBuilder.checkVariants, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.ibm.icu.impl.locale.InternalLocaleBuilder._variant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.locale.InternalLocaleBuilder addUnicodeLocaleAttribute(java.lang.String arg0) throws com.ibm.icu.impl.locale.LocaleSyntaxException {
        // Байткод инструкций: 39
        // Строковые константы: "Ill-formed Unicode locale attr..."
        // Вызовы методов: com.ibm.icu.impl.locale.UnicodeLocaleExtension.isAttribute, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.locale.LocaleSyntaxException.<init>
        // Доступ к полям: com.ibm.icu.impl.locale.InternalLocaleBuilder._uattributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.locale.InternalLocaleBuilder removeUnicodeLocaleAttribute(java.lang.String arg0) throws com.ibm.icu.impl.locale.LocaleSyntaxException {
        // Байткод инструкций: 33
        // Строковые константы: "Ill-formed Unicode locale attr..."
        // Вызовы методов: com.ibm.icu.impl.locale.UnicodeLocaleExtension.isAttribute, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.locale.LocaleSyntaxException.<init>
        // Доступ к полям: com.ibm.icu.impl.locale.InternalLocaleBuilder._uattributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.locale.InternalLocaleBuilder setUnicodeLocaleKeyword(java.lang.String arg0, java.lang.String arg1) throws com.ibm.icu.impl.locale.LocaleSyntaxException {
        // Байткод инструкций: 96
        // Строковые константы: "Ill-formed Unicode locale keyw...", "_", "-" и еще 2
        // Вызовы методов: com.ibm.icu.impl.locale.UnicodeLocaleExtension.isKey, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.locale.LocaleSyntaxException.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.InternalLocaleBuilder._ukeywords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.locale.InternalLocaleBuilder setExtension(char arg0, java.lang.String arg1) throws com.ibm.icu.impl.locale.LocaleSyntaxException {
        // Байткод инструкций: 153
        // Строковые константы: "Ill-formed extension key: ", "_", "-" и еще 2
        // Вызовы методов: com.ibm.icu.impl.locale.LanguageTag.isPrivateusePrefixChar, com.ibm.icu.impl.locale.LanguageTag.isExtensionSingletonChar, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.InternalLocaleBuilder._uattributes, com.ibm.icu.impl.locale.InternalLocaleBuilder._ukeywords, com.ibm.icu.impl.locale.InternalLocaleBuilder._extensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.locale.InternalLocaleBuilder setExtensions(java.lang.String arg0) throws com.ibm.icu.impl.locale.LocaleSyntaxException {
        // Байткод инструкций: 205
        // Строковые константы: "_", "-", "-" и еще 6
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.locale.InternalLocaleBuilder.clearExtensions, java.lang.String.replaceAll, com.ibm.icu.impl.locale.StringTokenIterator.<init>, com.ibm.icu.impl.locale.StringTokenIterator.isDone и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.impl.locale.InternalLocaleBuilder setExtensions(java.util.List arg0, java.lang.String arg1) {
        // Байткод инструкций: 99
        // Вызовы методов: com.ibm.icu.impl.locale.InternalLocaleBuilder.clearExtensions, java.util.List.size, java.util.HashSet.<init>, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.InternalLocaleBuilder._extensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.locale.InternalLocaleBuilder setLanguageTag(com.ibm.icu.impl.locale.LanguageTag arg0) {
        // Байткод инструкций: 82
        // Строковые константы: "_"
        // Вызовы методов: com.ibm.icu.impl.locale.InternalLocaleBuilder.clear, com.ibm.icu.impl.locale.LanguageTag.getExtlangs, java.util.List.size, java.util.List.get, com.ibm.icu.impl.locale.LanguageTag.getLanguage и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.InternalLocaleBuilder._language, com.ibm.icu.impl.locale.LanguageTag.UNDETERMINED, com.ibm.icu.impl.locale.InternalLocaleBuilder._script, com.ibm.icu.impl.locale.InternalLocaleBuilder._region, com.ibm.icu.impl.locale.InternalLocaleBuilder._variant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.locale.InternalLocaleBuilder setLocale(com.ibm.icu.impl.locale.BaseLocale arg0, com.ibm.icu.impl.locale.LocaleExtensions arg1) throws com.ibm.icu.impl.locale.LocaleSyntaxException {
        // Байткод инструкций: 236
        // Строковые константы: "Ill-formed language: ", "Ill-formed script: ", "Ill-formed region: " и еще 2
        // Вызовы методов: com.ibm.icu.impl.locale.BaseLocale.getLanguage, com.ibm.icu.impl.locale.BaseLocale.getScript, com.ibm.icu.impl.locale.BaseLocale.getRegion, com.ibm.icu.impl.locale.BaseLocale.getVariant, java.lang.String.length и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.InternalLocaleBuilder._language, com.ibm.icu.impl.locale.InternalLocaleBuilder._script, com.ibm.icu.impl.locale.InternalLocaleBuilder._region, com.ibm.icu.impl.locale.InternalLocaleBuilder._variant, com.ibm.icu.impl.locale.InternalLocaleBuilder._uattributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.locale.InternalLocaleBuilder clear() {
        // Байткод инструкций: 17
        // Строковые константы: "", "", "" и еще 1
        // Вызовы методов: com.ibm.icu.impl.locale.InternalLocaleBuilder.clearExtensions
        // Доступ к полям: com.ibm.icu.impl.locale.InternalLocaleBuilder._language, com.ibm.icu.impl.locale.InternalLocaleBuilder._script, com.ibm.icu.impl.locale.InternalLocaleBuilder._region, com.ibm.icu.impl.locale.InternalLocaleBuilder._variant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.locale.InternalLocaleBuilder clearExtensions() {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.HashMap.clear, java.util.HashSet.clear
        // Доступ к полям: com.ibm.icu.impl.locale.InternalLocaleBuilder._extensions, com.ibm.icu.impl.locale.InternalLocaleBuilder._uattributes, com.ibm.icu.impl.locale.InternalLocaleBuilder._ukeywords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.locale.BaseLocale getBaseLocale() {
        // Байткод инструкций: 92
        // Строковые константы: "-", "lvariant", "_" и еще 2
        // Вызовы методов: java.util.HashMap.get, com.ibm.icu.impl.locale.StringTokenIterator.<init>, com.ibm.icu.impl.locale.StringTokenIterator.isDone, com.ibm.icu.impl.locale.StringTokenIterator.currentStart, com.ibm.icu.impl.locale.StringTokenIterator.current и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.InternalLocaleBuilder._language, com.ibm.icu.impl.locale.InternalLocaleBuilder._script, com.ibm.icu.impl.locale.InternalLocaleBuilder._region, com.ibm.icu.impl.locale.InternalLocaleBuilder._variant, com.ibm.icu.impl.locale.InternalLocaleBuilder._extensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.locale.LocaleExtensions getLocaleExtensions() {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.HashMap.size, java.util.HashSet.size, com.ibm.icu.impl.locale.LocaleExtensions.<init>
        // Доступ к полям: com.ibm.icu.impl.locale.InternalLocaleBuilder._extensions, com.ibm.icu.impl.locale.InternalLocaleBuilder._uattributes, com.ibm.icu.impl.locale.InternalLocaleBuilder._ukeywords, com.ibm.icu.impl.locale.LocaleExtensions.EMPTY_EXTENSIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String removePrivateuseVariant(java.lang.String arg0) {
        // Байткод инструкций: 65
        // Строковые константы: "-", "lvariant"
        // Вызовы методов: com.ibm.icu.impl.locale.StringTokenIterator.<init>, com.ibm.icu.impl.locale.StringTokenIterator.isDone, com.ibm.icu.impl.locale.StringTokenIterator.current, com.ibm.icu.impl.locale.AsciiUtil.caseIgnoreMatch, com.ibm.icu.impl.locale.StringTokenIterator.currentStart и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.InternalLocaleBuilder.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int checkVariants(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.impl.locale.StringTokenIterator.<init>, com.ibm.icu.impl.locale.StringTokenIterator.isDone, com.ibm.icu.impl.locale.StringTokenIterator.current, com.ibm.icu.impl.locale.LanguageTag.isVariant, com.ibm.icu.impl.locale.StringTokenIterator.currentStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void setUnicodeLocaleExtension(java.lang.String arg0) {
        // Байткод инструкций: 221
        // Строковые константы: "-", "", ""
        // Вызовы методов: java.util.HashSet.clear, java.util.HashMap.clear, com.ibm.icu.impl.locale.StringTokenIterator.<init>, com.ibm.icu.impl.locale.StringTokenIterator.isDone, com.ibm.icu.impl.locale.StringTokenIterator.current и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.InternalLocaleBuilder._uattributes, com.ibm.icu.impl.locale.InternalLocaleBuilder._ukeywords, com.ibm.icu.impl.locale.InternalLocaleBuilder.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
