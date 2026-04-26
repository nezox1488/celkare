package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/Collator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class Collator implements java.util.Comparator, com.ibm.icu.util.Freezable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    public static final int PRIMARY = 0;
    public static final int SECONDARY = 1;
    public static final int TERTIARY = 2;
    public static final int QUATERNARY = 3;
    public static final int IDENTICAL = 15;
    public static final int FULL_DECOMPOSITION = 15;
    public static final int NO_DECOMPOSITION = 16;
    public static final int CANONICAL_DECOMPOSITION = 17;
    private static com.ibm.icu.text.Collator$ServiceShim shim;
    private static final java.lang.String[] KEYWORDS;
    private static final java.lang.String RESOURCE = "collations";
    private static final java.lang.String BASE = "com/ibm/icu/impl/data/icudt66b/coll";
    private static final boolean DEBUG;

    // ========== МЕТОДЫ ==========

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void checkNotFrozen() {
        // Байткод инструкций: 10
        // Строковые константы: "Attempt to modify frozen Colla..."
        // Вызовы методов: com.ibm.icu.text.Collator.isFrozen, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setStrength(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.Collator.checkNotFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.Collator setStrength2(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Collator.setStrength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDecomposition(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.Collator.checkNotFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setReorderCodes(int[] arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Needs to be implemented by the..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static final com.ibm.icu.text.Collator getInstance() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.Collator.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.Collator$ServiceShim getShim() {
        // Байткод инструкций: 31
        // Строковые константы: "com.ibm.icu.text.CollatorServi..."
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.newInstance, java.lang.Exception.printStackTrace, com.ibm.icu.util.ICUException.<init>
        // Доступ к полям: com.ibm.icu.text.Collator.shim, com.ibm.icu.text.Collator.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final boolean getYesOrNo(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 30
        // Строковые константы: "yes", "no", "illegal locale keyword=value: " и еще 1
        // Вызовы методов: com.ibm.icu.text.Collator$ASCII.equalIgnoreCase, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static final int getIntValue(java.lang.String arg0, java.lang.String arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 35
        // Строковые константы: "illegal locale keyword=value: ", "="
        // Вызовы методов: com.ibm.icu.text.Collator$ASCII.equalIgnoreCase, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int getReorderCode(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "space", "punct", "symbol" и еще 2
        // Вызовы методов: com.ibm.icu.text.Collator.getIntValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void setAttributesFromKeywords(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.Collator arg1, com.ibm.icu.text.RuleBasedCollator arg2) {
        // Байткод инструкций: 359
        // Строковые константы: "colHiraganaQuaternary", "locale keyword kh/colHiraganaQ...", "variableTop" и еще 36
        // Вызовы методов: com.ibm.icu.util.ULocale.getKeywordValue, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.text.Collator.getIntValue, com.ibm.icu.text.Collator.setStrength, com.ibm.icu.text.Collator.getYesOrNo и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static final com.ibm.icu.text.Collator getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.Collator.getShim, com.ibm.icu.text.Collator$ServiceShim.getInstance, com.ibm.icu.util.ULocale.getName, com.ibm.icu.util.ULocale.getBaseName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.Collator getInstance(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.Collator.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.lang.Object registerInstance(com.ibm.icu.text.Collator arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Collator.getShim, com.ibm.icu.text.Collator$ServiceShim.registerInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.lang.Object registerFactory(com.ibm.icu.text.Collator$CollatorFactory arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.Collator.getShim, com.ibm.icu.text.Collator$ServiceShim.registerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final boolean unregister(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.Collator$ServiceShim.unregister
        // Доступ к полям: com.ibm.icu.text.Collator.shim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.util.Locale[] getAvailableLocales() {
        // Байткод инструкций: 10
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b..."
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailableLocales, com.ibm.icu.text.Collator$ServiceShim.getAvailableLocales
        // Доступ к полям: com.ibm.icu.text.Collator.shim, com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.util.ULocale[] getAvailableULocales() {
        // Байткод инструкций: 10
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b..."
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getAvailableULocales, com.ibm.icu.text.Collator$ServiceShim.getAvailableULocales
        // Доступ к полям: com.ibm.icu.text.Collator.shim, com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.lang.String[] getKeywords() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.text.Collator.KEYWORDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.lang.String[] getKeywordValues(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "Invalid keyword: ", "com/ibm/icu/impl/data/icudt66b...", "collations"
        // Вызовы методов: java.lang.String.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.Collator.KEYWORDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.lang.String[] getKeywordValuesForLocale(java.lang.String arg0, com.ibm.icu.util.ULocale arg1, boolean arg2) {
        // Байткод инструкций: 23
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b...", "collations"
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.text.Collator$KeywordsSink.<init>, com.ibm.icu.impl.ICUResourceBundle.getAllItemsWithFallback, java.util.LinkedList.size, java.util.LinkedList.toArray
        // Доступ к полям: com.ibm.icu.text.Collator$KeywordsSink.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.util.ULocale getFunctionalEquivalent(java.lang.String arg0, com.ibm.icu.util.ULocale arg1, boolean[] arg2) {
        // Байткод инструкций: 9
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b...", "collations"
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getFunctionalEquivalent
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.util.ULocale getFunctionalEquivalent(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Collator.getFunctionalEquivalent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayName(java.util.Locale arg0, java.util.Locale arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.Collator.getShim, com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.Collator$ServiceShim.getDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayName(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Collator.getShim, com.ibm.icu.text.Collator$ServiceShim.getDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayName(java.util.Locale arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.Collator.getShim, com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.Collator$ServiceShim.getDisplayName
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayName(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.Collator.getShim, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.Collator$ServiceShim.getDisplayName
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getStrength() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getDecomposition() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.Collator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.text.UnicodeSet getTailoredSet() {
        // Байткод инструкций: 6
        // Числовые константы: 1114111
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract int compare(java.lang.String arg0, java.lang.String arg1);

    public int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.Collator.doCompare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int doCompare(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, com.ibm.icu.text.Collator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract com.ibm.icu.text.CollationKey getCollationKey(java.lang.String arg0);

    public abstract com.ibm.icu.text.RawCollationKey getRawCollationKey(java.lang.String arg0, com.ibm.icu.text.RawCollationKey arg1);

    public com.ibm.icu.text.Collator setMaxVariable(int arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Needs to be implemented by the..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMaxVariable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract int setVariableTop(java.lang.String arg0);

    public abstract int getVariableTop();

    public abstract void setVariableTop(int arg0);

    public abstract com.ibm.icu.util.VersionInfo getVersion();

    public abstract com.ibm.icu.util.VersionInfo getUCAVersion();

    public int[] getReorderCodes() {
        // Байткод инструкций: 5
        // Строковые константы: "Needs to be implemented by the..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] getEquivalentReorderCodes(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRoot.getData, com.ibm.icu.impl.coll.CollationData.getEquivalentScripts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isFrozen() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.text.Collator freeze() {
        // Байткод инструкций: 5
        // Строковые константы: "Needs to be implemented by the..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.Collator cloneAsThawed() {
        // Байткод инструкций: 5
        // Строковые константы: "Needs to be implemented by the..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected Collator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.ULocale getLocale(com.ibm.icu.util.ULocale$Type arg0) {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.util.ULocale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setLocale(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object cloneAsThawed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.Collator.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object freeze() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.Collator.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
