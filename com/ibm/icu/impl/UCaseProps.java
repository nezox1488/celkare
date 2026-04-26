package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/UCaseProps.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class UCaseProps {

    // ========== ПОЛЯ ==========
    private static final byte[] flagsOffset;
    public static final int MAX_STRING_LENGTH = 31;
    public static final int LOC_ROOT = 1;
    static final int LOC_TURKISH = 2;
    static final int LOC_LITHUANIAN = 3;
    static final int LOC_GREEK = 4;
    public static final int LOC_DUTCH = 5;
    private static final java.lang.String iDot = "i?";
    private static final java.lang.String jDot = "j?";
    private static final java.lang.String iOgonekDot = "??";
    private static final java.lang.String iDotGrave = "i??";
    private static final java.lang.String iDotAcute = "i??";
    private static final java.lang.String iDotTilde = "i??";
    static final int FOLD_CASE_OPTIONS_MASK = 7;
    public static final java.lang.StringBuilder dummyStringBuilder;
    private int[] indexes;
    private java.lang.String exceptions;
    private char[] unfold;
    private com.ibm.icu.impl.Trie2_16 trie;
    private static final java.lang.String DATA_NAME = "ucase";
    private static final java.lang.String DATA_TYPE = "icu";
    private static final java.lang.String DATA_FILE_NAME = "ucase.icu";
    private static final int FMT = 1665225541;
    private static final int IX_TRIE_SIZE = 2;
    private static final int IX_EXC_LENGTH = 3;
    private static final int IX_UNFOLD_LENGTH = 4;
    private static final int IX_TOP = 16;
    public static final int TYPE_MASK = 3;
    public static final int NONE = 0;
    public static final int LOWER = 1;
    public static final int UPPER = 2;
    public static final int TITLE = 3;
    static final int IGNORABLE = 4;
    private static final int EXCEPTION = 8;
    private static final int SENSITIVE = 16;
    private static final int DOT_MASK = 96;
    private static final int SOFT_DOTTED = 32;
    private static final int ABOVE = 64;
    private static final int OTHER_ACCENT = 96;
    private static final int DELTA_SHIFT = 7;
    private static final int EXC_SHIFT = 4;
    private static final int EXC_LOWER = 0;
    private static final int EXC_FOLD = 1;
    private static final int EXC_UPPER = 2;
    private static final int EXC_TITLE = 3;
    private static final int EXC_DELTA = 4;
    private static final int EXC_CLOSURE = 6;
    private static final int EXC_FULL_MAPPINGS = 7;
    private static final int EXC_DOUBLE_SLOTS = 256;
    private static final int EXC_NO_SIMPLE_CASE_FOLDING = 512;
    private static final int EXC_DELTA_IS_NEGATIVE = 1024;
    private static final int EXC_SENSITIVE = 2048;
    private static final int EXC_DOT_SHIFT = 7;
    private static final int EXC_CONDITIONAL_SPECIAL = 16384;
    private static final int EXC_CONDITIONAL_FOLD = 32768;
    private static final int FULL_LOWER = 15;
    private static final int CLOSURE_MAX_LENGTH = 15;
    private static final int UNFOLD_ROWS = 0;
    private static final int UNFOLD_ROW_WIDTH = 1;
    private static final int UNFOLD_STRING_WIDTH = 2;
    public static final com.ibm.icu.impl.UCaseProps INSTANCE;

    // ========== МЕТОДЫ ==========

    private UCaseProps() throws java.io.IOException {
        // Байткод инструкций: 9
        // Строковые константы: "ucase.icu"
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.ICUBinary.getRequiredData, com.ibm.icu.impl.UCaseProps.readData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void readData(java.nio.ByteBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 100
        // Строковые константы: "indexes[0] too small in ucase....", "ucase.icu: not enough bytes fo..."
        // Числовые константы: 1665225541
        // Вызовы методов: com.ibm.icu.impl.UCaseProps$IsAcceptable.<init>, com.ibm.icu.impl.ICUBinary.readHeader, java.nio.ByteBuffer.getInt, java.io.IOException.<init>, com.ibm.icu.impl.Trie2_16.createFromSerialized и другие...
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.indexes, com.ibm.icu.impl.UCaseProps.trie, com.ibm.icu.impl.UCaseProps.exceptions, com.ibm.icu.impl.UCaseProps.unfold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addPropertyStarts(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.UnicodeSet.add
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.trie, com.ibm.icu.impl.Trie2$Range.leadSurrogate, com.ibm.icu.impl.Trie2$Range.startCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final int getExceptionsOffset(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static final boolean propsHasException(int arg0) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static final boolean hasSlot(int arg0, int arg1) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static final byte slotOffset(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.flagsOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final long getSlotValueAndOffset(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 51
        // Вызовы методов: com.ibm.icu.impl.UCaseProps.slotOffset, java.lang.String.charAt и другие...
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private final int getSlotValue(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: com.ibm.icu.impl.UCaseProps.slotOffset, java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int tolower(int arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get, com.ibm.icu.impl.UCaseProps.propsHasException, com.ibm.icu.impl.UCaseProps.isUpperOrTitleFromProps, com.ibm.icu.impl.UCaseProps.getDelta, com.ibm.icu.impl.UCaseProps.getExceptionsOffset и другие...
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.trie, com.ibm.icu.impl.UCaseProps.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int toupper(int arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get, com.ibm.icu.impl.UCaseProps.propsHasException, com.ibm.icu.impl.UCaseProps.getTypeFromProps, com.ibm.icu.impl.UCaseProps.getDelta, com.ibm.icu.impl.UCaseProps.getExceptionsOffset и другие...
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.trie, com.ibm.icu.impl.UCaseProps.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int totitle(int arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get, com.ibm.icu.impl.UCaseProps.propsHasException, com.ibm.icu.impl.UCaseProps.getTypeFromProps, com.ibm.icu.impl.UCaseProps.getDelta, com.ibm.icu.impl.UCaseProps.getExceptionsOffset и другие...
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.trie, com.ibm.icu.impl.UCaseProps.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void addCaseClosure(int arg0, com.ibm.icu.text.UnicodeSet arg1) {
        // Байткод инструкций: 250
        // Строковые константы: "i?"
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.add, com.ibm.icu.impl.Trie2_16.get, com.ibm.icu.impl.UCaseProps.propsHasException, com.ibm.icu.impl.UCaseProps.getTypeFromProps, com.ibm.icu.impl.UCaseProps.getDelta и другие...
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.trie, com.ibm.icu.impl.UCaseProps.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final int strcmpMax(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt и другие...
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.unfold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean addStringCaseClosure(java.lang.String arg0, com.ibm.icu.text.UnicodeSet arg1) {
        // Байткод инструкций: 121
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.UCaseProps.strcmpMax, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.UnicodeSet.add, com.ibm.icu.impl.UCaseProps.addCaseClosure и другие...
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.unfold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int getType(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get, com.ibm.icu.impl.UCaseProps.getTypeFromProps
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.trie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getTypeOrIgnorable(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get, com.ibm.icu.impl.UCaseProps.getTypeAndIgnorableFromProps
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.trie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getDotType(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get, com.ibm.icu.impl.UCaseProps.propsHasException, com.ibm.icu.impl.UCaseProps.getExceptionsOffset, java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.trie, com.ibm.icu.impl.UCaseProps.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean isSoftDotted(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.UCaseProps.getDotType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isCaseSensitive(int arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get, com.ibm.icu.impl.UCaseProps.propsHasException, com.ibm.icu.impl.UCaseProps.getExceptionsOffset, java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.trie, com.ibm.icu.impl.UCaseProps.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final int getCaseLocale(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Locale.getLanguage, com.ibm.icu.impl.UCaseProps.getCaseLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final int getCaseLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getLanguage, com.ibm.icu.impl.UCaseProps.getCaseLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int getCaseLocale(java.lang.String arg0) {
        // Байткод инструкций: 89
        // Строковые константы: "en", "tr", "az" и еще 8
        // Вызовы методов: java.lang.String.length, java.lang.String.equals, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final boolean isFollowedByCasedLetter(com.ibm.icu.impl.UCaseProps$ContextIterator arg0, int arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: com.ibm.icu.impl.UCaseProps$ContextIterator.reset, com.ibm.icu.impl.UCaseProps$ContextIterator.next, com.ibm.icu.impl.UCaseProps.getTypeOrIgnorable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final boolean isPrecededBySoftDotted(com.ibm.icu.impl.UCaseProps$ContextIterator arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.impl.UCaseProps$ContextIterator.reset, com.ibm.icu.impl.UCaseProps$ContextIterator.next, com.ibm.icu.impl.UCaseProps.getDotType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final boolean isPrecededBy_I(com.ibm.icu.impl.UCaseProps$ContextIterator arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.impl.UCaseProps$ContextIterator.reset, com.ibm.icu.impl.UCaseProps$ContextIterator.next, com.ibm.icu.impl.UCaseProps.getDotType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final boolean isFollowedByMoreAbove(com.ibm.icu.impl.UCaseProps$ContextIterator arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.impl.UCaseProps$ContextIterator.reset, com.ibm.icu.impl.UCaseProps$ContextIterator.next, com.ibm.icu.impl.UCaseProps.getDotType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final boolean isFollowedByDotAbove(com.ibm.icu.impl.UCaseProps$ContextIterator arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.impl.UCaseProps$ContextIterator.reset, com.ibm.icu.impl.UCaseProps$ContextIterator.next, com.ibm.icu.impl.UCaseProps.getDotType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int toFullLower(int arg0, com.ibm.icu.impl.UCaseProps$ContextIterator arg1, java.lang.Appendable arg2, int arg3) {
        // Байткод инструкций: 290
        // Строковые константы: "i?", "j?", "??" и еще 4
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get, com.ibm.icu.impl.UCaseProps.propsHasException, com.ibm.icu.impl.UCaseProps.isUpperOrTitleFromProps, com.ibm.icu.impl.UCaseProps.getDelta, com.ibm.icu.impl.UCaseProps.getExceptionsOffset и другие...
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.trie, com.ibm.icu.impl.UCaseProps.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final int toUpperOrTitle(int arg0, com.ibm.icu.impl.UCaseProps$ContextIterator arg1, java.lang.Appendable arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 214
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get, com.ibm.icu.impl.UCaseProps.propsHasException, com.ibm.icu.impl.UCaseProps.getTypeFromProps, com.ibm.icu.impl.UCaseProps.getDelta, com.ibm.icu.impl.UCaseProps.getExceptionsOffset и другие...
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.trie, com.ibm.icu.impl.UCaseProps.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int toFullUpper(int arg0, com.ibm.icu.impl.UCaseProps$ContextIterator arg1, java.lang.Appendable arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.UCaseProps.toUpperOrTitle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int toFullTitle(int arg0, com.ibm.icu.impl.UCaseProps$ContextIterator arg1, java.lang.Appendable arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.UCaseProps.toUpperOrTitle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int fold(int arg0, int arg1) {
        // Байткод инструкций: 122
        // Числовые константы: 32768
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get, com.ibm.icu.impl.UCaseProps.propsHasException, com.ibm.icu.impl.UCaseProps.isUpperOrTitleFromProps, com.ibm.icu.impl.UCaseProps.getDelta, com.ibm.icu.impl.UCaseProps.getExceptionsOffset и другие...
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.trie, com.ibm.icu.impl.UCaseProps.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int toFullFolding(int arg0, java.lang.Appendable arg1, int arg2) {
        // Байткод инструкций: 209
        // Строковые константы: "i?"
        // Числовые константы: 32768, 65535
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get, com.ibm.icu.impl.UCaseProps.propsHasException, com.ibm.icu.impl.UCaseProps.isUpperOrTitleFromProps, com.ibm.icu.impl.UCaseProps.getDelta, com.ibm.icu.impl.UCaseProps.getExceptionsOffset и другие...
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.trie, com.ibm.icu.impl.UCaseProps.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean hasBinaryProperty(int arg0, int arg1) {
        // Байткод инструкций: 147
        // Вызовы методов: com.ibm.icu.impl.UCaseProps.getType, com.ibm.icu.impl.UCaseProps.isSoftDotted, com.ibm.icu.impl.UCaseProps.isCaseSensitive, com.ibm.icu.impl.UCaseProps.getTypeOrIgnorable, java.lang.StringBuilder.setLength и другие...
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.dummyStringBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static com.ibm.icu.impl.Trie2_16 getTrie() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.INSTANCE, com.ibm.icu.impl.UCaseProps.trie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static final int getTypeFromProps(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int getTypeAndIgnorableFromProps(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static final boolean isUpperOrTitleFromProps(int arg0) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static final int getDelta(int arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
