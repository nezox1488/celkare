package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/Edits.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Edits {

    // ========== ПОЛЯ ==========
    private static final int MAX_UNCHANGED_LENGTH = 4096;
    private static final int MAX_UNCHANGED = 4095;
    private static final int MAX_SHORT_CHANGE_OLD_LENGTH = 6;
    private static final int MAX_SHORT_CHANGE_NEW_LENGTH = 7;
    private static final int SHORT_CHANGE_NUM_MASK = 511;
    private static final int MAX_SHORT_CHANGE = 28671;
    private static final int LENGTH_IN_1TRAIL = 61;
    private static final int LENGTH_IN_2TRAIL = 62;
    private static final int STACK_CAPACITY = 100;
    private char[] array;
    private int length;
    private int delta;
    private int numChanges;

    // ========== МЕТОДЫ ==========

    public Edits() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.Edits.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.text.Edits.numChanges, com.ibm.icu.text.Edits.delta, com.ibm.icu.text.Edits.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setLastUnit(int arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.text.Edits.array, com.ibm.icu.text.Edits.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int lastUnit() {
        // Байткод инструкций: 15
        // Числовые константы: 65535
        // Доступ к полям: com.ibm.icu.text.Edits.length, com.ibm.icu.text.Edits.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void addUnchanged(int arg0) {
        // Байткод инструкций: 63
        // Строковые константы: "addUnchanged(", "): length must not be negative"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.Edits.lastUnit и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addReplace(int arg0, int arg1) {
        // Байткод инструкций: 294
        // Строковые константы: "addReplace(", ", ", "): both lengths must be non-ne..."
        // Числовые константы: 2147483647, -2147483648, 32768, 32768, 32768 и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.lang.IndexOutOfBoundsException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.Edits.numChanges, com.ibm.icu.text.Edits.delta, com.ibm.icu.text.Edits.array, com.ibm.icu.text.Edits.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void append(int arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.text.Edits.growArray
        // Доступ к полям: com.ibm.icu.text.Edits.length, com.ibm.icu.text.Edits.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean growArray() {
        // Байткод инструкций: 55
        // Числовые константы: 2147483647, 1073741823, 2147483647
        // Вызовы методов: java.nio.BufferOverflowException.<init>, java.util.Arrays.copyOf и другие...
        // Доступ к полям: com.ibm.icu.text.Edits.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int lengthDelta() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.Edits.delta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean hasChanges() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.text.Edits.numChanges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int numberOfChanges() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.Edits.numChanges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.Edits$Iterator getCoarseChangesIterator() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.Edits$Iterator.<init>
        // Доступ к полям: com.ibm.icu.text.Edits.array, com.ibm.icu.text.Edits.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.Edits$Iterator getCoarseIterator() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.Edits$Iterator.<init>
        // Доступ к полям: com.ibm.icu.text.Edits.array, com.ibm.icu.text.Edits.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.Edits$Iterator getFineChangesIterator() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.Edits$Iterator.<init>
        // Доступ к полям: com.ibm.icu.text.Edits.array, com.ibm.icu.text.Edits.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.Edits$Iterator getFineIterator() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.Edits$Iterator.<init>
        // Доступ к полям: com.ibm.icu.text.Edits.array, com.ibm.icu.text.Edits.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.Edits mergeAndAppend(com.ibm.icu.text.Edits arg0, com.ibm.icu.text.Edits arg1) {
        // Байткод инструкций: 297
        // Строковые константы: "The ab output string is shorte...", "The bc input string is shorter..."
        // Вызовы методов: com.ibm.icu.text.Edits.getFineIterator, com.ibm.icu.text.Edits$Iterator.next, com.ibm.icu.text.Edits$Iterator.oldLength, com.ibm.icu.text.Edits$Iterator.newLength, com.ibm.icu.text.Edits$Iterator.hasChange и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
