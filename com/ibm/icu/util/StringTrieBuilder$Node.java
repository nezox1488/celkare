package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/StringTrieBuilder$Node.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class StringTrieBuilder$Node {

    // ========== ПОЛЯ ==========
    protected int offset;

    // ========== МЕТОДЫ ==========

    public StringTrieBuilder$Node() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$Node.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int hashCode();

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.util.StringTrieBuilder$Node add(com.ibm.icu.util.StringTrieBuilder arg0, java.lang.CharSequence arg1, int arg2, int arg3) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.StringTrieBuilder$Node register(com.ibm.icu.util.StringTrieBuilder arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int markRightEdgesFirst(int arg0) {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$Node.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract void write(com.ibm.icu.util.StringTrieBuilder arg0);

    public final void writeUnlessInsideRightEdge(int arg0, int arg1, com.ibm.icu.util.StringTrieBuilder arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder$Node.write
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$Node.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$Node.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
