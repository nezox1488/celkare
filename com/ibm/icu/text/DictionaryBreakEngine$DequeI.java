package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/DictionaryBreakEngine$DequeI.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class DictionaryBreakEngine$DequeI implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private int[] data;
    private int lastIdx;
    private int firstIdx;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    DictionaryBreakEngine$DequeI() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine$DequeI.data, com.ibm.icu.text.DictionaryBreakEngine$DequeI.lastIdx, com.ibm.icu.text.DictionaryBreakEngine$DequeI.firstIdx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.clone, [I.clone
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine$DequeI.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int size() {
        // Байткод инструкций: 6
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine$DequeI.firstIdx, com.ibm.icu.text.DictionaryBreakEngine$DequeI.lastIdx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean isEmpty() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.DictionaryBreakEngine$DequeI.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void grow() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine$DequeI.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void offer(int arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine$DequeI.$assertionsDisabled, com.ibm.icu.text.DictionaryBreakEngine$DequeI.lastIdx, com.ibm.icu.text.DictionaryBreakEngine$DequeI.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void push(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.text.DictionaryBreakEngine$DequeI.grow
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine$DequeI.firstIdx, com.ibm.icu.text.DictionaryBreakEngine$DequeI.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int pop() {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.text.DictionaryBreakEngine$DequeI.size, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine$DequeI.$assertionsDisabled, com.ibm.icu.text.DictionaryBreakEngine$DequeI.data, com.ibm.icu.text.DictionaryBreakEngine$DequeI.firstIdx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int peek() {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.text.DictionaryBreakEngine$DequeI.size, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine$DequeI.$assertionsDisabled, com.ibm.icu.text.DictionaryBreakEngine$DequeI.data, com.ibm.icu.text.DictionaryBreakEngine$DequeI.firstIdx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int peekLast() {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.DictionaryBreakEngine$DequeI.size, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine$DequeI.$assertionsDisabled, com.ibm.icu.text.DictionaryBreakEngine$DequeI.data, com.ibm.icu.text.DictionaryBreakEngine$DequeI.lastIdx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int pollLast() {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.text.DictionaryBreakEngine$DequeI.size, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine$DequeI.$assertionsDisabled, com.ibm.icu.text.DictionaryBreakEngine$DequeI.data, com.ibm.icu.text.DictionaryBreakEngine$DequeI.lastIdx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean contains(int arg0) {
        // Байткод инструкций: 22
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine$DequeI.lastIdx, com.ibm.icu.text.DictionaryBreakEngine$DequeI.firstIdx, com.ibm.icu.text.DictionaryBreakEngine$DequeI.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int elementAt(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.text.DictionaryBreakEngine$DequeI.size, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine$DequeI.$assertionsDisabled, com.ibm.icu.text.DictionaryBreakEngine$DequeI.data, com.ibm.icu.text.DictionaryBreakEngine$DequeI.lastIdx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void removeAllElements() {
        // Байткод инструкций: 7
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine$DequeI.firstIdx, com.ibm.icu.text.DictionaryBreakEngine$DequeI.lastIdx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
