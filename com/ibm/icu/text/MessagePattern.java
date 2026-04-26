package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/MessagePattern.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class MessagePattern implements java.lang.Cloneable, com.ibm.icu.util.Freezable {

    // ========== ПОЛЯ ==========
    public static final int ARG_NAME_NOT_NUMBER = -1;
    public static final int ARG_NAME_NOT_VALID = -2;
    public static final double NO_NUMERIC_VALUE = -1.23456789E8;
    private static final int MAX_PREFIX_LENGTH = 24;
    private com.ibm.icu.text.MessagePattern$ApostropheMode aposMode;
    private java.lang.String msg;
    private java.util.ArrayList parts;
    private java.util.ArrayList numericValues;
    private boolean hasArgNames;
    private boolean hasArgNumbers;
    private boolean needsAutoQuoting;
    private volatile boolean frozen;
    private static final com.ibm.icu.text.MessagePattern$ApostropheMode defaultAposMode;
    private static final com.ibm.icu.text.MessagePattern$ArgType[] argTypes;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public MessagePattern() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.ibm.icu.text.MessagePattern.parts, com.ibm.icu.text.MessagePattern.defaultAposMode, com.ibm.icu.text.MessagePattern.aposMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MessagePattern(com.ibm.icu.text.MessagePattern$ApostropheMode arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.ibm.icu.text.MessagePattern.parts, com.ibm.icu.text.MessagePattern.aposMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MessagePattern(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, com.ibm.icu.text.MessagePattern.parse
        // Доступ к полям: com.ibm.icu.text.MessagePattern.parts, com.ibm.icu.text.MessagePattern.defaultAposMode, com.ibm.icu.text.MessagePattern.aposMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.MessagePattern parse(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.MessagePattern.preParse, com.ibm.icu.text.MessagePattern.parseMessage, com.ibm.icu.text.MessagePattern.postParse
        // Доступ к полям: com.ibm.icu.text.MessagePattern$ArgType.NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.MessagePattern parseChoiceStyle(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.MessagePattern.preParse, com.ibm.icu.text.MessagePattern.parseChoiceStyle, com.ibm.icu.text.MessagePattern.postParse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.MessagePattern parsePluralStyle(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.MessagePattern.preParse, com.ibm.icu.text.MessagePattern.parsePluralOrSelectStyle, com.ibm.icu.text.MessagePattern.postParse
        // Доступ к полям: com.ibm.icu.text.MessagePattern$ArgType.PLURAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.MessagePattern parseSelectStyle(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.MessagePattern.preParse, com.ibm.icu.text.MessagePattern.parsePluralOrSelectStyle, com.ibm.icu.text.MessagePattern.postParse
        // Доступ к полям: com.ibm.icu.text.MessagePattern$ArgType.SELECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 32
        // Строковые константы: "Attempt to clear() a frozen Me..."
        // Вызовы методов: com.ibm.icu.text.MessagePattern.isFrozen, java.lang.UnsupportedOperationException.<init>, java.util.ArrayList.clear
        // Доступ к полям: com.ibm.icu.text.MessagePattern.msg, com.ibm.icu.text.MessagePattern.hasArgNumbers, com.ibm.icu.text.MessagePattern.hasArgNames, com.ibm.icu.text.MessagePattern.needsAutoQuoting, com.ibm.icu.text.MessagePattern.parts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearPatternAndSetApostropheMode(com.ibm.icu.text.MessagePattern$ApostropheMode arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.MessagePattern.clear
        // Доступ к полям: com.ibm.icu.text.MessagePattern.aposMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: java.lang.Object.getClass, com.ibm.icu.text.MessagePattern$ApostropheMode.equals, java.lang.String.equals, java.util.ArrayList.equals и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern.aposMode, com.ibm.icu.text.MessagePattern.msg, com.ibm.icu.text.MessagePattern.parts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.MessagePattern$ApostropheMode.hashCode, java.lang.String.hashCode, java.util.ArrayList.hashCode
        // Доступ к полям: com.ibm.icu.text.MessagePattern.aposMode, com.ibm.icu.text.MessagePattern.msg, com.ibm.icu.text.MessagePattern.parts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.MessagePattern$ApostropheMode getApostropheMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.MessagePattern.aposMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean jdkAposMode() {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.text.MessagePattern.aposMode, com.ibm.icu.text.MessagePattern$ApostropheMode.DOUBLE_REQUIRED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getPatternString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.MessagePattern.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasNamedArguments() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.MessagePattern.hasArgNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasNumberedArguments() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.MessagePattern.hasArgNumbers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.MessagePattern.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int validateArgumentName(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.PatternProps.isIdentifier, java.lang.String.length, com.ibm.icu.text.MessagePattern.parseArgNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String autoQuoteApostropheDeep() {
        // Байткод инструкций: 61
        // Вызовы методов: com.ibm.icu.text.MessagePattern.countParts, com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getType, java.lang.String.length, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern.needsAutoQuoting, com.ibm.icu.text.MessagePattern.msg, com.ibm.icu.text.MessagePattern$Part$Type.INSERT_CHAR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int countParts() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.ArrayList.size
        // Доступ к полям: com.ibm.icu.text.MessagePattern.parts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.MessagePattern$Part getPart(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.ArrayList.get
        // Доступ к полям: com.ibm.icu.text.MessagePattern.parts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.MessagePattern$Part$Type getPartType(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.ArrayList.get, com.ibm.icu.text.MessagePattern$Part.access$200
        // Доступ к полям: com.ibm.icu.text.MessagePattern.parts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getPatternIndex(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.ArrayList.get, com.ibm.icu.text.MessagePattern$Part.access$000
        // Доступ к полям: com.ibm.icu.text.MessagePattern.parts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getSubstring(com.ibm.icu.text.MessagePattern$Part arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.MessagePattern$Part.access$000, com.ibm.icu.text.MessagePattern$Part.access$300, java.lang.String.substring
        // Доступ к полям: com.ibm.icu.text.MessagePattern.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean partSubstringMatches(com.ibm.icu.text.MessagePattern$Part arg0, java.lang.String arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.text.MessagePattern$Part.access$300, java.lang.String.length, com.ibm.icu.text.MessagePattern$Part.access$000, java.lang.String.regionMatches
        // Доступ к полям: com.ibm.icu.text.MessagePattern.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double getNumericValue(com.ibm.icu.text.MessagePattern$Part arg0) {
        // Байткод инструкций: 25
        // Числовые константы: -1.23456789E8
        // Вызовы методов: com.ibm.icu.text.MessagePattern$Part.access$200, com.ibm.icu.text.MessagePattern$Part.access$100, java.util.ArrayList.get, java.lang.Double.doubleValue
        // Доступ к полям: com.ibm.icu.text.MessagePattern$Part$Type.ARG_INT, com.ibm.icu.text.MessagePattern$Part$Type.ARG_DOUBLE, com.ibm.icu.text.MessagePattern.numericValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getPluralOffset(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.ArrayList.get, com.ibm.icu.text.MessagePattern$Part.access$200, com.ibm.icu.text.MessagePattern$Part$Type.hasNumericValue, com.ibm.icu.text.MessagePattern.getNumericValue
        // Доступ к полям: com.ibm.icu.text.MessagePattern.parts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public int getLimitPartIndex(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.ArrayList.get, com.ibm.icu.text.MessagePattern$Part.access$400
        // Доступ к полям: com.ibm.icu.text.MessagePattern.parts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.MessagePattern.isFrozen, com.ibm.icu.text.MessagePattern.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.MessagePattern cloneAsThawed() {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.clone, com.ibm.icu.util.ICUCloneNotSupportedException.<init>, java.util.ArrayList.clone
        // Доступ к полям: com.ibm.icu.text.MessagePattern.parts, com.ibm.icu.text.MessagePattern.numericValues, com.ibm.icu.text.MessagePattern.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.MessagePattern freeze() {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.MessagePattern.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isFrozen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.MessagePattern.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void preParse(java.lang.String arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "Attempt to parse(", ") on frozen MessagePattern ins..."
        // Вызовы методов: com.ibm.icu.text.MessagePattern.isFrozen, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.text.MessagePattern.prefix, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.text.MessagePattern.msg, com.ibm.icu.text.MessagePattern.hasArgNumbers, com.ibm.icu.text.MessagePattern.hasArgNames, com.ibm.icu.text.MessagePattern.needsAutoQuoting, com.ibm.icu.text.MessagePattern.parts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void postParse() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int parseMessage(int arg0, int arg1, int arg2, com.ibm.icu.text.MessagePattern$ArgType arg3) {
        // Байткод инструкций: 278
        // Строковые константы: "Unmatched '{' braces in messag..."
        // Вызовы методов: java.lang.IndexOutOfBoundsException.<init>, java.util.ArrayList.size, com.ibm.icu.text.MessagePattern.addPart, java.lang.String.length, java.lang.String.charAt и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern.parts, com.ibm.icu.text.MessagePattern$Part$Type.MSG_START, com.ibm.icu.text.MessagePattern.msg, com.ibm.icu.text.MessagePattern$Part$Type.INSERT_CHAR, com.ibm.icu.text.MessagePattern.needsAutoQuoting
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int parseArg(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 412
        // Строковые константы: "Unmatched '{' braces in messag...", "Argument number too large: ", "Argument name too long: " и еще 7
        // Числовые константы: 65535, 65535, 65535
        // Вызовы методов: java.util.ArrayList.size, com.ibm.icu.text.MessagePattern$ArgType.ordinal, com.ibm.icu.text.MessagePattern.addPart, com.ibm.icu.text.MessagePattern.skipWhiteSpace, java.lang.String.length и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern.parts, com.ibm.icu.text.MessagePattern$ArgType.NONE, com.ibm.icu.text.MessagePattern$Part$Type.ARG_START, com.ibm.icu.text.MessagePattern.msg, com.ibm.icu.text.MessagePattern.hasArgNumbers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int parseSimpleStyle(int arg0) {
        // Байткод инструкций: 106
        // Строковые константы: "Quoted literal argument style ...", "Argument style text too long: ", "Unmatched '{' braces in messag..."
        // Числовые константы: 65535
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.String.indexOf, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern.msg, com.ibm.icu.text.MessagePattern$Part$Type.ARG_STYLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int parseChoiceStyle(int arg0, int arg1) {
        // Байткод инструкций: 198
        // Строковые константы: "Missing choice argument patter...", "Bad choice pattern syntax: ", "Choice number too long: " и еще 4
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.text.MessagePattern.skipWhiteSpace, java.lang.String.length, java.lang.String.charAt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern.msg, com.ibm.icu.text.MessagePattern$Part$Type.ARG_SELECTOR, com.ibm.icu.text.MessagePattern$ArgType.CHOICE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int parsePluralOrSelectStyle(com.ibm.icu.text.MessagePattern$ArgType arg0, int arg1, int arg2) {
        // Байткод инструкций: 373
        // Строковые константы: "Bad ", " pattern syntax: ", "Missing 'other' keyword in " и еще 14
        // Числовые константы: 65535, 65535, 65535
        // Вызовы методов: com.ibm.icu.text.MessagePattern.skipWhiteSpace, java.lang.String.length, java.lang.String.charAt, com.ibm.icu.text.MessagePattern.inMessageFormatPattern, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern.msg, java.util.Locale.ENGLISH, com.ibm.icu.text.MessagePattern$Part$Type.ARG_SELECTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int parseArgNumber(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 83
        // Числовые константы: 214748364
        // Вызовы методов: java.lang.CharSequence.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int parseArgNumber(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.MessagePattern.parseArgNumber
        // Доступ к полям: com.ibm.icu.text.MessagePattern.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void parseDouble(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 159
        // Строковые константы: "Bad syntax for numeric value: "
        // Числовые константы: -Infinity, Infinity
        // Вызовы методов: java.lang.AssertionError.<init>, java.lang.String.charAt, com.ibm.icu.text.MessagePattern.addArgDoublePart, com.ibm.icu.text.MessagePattern.addPart, java.lang.String.substring и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern.$assertionsDisabled, com.ibm.icu.text.MessagePattern.msg, com.ibm.icu.text.MessagePattern$Part$Type.ARG_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void appendReducedApostrophes(java.lang.String arg0, int arg1, int arg2, java.lang.StringBuilder arg3) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.String.indexOf, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int skipWhiteSpace(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.PatternProps.skipWhiteSpace
        // Доступ к полям: com.ibm.icu.text.MessagePattern.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int skipIdentifier(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.PatternProps.skipIdentifier
        // Доступ к полям: com.ibm.icu.text.MessagePattern.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int skipDouble(int arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "+-."
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.String.indexOf
        // Доступ к полям: com.ibm.icu.text.MessagePattern.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isArgTypeChar(int arg0) {
        // Байткод инструкций: 20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isChoice(int arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: java.lang.String.charAt и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isPlural(int arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: java.lang.String.charAt и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isSelect(int arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: java.lang.String.charAt и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isOrdinal(int arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: java.lang.String.charAt и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean inMessageFormatPattern(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.ArrayList.get, com.ibm.icu.text.MessagePattern$Part.access$200
        // Доступ к полям: com.ibm.icu.text.MessagePattern.parts, com.ibm.icu.text.MessagePattern$Part$Type.MSG_START
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean inTopLevelChoiceMessage(int arg0, com.ibm.icu.text.MessagePattern$ArgType arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.ArrayList.get, com.ibm.icu.text.MessagePattern$Part.access$200
        // Доступ к полям: com.ibm.icu.text.MessagePattern$ArgType.CHOICE, com.ibm.icu.text.MessagePattern.parts, com.ibm.icu.text.MessagePattern$Part$Type.MSG_START
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void addPart(com.ibm.icu.text.MessagePattern$Part$Type arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.MessagePattern$Part.<init>, java.util.ArrayList.add
        // Доступ к полям: com.ibm.icu.text.MessagePattern.parts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addLimitPart(int arg0, com.ibm.icu.text.MessagePattern$Part$Type arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.ArrayList.get, java.util.ArrayList.size, com.ibm.icu.text.MessagePattern$Part.access$402, com.ibm.icu.text.MessagePattern.addPart
        // Доступ к полям: com.ibm.icu.text.MessagePattern.parts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addArgDoublePart(double arg0, int arg1, int arg2) {
        // Байткод инструкций: 38
        // Строковые константы: "Too many numeric values"
        // Вызовы методов: java.util.ArrayList.<init>, java.util.ArrayList.size, java.lang.IndexOutOfBoundsException.<init>, java.lang.Double.valueOf, java.util.ArrayList.add
        // Доступ к полям: com.ibm.icu.text.MessagePattern.numericValues, com.ibm.icu.text.MessagePattern$Part$Type.ARG_DOUBLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String prefix(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 73
        // Строковые константы: """, "[at pattern index ", "] "" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.length, java.lang.String.substring, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String prefix(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.MessagePattern.prefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String prefix(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.MessagePattern.prefix
        // Доступ к полям: com.ibm.icu.text.MessagePattern.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String prefix() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.MessagePattern.prefix
        // Доступ к полям: com.ibm.icu.text.MessagePattern.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object cloneAsThawed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.MessagePattern.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object freeze() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.MessagePattern.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.MessagePattern$ArgType[] access$500() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.text.MessagePattern.argTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
