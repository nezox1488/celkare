package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/UnicodeSet.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class UnicodeSet extends com.ibm.icu.text.UnicodeFilter implements java.lang.Iterable, java.lang.Comparable, com.ibm.icu.util.Freezable {

    // ========== ПОЛЯ ==========
    private static final java.util.SortedSet EMPTY_STRINGS;
    public static final com.ibm.icu.text.UnicodeSet EMPTY;
    public static final com.ibm.icu.text.UnicodeSet ALL_CODE_POINTS;
    private static com.ibm.icu.text.UnicodeSet$XSymbolTable XSYMBOL_TABLE;
    private static final int LOW = 0;
    private static final int HIGH = 1114112;
    private static final int INITIAL_CAPACITY = 25;
    private static final int MAX_LENGTH = 1114113;
    public static final int MIN_VALUE = 0;
    public static final int MAX_VALUE = 1114111;
    private int len;
    private int[] list;
    private int[] rangeList;
    private int[] buffer;
    java.util.SortedSet strings;
    private java.lang.String pat;
    private static final java.lang.String ANY_ID = "ANY";
    private static final java.lang.String ASCII_ID = "ASCII";
    private static final java.lang.String ASSIGNED = "Assigned";
    private volatile com.ibm.icu.impl.BMPSet bmpSet;
    private volatile com.ibm.icu.impl.UnicodeSetStringSpan stringSpan;
    private static final int LAST0_START = 0;
    private static final int LAST1_RANGE = 1;
    private static final int LAST2_SET = 2;
    private static final int MODE0_NONE = 0;
    private static final int MODE1_INBRACKET = 1;
    private static final int MODE2_OUTBRACKET = 2;
    private static final int SETMODE0_NONE = 0;
    private static final int SETMODE1_UNICODESET = 1;
    private static final int SETMODE2_PROPERTYPAT = 2;
    private static final int SETMODE3_PREPARSED = 3;
    private static final int MAX_DEPTH = 100;
    private static final com.ibm.icu.util.VersionInfo NO_VERSION;
    public static final int IGNORE_SPACE = 1;
    public static final int CASE = 2;
    public static final int CASE_INSENSITIVE = 2;
    public static final int ADD_CASE_MAPPINGS = 4;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public UnicodeSet() {
        // Байткод инструкций: 21
        // Числовые константы: 1114112
        // Вызовы методов: com.ibm.icu.text.UnicodeFilter.<init>
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.EMPTY_STRINGS, com.ibm.icu.text.UnicodeSet.strings, com.ibm.icu.text.UnicodeSet.pat, com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UnicodeSet(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.UnicodeFilter.<init>, com.ibm.icu.text.UnicodeSet.set
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.EMPTY_STRINGS, com.ibm.icu.text.UnicodeSet.strings, com.ibm.icu.text.UnicodeSet.pat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UnicodeSet(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UnicodeSet(int[] arg0) {
        // Байткод инструкций: 90
        // Строковые константы: "Must have even number of integ...", "Must be monotonically increasi...", "Must be monotonically increasi..."
        // Числовые константы: 1114112
        // Вызовы методов: com.ibm.icu.text.UnicodeFilter.<init>, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.EMPTY_STRINGS, com.ibm.icu.text.UnicodeSet.strings, com.ibm.icu.text.UnicodeSet.pat, com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UnicodeSet(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.applyPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UnicodeSet(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.applyPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UnicodeSet(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.applyPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UnicodeSet(java.lang.String arg0, java.text.ParsePosition arg1, com.ibm.icu.text.SymbolTable arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.applyPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UnicodeSet(java.lang.String arg0, java.text.ParsePosition arg1, com.ibm.icu.text.SymbolTable arg2, int arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.applyPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.isFrozen, com.ibm.icu.text.UnicodeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet set(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, com.ibm.icu.text.UnicodeSet.clear, com.ibm.icu.text.UnicodeSet.complement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet set(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, java.util.Arrays.copyOf, com.ibm.icu.text.UnicodeSet.hasStrings, java.util.TreeSet.<init>
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.len, com.ibm.icu.text.UnicodeSet.pat, com.ibm.icu.text.UnicodeSet.strings, com.ibm.icu.text.UnicodeSet.EMPTY_STRINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.text.UnicodeSet applyPattern(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, com.ibm.icu.text.UnicodeSet.applyPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet applyPattern(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, com.ibm.icu.text.UnicodeSet.applyPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet applyPattern(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, com.ibm.icu.text.UnicodeSet.applyPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean resemblesPattern(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.text.UnicodeSet.resemblesPropertyPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void appendCodePoint(java.lang.Appendable arg0, int arg1) {
        // Байткод инструкций: 43
        // Числовые константы: 1114111, 65535
        // Вызовы методов: java.lang.AssertionError.<init>, java.lang.Appendable.append, com.ibm.icu.text.UTF16.getLeadSurrogate, com.ibm.icu.text.UTF16.getTrailSurrogate, com.ibm.icu.util.ICUUncheckedIOException.<init>
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void append(java.lang.Appendable arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Appendable.append, com.ibm.icu.util.ICUUncheckedIOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Appendable _appendToPat(java.lang.Appendable arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.String.length, java.lang.String.codePointAt, com.ibm.icu.text.UnicodeSet._appendToPat, java.lang.Character.charCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Appendable _appendToPat(java.lang.Appendable arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 44
        // Вызовы методов: com.ibm.icu.impl.Utility.isUnprintable, com.ibm.icu.impl.Utility.escapeUnprintable, java.lang.Appendable.append, com.ibm.icu.impl.PatternProps.isWhiteSpace, com.ibm.icu.text.UnicodeSet.appendCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toPattern(boolean arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.text.UnicodeSet._toPattern, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.pat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Appendable _toPattern(java.lang.Appendable arg0, boolean arg1) {
        // Байткод инструкций: 93
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.appendNewPattern, java.lang.Appendable.append, java.lang.String.length, java.lang.String.codePointAt, java.lang.Character.charCount и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.pat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer _generatePattern(java.lang.StringBuffer arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.UnicodeSet._generatePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer _generatePattern(java.lang.StringBuffer arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.appendNewPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Appendable appendNewPattern(java.lang.Appendable arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 162
        // Числовые константы: 1114111
        // Вызовы методов: java.lang.Appendable.append, com.ibm.icu.text.UnicodeSet.getRangeCount, com.ibm.icu.text.UnicodeSet.getRangeStart, com.ibm.icu.text.UnicodeSet.getRangeEnd, com.ibm.icu.text.UnicodeSet._appendToPat и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean hasStrings() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.SortedSet.isEmpty
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.getRangeCount, com.ibm.icu.text.UnicodeSet.getRangeEnd, com.ibm.icu.text.UnicodeSet.getRangeStart, java.util.SortedSet.size
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.hasStrings
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean matchesIndexValue(int arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.getRangeCount, com.ibm.icu.text.UnicodeSet.getRangeStart, com.ibm.icu.text.UnicodeSet.getRangeEnd, com.ibm.icu.text.UnicodeSet.hasStrings, java.util.SortedSet.iterator и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int matches(com.ibm.icu.text.Replaceable arg0, int[] arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 157
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.text.UnicodeSet.hasStrings, com.ibm.icu.text.Replaceable.charAt, java.util.SortedSet.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int matchRest(com.ibm.icu.text.Replaceable arg0, int arg1, int arg2, java.lang.String arg3) {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.Replaceable.charAt, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int matchesAt(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 81
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.hasStrings, java.lang.CharSequence.charAt, java.util.SortedSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int matchesAt(java.lang.CharSequence arg0, int arg1, java.lang.CharSequence arg2) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void addMatchSetTo(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int indexOf(int arg0) {
        // Байткод инструкций: 62
        // Строковые константы: "Invalid code point U+"
        // Числовые константы: 1114111
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.Utility.hex, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int charAt(int arg0) {
        // Байткод инструкций: 43
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.len, com.ibm.icu.text.UnicodeSet.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.UnicodeSet add(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, com.ibm.icu.text.UnicodeSet.add_unchecked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet addAll(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, com.ibm.icu.text.UnicodeSet.add_unchecked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.text.UnicodeSet add_unchecked(int arg0, int arg1) {
        // Байткод инструкций: 185
        // Строковые константы: "Invalid code point U+", "Invalid code point U+"
        // Числовые константы: 1114111, 1114111, 1114112, 1114112, 1114112 и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.Utility.hex, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.len, com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.pat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.text.UnicodeSet add(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, com.ibm.icu.text.UnicodeSet.add_unchecked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final com.ibm.icu.text.UnicodeSet add_unchecked(int arg0) {
        // Байткод инструкций: 207
        // Строковые константы: "Invalid code point U+"
        // Числовые константы: 1114111, 1114111, 1114112
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.Utility.hex, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.len, com.ibm.icu.text.UnicodeSet.pat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.text.UnicodeSet add(java.lang.CharSequence arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, com.ibm.icu.text.UnicodeSet.getSingleCP, java.lang.CharSequence.toString, java.util.SortedSet.contains, com.ibm.icu.text.UnicodeSet.addString
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.strings, com.ibm.icu.text.UnicodeSet.pat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void addString(java.lang.CharSequence arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.TreeSet.<init>, java.lang.CharSequence.toString, java.util.SortedSet.add
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.strings, com.ibm.icu.text.UnicodeSet.EMPTY_STRINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int getSingleCP(java.lang.CharSequence arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "Can't use zero-length strings ..."
        // Числовые константы: 65535
        // Вызовы методов: java.lang.CharSequence.length, java.lang.IllegalArgumentException.<init>, java.lang.CharSequence.charAt, com.ibm.icu.text.UTF16.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final com.ibm.icu.text.UnicodeSet addAll(java.lang.CharSequence arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, java.lang.CharSequence.length, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.UnicodeSet.add_unchecked, com.ibm.icu.text.UTF16.getCharCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.text.UnicodeSet retainAll(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.fromAll, com.ibm.icu.text.UnicodeSet.retainAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.text.UnicodeSet complementAll(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.fromAll, com.ibm.icu.text.UnicodeSet.complementAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.text.UnicodeSet removeAll(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.fromAll, com.ibm.icu.text.UnicodeSet.removeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.text.UnicodeSet removeAllStrings() {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, com.ibm.icu.text.UnicodeSet.hasStrings, java.util.SortedSet.clear
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.strings, com.ibm.icu.text.UnicodeSet.pat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.UnicodeSet from(java.lang.CharSequence arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.UnicodeSet fromAll(java.lang.CharSequence arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet retain(int arg0, int arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Invalid code point U+", "Invalid code point U+"
        // Числовые константы: 1114111, 1114111
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.Utility.hex, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.text.UnicodeSet retain(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.text.UnicodeSet retain(java.lang.CharSequence arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.getSingleCP, com.ibm.icu.text.UnicodeSet.checkFrozen, java.lang.CharSequence.toString, java.util.SortedSet.contains, com.ibm.icu.text.UnicodeSet.size
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.strings, com.ibm.icu.text.UnicodeSet.pat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet remove(int arg0, int arg1) {
        // Байткод инструкций: 61
        // Строковые константы: "Invalid code point U+", "Invalid code point U+"
        // Числовые константы: 1114111, 1114111
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.Utility.hex, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.text.UnicodeSet remove(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.text.UnicodeSet remove(java.lang.CharSequence arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.getSingleCP, com.ibm.icu.text.UnicodeSet.checkFrozen, java.lang.CharSequence.toString, java.util.SortedSet.contains, java.util.SortedSet.remove
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.strings, com.ibm.icu.text.UnicodeSet.pat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet complement(int arg0, int arg1) {
        // Байткод инструкций: 64
        // Строковые константы: "Invalid code point U+", "Invalid code point U+"
        // Числовые константы: 1114111, 1114111
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.Utility.hex, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.pat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.text.UnicodeSet complement(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.complement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet complement() {
        // Байткод инструкций: 58
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, java.lang.System.arraycopy, com.ibm.icu.text.UnicodeSet.ensureCapacity и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.len, com.ibm.icu.text.UnicodeSet.pat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.text.UnicodeSet complement(java.lang.CharSequence arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, com.ibm.icu.text.UnicodeSet.getSingleCP, java.lang.CharSequence.toString, java.util.SortedSet.contains, java.util.SortedSet.remove
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.strings, com.ibm.icu.text.UnicodeSet.pat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(int arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "Invalid code point U+"
        // Числовые константы: 1114111
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.Utility.hex, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.bmpSet, com.ibm.icu.text.UnicodeSet.stringSpan
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final int findCodePoint(int arg0) {
        // Байткод инструкций: 62
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean contains(int arg0, int arg1) {
        // Байткод инструкций: 64
        // Строковые константы: "Invalid code point U+", "Invalid code point U+"
        // Числовые константы: 1114111, 1114111
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.Utility.hex, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean contains(java.lang.CharSequence arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.getSingleCP, java.lang.CharSequence.toString, java.util.SortedSet.contains, com.ibm.icu.text.UnicodeSet.contains
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsAll(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 111
        // Вызовы методов: java.util.SortedSet.containsAll и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.len, com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsAll(java.lang.String arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.text.UnicodeSet.hasStrings, com.ibm.icu.text.UnicodeSet.containsAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean containsAll(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.text.UTF16.getCharCount, com.ibm.icu.text.UnicodeSet.containsAll и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getRegexEquivalent() {
        // Байткод инструкций: 46
        // Строковые константы: "(?:", ")"
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.hasStrings, com.ibm.icu.text.UnicodeSet.toString, java.lang.StringBuilder.<init>, com.ibm.icu.text.UnicodeSet.appendNewPattern, java.util.SortedSet.iterator
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsNone(int arg0, int arg1) {
        // Байткод инструкций: 72
        // Строковые константы: "Invalid code point U+", "Invalid code point U+"
        // Числовые константы: 1114111, 1114111
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.Utility.hex, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsNone(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 101
        // Вызовы методов: com.ibm.icu.impl.SortedSetRelation.hasRelation и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.len, com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsNone(java.lang.CharSequence arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.span, java.lang.CharSequence.length
        // Доступ к полям: com.ibm.icu.text.UnicodeSet$SpanCondition.NOT_CONTAINED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean containsSome(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.containsNone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean containsSome(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.containsNone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean containsSome(java.lang.CharSequence arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.containsNone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.text.UnicodeSet addAll(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, com.ibm.icu.text.UnicodeSet.add, com.ibm.icu.text.UnicodeSet.hasStrings, java.util.TreeSet.<init>, java.util.SortedSet.addAll
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.len, com.ibm.icu.text.UnicodeSet.strings, com.ibm.icu.text.UnicodeSet.EMPTY_STRINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet retainAll(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, com.ibm.icu.text.UnicodeSet.retain, com.ibm.icu.text.UnicodeSet.hasStrings, java.util.SortedSet.clear, java.util.SortedSet.retainAll
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.len, com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet removeAll(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, com.ibm.icu.text.UnicodeSet.retain, com.ibm.icu.text.UnicodeSet.hasStrings, java.util.SortedSet.removeAll
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.len, com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet complementAll(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, com.ibm.icu.text.UnicodeSet.xor, com.ibm.icu.text.UnicodeSet.hasStrings, java.util.TreeSet.<init>, com.ibm.icu.impl.SortedSetRelation.doOperation
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.len, com.ibm.icu.text.UnicodeSet.strings, com.ibm.icu.text.UnicodeSet.EMPTY_STRINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet clear() {
        // Байткод инструкций: 22
        // Числовые константы: 1114112
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, com.ibm.icu.text.UnicodeSet.hasStrings, java.util.SortedSet.clear
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.len, com.ibm.icu.text.UnicodeSet.pat, com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getRangeCount() {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRangeStart(int arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRangeEnd(int arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.UnicodeSet compact() {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, java.util.Arrays.copyOf, java.util.SortedSet.isEmpty
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.len, com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.rangeList, com.ibm.icu.text.UnicodeSet.buffer, com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: java.lang.Object.equals и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.len, com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 26
        // Числовые константы: 1000003
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.len, com.ibm.icu.text.UnicodeSet.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.toPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet applyPattern(java.lang.String arg0, java.text.ParsePosition arg1, com.ibm.icu.text.SymbolTable arg2, int arg3) {
        // Байткод инструкций: 82
        // Строковые константы: "Extra chars in variable value", "Parse of "", "" failed at "
        // Вызовы методов: java.text.ParsePosition.<init>, java.lang.StringBuilder.<init>, com.ibm.icu.impl.RuleCharacterIterator.<init>, com.ibm.icu.text.UnicodeSet.applyPattern, com.ibm.icu.impl.RuleCharacterIterator.inVariable и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.pat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void applyPattern(com.ibm.icu.impl.RuleCharacterIterator arg0, com.ibm.icu.text.SymbolTable arg1, java.lang.Appendable arg2, int arg3, int arg4) {
        // Байткод инструкций: 767
        // Строковые константы: "Pattern nested too deeply", "Syntax error", "Char expected after operator" и еще 15
        // Числовые константы: 2147483647, 2147483647, 65535
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.syntaxError, java.lang.StringBuilder.<init>, com.ibm.icu.text.UnicodeSet.clear, com.ibm.icu.impl.RuleCharacterIterator.atEnd, com.ibm.icu.text.UnicodeSet.resemblesPropertyPattern и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.strings, com.ibm.icu.text.UnicodeSet.EMPTY_STRINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void syntaxError(com.ibm.icu.impl.RuleCharacterIterator arg0, java.lang.String arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "Error: ", " at ""
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.RuleCharacterIterator.toString, com.ibm.icu.impl.Utility.escape, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Collection addAllTo(java.util.Collection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.addAllTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] addAllTo(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.addAllTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] toArray(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.size, com.ibm.icu.text.UnicodeSet.addAllTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet add(java.lang.Iterable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet addAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Object.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int nextCapacity(int arg0) {
        // Байткод инструкций: 28
        // Числовые константы: 1114113, 1114113
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 32
        // Числовые константы: 1114113, 1114113
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.nextCapacity, java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureBufferCapacity(int arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 1114113, 1114113
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.nextCapacity
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int[] range(int arg0, int arg1) {
        // Байткод инструкций: 39
        // Числовые константы: 1114112
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.rangeList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.text.UnicodeSet xor(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 119
        // Числовые константы: 1114112, 1114112
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.ensureBufferCapacity и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.len, com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.buffer, com.ibm.icu.text.UnicodeSet.pat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.text.UnicodeSet add(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 367
        // Числовые константы: 1114112, 1114112, 1114112, 1114112, 1114112 и еще 1
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.ensureBufferCapacity, com.ibm.icu.text.UnicodeSet.max и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.len, com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.buffer, com.ibm.icu.text.UnicodeSet.pat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.text.UnicodeSet retain(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 308
        // Числовые константы: 1114112, 1114112, 1114112, 1114112, 1114112
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.ensureBufferCapacity и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.len, com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.buffer, com.ibm.icu.text.UnicodeSet.pat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final int max(int arg0, int arg1) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void applyFilter(com.ibm.icu.text.UnicodeSet$Filter arg0, com.ibm.icu.text.UnicodeSet arg1) {
        // Байткод инструкций: 65
        // Числовые константы: 1114111
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.clear, com.ibm.icu.text.UnicodeSet.getRangeCount, com.ibm.icu.text.UnicodeSet.getRangeStart, com.ibm.icu.text.UnicodeSet.getRangeEnd, com.ibm.icu.text.UnicodeSet$Filter.contains и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String mungeCharName(java.lang.String arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: com.ibm.icu.impl.PatternProps.trimWhiteSpace, java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.PatternProps.isWhiteSpace, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet applyIntPropertyValue(int arg0, int arg1) {
        // Байткод инструкций: 93
        // Строковые константы: "unsupported property "
        // Вызовы методов: com.ibm.icu.impl.CharacterPropertiesImpl.getInclusionsForProperty, com.ibm.icu.text.UnicodeSet$GeneralCategoryMaskFilter.<init>, com.ibm.icu.text.UnicodeSet.applyFilter, com.ibm.icu.text.UnicodeSet$ScriptExtensionsFilter.<init>, com.ibm.icu.lang.CharacterProperties.getBinaryPropertySet и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet applyPropertyAlias(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.applyPropertyAlias
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet applyPropertyAlias(java.lang.String arg0, java.lang.String arg1, com.ibm.icu.text.SymbolTable arg2) {
        // Байткод инструкций: 293
        // Строковые константы: "Invalid character name", "Unicode_1_Name (na1) not suppo...", "Unsupported property" и еще 6
        // Числовые константы: 1114111
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, com.ibm.icu.text.UnicodeSet$XSymbolTable.applyPropertyAlias, java.lang.String.length, com.ibm.icu.lang.UCharacter.getPropertyEnum, com.ibm.icu.lang.UCharacter.getPropertyValueEnum и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.XSYMBOL_TABLE, com.ibm.icu.impl.UPropertyAliases.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean resemblesPropertyPattern(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "[:", "\p", "\N"
        // Вызовы методов: java.lang.String.length, java.lang.String.regionMatches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean resemblesPropertyPattern(com.ibm.icu.impl.RuleCharacterIterator arg0, int arg1) {
        // Байткод инструкций: 61
        // Вызовы методов: com.ibm.icu.impl.RuleCharacterIterator.getPos, com.ibm.icu.impl.RuleCharacterIterator.next, com.ibm.icu.impl.RuleCharacterIterator.setPos и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.ibm.icu.text.UnicodeSet applyPropertyPattern(java.lang.String arg0, java.text.ParsePosition arg1, com.ibm.icu.text.SymbolTable arg2) {
        // Байткод инструкций: 193
        // Строковые константы: "[:", "\p", "\N" и еще 4
        // Вызовы методов: java.text.ParsePosition.getIndex, java.lang.String.length, java.lang.String.regionMatches, com.ibm.icu.impl.PatternProps.skipWhiteSpace, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void applyPropertyPattern(com.ibm.icu.impl.RuleCharacterIterator arg0, java.lang.Appendable arg1, com.ibm.icu.text.SymbolTable arg2) {
        // Байткод инструкций: 33
        // Строковые константы: "Invalid property pattern"
        // Вызовы методов: com.ibm.icu.impl.RuleCharacterIterator.lookahead, java.text.ParsePosition.<init>, com.ibm.icu.text.UnicodeSet.applyPropertyPattern, java.text.ParsePosition.getIndex, com.ibm.icu.text.UnicodeSet.syntaxError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final void addCaseMapping(com.ibm.icu.text.UnicodeSet arg0, int arg1, java.lang.StringBuilder arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.add, java.lang.StringBuilder.toString, java.lang.StringBuilder.setLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.UnicodeSet closeOver(int arg0) {
        // Байткод инструкций: 207
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.hasStrings, java.util.SortedSet.clear, com.ibm.icu.text.UnicodeSet.getRangeCount и другие...
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.INSTANCE, com.ibm.icu.util.ULocale.ROOT, com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isFrozen() {
        // Байткод инструкций: 13
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.bmpSet, com.ibm.icu.text.UnicodeSet.stringSpan
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.text.UnicodeSet freeze() {
        // Байткод инструкций: 42
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.isFrozen, com.ibm.icu.text.UnicodeSet.compact, com.ibm.icu.text.UnicodeSet.hasStrings, java.util.ArrayList.<init>, com.ibm.icu.impl.UnicodeSetStringSpan.<init>
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.strings, com.ibm.icu.text.UnicodeSet.stringSpan, com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.len, com.ibm.icu.text.UnicodeSet.bmpSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int span(java.lang.CharSequence arg0, com.ibm.icu.text.UnicodeSet$SpanCondition arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.span
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int span(java.lang.CharSequence arg0, int arg1, com.ibm.icu.text.UnicodeSet$SpanCondition arg2) {
        // Байткод инструкций: 78
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.impl.BMPSet.span, com.ibm.icu.impl.UnicodeSetStringSpan.span, com.ibm.icu.text.UnicodeSet.hasStrings, java.util.ArrayList.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.bmpSet, com.ibm.icu.text.UnicodeSet.stringSpan, com.ibm.icu.text.UnicodeSet$SpanCondition.NOT_CONTAINED, com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int spanAndCount(java.lang.CharSequence arg0, int arg1, com.ibm.icu.text.UnicodeSet$SpanCondition arg2, com.ibm.icu.util.OutputInt arg3) {
        // Байткод инструкций: 89
        // Строковые константы: "outCount must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.CharSequence.length, com.ibm.icu.impl.UnicodeSetStringSpan.spanAndCount, com.ibm.icu.impl.BMPSet.span, com.ibm.icu.text.UnicodeSet.hasStrings и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.stringSpan, com.ibm.icu.text.UnicodeSet.bmpSet, com.ibm.icu.text.UnicodeSet$SpanCondition.NOT_CONTAINED, com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int spanCodePointsAndCount(java.lang.CharSequence arg0, int arg1, com.ibm.icu.text.UnicodeSet$SpanCondition arg2, com.ibm.icu.util.OutputInt arg3) {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.CharSequence.length, java.lang.Character.codePointAt, com.ibm.icu.text.UnicodeSet.contains, java.lang.Character.charCount
        // Доступ к полям: com.ibm.icu.text.UnicodeSet$SpanCondition.NOT_CONTAINED, com.ibm.icu.util.OutputInt.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int spanBack(java.lang.CharSequence arg0, com.ibm.icu.text.UnicodeSet$SpanCondition arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.text.UnicodeSet.spanBack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int spanBack(java.lang.CharSequence arg0, int arg1, com.ibm.icu.text.UnicodeSet$SpanCondition arg2) {
        // Байткод инструкций: 101
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.impl.BMPSet.spanBack, com.ibm.icu.impl.UnicodeSetStringSpan.spanBack, com.ibm.icu.text.UnicodeSet.hasStrings, java.util.ArrayList.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.bmpSet, com.ibm.icu.text.UnicodeSet.stringSpan, com.ibm.icu.text.UnicodeSet$SpanCondition.NOT_CONTAINED, com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.UnicodeSet cloneAsThawed() {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.isFrozen, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkFrozen() {
        // Байткод инструкций: 10
        // Строковые константы: "Attempt to modify frozen objec..."
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.isFrozen, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Iterable ranges() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.UnicodeSet$EntryRangeIterable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UnicodeSet$UnicodeSetIterator2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.UnicodeSet.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsNone(java.lang.Iterable arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.UnicodeSet.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean containsSome(java.lang.Iterable arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.containsNone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.text.UnicodeSet addAll(java.lang.CharSequence[] arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, com.ibm.icu.text.UnicodeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet removeAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.UnicodeSet.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet retainAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.checkFrozen, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.addAll, com.ibm.icu.text.UnicodeSet.retainAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.compareTo
        // Доступ к полям: com.ibm.icu.text.UnicodeSet$ComparisonStyle.SHORTER_FIRST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(com.ibm.icu.text.UnicodeSet arg0, com.ibm.icu.text.UnicodeSet$ComparisonStyle arg1) {
        // Байткод инструкций: 142
        // Числовые константы: 1114112, 1114112, 1114112
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.size, com.ibm.icu.text.UnicodeSet.hasStrings, java.util.SortedSet.first, com.ibm.icu.text.UnicodeSet.compare и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet$ComparisonStyle.LEXICOGRAPHIC, com.ibm.icu.text.UnicodeSet$ComparisonStyle.SHORTER_FIRST, com.ibm.icu.text.UnicodeSet.list, com.ibm.icu.text.UnicodeSet.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(java.lang.Iterable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.lang.CharSequences.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(int arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.lang.CharSequences.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(java.lang.Iterable arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Iterable.iterator, com.ibm.icu.text.UnicodeSet.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(java.util.Iterator arg0, java.util.Iterator arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Comparable.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(java.util.Collection arg0, java.util.Collection arg1, com.ibm.icu.text.UnicodeSet$ComparisonStyle arg2) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.Collection.size, com.ibm.icu.text.UnicodeSet.compare
        // Доступ к полям: com.ibm.icu.text.UnicodeSet$ComparisonStyle.LEXICOGRAPHIC, com.ibm.icu.text.UnicodeSet$ComparisonStyle.SHORTER_FIRST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.util.Collection addAllTo(java.lang.Iterable arg0, java.util.Collection arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Collection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] addAllTo(java.lang.Iterable arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection strings() {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.hasStrings, java.util.Collections.unmodifiableSortedSet
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.strings, com.ibm.icu.text.UnicodeSet.EMPTY_STRINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getSingleCodePoint(java.lang.CharSequence arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.lang.CharSequences.getSingleCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.UnicodeSet addBridges(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 44
        // Числовые константы: 1114111
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.complement, com.ibm.icu.text.UnicodeSetIterator.<init>, com.ibm.icu.text.UnicodeSetIterator.nextRange, com.ibm.icu.text.UnicodeSet.contains
        // Доступ к полям: com.ibm.icu.text.UnicodeSetIterator.codepoint, com.ibm.icu.text.UnicodeSetIterator.IS_STRING, com.ibm.icu.text.UnicodeSetIterator.codepointEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int findIn(java.lang.CharSequence arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.text.UTF16.getCharCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int findLastIn(java.lang.CharSequence arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.text.UTF16.getCharCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String stripFrom(java.lang.CharSequence arg0, boolean arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.CharSequence.length, com.ibm.icu.text.UnicodeSet.findIn, java.lang.CharSequence.subSequence, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.UnicodeSet$XSymbolTable getDefaultXSymbolTable() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.XSYMBOL_TABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setDefaultXSymbolTable(com.ibm.icu.text.UnicodeSet$XSymbolTable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.CharacterPropertiesImpl.clear
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.XSYMBOL_TABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object cloneAsThawed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object freeze() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.util.VersionInfo access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.NO_VERSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Appendable access$100(java.lang.Appendable arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UnicodeSet._appendToPat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$400(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int[] access$500(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
