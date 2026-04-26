package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/CollationTailoring.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CollationTailoring {

    // ========== ПОЛЯ ==========
    public com.ibm.icu.impl.coll.CollationData data;
    public com.ibm.icu.impl.coll.SharedObject$Reference settings;
    private java.lang.String rules;
    private com.ibm.icu.util.UResourceBundle rulesResource;
    public com.ibm.icu.util.ULocale actualLocale;
    public int version;
    com.ibm.icu.impl.coll.CollationData ownedData;
    com.ibm.icu.impl.Trie2_32 trie;
    com.ibm.icu.text.UnicodeSet unsafeBackwardSet;
    public java.util.Map maxExpansions;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    CollationTailoring(com.ibm.icu.impl.coll.SharedObject$Reference arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.SharedObject$Reference.clone, com.ibm.icu.impl.coll.CollationSettings.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.ULocale.ROOT, com.ibm.icu.impl.coll.CollationTailoring.actualLocale, com.ibm.icu.impl.coll.CollationTailoring.version, com.ibm.icu.impl.coll.CollationTailoring.$assertionsDisabled, com.ibm.icu.impl.coll.CollationSettings.reorderCodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void ensureOwnedData() {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.impl.Norm2AllModes.getNFCInstance, com.ibm.icu.impl.coll.CollationData.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationTailoring.ownedData, com.ibm.icu.impl.Norm2AllModes.impl, com.ibm.icu.impl.coll.CollationTailoring.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setRules(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationTailoring.$assertionsDisabled, com.ibm.icu.impl.coll.CollationTailoring.rules, com.ibm.icu.impl.coll.CollationTailoring.rulesResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setRulesResource(com.ibm.icu.util.UResourceBundle arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationTailoring.$assertionsDisabled, com.ibm.icu.impl.coll.CollationTailoring.rules, com.ibm.icu.impl.coll.CollationTailoring.rulesResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getRules() {
        // Байткод инструкций: 17
        // Строковые константы: ""
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getString
        // Доступ к полям: com.ibm.icu.impl.coll.CollationTailoring.rules, com.ibm.icu.impl.coll.CollationTailoring.rulesResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.util.VersionInfo makeBaseVersion(com.ibm.icu.util.VersionInfo arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.util.VersionInfo.getMajor, com.ibm.icu.util.VersionInfo.getMinor, com.ibm.icu.util.VersionInfo.getMilli, com.ibm.icu.util.VersionInfo.getInstance
        // Доступ к полям: com.ibm.icu.util.VersionInfo.UCOL_BUILDER_VERSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setVersion(int arg0, int arg1) {
        // Байткод инструкций: 61
        // Числовые константы: 65280, 16760832
        // Вызовы методов: com.ibm.icu.util.VersionInfo.getMajor и другие...
        // Доступ к полям: com.ibm.icu.util.VersionInfo.UCOL_BUILDER_VERSION, com.ibm.icu.impl.coll.CollationTailoring.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int getUCAVersion() {
        // Байткод инструкций: 14
        // Доступ к полям: com.ibm.icu.impl.coll.CollationTailoring.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
