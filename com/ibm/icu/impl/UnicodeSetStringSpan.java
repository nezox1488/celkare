package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/UnicodeSetStringSpan.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class UnicodeSetStringSpan {

    // ========== ПОЛЯ ==========
    public static final int WITH_COUNT = 64;
    public static final int FWD = 32;
    public static final int BACK = 16;
    public static final int CONTAINED = 2;
    public static final int NOT_CONTAINED = 1;
    public static final int ALL = 127;
    public static final int FWD_UTF16_CONTAINED = 34;
    public static final int FWD_UTF16_NOT_CONTAINED = 33;
    public static final int BACK_UTF16_CONTAINED = 18;
    public static final int BACK_UTF16_NOT_CONTAINED = 17;
    static final short ALL_CP_CONTAINED = 255;
    static final short LONG_SPAN = 254;
    private com.ibm.icu.text.UnicodeSet spanSet;
    private com.ibm.icu.text.UnicodeSet spanNotSet;
    private java.util.ArrayList strings;
    private short[] spanLengths;
    private final int maxLength16;
    private boolean someRelevant;
    private boolean all;
    private com.ibm.icu.impl.UnicodeSetStringSpan$OffsetList offsets;

    // ========== МЕТОДЫ ==========

    public UnicodeSetStringSpan(com.ibm.icu.text.UnicodeSet arg0, java.util.ArrayList arg1, int arg2) {
        // Байткод инструкций: 280
        // Числовые константы: 1114111
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.retainAll, com.ibm.icu.impl.UnicodeSetStringSpan$OffsetList.<init>, java.util.ArrayList.size и другие...
        // Доступ к полям: com.ibm.icu.impl.UnicodeSetStringSpan.spanSet, com.ibm.icu.impl.UnicodeSetStringSpan.strings, com.ibm.icu.impl.UnicodeSetStringSpan.all, com.ibm.icu.impl.UnicodeSetStringSpan.spanNotSet, com.ibm.icu.impl.UnicodeSetStringSpan.offsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UnicodeSetStringSpan(com.ibm.icu.impl.UnicodeSetStringSpan arg0, java.util.ArrayList arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.Utility.sameObjects, com.ibm.icu.text.UnicodeSet.clone, com.ibm.icu.impl.UnicodeSetStringSpan$OffsetList.<init>, [S.clone и другие...
        // Доступ к полям: com.ibm.icu.impl.UnicodeSetStringSpan.spanSet, com.ibm.icu.impl.UnicodeSetStringSpan.strings, com.ibm.icu.impl.UnicodeSetStringSpan.maxLength16, com.ibm.icu.impl.UnicodeSetStringSpan.someRelevant, com.ibm.icu.impl.UnicodeSetStringSpan.all
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean needsStringSpanUTF16() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.UnicodeSetStringSpan.someRelevant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.contains
        // Доступ к полям: com.ibm.icu.impl.UnicodeSetStringSpan.spanSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void addToSpanNotSet(int arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: com.ibm.icu.impl.Utility.sameObjects, com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.text.UnicodeSet.cloneAsThawed, com.ibm.icu.text.UnicodeSet.add
        // Доступ к полям: com.ibm.icu.impl.UnicodeSetStringSpan.spanNotSet, com.ibm.icu.impl.UnicodeSetStringSpan.spanSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int span(java.lang.CharSequence arg0, int arg1, com.ibm.icu.text.UnicodeSet$SpanCondition arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.ibm.icu.impl.UnicodeSetStringSpan.spanNot, com.ibm.icu.text.UnicodeSet.span, java.lang.CharSequence.length, com.ibm.icu.impl.UnicodeSetStringSpan.spanWithStrings
        // Доступ к полям: com.ibm.icu.text.UnicodeSet$SpanCondition.NOT_CONTAINED, com.ibm.icu.impl.UnicodeSetStringSpan.spanSet, com.ibm.icu.text.UnicodeSet$SpanCondition.CONTAINED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private synchronized int spanWithStrings(java.lang.CharSequence arg0, int arg1, int arg2, com.ibm.icu.text.UnicodeSet$SpanCondition arg3) {
        // Байткод инструкций: 315
        // Вызовы методов: com.ibm.icu.impl.UnicodeSetStringSpan$OffsetList.setMaxLength, java.lang.CharSequence.length, java.util.ArrayList.size, java.util.ArrayList.get, java.lang.String.length и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet$SpanCondition.CONTAINED, com.ibm.icu.impl.UnicodeSetStringSpan.maxLength16, com.ibm.icu.impl.UnicodeSetStringSpan.offsets, com.ibm.icu.impl.UnicodeSetStringSpan.strings, com.ibm.icu.impl.UnicodeSetStringSpan.spanLengths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int spanAndCount(java.lang.CharSequence arg0, int arg1, com.ibm.icu.text.UnicodeSet$SpanCondition arg2, com.ibm.icu.util.OutputInt arg3) {
        // Байткод инструкций: 111
        // Вызовы методов: com.ibm.icu.impl.UnicodeSetStringSpan.spanNot, com.ibm.icu.impl.UnicodeSetStringSpan.spanContainedAndCount, java.util.ArrayList.size, java.lang.CharSequence.length, com.ibm.icu.impl.UnicodeSetStringSpan.spanOne и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet$SpanCondition.NOT_CONTAINED, com.ibm.icu.text.UnicodeSet$SpanCondition.CONTAINED, com.ibm.icu.impl.UnicodeSetStringSpan.strings, com.ibm.icu.impl.UnicodeSetStringSpan.spanSet, com.ibm.icu.util.OutputInt.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private synchronized int spanContainedAndCount(java.lang.CharSequence arg0, int arg1, com.ibm.icu.util.OutputInt arg2) {
        // Байткод инструкций: 117
        // Вызовы методов: com.ibm.icu.impl.UnicodeSetStringSpan$OffsetList.setMaxLength, java.util.ArrayList.size, java.lang.CharSequence.length, com.ibm.icu.impl.UnicodeSetStringSpan.spanOne, com.ibm.icu.impl.UnicodeSetStringSpan$OffsetList.addOffsetAndCount и другие...
        // Доступ к полям: com.ibm.icu.impl.UnicodeSetStringSpan.offsets, com.ibm.icu.impl.UnicodeSetStringSpan.maxLength16, com.ibm.icu.impl.UnicodeSetStringSpan.strings, com.ibm.icu.impl.UnicodeSetStringSpan.spanSet, com.ibm.icu.util.OutputInt.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized int spanBack(java.lang.CharSequence arg0, int arg1, com.ibm.icu.text.UnicodeSet$SpanCondition arg2) {
        // Байткод инструкций: 321
        // Вызовы методов: com.ibm.icu.impl.UnicodeSetStringSpan.spanNotBack, com.ibm.icu.text.UnicodeSet.spanBack, com.ibm.icu.impl.UnicodeSetStringSpan$OffsetList.setMaxLength, java.util.ArrayList.size, java.util.ArrayList.get и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet$SpanCondition.NOT_CONTAINED, com.ibm.icu.impl.UnicodeSetStringSpan.spanSet, com.ibm.icu.text.UnicodeSet$SpanCondition.CONTAINED, com.ibm.icu.impl.UnicodeSetStringSpan.maxLength16, com.ibm.icu.impl.UnicodeSetStringSpan.offsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int spanNot(java.lang.CharSequence arg0, int arg1, com.ibm.icu.util.OutputInt arg2) {
        // Байткод инструкций: 126
        // Вызовы методов: java.lang.CharSequence.length, java.util.ArrayList.size, com.ibm.icu.text.UnicodeSet.span, com.ibm.icu.text.UnicodeSet.spanAndCount, com.ibm.icu.impl.UnicodeSetStringSpan.spanOne и другие...
        // Доступ к полям: com.ibm.icu.impl.UnicodeSetStringSpan.strings, com.ibm.icu.impl.UnicodeSetStringSpan.spanNotSet, com.ibm.icu.text.UnicodeSet$SpanCondition.NOT_CONTAINED, com.ibm.icu.util.OutputInt.value, com.ibm.icu.impl.UnicodeSetStringSpan.spanSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int spanNotBack(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 79
        // Вызовы методов: java.util.ArrayList.size, com.ibm.icu.text.UnicodeSet.spanBack, com.ibm.icu.impl.UnicodeSetStringSpan.spanOneBack, java.util.ArrayList.get, java.lang.String.length и другие...
        // Доступ к полям: com.ibm.icu.impl.UnicodeSetStringSpan.strings, com.ibm.icu.impl.UnicodeSetStringSpan.spanNotSet, com.ibm.icu.text.UnicodeSet$SpanCondition.NOT_CONTAINED, com.ibm.icu.impl.UnicodeSetStringSpan.spanSet, com.ibm.icu.impl.UnicodeSetStringSpan.spanLengths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static short makeSpanLengthByte(int arg0) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean matches16(java.lang.CharSequence arg0, int arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.CharSequence.charAt, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean matches16CPB(java.lang.CharSequence arg0, int arg1, int arg2, java.lang.String arg3, int arg4) {
        // Байткод инструкций: 50
        // Вызовы методов: com.ibm.icu.impl.UnicodeSetStringSpan.matches16, java.lang.CharSequence.charAt, java.lang.Character.isHighSurrogate, java.lang.Character.isLowSurrogate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int spanOne(com.ibm.icu.text.UnicodeSet arg0, java.lang.CharSequence arg1, int arg2, int arg3) {
        // Байткод инструкций: 47
        // Числовые константы: 55296, 56319
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.text.UTF16.isTrailSurrogate, java.lang.Character.toCodePoint, com.ibm.icu.text.UnicodeSet.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int spanOneBack(com.ibm.icu.text.UnicodeSet arg0, java.lang.CharSequence arg1, int arg2) {
        // Байткод инструкций: 49
        // Числовые константы: 56320, 57343
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.text.UTF16.isLeadSurrogate, java.lang.Character.toCodePoint, com.ibm.icu.text.UnicodeSet.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
