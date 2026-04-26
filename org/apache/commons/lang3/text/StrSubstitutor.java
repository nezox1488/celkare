package org.apache.commons.lang3.text;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/text/StrSubstitutor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class StrSubstitutor {

    // ========== ПОЛЯ ==========
    public static final char DEFAULT_ESCAPE = 36;
    public static final org.apache.commons.lang3.text.StrMatcher DEFAULT_PREFIX;
    public static final org.apache.commons.lang3.text.StrMatcher DEFAULT_SUFFIX;
    public static final org.apache.commons.lang3.text.StrMatcher DEFAULT_VALUE_DELIMITER;
    private char escapeChar;
    private org.apache.commons.lang3.text.StrMatcher prefixMatcher;
    private org.apache.commons.lang3.text.StrMatcher suffixMatcher;
    private org.apache.commons.lang3.text.StrMatcher valueDelimiterMatcher;
    private org.apache.commons.lang3.text.StrLookup variableResolver;
    private boolean enableSubstitutionInVariables;
    private boolean preserveEscapes;

    // ========== МЕТОДЫ ==========

    public static java.lang.String replace(java.lang.Object arg0, java.util.Map arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.text.StrSubstitutor.<init>, org.apache.commons.lang3.text.StrSubstitutor.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String replace(java.lang.Object arg0, java.util.Map arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.text.StrSubstitutor.<init>, org.apache.commons.lang3.text.StrSubstitutor.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String replace(java.lang.Object arg0, java.util.Properties arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.toString, java.util.HashMap.<init>, java.util.Properties.propertyNames, java.util.Enumeration.hasMoreElements, java.util.Enumeration.nextElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String replaceSystemProperties(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.text.StrLookup.systemPropertiesLookup, org.apache.commons.lang3.text.StrSubstitutor.<init>, org.apache.commons.lang3.text.StrSubstitutor.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public StrSubstitutor() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.text.StrSubstitutor.<init>
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.DEFAULT_PREFIX, org.apache.commons.lang3.text.StrSubstitutor.DEFAULT_SUFFIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrSubstitutor(java.util.Map arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.text.StrLookup.mapLookup, org.apache.commons.lang3.text.StrSubstitutor.<init>
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.DEFAULT_PREFIX, org.apache.commons.lang3.text.StrSubstitutor.DEFAULT_SUFFIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrSubstitutor(java.util.Map arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.text.StrLookup.mapLookup, org.apache.commons.lang3.text.StrSubstitutor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrSubstitutor(java.util.Map arg0, java.lang.String arg1, java.lang.String arg2, char arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.text.StrLookup.mapLookup, org.apache.commons.lang3.text.StrSubstitutor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrSubstitutor(java.util.Map arg0, java.lang.String arg1, java.lang.String arg2, char arg3, java.lang.String arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.text.StrLookup.mapLookup, org.apache.commons.lang3.text.StrSubstitutor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrSubstitutor(org.apache.commons.lang3.text.StrLookup arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.text.StrSubstitutor.<init>
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.DEFAULT_PREFIX, org.apache.commons.lang3.text.StrSubstitutor.DEFAULT_SUFFIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrSubstitutor(org.apache.commons.lang3.text.StrLookup arg0, java.lang.String arg1, java.lang.String arg2, char arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.lang3.text.StrSubstitutor.setVariableResolver, org.apache.commons.lang3.text.StrSubstitutor.setVariablePrefix, org.apache.commons.lang3.text.StrSubstitutor.setVariableSuffix, org.apache.commons.lang3.text.StrSubstitutor.setEscapeChar
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.preserveEscapes, org.apache.commons.lang3.text.StrSubstitutor.DEFAULT_VALUE_DELIMITER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrSubstitutor(org.apache.commons.lang3.text.StrLookup arg0, java.lang.String arg1, java.lang.String arg2, char arg3, java.lang.String arg4) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.lang3.text.StrSubstitutor.setVariableResolver, org.apache.commons.lang3.text.StrSubstitutor.setVariablePrefix, org.apache.commons.lang3.text.StrSubstitutor.setVariableSuffix, org.apache.commons.lang3.text.StrSubstitutor.setEscapeChar
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.preserveEscapes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrSubstitutor(org.apache.commons.lang3.text.StrLookup arg0, org.apache.commons.lang3.text.StrMatcher arg1, org.apache.commons.lang3.text.StrMatcher arg2, char arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.text.StrSubstitutor.<init>
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.DEFAULT_VALUE_DELIMITER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrSubstitutor(org.apache.commons.lang3.text.StrLookup arg0, org.apache.commons.lang3.text.StrMatcher arg1, org.apache.commons.lang3.text.StrMatcher arg2, char arg3, org.apache.commons.lang3.text.StrMatcher arg4) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.lang3.text.StrSubstitutor.setVariableResolver, org.apache.commons.lang3.text.StrSubstitutor.setVariablePrefixMatcher, org.apache.commons.lang3.text.StrSubstitutor.setVariableSuffixMatcher, org.apache.commons.lang3.text.StrSubstitutor.setEscapeChar
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.preserveEscapes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String replace(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.<init>, java.lang.String.length, org.apache.commons.lang3.text.StrSubstitutor.substitute, org.apache.commons.lang3.text.StrBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.<init>, org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrSubstitutor.substitute, java.lang.String.substring, org.apache.commons.lang3.text.StrBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(char[] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.<init>, org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrSubstitutor.substitute, org.apache.commons.lang3.text.StrBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.<init>, org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrSubstitutor.substitute, org.apache.commons.lang3.text.StrBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(java.lang.StringBuffer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.StringBuffer.length, org.apache.commons.lang3.text.StrBuilder.<init>, org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.length, org.apache.commons.lang3.text.StrSubstitutor.substitute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(java.lang.StringBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.<init>, org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrSubstitutor.substitute, org.apache.commons.lang3.text.StrBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(java.lang.CharSequence arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.CharSequence.length, org.apache.commons.lang3.text.StrSubstitutor.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.<init>, org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrSubstitutor.substitute, org.apache.commons.lang3.text.StrBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(org.apache.commons.lang3.text.StrBuilder arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.length, org.apache.commons.lang3.text.StrBuilder.<init>, org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrSubstitutor.substitute, org.apache.commons.lang3.text.StrBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(org.apache.commons.lang3.text.StrBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.<init>, org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrSubstitutor.substitute, org.apache.commons.lang3.text.StrBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.<init>, org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrBuilder.length, org.apache.commons.lang3.text.StrSubstitutor.substitute, org.apache.commons.lang3.text.StrBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replaceIn(java.lang.StringBuffer arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.StringBuffer.length, org.apache.commons.lang3.text.StrSubstitutor.replaceIn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replaceIn(java.lang.StringBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.<init>, org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrSubstitutor.substitute, org.apache.commons.lang3.text.StrBuilder.toString, java.lang.StringBuffer.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replaceIn(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.StringBuilder.length, org.apache.commons.lang3.text.StrSubstitutor.replaceIn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replaceIn(java.lang.StringBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.<init>, org.apache.commons.lang3.text.StrBuilder.append, org.apache.commons.lang3.text.StrSubstitutor.substitute, org.apache.commons.lang3.text.StrBuilder.toString, java.lang.StringBuilder.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replaceIn(org.apache.commons.lang3.text.StrBuilder arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.lang3.text.StrBuilder.length, org.apache.commons.lang3.text.StrSubstitutor.substitute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replaceIn(org.apache.commons.lang3.text.StrBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.lang3.text.StrSubstitutor.substitute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean substitute(org.apache.commons.lang3.text.StrBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.lang3.text.StrSubstitutor.substitute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int substitute(org.apache.commons.lang3.text.StrBuilder arg0, int arg1, int arg2, java.util.List arg3) {
        // Байткод инструкций: 330
        // Вызовы методов: org.apache.commons.lang3.text.StrSubstitutor.getVariablePrefixMatcher, org.apache.commons.lang3.text.StrSubstitutor.getVariableSuffixMatcher, org.apache.commons.lang3.text.StrSubstitutor.getEscapeChar, org.apache.commons.lang3.text.StrSubstitutor.getValueDelimiterMatcher, org.apache.commons.lang3.text.StrSubstitutor.isEnableSubstitutionInVariables и другие...
        // Доступ к полям: org.apache.commons.lang3.text.StrBuilder.buffer, org.apache.commons.lang3.text.StrSubstitutor.preserveEscapes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void checkCyclicSubstitution(java.lang.String arg0, java.util.List arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Infinite loop in property inte...", ": ", "->"
        // Вызовы методов: java.util.List.contains, org.apache.commons.lang3.text.StrBuilder.<init>, org.apache.commons.lang3.text.StrBuilder.append, java.util.List.remove, org.apache.commons.lang3.text.StrBuilder.appendWithSeparators
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String resolveVariable(java.lang.String arg0, org.apache.commons.lang3.text.StrBuilder arg1, int arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.lang3.text.StrSubstitutor.getVariableResolver, org.apache.commons.lang3.text.StrLookup.lookup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char getEscapeChar() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.escapeChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void setEscapeChar(char arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.escapeChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.lang3.text.StrMatcher getVariablePrefixMatcher() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.prefixMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrSubstitutor setVariablePrefixMatcher(org.apache.commons.lang3.text.StrMatcher arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Variable prefix matcher must n..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.prefixMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrSubstitutor setVariablePrefix(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrMatcher.charMatcher, org.apache.commons.lang3.text.StrSubstitutor.setVariablePrefixMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrSubstitutor setVariablePrefix(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Variable prefix must not be nu..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.lang3.text.StrMatcher.stringMatcher, org.apache.commons.lang3.text.StrSubstitutor.setVariablePrefixMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrMatcher getVariableSuffixMatcher() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.suffixMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrSubstitutor setVariableSuffixMatcher(org.apache.commons.lang3.text.StrMatcher arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Variable suffix matcher must n..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.suffixMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrSubstitutor setVariableSuffix(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrMatcher.charMatcher, org.apache.commons.lang3.text.StrSubstitutor.setVariableSuffixMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrSubstitutor setVariableSuffix(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Variable suffix must not be nu..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.lang3.text.StrMatcher.stringMatcher, org.apache.commons.lang3.text.StrSubstitutor.setVariableSuffixMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrMatcher getValueDelimiterMatcher() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.valueDelimiterMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrSubstitutor setValueDelimiterMatcher(org.apache.commons.lang3.text.StrMatcher arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.valueDelimiterMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrSubstitutor setValueDelimiter(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.text.StrMatcher.charMatcher, org.apache.commons.lang3.text.StrSubstitutor.setValueDelimiterMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrSubstitutor setValueDelimiter(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.commons.lang3.StringUtils.isEmpty, org.apache.commons.lang3.text.StrSubstitutor.setValueDelimiterMatcher, org.apache.commons.lang3.text.StrMatcher.stringMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.lang3.text.StrLookup getVariableResolver() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.variableResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setVariableResolver(org.apache.commons.lang3.text.StrLookup arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.variableResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEnableSubstitutionInVariables() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.enableSubstitutionInVariables
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setEnableSubstitutionInVariables(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.enableSubstitutionInVariables
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isPreserveEscapes() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.preserveEscapes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setPreserveEscapes(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.lang3.text.StrSubstitutor.preserveEscapes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
