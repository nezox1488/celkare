package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/Edits$Iterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Edits$Iterator {

    // ========== ПОЛЯ ==========
    private final char[] array;
    private int index;
    private final int length;
    private int remaining;
    private final boolean onlyChanges_;
    private final boolean coarse;
    private int dir;
    private boolean changed;
    private int oldLength_;
    private int newLength_;
    private int srcIndex;
    private int replIndex;
    private int destIndex;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private Edits$Iterator(char[] arg0, int arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.Edits$Iterator.array, com.ibm.icu.text.Edits$Iterator.length, com.ibm.icu.text.Edits$Iterator.onlyChanges_, com.ibm.icu.text.Edits$Iterator.coarse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int readLength(int arg0) {
        // Байткод инструкций: 127
        // Числовые константы: 32768, 32768, 32768
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.Edits$Iterator.$assertionsDisabled, com.ibm.icu.text.Edits$Iterator.index, com.ibm.icu.text.Edits$Iterator.length, com.ibm.icu.text.Edits$Iterator.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void updateNextIndexes() {
        // Байткод инструкций: 26
        // Доступ к полям: com.ibm.icu.text.Edits$Iterator.srcIndex, com.ibm.icu.text.Edits$Iterator.oldLength_, com.ibm.icu.text.Edits$Iterator.changed, com.ibm.icu.text.Edits$Iterator.replIndex, com.ibm.icu.text.Edits$Iterator.newLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updatePreviousIndexes() {
        // Байткод инструкций: 26
        // Доступ к полям: com.ibm.icu.text.Edits$Iterator.srcIndex, com.ibm.icu.text.Edits$Iterator.oldLength_, com.ibm.icu.text.Edits$Iterator.changed, com.ibm.icu.text.Edits$Iterator.replIndex, com.ibm.icu.text.Edits$Iterator.newLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean noNext() {
        // Байткод инструкций: 14
        // Доступ к полям: com.ibm.icu.text.Edits$Iterator.dir, com.ibm.icu.text.Edits$Iterator.changed, com.ibm.icu.text.Edits$Iterator.newLength_, com.ibm.icu.text.Edits$Iterator.oldLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean next() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Edits$Iterator.next
        // Доступ к полям: com.ibm.icu.text.Edits$Iterator.onlyChanges_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean next(boolean arg0) {
        // Байткод инструкций: 316
        // Вызовы методов: com.ibm.icu.text.Edits$Iterator.updateNextIndexes, com.ibm.icu.text.Edits$Iterator.noNext, java.lang.AssertionError.<init>, com.ibm.icu.text.Edits$Iterator.readLength и другие...
        // Доступ к полям: com.ibm.icu.text.Edits$Iterator.dir, com.ibm.icu.text.Edits$Iterator.remaining, com.ibm.icu.text.Edits$Iterator.index, com.ibm.icu.text.Edits$Iterator.length, com.ibm.icu.text.Edits$Iterator.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean previous() {
        // Байткод инструкций: 386
        // Вызовы методов: com.ibm.icu.text.Edits$Iterator.updateNextIndexes, java.lang.AssertionError.<init>, com.ibm.icu.text.Edits$Iterator.updatePreviousIndexes, com.ibm.icu.text.Edits$Iterator.noNext, com.ibm.icu.text.Edits$Iterator.readLength и другие...
        // Доступ к полям: com.ibm.icu.text.Edits$Iterator.dir, com.ibm.icu.text.Edits$Iterator.remaining, com.ibm.icu.text.Edits$Iterator.index, com.ibm.icu.text.Edits$Iterator.array, com.ibm.icu.text.Edits$Iterator.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean findSourceIndex(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.Edits$Iterator.findIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean findDestinationIndex(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.Edits$Iterator.findIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int findIndex(int arg0, boolean arg1) {
        // Байткод инструкций: 329
        // Вызовы методов: com.ibm.icu.text.Edits$Iterator.previous, java.lang.AssertionError.<init>, com.ibm.icu.text.Edits$Iterator.next и другие...
        // Доступ к полям: com.ibm.icu.text.Edits$Iterator.srcIndex, com.ibm.icu.text.Edits$Iterator.oldLength_, com.ibm.icu.text.Edits$Iterator.destIndex, com.ibm.icu.text.Edits$Iterator.newLength_, com.ibm.icu.text.Edits$Iterator.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int destinationIndexFromSourceIndex(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.ibm.icu.text.Edits$Iterator.findIndex
        // Доступ к полям: com.ibm.icu.text.Edits$Iterator.srcIndex, com.ibm.icu.text.Edits$Iterator.destIndex, com.ibm.icu.text.Edits$Iterator.changed, com.ibm.icu.text.Edits$Iterator.newLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int sourceIndexFromDestinationIndex(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.ibm.icu.text.Edits$Iterator.findIndex
        // Доступ к полям: com.ibm.icu.text.Edits$Iterator.destIndex, com.ibm.icu.text.Edits$Iterator.srcIndex, com.ibm.icu.text.Edits$Iterator.changed, com.ibm.icu.text.Edits$Iterator.oldLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean hasChange() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.Edits$Iterator.changed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int oldLength() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.Edits$Iterator.oldLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int newLength() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.Edits$Iterator.newLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int sourceIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.Edits$Iterator.srcIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int replacementIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.Edits$Iterator.replIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int destinationIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.Edits$Iterator.destIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 99
        // Строковые константы: "{ src[", "..", "] ? dest[" и еще 6
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.text.Edits$Iterator.srcIndex, com.ibm.icu.text.Edits$Iterator.oldLength_, com.ibm.icu.text.Edits$Iterator.changed, com.ibm.icu.text.Edits$Iterator.destIndex, com.ibm.icu.text.Edits$Iterator.newLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Edits$Iterator(char[] arg0, int arg1, boolean arg2, boolean arg3, com.ibm.icu.text.Edits$1 arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.Edits$Iterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
