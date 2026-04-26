package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/MessageFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MessageFormat extends com.ibm.icu.text.UFormat {

    // ========== ПОЛЯ ==========
    static final long serialVersionUID = 7136212545847378652;
    private transient com.ibm.icu.util.ULocale ulocale;
    private transient com.ibm.icu.text.MessagePattern msgPattern;
    private transient java.util.Map cachedFormatters;
    private transient java.util.Set customFormatArgStarts;
    private transient com.ibm.icu.text.DateFormat stockDateFormatter;
    private transient com.ibm.icu.text.NumberFormat stockNumberFormatter;
    private transient com.ibm.icu.text.MessageFormat$PluralSelectorProvider pluralProvider;
    private transient com.ibm.icu.text.MessageFormat$PluralSelectorProvider ordinalProvider;
    private static final java.lang.String[] typeList;
    private static final int TYPE_NUMBER = 0;
    private static final int TYPE_DATE = 1;
    private static final int TYPE_TIME = 2;
    private static final int TYPE_SPELLOUT = 3;
    private static final int TYPE_ORDINAL = 4;
    private static final int TYPE_DURATION = 5;
    private static final java.lang.String[] modifierList;
    private static final int MODIFIER_EMPTY = 0;
    private static final int MODIFIER_CURRENCY = 1;
    private static final int MODIFIER_PERCENT = 2;
    private static final int MODIFIER_INTEGER = 3;
    private static final java.lang.String[] dateModifierList;
    private static final int DATE_MODIFIER_EMPTY = 0;
    private static final int DATE_MODIFIER_SHORT = 1;
    private static final int DATE_MODIFIER_MEDIUM = 2;
    private static final int DATE_MODIFIER_LONG = 3;
    private static final int DATE_MODIFIER_FULL = 4;
    private static final java.util.Locale rootLocale;
    private static final char SINGLE_QUOTE = 39;
    private static final char CURLY_BRACE_LEFT = 123;
    private static final char CURLY_BRACE_RIGHT = 125;
    private static final int STATE_INITIAL = 0;
    private static final int STATE_SINGLE_QUOTE = 1;
    private static final int STATE_IN_QUOTE = 2;
    private static final int STATE_MSG_ELEMENT = 3;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public MessageFormat(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.MessageFormat.applyPattern
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT, com.ibm.icu.text.MessageFormat.ulocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MessageFormat(java.lang.String arg0, java.util.Locale arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.MessageFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MessageFormat(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.UFormat.<init>, com.ibm.icu.text.MessageFormat.applyPattern
        // Доступ к полям: com.ibm.icu.text.MessageFormat.ulocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLocale(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.MessageFormat.setLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.text.MessageFormat.toPattern, com.ibm.icu.text.MessageFormat.applyPattern
        // Доступ к полям: com.ibm.icu.text.MessageFormat.ulocale, com.ibm.icu.text.MessageFormat.stockDateFormatter, com.ibm.icu.text.MessageFormat.stockNumberFormatter, com.ibm.icu.text.MessageFormat.pluralProvider, com.ibm.icu.text.MessageFormat.ordinalProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Locale getLocale() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.toLocale
        // Доступ к полям: com.ibm.icu.text.MessageFormat.ulocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.ULocale getULocale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.MessageFormat.ulocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void applyPattern(java.lang.String arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.text.MessagePattern.<init>, com.ibm.icu.text.MessagePattern.parse, com.ibm.icu.text.MessageFormat.cacheExplicitFormats, com.ibm.icu.text.MessageFormat.resetPattern
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void applyPattern(java.lang.String arg0, com.ibm.icu.text.MessagePattern$ApostropheMode arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.text.MessagePattern.<init>, com.ibm.icu.text.MessagePattern.getApostropheMode, com.ibm.icu.text.MessagePattern.clearPatternAndSetApostropheMode, com.ibm.icu.text.MessageFormat.applyPattern
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.MessagePattern$ApostropheMode getApostropheMode() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.MessagePattern.<init>, com.ibm.icu.text.MessagePattern.getApostropheMode
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toPattern() {
        // Байткод инструкций: 27
        // Строковые константы: "toPattern() is not supported a...", "", ""
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.ibm.icu.text.MessagePattern.getPatternString
        // Доступ к полям: com.ibm.icu.text.MessageFormat.customFormatArgStarts, com.ibm.icu.text.MessageFormat.msgPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int nextTopLevelArgStart(int arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.text.MessagePattern.getLimitPartIndex, com.ibm.icu.text.MessagePattern.getPartType
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern, com.ibm.icu.text.MessagePattern$Part$Type.ARG_START, com.ibm.icu.text.MessagePattern$Part$Type.MSG_LIMIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean argNameMatches(int arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getType, com.ibm.icu.text.MessagePattern.partSubstringMatches, com.ibm.icu.text.MessagePattern$Part.getValue
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern, com.ibm.icu.text.MessagePattern$Part$Type.ARG_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String getArgName(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getType, com.ibm.icu.text.MessagePattern.getSubstring, com.ibm.icu.text.MessagePattern$Part.getValue, java.lang.Integer.toString
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern, com.ibm.icu.text.MessagePattern$Part$Type.ARG_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setFormatsByArgumentIndex(java.text.Format[] arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "This method is not available i..."
        // Вызовы методов: com.ibm.icu.text.MessagePattern.hasNamedArguments, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.MessageFormat.nextTopLevelArgStart, com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getValue
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFormatsByArgumentName(java.util.Map arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.text.MessageFormat.nextTopLevelArgStart, com.ibm.icu.text.MessageFormat.getArgName, java.util.Map.containsKey, java.util.Map.get, com.ibm.icu.text.MessageFormat.setCustomArgStartFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFormats(java.text.Format[] arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.text.MessageFormat.nextTopLevelArgStart, com.ibm.icu.text.MessageFormat.setCustomArgStartFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFormatByArgumentIndex(int arg0, java.text.Format arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "This method is not available i..."
        // Вызовы методов: com.ibm.icu.text.MessagePattern.hasNamedArguments, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.MessageFormat.nextTopLevelArgStart, com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getValue
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFormatByArgumentName(java.lang.String arg0, java.text.Format arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.text.MessagePattern.validateArgumentName, com.ibm.icu.text.MessageFormat.nextTopLevelArgStart, com.ibm.icu.text.MessageFormat.argNameMatches, com.ibm.icu.text.MessageFormat.setCustomArgStartFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFormat(int arg0, java.text.Format arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.text.MessageFormat.nextTopLevelArgStart, com.ibm.icu.text.MessageFormat.setCustomArgStartFormat, java.lang.ArrayIndexOutOfBoundsException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.text.Format[] getFormatsByArgumentIndex() {
        // Байткод инструкций: 68
        // Строковые константы: "This method is not available i..."
        // Вызовы методов: com.ibm.icu.text.MessagePattern.hasNamedArguments, java.lang.IllegalArgumentException.<init>, java.util.ArrayList.<init>, com.ibm.icu.text.MessageFormat.nextTopLevelArgStart, com.ibm.icu.text.MessagePattern.getPart и другие...
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern, com.ibm.icu.text.MessageFormat.cachedFormatters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.text.Format[] getFormats() {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.ArrayList.<init>, com.ibm.icu.text.MessageFormat.nextTopLevelArgStart, java.lang.Integer.valueOf, java.util.Map.get, java.util.ArrayList.add
        // Доступ к полям: com.ibm.icu.text.MessageFormat.cachedFormatters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getArgumentNames() {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.HashSet.<init>, com.ibm.icu.text.MessageFormat.nextTopLevelArgStart, com.ibm.icu.text.MessageFormat.getArgName, java.util.Set.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.text.Format getFormatByArgumentName(java.lang.String arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: com.ibm.icu.text.MessagePattern.validateArgumentName, com.ibm.icu.text.MessageFormat.nextTopLevelArgStart, com.ibm.icu.text.MessageFormat.argNameMatches, java.lang.Integer.valueOf, java.util.Map.get
        // Доступ к полям: com.ibm.icu.text.MessageFormat.cachedFormatters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.StringBuffer format(java.lang.Object[] arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.MessageFormat$AppendableWrapper.<init>, com.ibm.icu.text.MessageFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.StringBuffer format(java.util.Map arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.MessageFormat$AppendableWrapper.<init>, com.ibm.icu.text.MessageFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String format(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.MessageFormat.<init>, com.ibm.icu.text.MessageFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String format(java.lang.String arg0, java.util.Map arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.MessageFormat.<init>, com.ibm.icu.text.MessageFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean usesNamedArguments() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.MessagePattern.hasNamedArguments
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.StringBuffer format(java.lang.Object arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.MessageFormat$AppendableWrapper.<init>, com.ibm.icu.text.MessageFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.text.AttributedCharacterIterator formatToCharacterIterator(java.lang.Object arg0) {
        // Байткод инструкций: 57
        // Строковые константы: "formatToCharacterIterator must..."
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, com.ibm.icu.text.MessageFormat$AppendableWrapper.<init>, com.ibm.icu.text.MessageFormat$AppendableWrapper.useAttributes, com.ibm.icu.text.MessageFormat.format и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] parse(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 61
        // Строковые константы: "This method is not available i..."
        // Вызовы методов: com.ibm.icu.text.MessagePattern.hasNamedArguments, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.MessageFormat.nextTopLevelArgStart, com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getValue и другие...
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map parseToMap(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.HashMap.<init>, java.text.ParsePosition.getIndex, com.ibm.icu.text.MessageFormat.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] parse(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 23
        // Строковые константы: "MessageFormat parse error!"
        // Вызовы методов: java.text.ParsePosition.<init>, com.ibm.icu.text.MessageFormat.parse, java.text.ParsePosition.getIndex, java.text.ParsePosition.getErrorIndex, java.text.ParseException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void parse(int arg0, java.lang.String arg1, java.text.ParsePosition arg2, java.lang.Object[] arg3, java.util.Map arg4) {
        // Байткод инструкций: 356
        // Строковые константы: "Unexpected Part ", " in parsed message.", "{" и еще 3
        // Вызовы методов: com.ibm.icu.text.MessagePattern.getPatternString, com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getLimit, java.text.ParsePosition.getIndex, java.text.ParsePosition.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern, com.ibm.icu.text.MessagePattern$Part$Type.MSG_LIMIT, com.ibm.icu.text.MessagePattern$Part$Type.SKIP_SYNTAX, com.ibm.icu.text.MessagePattern$Part$Type.INSERT_CHAR, com.ibm.icu.text.MessageFormat.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map parseToMap(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 29
        // Строковые константы: "MessageFormat parse error!"
        // Вызовы методов: java.text.ParsePosition.<init>, java.util.HashMap.<init>, com.ibm.icu.text.MessageFormat.parse, java.text.ParsePosition.getIndex, java.text.ParsePosition.getErrorIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object parseObject(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.text.MessagePattern.hasNamedArguments, com.ibm.icu.text.MessageFormat.parse, com.ibm.icu.text.MessageFormat.parseToMap
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 121
        // Вызовы методов: com.ibm.icu.text.UFormat.clone, java.util.HashSet.<init>, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.ibm.icu.text.MessageFormat.customFormatArgStarts, com.ibm.icu.text.MessageFormat.cachedFormatters, com.ibm.icu.text.MessageFormat.msgPattern, com.ibm.icu.text.MessageFormat.stockDateFormatter, com.ibm.icu.text.MessageFormat.stockNumberFormatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals
        // Доступ к полям: com.ibm.icu.text.MessageFormat.ulocale, com.ibm.icu.text.MessageFormat.msgPattern, com.ibm.icu.text.MessageFormat.cachedFormatters, com.ibm.icu.text.MessageFormat.customFormatArgStarts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.MessagePattern.getPatternString, java.lang.String.hashCode
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private com.ibm.icu.text.DateFormat getStockDateFormatter() {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.DateFormat.getDateTimeInstance
        // Доступ к полям: com.ibm.icu.text.MessageFormat.stockDateFormatter, com.ibm.icu.text.MessageFormat.ulocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.text.NumberFormat getStockNumberFormatter() {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.NumberFormat.getInstance
        // Доступ к полям: com.ibm.icu.text.MessageFormat.stockNumberFormatter, com.ibm.icu.text.MessageFormat.ulocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void format(int arg0, com.ibm.icu.text.MessageFormat$PluralSelectorContext arg1, java.lang.Object[] arg2, java.util.Map arg3, com.ibm.icu.text.MessageFormat$AppendableWrapper arg4, java.text.FieldPosition arg5) {
        // Байткод инструкций: 501
        // Строковые константы: "{", "}", "null" и еще 5
        // Вызовы методов: com.ibm.icu.text.MessagePattern.getPatternString, com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getLimit, com.ibm.icu.text.MessagePattern$Part.getType, com.ibm.icu.text.MessagePattern$Part.getIndex и другие...
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern, com.ibm.icu.text.MessagePattern$Part$Type.MSG_LIMIT, com.ibm.icu.text.MessagePattern$Part$Type.REPLACE_NUMBER, com.ibm.icu.text.MessageFormat$PluralSelectorContext.forReplaceNumber, com.ibm.icu.text.MessageFormat$PluralSelectorContext.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void formatComplexSubMessage(int arg0, com.ibm.icu.text.MessageFormat$PluralSelectorContext arg1, java.lang.Object[] arg2, java.util.Map arg3, com.ibm.icu.text.MessageFormat$AppendableWrapper arg4) {
        // Байткод инструкций: 178
        // Строковые константы: ""
        // Вызовы методов: com.ibm.icu.text.MessagePattern.jdkAposMode, com.ibm.icu.text.MessageFormat.format, com.ibm.icu.text.MessagePattern.getPatternString, com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getLimit и другие...
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern, com.ibm.icu.text.MessagePattern$Part$Type.MSG_LIMIT, com.ibm.icu.text.MessagePattern$Part$Type.REPLACE_NUMBER, com.ibm.icu.text.MessagePattern$Part$Type.SKIP_SYNTAX, com.ibm.icu.text.MessageFormat$PluralSelectorContext.forReplaceNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String getLiteralStringUntilNextArgument(int arg0) {
        // Байткод инструкций: 75
        // Строковые константы: "Unexpected Part ", " in parsed message."
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.text.MessagePattern.getPatternString, com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getLimit, com.ibm.icu.text.MessagePattern$Part.getType и другие...
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern, com.ibm.icu.text.MessagePattern$Part$Type.ARG_START, com.ibm.icu.text.MessagePattern$Part$Type.MSG_LIMIT, com.ibm.icu.text.MessageFormat.$assertionsDisabled, com.ibm.icu.text.MessagePattern$Part$Type.SKIP_SYNTAX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.text.FieldPosition updateMetaData(com.ibm.icu.text.MessageFormat$AppendableWrapper arg0, int arg1, java.text.FieldPosition arg2, java.lang.Object arg3) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.text.MessageFormat$AppendableWrapper.access$000, com.ibm.icu.text.MessageFormat$AppendableWrapper.access$500, com.ibm.icu.text.MessageFormat$AttributeAndPosition.<init>, java.util.List.add, java.text.FieldPosition.getFieldAttribute
        // Доступ к полям: com.ibm.icu.text.MessageFormat$Field.ARGUMENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int findChoiceSubMessage(com.ibm.icu.text.MessagePattern arg0, int arg1, double arg2) {
        // Байткод инструкций: 73
        // Вызовы методов: com.ibm.icu.text.MessagePattern.countParts, com.ibm.icu.text.MessagePattern.getLimitPartIndex, com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getType, com.ibm.icu.text.MessagePattern$Part$Type.hasNumericValue и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern$Part$Type.ARG_LIMIT, com.ibm.icu.text.MessageFormat.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static double parseChoiceArgument(com.ibm.icu.text.MessagePattern arg0, int arg1, java.lang.String arg2, java.text.ParsePosition arg3) {
        // Байткод инструкций: 72
        // Числовые константы: NaN
        // Вызовы методов: java.text.ParsePosition.getIndex, com.ibm.icu.text.MessagePattern.getPartType, com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern.getNumericValue, com.ibm.icu.text.MessagePattern.getLimitPartIndex и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern$Part$Type.ARG_LIMIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static int matchStringUntilLimitPart(com.ibm.icu.text.MessagePattern arg0, int arg1, int arg2, java.lang.String arg3, int arg4) {
        // Байткод инструкций: 58
        // Вызовы методов: com.ibm.icu.text.MessagePattern.getPatternString, com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getLimit, com.ibm.icu.text.MessagePattern$Part.getType, com.ibm.icu.text.MessagePattern$Part.getIndex и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern$Part$Type.SKIP_SYNTAX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findOtherSubMessage(int arg0) {
        // Байткод инструкций: 68
        // Строковые константы: "other"
        // Вызовы методов: com.ibm.icu.text.MessagePattern.countParts, com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getType, com.ibm.icu.text.MessagePattern$Part$Type.hasNumericValue, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern, com.ibm.icu.text.MessagePattern$Part$Type.ARG_LIMIT, com.ibm.icu.text.MessageFormat.$assertionsDisabled, com.ibm.icu.text.MessagePattern$Part$Type.ARG_SELECTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findFirstPluralNumberArg(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 65
        // Вызовы методов: com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getType, com.ibm.icu.text.MessagePattern$Part.getArgType, java.lang.String.length, com.ibm.icu.text.MessagePattern.partSubstringMatches и другие...
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern, com.ibm.icu.text.MessagePattern$Part$Type.MSG_LIMIT, com.ibm.icu.text.MessagePattern$Part$Type.REPLACE_NUMBER, com.ibm.icu.text.MessagePattern$Part$Type.ARG_START, com.ibm.icu.text.MessagePattern$ArgType.NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void format(java.lang.Object arg0, com.ibm.icu.text.MessageFormat$AppendableWrapper arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.text.MessageFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void format(java.lang.Object[] arg0, java.util.Map arg1, com.ibm.icu.text.MessageFormat$AppendableWrapper arg2, java.text.FieldPosition arg3) {
        // Байткод инструкций: 21
        // Строковые константы: "This method is not available i..."
        // Вызовы методов: com.ibm.icu.text.MessagePattern.hasNamedArguments, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.MessageFormat.format
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resetPattern() {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.text.MessagePattern.clear, java.util.Map.clear
        // Доступ к полям: com.ibm.icu.text.MessageFormat.msgPattern, com.ibm.icu.text.MessageFormat.cachedFormatters, com.ibm.icu.text.MessageFormat.customFormatArgStarts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.text.Format dateTimeFormatForPatternOrSkeleton(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "::"
        // Вызовы методов: com.ibm.icu.impl.PatternProps.skipWhiteSpace, java.lang.String.regionMatches, java.lang.String.substring, com.ibm.icu.text.DateFormat.getInstanceForSkeleton, com.ibm.icu.text.SimpleDateFormat.<init>
        // Доступ к полям: com.ibm.icu.text.MessageFormat.ulocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.text.Format createAppropriateFormat(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 262
        // Строковые константы: "::", "Unknown format type "", """
        // Вызовы методов: com.ibm.icu.text.MessageFormat.findKeyword, com.ibm.icu.text.NumberFormat.getInstance, com.ibm.icu.text.NumberFormat.getCurrencyInstance, com.ibm.icu.text.NumberFormat.getPercentInstance, com.ibm.icu.text.NumberFormat.getIntegerInstance и другие...
        // Доступ к полям: com.ibm.icu.text.MessageFormat.typeList, com.ibm.icu.text.MessageFormat.modifierList, com.ibm.icu.text.MessageFormat.ulocale, com.ibm.icu.text.MessageFormat.dateModifierList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final int findKeyword(java.lang.String arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.impl.PatternProps.trimWhiteSpace, java.lang.String.toLowerCase, java.lang.String.equals
        // Доступ к полям: com.ibm.icu.text.MessageFormat.rootLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 79
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, com.ibm.icu.util.ULocale.toLanguageTag, java.io.ObjectOutputStream.writeObject, com.ibm.icu.text.MessagePattern.<init>, com.ibm.icu.text.MessagePattern.getApostropheMode и другие...
        // Доступ к полям: com.ibm.icu.text.MessageFormat.ulocale, com.ibm.icu.text.MessageFormat.msgPattern, com.ibm.icu.text.MessageFormat.customFormatArgStarts, com.ibm.icu.text.MessageFormat.cachedFormatters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 76
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readObject, com.ibm.icu.util.ULocale.forLanguageTag, com.ibm.icu.text.MessagePattern.getApostropheMode, com.ibm.icu.text.MessagePattern.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.MessageFormat.ulocale, com.ibm.icu.text.MessageFormat.msgPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cacheExplicitFormats() {
        // Байткод инструкций: 85
        // Строковые константы: ""
        // Вызовы методов: java.util.Map.clear, com.ibm.icu.text.MessagePattern.countParts, com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getType, com.ibm.icu.text.MessagePattern$Part.getArgType и другие...
        // Доступ к полям: com.ibm.icu.text.MessageFormat.cachedFormatters, com.ibm.icu.text.MessageFormat.customFormatArgStarts, com.ibm.icu.text.MessageFormat.msgPattern, com.ibm.icu.text.MessagePattern$Part$Type.ARG_START, com.ibm.icu.text.MessagePattern$ArgType.SIMPLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setArgStartFormat(int arg0, java.text.Format arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.HashMap.<init>, java.lang.Integer.valueOf, java.util.Map.put
        // Доступ к полям: com.ibm.icu.text.MessageFormat.cachedFormatters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setCustomArgStartFormat(int arg0, java.text.Format arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.text.MessageFormat.setArgStartFormat, java.util.HashSet.<init>, java.lang.Integer.valueOf, java.util.Set.add
        // Доступ к полям: com.ibm.icu.text.MessageFormat.customFormatArgStarts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String autoQuoteApostrophe(java.lang.String arg0) {
        // Байткод инструкций: 106
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.String.charAt, java.lang.StringBuilder.append, java.lang.String.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.util.ULocale access$700(com.ibm.icu.text.MessageFormat arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.MessageFormat.ulocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$800(com.ibm.icu.text.MessageFormat arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.MessageFormat.findOtherSubMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$900(com.ibm.icu.text.MessageFormat arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.MessageFormat.findFirstPluralNumberArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.util.Map access$1000(com.ibm.icu.text.MessageFormat arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.MessageFormat.cachedFormatters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.NumberFormat access$1100(com.ibm.icu.text.MessageFormat arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.MessageFormat.getStockNumberFormatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
