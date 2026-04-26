package org.apache.commons.codec.language.bm;

// Декомпилировано с демаппингом из: org/apache/commons/codec/language/bm/Lang.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Lang {

    // ========== ПОЛЯ ==========
    private static final java.util.Map Langs;
    private static final java.lang.String LANGUAGE_RULES_RN = "org/apache/commons/codec/language/bm/%s_lang.txt";
    private final org.apache.commons.codec.language.bm.Languages languages;
    private final java.util.List rules;

    // ========== МЕТОДЫ ==========

    public static org.apache.commons.codec.language.bm.Lang instance(org.apache.commons.codec.language.bm.NameType arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: org.apache.commons.codec.language.bm.Lang.Langs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.codec.language.bm.Lang loadFromResource(java.lang.String arg0, org.apache.commons.codec.language.bm.Languages arg1) {
        // Байткод инструкций: 151
        // Строковые константы: "Unable to resolve required res...", "UTF-8", "*/" и еще 8
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.Class.getClassLoader, java.lang.ClassLoader.getResourceAsStream, java.lang.IllegalStateException.<init>, java.util.Scanner.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Lang(java.util.List arg0, org.apache.commons.codec.language.bm.Languages arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, java.util.Collections.unmodifiableList
        // Доступ к полям: org.apache.commons.codec.language.bm.Lang.rules, org.apache.commons.codec.language.bm.Lang.languages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String guessLanguage(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "any"
        // Вызовы методов: org.apache.commons.codec.language.bm.Lang.guessLanguages, org.apache.commons.codec.language.bm.Languages$LanguageSet.isSingleton, org.apache.commons.codec.language.bm.Languages$LanguageSet.getAny
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.codec.language.bm.Languages$LanguageSet guessLanguages(java.lang.String arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.String.toLowerCase, org.apache.commons.codec.language.bm.Languages.getLanguages, java.util.HashSet.<init>, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: java.util.Locale.ENGLISH, org.apache.commons.codec.language.bm.Lang.languages, org.apache.commons.codec.language.bm.Lang.rules, org.apache.commons.codec.language.bm.Languages.NO_LANGUAGES, org.apache.commons.codec.language.bm.Languages.ANY_LANGUAGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
