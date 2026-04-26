package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/CompactCharArray.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CompactCharArray implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    public static final int UNICODECOUNT = 65536;
    public static final int BLOCKSHIFT = 5;
    static final int BLOCKCOUNT = 32;
    static final int INDEXSHIFT = 11;
    static final int INDEXCOUNT = 2048;
    static final int BLOCKMASK = 31;
    private char[] values;
    private char[] indices;
    private int[] hashes;
    private boolean isCompact;
    char defaultValue;

    // ========== МЕТОДЫ ==========

    public CompactCharArray() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.CompactCharArray.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CompactCharArray(char arg0) {
        // Байткод инструкций: 57
        // Числовые константы: 65536, 65536
        // Вызовы методов: java.lang.Object.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.CompactCharArray.values, com.ibm.icu.util.CompactCharArray.indices, com.ibm.icu.util.CompactCharArray.hashes, com.ibm.icu.util.CompactCharArray.isCompact, com.ibm.icu.util.CompactCharArray.defaultValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CompactCharArray(char[] arg0, char[] arg1) {
        // Байткод инструкций: 47
        // Строковые константы: "Index out of bounds.", "Index out of bounds."
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.util.CompactCharArray.indices, com.ibm.icu.util.CompactCharArray.values, com.ibm.icu.util.CompactCharArray.isCompact
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CompactCharArray(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.Utility.RLEStringToCharArray, com.ibm.icu.util.CompactCharArray.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char elementAt(char arg0) {
        // Байткод инструкций: 28
        // Числовые константы: 65535
        // Доступ к полям: com.ibm.icu.util.CompactCharArray.indices, com.ibm.icu.util.CompactCharArray.values, com.ibm.icu.util.CompactCharArray.defaultValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void setElementAt(char arg0, char arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.util.CompactCharArray.expand, com.ibm.icu.util.CompactCharArray.touchBlock
        // Доступ к полям: com.ibm.icu.util.CompactCharArray.isCompact, com.ibm.icu.util.CompactCharArray.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setElementAt(char arg0, char arg1, char arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.util.CompactCharArray.expand, com.ibm.icu.util.CompactCharArray.touchBlock
        // Доступ к полям: com.ibm.icu.util.CompactCharArray.isCompact, com.ibm.icu.util.CompactCharArray.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void compact() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.CompactCharArray.compact
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void compact(boolean arg0) {
        // Байткод инструкций: 172
        // Числовые константы: 65535, 65536, 65535, 65535, 65535
        // Вызовы методов: com.ibm.icu.util.CompactCharArray.blockTouched, com.ibm.icu.util.CompactCharArray.arrayRegionMatches, com.ibm.icu.util.CompactCharArray.FindOverlappingPosition, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.ibm.icu.util.CompactCharArray.isCompact, com.ibm.icu.util.CompactCharArray.values, com.ibm.icu.util.CompactCharArray.indices, com.ibm.icu.util.CompactCharArray.hashes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int FindOverlappingPosition(int arg0, char[] arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: com.ibm.icu.util.CompactCharArray.arrayRegionMatches
        // Доступ к полям: com.ibm.icu.util.CompactCharArray.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static final boolean arrayRegionMatches(char[] arg0, int arg1, char[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 31
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final void touchBlock(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Доступ к полям: com.ibm.icu.util.CompactCharArray.hashes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final boolean blockTouched(int arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.util.CompactCharArray.hashes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char[] getIndexArray() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.CompactCharArray.indices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char[] getValueArray() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.CompactCharArray.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Object.clone, [C.clone, [I.clone, com.ibm.icu.util.ICUCloneNotSupportedException.<init>
        // Доступ к полям: com.ibm.icu.util.CompactCharArray.values, com.ibm.icu.util.CompactCharArray.indices, com.ibm.icu.util.CompactCharArray.hashes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 45
        // Числовые константы: 65536
        // Вызовы методов: java.lang.Object.getClass, com.ibm.icu.util.CompactCharArray.elementAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: com.ibm.icu.util.CompactCharArray.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void expand() {
        // Байткод инструкций: 54
        // Числовые константы: 65536, 65536
        // Вызовы методов: com.ibm.icu.util.CompactCharArray.elementAt и другие...
        // Доступ к полям: com.ibm.icu.util.CompactCharArray.isCompact, com.ibm.icu.util.CompactCharArray.hashes, com.ibm.icu.util.CompactCharArray.indices, com.ibm.icu.util.CompactCharArray.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
