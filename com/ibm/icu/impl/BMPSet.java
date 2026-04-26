package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/BMPSet.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class BMPSet {

    // ========== ПОЛЯ ==========
    public static int U16_SURROGATE_OFFSET;
    private boolean[] latin1Contains;
    private int[] table7FF;
    private int[] bmpBlockBits;
    private int[] list4kStarts;
    private final int[] list;
    private final int listLength;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public BMPSet(int[] arg0, int arg1) {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.BMPSet.findCodePoint, com.ibm.icu.impl.BMPSet.initBits и другие...
        // Доступ к полям: com.ibm.icu.impl.BMPSet.list, com.ibm.icu.impl.BMPSet.listLength, com.ibm.icu.impl.BMPSet.latin1Contains, com.ibm.icu.impl.BMPSet.table7FF, com.ibm.icu.impl.BMPSet.bmpBlockBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BMPSet(com.ibm.icu.impl.BMPSet arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Object.<init>, [Z.clone, [I.clone
        // Доступ к полям: com.ibm.icu.impl.BMPSet.list, com.ibm.icu.impl.BMPSet.listLength, com.ibm.icu.impl.BMPSet.latin1Contains, com.ibm.icu.impl.BMPSet.table7FF, com.ibm.icu.impl.BMPSet.bmpBlockBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(int arg0) {
        // Байткод инструкций: 105
        // Числовые константы: 55296, 57344, 65535, 65537, 1114111
        // Вызовы методов: com.ibm.icu.impl.BMPSet.containsSlow и другие...
        // Доступ к полям: com.ibm.icu.impl.BMPSet.latin1Contains, com.ibm.icu.impl.BMPSet.table7FF, com.ibm.icu.impl.BMPSet.bmpBlockBits, com.ibm.icu.impl.BMPSet.list4kStarts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int span(java.lang.CharSequence arg0, int arg1, com.ibm.icu.text.UnicodeSet$SpanCondition arg2, com.ibm.icu.util.OutputInt arg3) {
        // Байткод инструкций: 275
        // Числовые константы: 55296, 56320, 56320, 57344, 65537 и еще 5
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.ibm.icu.impl.BMPSet.containsSlow, java.lang.Character.toCodePoint и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet$SpanCondition.NOT_CONTAINED, com.ibm.icu.impl.BMPSet.latin1Contains, com.ibm.icu.impl.BMPSet.table7FF, com.ibm.icu.impl.BMPSet.bmpBlockBits, com.ibm.icu.impl.BMPSet.list4kStarts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int spanBack(java.lang.CharSequence arg0, int arg1, com.ibm.icu.text.UnicodeSet$SpanCondition arg2) {
        // Байткод инструкций: 254
        // Числовые константы: 55296, 56320, 55296, 56320, 65537 и еще 5
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.impl.BMPSet.containsSlow, java.lang.Character.toCodePoint и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet$SpanCondition.NOT_CONTAINED, com.ibm.icu.impl.BMPSet.latin1Contains, com.ibm.icu.impl.BMPSet.table7FF, com.ibm.icu.impl.BMPSet.bmpBlockBits, com.ibm.icu.impl.BMPSet.list4kStarts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void set32x64Bits(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 138
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.BMPSet.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initBits() {
        // Байткод инструкций: 221
        // Числовые константы: 1114112, 1114112, 65536, 65536, 65536 и еще 4
        // Вызовы методов: com.ibm.icu.impl.BMPSet.set32x64Bits и другие...
        // Доступ к полям: com.ibm.icu.impl.BMPSet.list, com.ibm.icu.impl.BMPSet.listLength, com.ibm.icu.impl.BMPSet.latin1Contains, com.ibm.icu.impl.BMPSet.table7FF, com.ibm.icu.impl.BMPSet.bmpBlockBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int findCodePoint(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 52
        // Доступ к полям: com.ibm.icu.impl.BMPSet.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final boolean containsSlow(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.BMPSet.findCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
