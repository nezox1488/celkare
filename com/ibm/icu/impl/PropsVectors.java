package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/PropsVectors.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PropsVectors {

    // ========== ПОЛЯ ==========
    private int[] v;
    private int columns;
    private int maxRows;
    private int rows;
    private int prevRow;
    private boolean isCompacted;
    public static final int FIRST_SPECIAL_CP = 1114112;
    public static final int INITIAL_VALUE_CP = 1114112;
    public static final int ERROR_VALUE_CP = 1114113;
    public static final int MAX_CP = 1114113;
    public static final int INITIAL_ROWS = 4096;
    public static final int MEDIUM_ROWS = 65536;
    public static final int MAX_ROWS = 1114114;

    // ========== МЕТОДЫ ==========

    private boolean areElementsSame(int arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 26
        // Доступ к полям: com.ibm.icu.impl.PropsVectors.v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int findRow(int arg0) {
        // Байткод инструкций: 182
        // Доступ к полям: com.ibm.icu.impl.PropsVectors.prevRow, com.ibm.icu.impl.PropsVectors.columns, com.ibm.icu.impl.PropsVectors.v, com.ibm.icu.impl.PropsVectors.rows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public PropsVectors(int arg0) {
        // Байткод инструкций: 84
        // Строковые константы: "numOfColumns need to be no les..."
        // Числовые константы: 1114112, 1114112, 1114113
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.PropsVectors.columns, com.ibm.icu.impl.PropsVectors.v, com.ibm.icu.impl.PropsVectors.maxRows, com.ibm.icu.impl.PropsVectors.rows, com.ibm.icu.impl.PropsVectors.prevRow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setValue(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 322
        // Строковые константы: "Shouldn't be called aftercompa...", "MAX_ROWS exceeded! Increase it..."
        // Числовые константы: 1114113, 65536, 65536, 1114114, 1114114
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.IllegalStateException.<init>, com.ibm.icu.impl.PropsVectors.findRow, java.lang.IndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.ibm.icu.impl.PropsVectors.columns, com.ibm.icu.impl.PropsVectors.isCompacted, com.ibm.icu.impl.PropsVectors.v, com.ibm.icu.impl.PropsVectors.rows, com.ibm.icu.impl.PropsVectors.maxRows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getValue(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Числовые константы: 1114113
        // Вызовы методов: com.ibm.icu.impl.PropsVectors.findRow
        // Доступ к полям: com.ibm.icu.impl.PropsVectors.isCompacted, com.ibm.icu.impl.PropsVectors.columns, com.ibm.icu.impl.PropsVectors.v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int[] getRow(int arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "Illegal Invocation of the meth...", "rowIndex out of bound!"
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.lang.IllegalArgumentException.<init>, java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.impl.PropsVectors.isCompacted, com.ibm.icu.impl.PropsVectors.rows, com.ibm.icu.impl.PropsVectors.columns, com.ibm.icu.impl.PropsVectors.v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getRowStart(int arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Illegal Invocation of the meth...", "rowIndex out of bound!"
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.impl.PropsVectors.isCompacted, com.ibm.icu.impl.PropsVectors.rows, com.ibm.icu.impl.PropsVectors.v, com.ibm.icu.impl.PropsVectors.columns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRowEnd(int arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "Illegal Invocation of the meth...", "rowIndex out of bound!"
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.impl.PropsVectors.isCompacted, com.ibm.icu.impl.PropsVectors.rows, com.ibm.icu.impl.PropsVectors.v, com.ibm.icu.impl.PropsVectors.columns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void compact(com.ibm.icu.impl.PropsVectors$CompactHandler arg0) {
        // Байткод инструкций: 200
        // Числовые константы: 1114112, 1114113, 1114112
        // Вызовы методов: java.lang.Integer.valueOf, com.ibm.icu.impl.PropsVectors$1.<init>, java.util.Arrays.sort, java.lang.Integer.intValue, com.ibm.icu.impl.PropsVectors.areElementsSame и другие...
        // Доступ к полям: com.ibm.icu.impl.PropsVectors.isCompacted, com.ibm.icu.impl.PropsVectors.columns, com.ibm.icu.impl.PropsVectors.rows, com.ibm.icu.impl.PropsVectors.v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int[] getCompactedArray() {
        // Байткод инструкций: 12
        // Строковые константы: "Illegal Invocation of the meth..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.ibm.icu.impl.PropsVectors.isCompacted, com.ibm.icu.impl.PropsVectors.v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getCompactedRows() {
        // Байткод инструкций: 12
        // Строковые константы: "Illegal Invocation of the meth..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.ibm.icu.impl.PropsVectors.isCompacted, com.ibm.icu.impl.PropsVectors.rows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getCompactedColumns() {
        // Байткод инструкций: 14
        // Строковые константы: "Illegal Invocation of the meth..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.ibm.icu.impl.PropsVectors.isCompacted, com.ibm.icu.impl.PropsVectors.columns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.impl.IntTrie compactToTrieWithRowIndexes() {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.impl.PVecToTrieCompactHandler.<init>, com.ibm.icu.impl.PropsVectors.compact, com.ibm.icu.impl.PropsVectors$DefaultGetFoldedValue.<init>, com.ibm.icu.impl.PropsVectors$DefaultGetFoldingOffset.<init>, com.ibm.icu.impl.IntTrieBuilder.serialize
        // Доступ к полям: com.ibm.icu.impl.PVecToTrieCompactHandler.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(com.ibm.icu.impl.PropsVectors arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.PropsVectors.columns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int[] access$100(com.ibm.icu.impl.PropsVectors arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.PropsVectors.v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
