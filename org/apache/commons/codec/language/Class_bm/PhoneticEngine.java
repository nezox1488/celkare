package org.apache.commons.codec.language.bm;

// Декомпилировано с демаппингом из: org/apache/commons/codec/language/bm/PhoneticEngine.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class PhoneticEngine {

    // ========== ПОЛЯ ==========
    private static final java.util.Map NAME_PREFIXES;
    private static final int DEFAULT_MAX_PHONEMES = 20;
    private final org.apache.commons.codec.language.bm.Lang lang;
    private final org.apache.commons.codec.language.bm.NameType nameType;
    private final org.apache.commons.codec.language.bm.RuleType ruleType;
    private final boolean concat;
    private final int maxPhonemes;

    // ========== МЕТОДЫ ==========

    private static java.lang.String join(java.lang.Iterable arg0, java.lang.String arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public PhoneticEngine(org.apache.commons.codec.language.bm.NameType arg0, org.apache.commons.codec.language.bm.RuleType arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.codec.language.bm.PhoneticEngine.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PhoneticEngine(org.apache.commons.codec.language.bm.NameType arg0, org.apache.commons.codec.language.bm.RuleType arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 35
        // Строковые константы: "ruleType must not be "
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.codec.language.bm.RuleType.RULES, org.apache.commons.codec.language.bm.PhoneticEngine.nameType, org.apache.commons.codec.language.bm.PhoneticEngine.ruleType, org.apache.commons.codec.language.bm.PhoneticEngine.concat, org.apache.commons.codec.language.bm.PhoneticEngine.lang
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.commons.codec.language.bm.PhoneticEngine$PhonemeBuilder applyFinalRules(org.apache.commons.codec.language.bm.PhoneticEngine$PhonemeBuilder arg0, java.util.Map arg1) {
        // Байткод инструкций: 129
        // Строковые константы: "finalRules can not be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.Map.isEmpty, java.util.TreeMap.<init>, org.apache.commons.codec.language.bm.PhoneticEngine$PhonemeBuilder.getPhonemes, java.util.Set.iterator и другие...
        // Доступ к полям: org.apache.commons.codec.language.bm.Rule$Phoneme.COMPARATOR, org.apache.commons.codec.language.bm.PhoneticEngine.maxPhonemes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.codec.language.bm.Lang.guessLanguages, org.apache.commons.codec.language.bm.PhoneticEngine.encode
        // Доступ к полям: org.apache.commons.codec.language.bm.PhoneticEngine.lang
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0, org.apache.commons.codec.language.bm.Languages$LanguageSet arg1) {
        // Байткод инструкций: 320
        // Строковые константы: "common", "d'", "d" и еще 12
        // Вызовы методов: org.apache.commons.codec.language.bm.Rule.getInstanceMap, java.lang.String.toLowerCase, java.lang.String.replace, java.lang.String.trim, java.lang.String.length и другие...
        // Доступ к полям: org.apache.commons.codec.language.bm.PhoneticEngine.nameType, org.apache.commons.codec.language.bm.RuleType.RULES, org.apache.commons.codec.language.bm.PhoneticEngine.ruleType, java.util.Locale.ENGLISH, org.apache.commons.codec.language.bm.NameType.GENERIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.codec.language.bm.Lang getLang() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.language.bm.PhoneticEngine.lang
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.codec.language.bm.NameType getNameType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.language.bm.PhoneticEngine.nameType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.codec.language.bm.RuleType getRuleType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.language.bm.PhoneticEngine.ruleType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isConcat() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.language.bm.PhoneticEngine.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getMaxPhonemes() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.language.bm.PhoneticEngine.maxPhonemes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
