package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/RuleBasedCollator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class RuleBasedCollator extends com.ibm.icu.text.Collator {

    // ========== ПОЛЯ ==========
    private java.util.concurrent.locks.Lock frozenLock;
    private com.ibm.icu.text.RuleBasedCollator$CollationBuffer collationBuffer;
    com.ibm.icu.impl.coll.CollationData data;
    com.ibm.icu.impl.coll.SharedObject$Reference settings;
    com.ibm.icu.impl.coll.CollationTailoring tailoring;
    private com.ibm.icu.util.ULocale validLocale;
    private boolean actualLocaleIsSameAsValid;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public RuleBasedCollator(java.lang.String arg0) throws java.lang.Exception {
        // Байткод инструкций: 17
        // Строковые константы: "Collation rules can not be nul..."
        // Вызовы методов: com.ibm.icu.text.Collator.<init>, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.RuleBasedCollator.internalBuildTailoring
        // Доступ к полям: com.ibm.icu.util.ULocale.ROOT, com.ibm.icu.text.RuleBasedCollator.validLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void internalBuildTailoring(java.lang.String arg0) throws java.lang.Exception {
        // Байткод инструкций: 64
        // Строковые константы: "com.ibm.icu.impl.coll.Collatio...", "parseAndBuild"
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRoot.getRoot, java.lang.Object.getClass, com.ibm.icu.impl.ClassLoaderUtil.getClassLoader, java.lang.ClassLoader.loadClass, java.lang.Class.getConstructor и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationTailoring.actualLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.isFrozen, com.ibm.icu.text.RuleBasedCollator.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void initMaxExpansions() {
        // Байткод инструкций: 31
        // Вызовы методов: com.ibm.icu.text.CollationElementIterator.computeMaxExpansions
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.tailoring, com.ibm.icu.impl.coll.CollationTailoring.maxExpansions, com.ibm.icu.impl.coll.CollationTailoring.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.CollationElementIterator getCollationElementIterator(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.initMaxExpansions, com.ibm.icu.text.CollationElementIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.CollationElementIterator getCollationElementIterator(java.text.CharacterIterator arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.initMaxExpansions, java.text.CharacterIterator.clone, com.ibm.icu.text.CollationElementIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.CollationElementIterator getCollationElementIterator(com.ibm.icu.text.UCharacterIterator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.initMaxExpansions, com.ibm.icu.text.CollationElementIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isFrozen() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.frozenLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.text.Collator freeze() {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.isFrozen, java.util.concurrent.locks.ReentrantLock.<init>, com.ibm.icu.text.RuleBasedCollator$CollationBuffer.<init>
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.frozenLock, com.ibm.icu.text.RuleBasedCollator.collationBuffer, com.ibm.icu.text.RuleBasedCollator.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.RuleBasedCollator cloneAsThawed() {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.Collator.clone, com.ibm.icu.impl.coll.SharedObject$Reference.clone
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.text.RuleBasedCollator.collationBuffer, com.ibm.icu.text.RuleBasedCollator.frozenLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkNotFrozen() {
        // Байткод инструкций: 10
        // Строковые константы: "Attempt to modify frozen RuleB..."
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.isFrozen, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final com.ibm.icu.impl.coll.CollationSettings getOwnedSettings() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject$Reference.copyOnWrite
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final com.ibm.icu.impl.coll.CollationSettings getDefaultSettings() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject$Reference.readOnly
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.tailoring, com.ibm.icu.impl.coll.CollationTailoring.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setHiraganaQuaternary(boolean arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHiraganaQuaternaryDefault() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setUpperCaseFirst(boolean arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen, com.ibm.icu.text.RuleBasedCollator.isUpperCaseFirst, com.ibm.icu.text.RuleBasedCollator.getOwnedSettings, com.ibm.icu.impl.coll.CollationSettings.setCaseFirst, com.ibm.icu.text.RuleBasedCollator.setFastLatinOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLowerCaseFirst(boolean arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen, com.ibm.icu.text.RuleBasedCollator.isLowerCaseFirst, com.ibm.icu.text.RuleBasedCollator.getOwnedSettings, com.ibm.icu.impl.coll.CollationSettings.setCaseFirst, com.ibm.icu.text.RuleBasedCollator.setFastLatinOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setCaseFirstDefault() {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen, com.ibm.icu.text.RuleBasedCollator.getDefaultSettings, com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.text.RuleBasedCollator.getOwnedSettings, com.ibm.icu.impl.coll.CollationSettings.setCaseFirstDefault
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAlternateHandlingDefault() {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen, com.ibm.icu.text.RuleBasedCollator.getDefaultSettings, com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.text.RuleBasedCollator.getOwnedSettings, com.ibm.icu.impl.coll.CollationSettings.setAlternateHandlingDefault
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCaseLevelDefault() {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen, com.ibm.icu.text.RuleBasedCollator.getDefaultSettings, com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.text.RuleBasedCollator.getOwnedSettings, com.ibm.icu.impl.coll.CollationSettings.setFlagDefault
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDecompositionDefault() {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen, com.ibm.icu.text.RuleBasedCollator.getDefaultSettings, com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.text.RuleBasedCollator.getOwnedSettings, com.ibm.icu.impl.coll.CollationSettings.setFlagDefault
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFrenchCollationDefault() {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen, com.ibm.icu.text.RuleBasedCollator.getDefaultSettings, com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.text.RuleBasedCollator.getOwnedSettings, com.ibm.icu.impl.coll.CollationSettings.setFlagDefault
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setStrengthDefault() {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen, com.ibm.icu.text.RuleBasedCollator.getDefaultSettings, com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.text.RuleBasedCollator.getOwnedSettings, com.ibm.icu.impl.coll.CollationSettings.setStrengthDefault
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setNumericCollationDefault() {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen, com.ibm.icu.text.RuleBasedCollator.getDefaultSettings, com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.text.RuleBasedCollator.getOwnedSettings, com.ibm.icu.impl.coll.CollationSettings.setFlagDefault
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFrenchCollation(boolean arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen, com.ibm.icu.text.RuleBasedCollator.isFrenchCollation, com.ibm.icu.text.RuleBasedCollator.getOwnedSettings, com.ibm.icu.impl.coll.CollationSettings.setFlag, com.ibm.icu.text.RuleBasedCollator.setFastLatinOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAlternateHandlingShifted(boolean arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen, com.ibm.icu.text.RuleBasedCollator.isAlternateHandlingShifted, com.ibm.icu.text.RuleBasedCollator.getOwnedSettings, com.ibm.icu.impl.coll.CollationSettings.setAlternateHandlingShifted, com.ibm.icu.text.RuleBasedCollator.setFastLatinOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCaseLevel(boolean arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen, com.ibm.icu.text.RuleBasedCollator.isCaseLevel, com.ibm.icu.text.RuleBasedCollator.getOwnedSettings, com.ibm.icu.impl.coll.CollationSettings.setFlag, com.ibm.icu.text.RuleBasedCollator.setFastLatinOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDecomposition(int arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "Wrong decomposition mode."
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen, java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.impl.coll.CollationSettings.getFlag, com.ibm.icu.text.RuleBasedCollator.getOwnedSettings
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setStrength(int arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen, com.ibm.icu.text.RuleBasedCollator.getStrength, com.ibm.icu.text.RuleBasedCollator.getOwnedSettings, com.ibm.icu.impl.coll.CollationSettings.setStrength, com.ibm.icu.text.RuleBasedCollator.setFastLatinOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.RuleBasedCollator setMaxVariable(int arg0) {
        // Байткод инструкций: 98
        // Строковые константы: "illegal max variable group "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.coll.SharedObject$Reference.readOnly и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.text.RuleBasedCollator.data, com.ibm.icu.text.RuleBasedCollator.$assertionsDisabled, com.ibm.icu.impl.coll.CollationSettings.options, com.ibm.icu.impl.coll.CollationSettings.variableTop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMaxVariable() {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.impl.coll.CollationSettings.getMaxVariable
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setVariableTop(java.lang.String arg0) {
        // Байткод инструкций: 86
        // Строковые константы: "Variable top argument string c...", "Variable top argument string m..."
        // Числовые константы: 4311744768, 4311744768
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen, java.lang.String.length, java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.impl.coll.CollationSettings.isNumeric и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.text.RuleBasedCollator.data, com.ibm.icu.impl.coll.CollationSettings.variableTop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setVariableTop(int arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 4294967295
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen, com.ibm.icu.text.RuleBasedCollator.internalSetVariableTop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void internalSetVariableTop(long arg0) {
        // Байткод инструкций: 76
        // Строковые константы: "The variable top must be a pri..."
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.impl.coll.CollationData.getGroupForPrimary, java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.coll.CollationData.getLastPrimaryForGroup, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.impl.coll.CollationSettings.variableTop, com.ibm.icu.text.RuleBasedCollator.data, com.ibm.icu.text.RuleBasedCollator.$assertionsDisabled, com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setNumericCollation(boolean arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen, com.ibm.icu.text.RuleBasedCollator.getNumericCollation, com.ibm.icu.text.RuleBasedCollator.getOwnedSettings, com.ibm.icu.impl.coll.CollationSettings.setFlag, com.ibm.icu.text.RuleBasedCollator.setFastLatinOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setReorderCodes(int[] arg0) {
        // Байткод инструкций: 93
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.checkNotFrozen, com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, java.util.Arrays.equals, com.ibm.icu.text.RuleBasedCollator.getDefaultSettings, com.ibm.icu.text.RuleBasedCollator.getOwnedSettings и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.impl.coll.CollationSettings.reorderCodes, com.ibm.icu.text.RuleBasedCollator.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setFastLatinOptions(com.ibm.icu.impl.coll.CollationSettings arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.coll.CollationFastLatin.getOptions
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.data, com.ibm.icu.impl.coll.CollationSettings.fastLatinPrimaries, com.ibm.icu.impl.coll.CollationSettings.fastLatinOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getRules() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.coll.CollationTailoring.getRules
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.tailoring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getRules(boolean arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.impl.coll.CollationTailoring.getRules, java.lang.StringBuilder.<init>, com.ibm.icu.impl.coll.CollationLoader.getRootRules, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.tailoring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet getTailoredSet() {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.impl.coll.TailoredSet.<init>, com.ibm.icu.impl.coll.TailoredSet.forData
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.data, com.ibm.icu.impl.coll.CollationData.base
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void getContractionsAndExpansions(com.ibm.icu.text.UnicodeSet arg0, com.ibm.icu.text.UnicodeSet arg1, boolean arg2) throws java.lang.Exception {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.clear, com.ibm.icu.impl.coll.ContractionsAndExpansions.<init>, com.ibm.icu.impl.coll.ContractionsAndExpansions.forData
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void internalAddContractions(int arg0, com.ibm.icu.text.UnicodeSet arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.coll.ContractionsAndExpansions.<init>, com.ibm.icu.impl.coll.ContractionsAndExpansions.forCodePoint
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.CollationKey getCollationKey(java.lang.String arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.getCollationBuffer, com.ibm.icu.text.RuleBasedCollator.getCollationKey, com.ibm.icu.text.RuleBasedCollator.releaseCollationBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.text.CollationKey getCollationKey(java.lang.String arg0, com.ibm.icu.text.RuleBasedCollator$CollationBuffer arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.getRawCollationKey, com.ibm.icu.text.CollationKey.<init>
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator$CollationBuffer.rawCollationKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.RawCollationKey getRawCollationKey(java.lang.String arg0, com.ibm.icu.text.RawCollationKey arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.getCollationBuffer, com.ibm.icu.text.RuleBasedCollator.getRawCollationKey, com.ibm.icu.text.RuleBasedCollator.releaseCollationBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.text.RawCollationKey getRawCollationKey(java.lang.CharSequence arg0, com.ibm.icu.text.RawCollationKey arg1, com.ibm.icu.text.RuleBasedCollator$CollationBuffer arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.simpleKeyLengthEstimate, com.ibm.icu.text.RawCollationKey.<init>, com.ibm.icu.text.RuleBasedCollator$CollationKeyByteSink.<init>, com.ibm.icu.text.RuleBasedCollator.writeSortKey, com.ibm.icu.text.RuleBasedCollator$CollationKeyByteSink.NumberOfBytesAppended
        // Доступ к полям: com.ibm.icu.text.RawCollationKey.bytes, com.ibm.icu.text.RawCollationKey.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int simpleKeyLengthEstimate(java.lang.CharSequence arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeSortKey(java.lang.CharSequence arg0, com.ibm.icu.text.RuleBasedCollator$CollationKeyByteSink arg1, com.ibm.icu.text.RuleBasedCollator$CollationBuffer arg2) {
        // Байткод инструкций: 71
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.impl.coll.CollationSettings.isNumeric, com.ibm.icu.impl.coll.CollationSettings.dontCheckFCD, com.ibm.icu.impl.coll.UTF16CollationIterator.setText, com.ibm.icu.impl.coll.CollationKeys.writeSortKeyUpToQuaternary и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.text.RuleBasedCollator$CollationBuffer.leftUTF16CollIter, com.ibm.icu.text.RuleBasedCollator.data, com.ibm.icu.impl.coll.CollationData.compressibleBytes, com.ibm.icu.impl.coll.CollationKeys.SIMPLE_LEVEL_FALLBACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeIdenticalLevel(java.lang.CharSequence arg0, com.ibm.icu.text.RuleBasedCollator$CollationKeyByteSink arg1) {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.impl.Normalizer2Impl.decompose, com.ibm.icu.text.RuleBasedCollator$CollationKeyByteSink.Append, com.ibm.icu.text.RuleBasedCollator$CollationKeyByteSink.access$100, com.ibm.icu.text.RuleBasedCollator$CollationKeyByteSink.NumberOfBytesAppended и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.data, com.ibm.icu.impl.coll.CollationData.nfcImpl, com.ibm.icu.text.RawCollationKey.size, com.ibm.icu.text.RawCollationKey.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long[] internalGetCEs(java.lang.CharSequence arg0) {
        // Байткод инструкций: 86
        // Числовые константы: 4311744768
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.getCollationBuffer, com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.impl.coll.CollationSettings.isNumeric, com.ibm.icu.impl.coll.CollationSettings.dontCheckFCD, com.ibm.icu.impl.coll.UTF16CollationIterator.setText и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.text.RuleBasedCollator$CollationBuffer.leftUTF16CollIter, com.ibm.icu.text.RuleBasedCollator$CollationBuffer.leftFCDUTF16Iter, com.ibm.icu.text.RuleBasedCollator.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getStrength() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.impl.coll.CollationSettings.getStrength
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getDecomposition() {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject$Reference.readOnly
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isUpperCaseFirst() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.impl.coll.CollationSettings.getCaseFirst
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isLowerCaseFirst() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.impl.coll.CollationSettings.getCaseFirst
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isAlternateHandlingShifted() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.impl.coll.CollationSettings.getAlternateHandling
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isCaseLevel() {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject$Reference.readOnly
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFrenchCollation() {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject$Reference.readOnly
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isHiraganaQuaternary() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getVariableTop() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject$Reference.readOnly
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.impl.coll.CollationSettings.variableTop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean getNumericCollation() {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject$Reference.readOnly
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int[] getReorderCodes() {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, [I.clone
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.impl.coll.CollationSettings.reorderCodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 115
        // Вызовы методов: com.ibm.icu.text.Collator.equals, com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.impl.coll.CollationSettings.equals, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationTailoring.getRules и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.text.RuleBasedCollator.data, com.ibm.icu.impl.coll.CollationData.base, com.ibm.icu.text.RuleBasedCollator.$assertionsDisabled, com.ibm.icu.text.RuleBasedCollator.tailoring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 41
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.impl.coll.CollationSettings.hashCode, com.ibm.icu.text.RuleBasedCollator.getTailoredSet, com.ibm.icu.text.UnicodeSetIterator.<init>, com.ibm.icu.text.UnicodeSetIterator.next
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.text.RuleBasedCollator.data, com.ibm.icu.impl.coll.CollationData.base, com.ibm.icu.text.UnicodeSetIterator.codepoint, com.ibm.icu.text.UnicodeSetIterator.IS_STRING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compare(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.doCompare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int compareNFDIter(com.ibm.icu.impl.Normalizer2Impl arg0, com.ibm.icu.text.RuleBasedCollator$NFDIterator arg1, com.ibm.icu.text.RuleBasedCollator$NFDIterator arg2) {
        // Байткод инструкций: 68
        // Числовые константы: 65534, 65534
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator$NFDIterator.nextCodePoint, com.ibm.icu.text.RuleBasedCollator$NFDIterator.nextDecomposedCodePoint и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int doCompare(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 272
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.impl.coll.CollationSettings.isNumeric, com.ibm.icu.impl.coll.CollationData.isUnsafeBackward и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.text.RuleBasedCollator.data, com.ibm.icu.impl.coll.CollationSettings.fastLatinOptions, com.ibm.icu.impl.coll.CollationData.fastLatinTable, com.ibm.icu.impl.coll.CollationSettings.fastLatinPrimaries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    RuleBasedCollator(com.ibm.icu.impl.coll.CollationTailoring arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.text.Collator.<init>, com.ibm.icu.impl.coll.SharedObject$Reference.clone
        // Доступ к полям: com.ibm.icu.impl.coll.CollationTailoring.data, com.ibm.icu.text.RuleBasedCollator.data, com.ibm.icu.impl.coll.CollationTailoring.settings, com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.text.RuleBasedCollator.tailoring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void adoptTailoring(com.ibm.icu.impl.coll.CollationTailoring arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.SharedObject$Reference.clone
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.$assertionsDisabled, com.ibm.icu.text.RuleBasedCollator.settings, com.ibm.icu.text.RuleBasedCollator.data, com.ibm.icu.text.RuleBasedCollator.tailoring, com.ibm.icu.impl.coll.CollationTailoring.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean isUnsafe(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject$Reference.readOnly, com.ibm.icu.impl.coll.CollationSettings.isNumeric, com.ibm.icu.impl.coll.CollationData.isUnsafeBackward
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.data, com.ibm.icu.text.RuleBasedCollator.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.util.VersionInfo getVersion() {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.util.VersionInfo.getMajor, com.ibm.icu.util.VersionInfo.getInstance
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.tailoring, com.ibm.icu.impl.coll.CollationTailoring.version, com.ibm.icu.util.VersionInfo.UCOL_RUNTIME_VERSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.VersionInfo getUCAVersion() {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.getVersion, com.ibm.icu.util.VersionInfo.getMinor, com.ibm.icu.util.VersionInfo.getMilli, com.ibm.icu.util.VersionInfo.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final com.ibm.icu.text.RuleBasedCollator$CollationBuffer getCollationBuffer() {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.isFrozen, java.util.concurrent.locks.Lock.lock, com.ibm.icu.text.RuleBasedCollator$CollationBuffer.<init>
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.frozenLock, com.ibm.icu.text.RuleBasedCollator.collationBuffer, com.ibm.icu.text.RuleBasedCollator.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void releaseCollationBuffer(com.ibm.icu.text.RuleBasedCollator$CollationBuffer arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.isFrozen, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.frozenLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.ULocale getLocale(com.ibm.icu.util.ULocale$Type arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "unknown ULocale.Type "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale.ACTUAL_LOCALE, com.ibm.icu.text.RuleBasedCollator.actualLocaleIsSameAsValid, com.ibm.icu.text.RuleBasedCollator.validLocale, com.ibm.icu.text.RuleBasedCollator.tailoring, com.ibm.icu.impl.coll.CollationTailoring.actualLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setLocale(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.AssertionError.<init>, java.util.Objects.equals и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator.$assertionsDisabled, com.ibm.icu.text.RuleBasedCollator.tailoring, com.ibm.icu.impl.coll.CollationTailoring.actualLocale, com.ibm.icu.text.RuleBasedCollator.actualLocaleIsSameAsValid, com.ibm.icu.text.RuleBasedCollator.validLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.Collator cloneAsThawed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.Collator setMaxVariable(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.setMaxVariable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object cloneAsThawed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object freeze() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
