package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/CompactByteArray.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CompactByteArray implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    public static final int UNICODECOUNT = 65536;
    private static final int BLOCKSHIFT = 7;
    private static final int BLOCKCOUNT = 128;
    private static final int INDEXSHIFT = 9;
    private static final int INDEXCOUNT = 512;
    private static final int BLOCKMASK = 127;
    private byte[] values;
    private char[] indices;
    private int[] hashes;
    private boolean isCompact;
    byte defaultValue;

    // ========== МЕТОДЫ ==========

    public CompactByteArray() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.CompactByteArray.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CompactByteArray(byte arg0) {
        // Байткод инструкций: 57
        // Числовые константы: 65536, 65536
        // Вызовы методов: java.lang.Object.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.CompactByteArray.values, com.ibm.icu.util.CompactByteArray.indices, com.ibm.icu.util.CompactByteArray.hashes, com.ibm.icu.util.CompactByteArray.isCompact, com.ibm.icu.util.CompactByteArray.defaultValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CompactByteArray(char[] arg0, byte[] arg1) {
        // Байткод инструкций: 47
        // Строковые константы: "Index out of bounds.", "Index out of bounds."
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.util.CompactByteArray.indices, com.ibm.icu.util.CompactByteArray.values, com.ibm.icu.util.CompactByteArray.isCompact
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CompactByteArray(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.Utility.RLEStringToCharArray, com.ibm.icu.impl.Utility.RLEStringToByteArray, com.ibm.icu.util.CompactByteArray.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte elementAt(char arg0) {
        // Байткод инструкций: 16
        // Числовые константы: 65535
        // Доступ к полям: com.ibm.icu.util.CompactByteArray.values, com.ibm.icu.util.CompactByteArray.indices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setElementAt(char arg0, byte arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.util.CompactByteArray.expand, com.ibm.icu.util.CompactByteArray.touchBlock
        // Доступ к полям: com.ibm.icu.util.CompactByteArray.isCompact, com.ibm.icu.util.CompactByteArray.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setElementAt(char arg0, char arg1, byte arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.util.CompactByteArray.expand, com.ibm.icu.util.CompactByteArray.touchBlock
        // Доступ к полям: com.ibm.icu.util.CompactByteArray.isCompact, com.ibm.icu.util.CompactByteArray.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void compact() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.CompactByteArray.compact
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void compact(boolean arg0) {
        // Байткод инструкций: 142
        // Числовые константы: 65535, 65535, 65535, 65535
        // Вызовы методов: com.ibm.icu.util.CompactByteArray.blockTouched, com.ibm.icu.util.CompactByteArray.arrayRegionMatches, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.ibm.icu.util.CompactByteArray.isCompact, com.ibm.icu.util.CompactByteArray.indices, com.ibm.icu.util.CompactByteArray.hashes, com.ibm.icu.util.CompactByteArray.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static final boolean arrayRegionMatches(byte[] arg0, int arg1, byte[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 31
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final void touchBlock(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Доступ к полям: com.ibm.icu.util.CompactByteArray.hashes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final boolean blockTouched(int arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.util.CompactByteArray.hashes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char[] getIndexArray() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.CompactByteArray.indices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getValueArray() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.CompactByteArray.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Object.clone, [B.clone, [C.clone, [I.clone, com.ibm.icu.util.ICUCloneNotSupportedException.<init>
        // Доступ к полям: com.ibm.icu.util.CompactByteArray.values, com.ibm.icu.util.CompactByteArray.indices, com.ibm.icu.util.CompactByteArray.hashes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 45
        // Числовые константы: 65536
        // Вызовы методов: java.lang.Object.getClass, com.ibm.icu.util.CompactByteArray.elementAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: com.ibm.icu.util.CompactByteArray.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void expand() {
        // Байткод инструкций: 62
        // Числовые константы: 65536, 65536
        // Вызовы методов: com.ibm.icu.util.CompactByteArray.elementAt, com.ibm.icu.util.CompactByteArray.touchBlock и другие...
        // Доступ к полям: com.ibm.icu.util.CompactByteArray.isCompact, com.ibm.icu.util.CompactByteArray.hashes, com.ibm.icu.util.CompactByteArray.indices, com.ibm.icu.util.CompactByteArray.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
