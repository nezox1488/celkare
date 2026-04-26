package org.apache.logging.log4j.core.lookup;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/lookup/StrSubstitutor.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class StrSubstitutor implements org.apache.logging.log4j.core.config.ConfigurationAware {

    // ========== ПОЛЯ ==========
    public static final char DEFAULT_ESCAPE = 36;
    public static final org.apache.logging.log4j.core.lookup.StrMatcher DEFAULT_PREFIX;
    public static final org.apache.logging.log4j.core.lookup.StrMatcher DEFAULT_SUFFIX;
    public static final org.apache.logging.log4j.core.lookup.StrMatcher DEFAULT_VALUE_DELIMITER;
    private static final int BUF_SIZE = 256;
    private char escapeChar;
    private org.apache.logging.log4j.core.lookup.StrMatcher prefixMatcher;
    private org.apache.logging.log4j.core.lookup.StrMatcher suffixMatcher;
    private org.apache.logging.log4j.core.lookup.StrMatcher valueDelimiterMatcher;
    private org.apache.logging.log4j.core.lookup.StrLookup variableResolver;
    private boolean enableSubstitutionInVariables;
    private org.apache.logging.log4j.core.config.Configuration configuration;

    // ========== МЕТОДЫ ==========

    public StrSubstitutor() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.<init>
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.DEFAULT_PREFIX, org.apache.logging.log4j.core.lookup.StrSubstitutor.DEFAULT_SUFFIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrSubstitutor(java.util.Map arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.lookup.MapLookup.<init>, org.apache.logging.log4j.core.lookup.StrSubstitutor.<init>
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.DEFAULT_PREFIX, org.apache.logging.log4j.core.lookup.StrSubstitutor.DEFAULT_SUFFIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrSubstitutor(java.util.Map arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.lookup.MapLookup.<init>, org.apache.logging.log4j.core.lookup.StrSubstitutor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrSubstitutor(java.util.Map arg0, java.lang.String arg1, java.lang.String arg2, char arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.lookup.MapLookup.<init>, org.apache.logging.log4j.core.lookup.StrSubstitutor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrSubstitutor(java.util.Map arg0, java.lang.String arg1, java.lang.String arg2, char arg3, java.lang.String arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.lookup.MapLookup.<init>, org.apache.logging.log4j.core.lookup.StrSubstitutor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrSubstitutor(java.util.Properties arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.toTypeSafeMap, org.apache.logging.log4j.core.lookup.StrSubstitutor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrSubstitutor(org.apache.logging.log4j.core.lookup.StrLookup arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.<init>
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.DEFAULT_PREFIX, org.apache.logging.log4j.core.lookup.StrSubstitutor.DEFAULT_SUFFIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrSubstitutor(org.apache.logging.log4j.core.lookup.StrLookup arg0, java.lang.String arg1, java.lang.String arg2, char arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.lookup.StrSubstitutor.setVariableResolver, org.apache.logging.log4j.core.lookup.StrSubstitutor.setVariablePrefix, org.apache.logging.log4j.core.lookup.StrSubstitutor.setVariableSuffix, org.apache.logging.log4j.core.lookup.StrSubstitutor.setEscapeChar
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.enableSubstitutionInVariables
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrSubstitutor(org.apache.logging.log4j.core.lookup.StrLookup arg0, java.lang.String arg1, java.lang.String arg2, char arg3, java.lang.String arg4) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.lookup.StrSubstitutor.setVariableResolver, org.apache.logging.log4j.core.lookup.StrSubstitutor.setVariablePrefix, org.apache.logging.log4j.core.lookup.StrSubstitutor.setVariableSuffix, org.apache.logging.log4j.core.lookup.StrSubstitutor.setEscapeChar
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.enableSubstitutionInVariables
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrSubstitutor(org.apache.logging.log4j.core.lookup.StrLookup arg0, org.apache.logging.log4j.core.lookup.StrMatcher arg1, org.apache.logging.log4j.core.lookup.StrMatcher arg2, char arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.<init>
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.DEFAULT_VALUE_DELIMITER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrSubstitutor(org.apache.logging.log4j.core.lookup.StrLookup arg0, org.apache.logging.log4j.core.lookup.StrMatcher arg1, org.apache.logging.log4j.core.lookup.StrMatcher arg2, char arg3, org.apache.logging.log4j.core.lookup.StrMatcher arg4) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.lookup.StrSubstitutor.setVariableResolver, org.apache.logging.log4j.core.lookup.StrSubstitutor.setVariablePrefixMatcher, org.apache.logging.log4j.core.lookup.StrSubstitutor.setVariableSuffixMatcher, org.apache.logging.log4j.core.lookup.StrSubstitutor.setEscapeChar
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.enableSubstitutionInVariables
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String replace(java.lang.Object arg0, java.util.Map arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.<init>, org.apache.logging.log4j.core.lookup.StrSubstitutor.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String replace(java.lang.Object arg0, java.util.Map arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.<init>, org.apache.logging.log4j.core.lookup.StrSubstitutor.replace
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

    private static java.util.Map toTypeSafeMap(java.util.Properties arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Properties.size, java.util.HashMap.<init>, java.util.Properties.stringPropertyNames, java.util.Set.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(org.apache.logging.log4j.core.LogEvent arg0, java.lang.String arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, org.apache.logging.log4j.core.lookup.StrSubstitutor.substitute, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(org.apache.logging.log4j.core.LogEvent arg0, java.lang.String arg1, int arg2, int arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.lookup.StrSubstitutor.substitute, java.lang.String.substring, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(char[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(org.apache.logging.log4j.core.LogEvent arg0, char[] arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.lookup.StrSubstitutor.substitute, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(org.apache.logging.log4j.core.LogEvent arg0, char[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.lookup.StrSubstitutor.substitute, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(java.lang.StringBuffer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuffer arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.StringBuffer.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.length, org.apache.logging.log4j.core.lookup.StrSubstitutor.substitute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(java.lang.StringBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuffer arg1, int arg2, int arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.lookup.StrSubstitutor.substitute, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.lookup.StrSubstitutor.substitute, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(java.lang.StringBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1, int arg2, int arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.lookup.StrSubstitutor.substitute, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replace(org.apache.logging.log4j.core.LogEvent arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.length, org.apache.logging.log4j.core.lookup.StrSubstitutor.substitute, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replaceIn(java.lang.StringBuffer arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.StringBuffer.length, org.apache.logging.log4j.core.lookup.StrSubstitutor.replaceIn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replaceIn(java.lang.StringBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.replaceIn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replaceIn(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuffer arg1, int arg2, int arg3) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.lookup.StrSubstitutor.substitute, java.lang.StringBuilder.toString, java.lang.StringBuffer.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replaceIn(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.replaceIn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replaceIn(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.StringBuilder.length, org.apache.logging.log4j.core.lookup.StrSubstitutor.substitute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replaceIn(java.lang.StringBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.replaceIn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replaceIn(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1, int arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.substitute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean substitute(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.substitute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int substitute(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1, int arg2, int arg3, java.util.List arg4) {
        // Байткод инструкций: 332
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.getVariablePrefixMatcher, org.apache.logging.log4j.core.lookup.StrSubstitutor.getVariableSuffixMatcher, org.apache.logging.log4j.core.lookup.StrSubstitutor.getEscapeChar, org.apache.logging.log4j.core.lookup.StrSubstitutor.getValueDelimiterMatcher, org.apache.logging.log4j.core.lookup.StrSubstitutor.isEnableSubstitutionInVariables и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void checkCyclicSubstitution(java.lang.String arg0, java.util.List arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Infinite loop in property inte...", ": ", "->"
        // Вызовы методов: java.util.List.contains, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.List.remove, org.apache.logging.log4j.core.lookup.StrSubstitutor.appendWithSeparators
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String resolveVariable(org.apache.logging.log4j.core.LogEvent arg0, java.lang.String arg1, java.lang.StringBuilder arg2, int arg3, int arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrSubstitutor.getVariableResolver, org.apache.logging.log4j.core.lookup.StrLookup.lookup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char getEscapeChar() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.escapeChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void setEscapeChar(char arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.escapeChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.lookup.StrMatcher getVariablePrefixMatcher() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.prefixMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.lookup.StrSubstitutor setVariablePrefixMatcher(org.apache.logging.log4j.core.lookup.StrMatcher arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Variable prefix matcher must n..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.prefixMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.lookup.StrSubstitutor setVariablePrefix(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrMatcher.charMatcher, org.apache.logging.log4j.core.lookup.StrSubstitutor.setVariablePrefixMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.lookup.StrSubstitutor setVariablePrefix(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Variable prefix must not be nu..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.logging.log4j.core.lookup.StrMatcher.stringMatcher, org.apache.logging.log4j.core.lookup.StrSubstitutor.setVariablePrefixMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.lookup.StrMatcher getVariableSuffixMatcher() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.suffixMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.lookup.StrSubstitutor setVariableSuffixMatcher(org.apache.logging.log4j.core.lookup.StrMatcher arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Variable suffix matcher must n..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.suffixMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.lookup.StrSubstitutor setVariableSuffix(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrMatcher.charMatcher, org.apache.logging.log4j.core.lookup.StrSubstitutor.setVariableSuffixMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.lookup.StrSubstitutor setVariableSuffix(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Variable suffix must not be nu..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.logging.log4j.core.lookup.StrMatcher.stringMatcher, org.apache.logging.log4j.core.lookup.StrSubstitutor.setVariableSuffixMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.lookup.StrMatcher getValueDelimiterMatcher() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.valueDelimiterMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.lookup.StrSubstitutor setValueDelimiterMatcher(org.apache.logging.log4j.core.lookup.StrMatcher arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.valueDelimiterMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.lookup.StrSubstitutor setValueDelimiter(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.lookup.StrMatcher.charMatcher, org.apache.logging.log4j.core.lookup.StrSubstitutor.setValueDelimiterMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.lookup.StrSubstitutor setValueDelimiter(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isEmpty, org.apache.logging.log4j.core.lookup.StrSubstitutor.setValueDelimiterMatcher, org.apache.logging.log4j.core.lookup.StrMatcher.stringMatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.lookup.StrLookup getVariableResolver() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.variableResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setVariableResolver(org.apache.logging.log4j.core.lookup.StrLookup arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.core.config.ConfigurationAware.setConfiguration
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.configuration, org.apache.logging.log4j.core.lookup.StrSubstitutor.variableResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEnableSubstitutionInVariables() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.enableSubstitutionInVariables
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setEnableSubstitutionInVariables(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.enableSubstitutionInVariables
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private char[] getChars(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.getChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void appendWithSeparators(java.lang.StringBuilder arg0, java.lang.Iterable arg1, java.lang.String arg2) {
        // Байткод инструкций: 32
        // Строковые константы: ""
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: "StrSubstitutor("
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.variableResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setConfiguration(org.apache.logging.log4j.core.config.Configuration arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.config.ConfigurationAware.setConfiguration
        // Доступ к полям: org.apache.logging.log4j.core.lookup.StrSubstitutor.configuration, org.apache.logging.log4j.core.lookup.StrSubstitutor.variableResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
