package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/PluralRules.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PluralRules implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    static final com.ibm.icu.text.UnicodeSet ALLOWED_ID;
    public static final java.lang.String CATEGORY_SEPARATOR = ";  ";
    public static final java.lang.String KEYWORD_RULE_SEPARATOR = ": ";
    private static final long serialVersionUID = 1;
    private final com.ibm.icu.text.PluralRules$RuleList rules;
    private final transient java.util.Set keywords;
    public static final java.lang.String KEYWORD_ZERO = "zero";
    public static final java.lang.String KEYWORD_ONE = "one";
    public static final java.lang.String KEYWORD_TWO = "two";
    public static final java.lang.String KEYWORD_FEW = "few";
    public static final java.lang.String KEYWORD_MANY = "many";
    public static final java.lang.String KEYWORD_OTHER = "other";
    public static final double NO_UNIQUE_VALUE = -0.00123456777;
    private static final com.ibm.icu.text.PluralRules$Constraint NO_CONSTRAINT;
    private static final com.ibm.icu.text.PluralRules$Rule DEFAULT_RULE;
    public static final com.ibm.icu.text.PluralRules DEFAULT;
    static final java.util.regex.Pattern AT_SEPARATED;
    static final java.util.regex.Pattern OR_SEPARATED;
    static final java.util.regex.Pattern AND_SEPARATED;
    static final java.util.regex.Pattern COMMA_SEPARATED;
    static final java.util.regex.Pattern DOTDOT_SEPARATED;
    static final java.util.regex.Pattern TILDE_SEPARATED;
    static final java.util.regex.Pattern SEMI_SEPARATED;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.text.PluralRules parseDescription(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.String.trim, java.lang.String.length, com.ibm.icu.text.PluralRules.parseRuleChain, com.ibm.icu.text.PluralRules.<init>
        // Доступ к полям: com.ibm.icu.text.PluralRules.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.PluralRules createRules(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.PluralRules.parseDescription
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.PluralRules$Constraint parseConstraint(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 485
        // Строковые константы: "mod", "%", "not" и еще 17
        // Числовые константы: 9.223372036854776E18, -9.223372036854776E18
        // Вызовы методов: java.util.regex.Pattern.split, java.lang.String.trim, com.ibm.icu.text.PluralRules$SimpleTokenizer.split, com.ibm.icu.text.PluralRules$FixedDecimal.getOperand, com.ibm.icu.text.PluralRules.unexpected и другие...
        // Доступ к полям: com.ibm.icu.text.PluralRules.OR_SEPARATED, com.ibm.icu.text.PluralRules.AND_SEPARATED, com.ibm.icu.text.PluralRules.NO_CONSTRAINT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.text.ParseException unexpected(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "unexpected token '", "' in '", "'"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.text.ParseException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String nextToken(java.lang.String[] arg0, int arg1, java.lang.String arg2) throws java.text.ParseException {
        // Байткод инструкций: 24
        // Строковые константы: "missing token at end of '", "'"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.text.ParseException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.PluralRules$Rule parseRule(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 191
        // Строковые константы: "missing ':' in rule descriptio...", "'", "keyword '" и еще 6
        // Вызовы методов: java.lang.String.length, java.lang.String.toLowerCase, java.lang.String.indexOf, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.text.PluralRules.DEFAULT_RULE, java.util.Locale.ENGLISH, com.ibm.icu.text.PluralRules.AT_SEPARATED, com.ibm.icu.text.PluralRules$FixedDecimalSamples.sampleType, com.ibm.icu.text.PluralRules$SampleType.DECIMAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.PluralRules$RuleList parseRuleChain(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 65
        // Строковые константы: ";"
        // Вызовы методов: com.ibm.icu.text.PluralRules$RuleList.<init>, java.lang.String.endsWith, java.lang.String.length, java.lang.String.substring, java.util.regex.Pattern.split и другие...
        // Доступ к полям: com.ibm.icu.text.PluralRules.SEMI_SEPARATED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void addRange(java.lang.StringBuilder arg0, double arg1, double arg2, boolean arg3) {
        // Байткод инструкций: 35
        // Строковые константы: ",", ".."
        // Вызовы методов: java.lang.StringBuilder.append, com.ibm.icu.text.PluralRules.format, java.lang.StringBuilder.<init>, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String format(double arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean addConditional(java.util.Set arg0, java.util.Set arg1, double arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.text.PluralRules$FixedDecimal.<init>, java.util.Set.contains, java.util.Set.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.ibm.icu.text.PluralRules forLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.PluralRules$Factory.getDefaultFactory, com.ibm.icu.impl.PluralRulesLoader.forLocale
        // Доступ к полям: com.ibm.icu.text.PluralRules$PluralType.CARDINAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.PluralRules forLocale(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.PluralRules.forLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.PluralRules forLocale(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.PluralRules$PluralType arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.PluralRules$Factory.getDefaultFactory, com.ibm.icu.impl.PluralRulesLoader.forLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.PluralRules forLocale(java.util.Locale arg0, com.ibm.icu.text.PluralRules$PluralType arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.PluralRules.forLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isValidKeyword(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.containsAll
        // Доступ к полям: com.ibm.icu.text.PluralRules.ALLOWED_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private PluralRules(com.ibm.icu.text.PluralRules$RuleList arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.PluralRules$RuleList.getKeywords, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.ibm.icu.text.PluralRules.rules, com.ibm.icu.text.PluralRules.keywords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.ibm.icu.text.PluralRules.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String select(double arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.PluralRules$FixedDecimal.<init>, com.ibm.icu.text.PluralRules$RuleList.select
        // Доступ к полям: com.ibm.icu.text.PluralRules.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String select(com.ibm.icu.number.FormattedNumber arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.number.FormattedNumber.getFixedDecimal, com.ibm.icu.text.PluralRules$RuleList.select
        // Доступ к полям: com.ibm.icu.text.PluralRules.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String select(double arg0, int arg1, long arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.PluralRules$FixedDecimal.<init>, com.ibm.icu.text.PluralRules$RuleList.select
        // Доступ к полям: com.ibm.icu.text.PluralRules.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String select(com.ibm.icu.text.PluralRules$IFixedDecimal arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.PluralRules$RuleList.select
        // Доступ к полям: com.ibm.icu.text.PluralRules.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean matches(com.ibm.icu.text.PluralRules$FixedDecimal arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.PluralRules$RuleList.select
        // Доступ к полям: com.ibm.icu.text.PluralRules.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set getKeywords() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralRules.keywords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getUniqueKeywordValue(java.lang.String arg0) {
        // Байткод инструкций: 19
        // Числовые константы: -0.00123456777
        // Вызовы методов: com.ibm.icu.text.PluralRules.getAllKeywordValues, java.util.Collection.size, java.util.Collection.iterator, java.util.Iterator.next, java.lang.Double.doubleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.util.Collection getAllKeywordValues(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.PluralRules.getAllKeywordValues
        // Доступ к полям: com.ibm.icu.text.PluralRules$SampleType.INTEGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getAllKeywordValues(java.lang.String arg0, com.ibm.icu.text.PluralRules$SampleType arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.text.PluralRules.isLimited, com.ibm.icu.text.PluralRules.getSamples, java.util.Collections.unmodifiableCollection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getSamples(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.PluralRules.getSamples
        // Доступ к полям: com.ibm.icu.text.PluralRules$SampleType.INTEGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getSamples(java.lang.String arg0, com.ibm.icu.text.PluralRules$SampleType arg1) {
        // Байткод инструкций: 128
        // Числовые константы: 2147483647, 1000000, 10.0, 1000000.0
        // Вызовы методов: java.util.Set.contains, java.util.TreeSet.<init>, com.ibm.icu.text.PluralRules$RuleList.access$200, com.ibm.icu.text.PluralRules$RuleList.getDecimalSamples, java.util.Collections.unmodifiableSet и другие...
        // Доступ к полям: com.ibm.icu.text.PluralRules.keywords, com.ibm.icu.text.PluralRules.rules, com.ibm.icu.text.PluralRules$2.$SwitchMap$com$ibm$icu$text$PluralRules$SampleType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean addSample(java.lang.String arg0, java.lang.Number arg1, int arg2, java.util.Set arg3) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.text.PluralRules.select, java.lang.Number.doubleValue, java.lang.String.equals, java.lang.Double.valueOf, java.util.Set.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.text.PluralRules$FixedDecimalSamples getDecimalSamples(java.lang.String arg0, com.ibm.icu.text.PluralRules$SampleType arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.PluralRules$RuleList.getDecimalSamples
        // Доступ к полям: com.ibm.icu.text.PluralRules.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.ULocale[] getAvailableULocales() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.PluralRules$Factory.getDefaultFactory, com.ibm.icu.impl.PluralRulesLoader.getAvailableULocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.ULocale getFunctionalEquivalent(com.ibm.icu.util.ULocale arg0, boolean[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.PluralRules$Factory.getDefaultFactory, com.ibm.icu.impl.PluralRulesLoader.getFunctionalEquivalent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.PluralRules$RuleList.toString
        // Доступ к полям: com.ibm.icu.text.PluralRules.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.PluralRules.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(com.ibm.icu.text.PluralRules arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.PluralRules.toString, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.text.PluralRules$KeywordStatus getKeywordStatus(java.lang.String arg0, int arg1, java.util.Set arg2, com.ibm.icu.util.Output arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.PluralRules.getKeywordStatus
        // Доступ к полям: com.ibm.icu.text.PluralRules$SampleType.INTEGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.PluralRules$KeywordStatus getKeywordStatus(java.lang.String arg0, int arg1, java.util.Set arg2, com.ibm.icu.util.Output arg3, com.ibm.icu.text.PluralRules$SampleType arg4) {
        // Байткод инструкций: 110
        // Вызовы методов: java.util.Set.contains, com.ibm.icu.text.PluralRules.isLimited, com.ibm.icu.text.PluralRules.getSamples, java.util.Collection.size, java.util.Collections.emptySet и другие...
        // Доступ к полям: com.ibm.icu.util.Output.value, com.ibm.icu.text.PluralRules.keywords, com.ibm.icu.text.PluralRules$KeywordStatus.INVALID, com.ibm.icu.text.PluralRules$KeywordStatus.UNBOUNDED, com.ibm.icu.text.PluralRules$KeywordStatus.UNIQUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getRules(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.PluralRules$RuleList.getRules
        // Доступ к полям: com.ibm.icu.text.PluralRules.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.NotSerializableException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.NotSerializableException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object writeReplace() throws java.io.ObjectStreamException {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.PluralRules.toString, com.ibm.icu.text.PluralRulesSerialProxy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(com.ibm.icu.text.PluralRules arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.PluralRules.toString, java.lang.String.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Boolean isLimited(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.PluralRules$RuleList.isLimited, java.lang.Boolean.valueOf
        // Доступ к полям: com.ibm.icu.text.PluralRules.rules, com.ibm.icu.text.PluralRules$SampleType.INTEGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isLimited(java.lang.String arg0, com.ibm.icu.text.PluralRules$SampleType arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.PluralRules$RuleList.isLimited
        // Доступ к полям: com.ibm.icu.text.PluralRules.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeLimited(java.lang.String arg0, com.ibm.icu.text.PluralRules$SampleType arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.PluralRules$RuleList.computeLimited
        // Доступ к полям: com.ibm.icu.text.PluralRules.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void access$500(java.lang.StringBuilder arg0, double arg1, double arg2, boolean arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.PluralRules.addRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.ibm.icu.text.PluralRules$Rule access$600(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.PluralRules.parseRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
