package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/RuleBasedNumberFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class RuleBasedNumberFormat extends com.ibm.icu.text.NumberFormat {

    // ========== ПОЛЯ ==========
    static final long serialVersionUID = -7664252765575395068;
    public static final int SPELLOUT = 1;
    public static final int ORDINAL = 2;
    public static final int DURATION = 3;
    public static final int NUMBERING_SYSTEM = 4;
    private transient com.ibm.icu.text.NFRuleSet[] ruleSets;
    private transient java.util.Map ruleSetsMap;
    private transient com.ibm.icu.text.NFRuleSet defaultRuleSet;
    private com.ibm.icu.util.ULocale locale;
    private int roundingMode;
    private transient com.ibm.icu.text.RbnfLenientScannerProvider scannerProvider;
    private transient boolean lookedForScanner;
    private transient com.ibm.icu.text.DecimalFormatSymbols decimalFormatSymbols;
    private transient com.ibm.icu.text.DecimalFormat decimalFormat;
    private transient com.ibm.icu.text.NFRule defaultInfinityRule;
    private transient com.ibm.icu.text.NFRule defaultNaNRule;
    private boolean lenientParse;
    private transient java.lang.String lenientParseRules;
    private transient java.lang.String postProcessRules;
    private transient com.ibm.icu.text.RBNFPostProcessor postProcessor;
    private java.util.Map ruleSetDisplayNames;
    private java.lang.String[] publicRuleSetNames;
    private boolean capitalizationInfoIsSet;
    private boolean capitalizationForListOrMenu;
    private boolean capitalizationForStandAlone;
    private transient com.ibm.icu.text.BreakIterator capitalizationBrkIter;
    private static final boolean DEBUG;
    private static final java.lang.String[] rulenames;
    private static final java.lang.String[] locnames;
    private static final com.ibm.icu.math.BigDecimal MAX_VALUE;
    private static final com.ibm.icu.math.BigDecimal MIN_VALUE;

    // ========== МЕТОДЫ ==========

    public RuleBasedNumberFormat(java.lang.String arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: com.ibm.icu.text.NumberFormat.<init>, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.RuleBasedNumberFormat.init и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.ruleSets, com.ibm.icu.text.RuleBasedNumberFormat.ruleSetsMap, com.ibm.icu.text.RuleBasedNumberFormat.defaultRuleSet, com.ibm.icu.text.RuleBasedNumberFormat.locale, com.ibm.icu.text.RuleBasedNumberFormat.roundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RuleBasedNumberFormat(java.lang.String arg0, java.lang.String[][] arg1) {
        // Байткод инструкций: 56
        // Вызовы методов: com.ibm.icu.text.NumberFormat.<init>, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.RuleBasedNumberFormat.init и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.ruleSets, com.ibm.icu.text.RuleBasedNumberFormat.ruleSetsMap, com.ibm.icu.text.RuleBasedNumberFormat.defaultRuleSet, com.ibm.icu.text.RuleBasedNumberFormat.locale, com.ibm.icu.text.RuleBasedNumberFormat.roundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RuleBasedNumberFormat(java.lang.String arg0, java.util.Locale arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.RuleBasedNumberFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RuleBasedNumberFormat(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 56
        // Вызовы методов: com.ibm.icu.text.NumberFormat.<init>, com.ibm.icu.text.RuleBasedNumberFormat.init и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.ruleSets, com.ibm.icu.text.RuleBasedNumberFormat.ruleSetsMap, com.ibm.icu.text.RuleBasedNumberFormat.defaultRuleSet, com.ibm.icu.text.RuleBasedNumberFormat.locale, com.ibm.icu.text.RuleBasedNumberFormat.roundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RuleBasedNumberFormat(java.lang.String arg0, java.lang.String[][] arg1, com.ibm.icu.util.ULocale arg2) {
        // Байткод инструкций: 55
        // Вызовы методов: com.ibm.icu.text.NumberFormat.<init>, com.ibm.icu.text.RuleBasedNumberFormat.init и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.ruleSets, com.ibm.icu.text.RuleBasedNumberFormat.ruleSetsMap, com.ibm.icu.text.RuleBasedNumberFormat.defaultRuleSet, com.ibm.icu.text.RuleBasedNumberFormat.locale, com.ibm.icu.text.RuleBasedNumberFormat.roundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RuleBasedNumberFormat(java.util.Locale arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.RuleBasedNumberFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RuleBasedNumberFormat(com.ibm.icu.util.ULocale arg0, int arg1) {
        // Байткод инструкций: 140
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b...", "RBNFRules/"
        // Вызовы методов: com.ibm.icu.text.NumberFormat.<init>, com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.impl.ICUResourceBundle.getULocale, com.ibm.icu.text.RuleBasedNumberFormat.setLocale, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.ruleSets, com.ibm.icu.text.RuleBasedNumberFormat.ruleSetsMap, com.ibm.icu.text.RuleBasedNumberFormat.defaultRuleSet, com.ibm.icu.text.RuleBasedNumberFormat.locale, com.ibm.icu.text.RuleBasedNumberFormat.roundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RuleBasedNumberFormat(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.RuleBasedNumberFormat.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.NumberFormat.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: com.ibm.icu.util.ULocale.equals, com.ibm.icu.text.NFRuleSet.equals и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.locale, com.ibm.icu.text.RuleBasedNumberFormat.lenientParse, com.ibm.icu.text.RuleBasedNumberFormat.ruleSets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.NumberFormat.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.text.NFRuleSet.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.ruleSets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.RuleBasedNumberFormat.toString, java.io.ObjectOutputStream.writeUTF, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.locale, com.ibm.icu.text.RuleBasedNumberFormat.roundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 68
        // Вызовы методов: java.io.ObjectInputStream.readUTF, java.io.ObjectInputStream.readObject, com.ibm.icu.util.ULocale.getDefault, java.io.ObjectInputStream.readInt, com.ibm.icu.text.RuleBasedNumberFormat.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT, com.ibm.icu.text.RuleBasedNumberFormat.roundingMode, com.ibm.icu.text.RuleBasedNumberFormat.ruleSets, com.ibm.icu.text.RuleBasedNumberFormat.ruleSetsMap, com.ibm.icu.text.RuleBasedNumberFormat.defaultRuleSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[] getRuleSetNames() {
        // Байткод инструкций: 5
        // Вызовы методов: [Ljava.lang.String;.clone
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.publicRuleSetNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.ULocale[] getRuleSetDisplayNameLocales() {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.Map.keySet, java.util.Set.size, java.util.Set.toArray, java.util.Arrays.sort, com.ibm.icu.util.ULocale.<init>
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.ruleSetDisplayNames, java.lang.String.CASE_INSENSITIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String[] getNameListForLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: com.ibm.icu.util.ULocale.getBaseName, com.ibm.icu.util.ULocale.getDefault, java.lang.String.length, java.util.Map.get, com.ibm.icu.util.ULocale.getFallback и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.ruleSetDisplayNames, com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getRuleSetDisplayNames(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.ibm.icu.text.RuleBasedNumberFormat.getNameListForLocale, [Ljava.lang.String;.clone, com.ibm.icu.text.RuleBasedNumberFormat.getRuleSetNames, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getRuleSetDisplayNames() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.RuleBasedNumberFormat.getRuleSetDisplayNames
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getRuleSetDisplayName(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 49
        // Строковые константы: "unrecognized rule set name: "
        // Вызовы методов: java.lang.String.equals, com.ibm.icu.text.RuleBasedNumberFormat.getNameListForLocale, java.lang.String.substring, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.publicRuleSetNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getRuleSetDisplayName(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.RuleBasedNumberFormat.getRuleSetDisplayName
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String format(double arg0, java.lang.String arg1) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 19
        // Строковые константы: "%%", "Can't use internal rule set"
        // Вызовы методов: java.lang.String.startsWith, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.RuleBasedNumberFormat.findRuleSet, com.ibm.icu.text.RuleBasedNumberFormat.format, com.ibm.icu.text.RuleBasedNumberFormat.adjustForContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String format(long arg0, java.lang.String arg1) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 19
        // Строковые константы: "%%", "Can't use internal rule set"
        // Вызовы методов: java.lang.String.startsWith, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.RuleBasedNumberFormat.findRuleSet, com.ibm.icu.text.RuleBasedNumberFormat.format, com.ibm.icu.text.RuleBasedNumberFormat.adjustForContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(double arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.StringBuffer.length, com.ibm.icu.text.RuleBasedNumberFormat.format, com.ibm.icu.text.RuleBasedNumberFormat.adjustForContext, java.lang.StringBuffer.append
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.defaultRuleSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(long arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.StringBuffer.length, com.ibm.icu.text.RuleBasedNumberFormat.format, com.ibm.icu.text.RuleBasedNumberFormat.adjustForContext, java.lang.StringBuffer.append
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.defaultRuleSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(java.math.BigInteger arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.math.BigDecimal.<init>, com.ibm.icu.text.RuleBasedNumberFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(java.math.BigDecimal arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.math.BigDecimal.<init>, com.ibm.icu.text.RuleBasedNumberFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(com.ibm.icu.math.BigDecimal arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: com.ibm.icu.math.BigDecimal.compareTo, com.ibm.icu.text.RuleBasedNumberFormat.getDecimalFormat, com.ibm.icu.text.DecimalFormat.format, com.ibm.icu.math.BigDecimal.scale, com.ibm.icu.math.BigDecimal.longValue
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.MIN_VALUE, com.ibm.icu.text.RuleBasedNumberFormat.MAX_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Number parse(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 88
        // Числовые константы: 1.7976931348623157E308
        // Вызовы методов: java.text.ParsePosition.getIndex, java.lang.String.substring, java.text.ParsePosition.<init>, com.ibm.icu.text.NFRuleSet.isPublic, com.ibm.icu.text.NFRuleSet.isParseable и другие...
        // Доступ к полям: com.ibm.icu.text.NFRule.ZERO, com.ibm.icu.text.RuleBasedNumberFormat.ruleSets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLenientParseMode(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.lenientParse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean lenientParseEnabled() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.lenientParse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setLenientScannerProvider(com.ibm.icu.text.RbnfLenientScannerProvider arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.scannerProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.RbnfLenientScannerProvider getLenientScannerProvider() {
        // Байткод инструкций: 31
        // Строковые константы: "com.ibm.icu.impl.text.RbnfScan..."
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.newInstance, com.ibm.icu.text.RuleBasedNumberFormat.setLenientScannerProvider
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.scannerProvider, com.ibm.icu.text.RuleBasedNumberFormat.lenientParse, com.ibm.icu.text.RuleBasedNumberFormat.lookedForScanner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDefaultRuleSet(java.lang.String arg0) {
        // Байткод инструкций: 104
        // Строковые константы: "%spellout-numbering", "%digits-ordinal", "%duration" и еще 2
        // Вызовы методов: com.ibm.icu.text.RuleBasedNumberFormat.findRuleSet, com.ibm.icu.text.NFRuleSet.getName, java.lang.String.equals, com.ibm.icu.text.NFRuleSet.isPublic, java.lang.String.startsWith и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.publicRuleSetNames, com.ibm.icu.text.RuleBasedNumberFormat.defaultRuleSet, com.ibm.icu.text.RuleBasedNumberFormat.ruleSets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getDefaultRuleSetName() {
        // Байткод инструкций: 14
        // Строковые константы: ""
        // Вызовы методов: com.ibm.icu.text.NFRuleSet.isPublic, com.ibm.icu.text.NFRuleSet.getName
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.defaultRuleSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDecimalFormatSymbols(com.ibm.icu.text.DecimalFormatSymbols arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.clone, com.ibm.icu.text.DecimalFormat.setDecimalFormatSymbols, com.ibm.icu.text.RuleBasedNumberFormat.getDefaultInfinityRule, com.ibm.icu.text.RuleBasedNumberFormat.getDefaultNaNRule, com.ibm.icu.text.NFRuleSet.setDecimalFormatSymbols и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.decimalFormatSymbols, com.ibm.icu.text.RuleBasedNumberFormat.decimalFormat, com.ibm.icu.text.RuleBasedNumberFormat.defaultInfinityRule, com.ibm.icu.text.RuleBasedNumberFormat.defaultNaNRule, com.ibm.icu.text.RuleBasedNumberFormat.ruleSets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContext(com.ibm.icu.text.DisplayContext arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: com.ibm.icu.text.NumberFormat.setContext, com.ibm.icu.text.RuleBasedNumberFormat.initCapitalizationContextInfo, com.ibm.icu.text.BreakIterator.getSentenceInstance
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.capitalizationInfoIsSet, com.ibm.icu.text.DisplayContext.CAPITALIZATION_FOR_UI_LIST_OR_MENU, com.ibm.icu.text.DisplayContext.CAPITALIZATION_FOR_STANDALONE, com.ibm.icu.text.RuleBasedNumberFormat.locale, com.ibm.icu.text.RuleBasedNumberFormat.capitalizationBrkIter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRoundingMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.roundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setRoundingMode(int arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "Invalid rounding mode: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.roundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.ibm.icu.text.NFRuleSet getDefaultRuleSet() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.defaultRuleSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.text.RbnfLenientScanner getLenientScanner() {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.text.RuleBasedNumberFormat.getLenientScannerProvider, com.ibm.icu.text.RbnfLenientScannerProvider.get
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.lenientParse, com.ibm.icu.text.RuleBasedNumberFormat.locale, com.ibm.icu.text.RuleBasedNumberFormat.lenientParseRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.text.DecimalFormatSymbols getDecimalFormatSymbols() {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.<init>
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.decimalFormatSymbols, com.ibm.icu.text.RuleBasedNumberFormat.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.text.DecimalFormat getDecimalFormat() {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.text.RuleBasedNumberFormat.getPattern, com.ibm.icu.text.RuleBasedNumberFormat.getDecimalFormatSymbols, com.ibm.icu.text.DecimalFormat.<init>
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.decimalFormat, com.ibm.icu.text.RuleBasedNumberFormat.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.text.PluralFormat createPluralFormat(com.ibm.icu.text.PluralRules$PluralType arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.RuleBasedNumberFormat.getDecimalFormat, com.ibm.icu.text.PluralFormat.<init>
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.text.NFRule getDefaultInfinityRule() {
        // Байткод инструкций: 23
        // Строковые константы: "Inf: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.text.RuleBasedNumberFormat.getDecimalFormatSymbols, com.ibm.icu.text.DecimalFormatSymbols.getInfinity, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.defaultInfinityRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.text.NFRule getDefaultNaNRule() {
        // Байткод инструкций: 23
        // Строковые константы: "NaN: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.text.RuleBasedNumberFormat.getDecimalFormatSymbols, com.ibm.icu.text.DecimalFormatSymbols.getNaN, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.defaultNaNRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String extractSpecial(java.lang.StringBuilder arg0, java.lang.String arg1) {
        // Байткод инструкций: 65
        // Строковые константы: ";%"
        // Вызовы методов: java.lang.StringBuilder.indexOf, java.lang.StringBuilder.charAt, java.lang.StringBuilder.length, java.lang.String.length, com.ibm.icu.impl.PatternProps.isWhiteSpace и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void init(java.lang.String arg0, java.lang.String[][] arg1) {
        // Байткод инструкций: 308
        // Строковые константы: "%%lenient-parse:", "%%post-process:", ";%" и еще 8
        // Вызовы методов: com.ibm.icu.text.RuleBasedNumberFormat.initLocalizations, com.ibm.icu.text.RuleBasedNumberFormat.stripWhitespace, com.ibm.icu.text.RuleBasedNumberFormat.extractSpecial, java.lang.StringBuilder.indexOf, java.util.HashMap.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.lenientParseRules, com.ibm.icu.text.RuleBasedNumberFormat.postProcessRules, com.ibm.icu.text.RuleBasedNumberFormat.ruleSets, com.ibm.icu.text.RuleBasedNumberFormat.ruleSetsMap, com.ibm.icu.text.RuleBasedNumberFormat.defaultRuleSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initLocalizations(java.lang.String[][] arg0) {
        // Байткод инструкций: 87
        // Строковые константы: "public name length: ", " != localized names[", "] length: "
        // Вызовы методов: [Ljava.lang.String;.clone, java.util.HashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.publicRuleSetNames, com.ibm.icu.text.RuleBasedNumberFormat.ruleSetDisplayNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initCapitalizationContextInfo(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "contextTransforms/number-spell..."
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.impl.ICUResourceBundle.getWithFallback, com.ibm.icu.impl.ICUResourceBundle.getIntVector
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.capitalizationForListOrMenu, com.ibm.icu.text.RuleBasedNumberFormat.capitalizationForStandAlone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.StringBuilder stripWhitespace(java.lang.String arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.PatternProps.isWhiteSpace, java.lang.String.indexOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String format(double arg0, com.ibm.icu.text.NFRuleSet arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.text.RuleBasedNumberFormat.getRoundingMode, java.lang.Double.isNaN, java.lang.Double.isInfinite, java.lang.Double.toString
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.roundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String format(long arg0, com.ibm.icu.text.NFRuleSet arg1) {
        // Байткод инструкций: 31
        // Числовые константы: -9223372036854775808, -9223372036854775808
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.text.RuleBasedNumberFormat.getDecimalFormat, com.ibm.icu.text.DecimalFormat.format, java.lang.StringBuilder.append, com.ibm.icu.text.NFRuleSet.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void postProcess(java.lang.StringBuilder arg0, com.ibm.icu.text.NFRuleSet arg1) {
        // Байткод инструкций: 84
        // Строковые константы: ";", "could not locate ", ", error " и еще 1
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.length, java.lang.String.substring, java.lang.String.trim, java.lang.Class.forName и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.postProcessRules, com.ibm.icu.text.RuleBasedNumberFormat.postProcessor, com.ibm.icu.text.RuleBasedNumberFormat.DEBUG, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String adjustForContext(java.lang.String arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: com.ibm.icu.text.RuleBasedNumberFormat.getContext, java.lang.String.length, java.lang.String.codePointAt, com.ibm.icu.lang.UCharacter.isLowerCase, com.ibm.icu.text.BreakIterator.getSentenceInstance и другие...
        // Доступ к полям: com.ibm.icu.text.DisplayContext$Type.CAPITALIZATION, com.ibm.icu.text.DisplayContext.CAPITALIZATION_NONE, com.ibm.icu.text.DisplayContext.CAPITALIZATION_FOR_BEGINNING_OF_SENTENCE, com.ibm.icu.text.DisplayContext.CAPITALIZATION_FOR_UI_LIST_OR_MENU, com.ibm.icu.text.RuleBasedNumberFormat.capitalizationForListOrMenu
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.text.NFRuleSet findRuleSet(java.lang.String arg0) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 23
        // Строковые константы: "No rule set named "
        // Вызовы методов: java.util.Map.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.RuleBasedNumberFormat.ruleSetsMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
