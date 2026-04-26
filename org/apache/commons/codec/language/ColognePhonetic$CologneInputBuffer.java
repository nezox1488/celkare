package org.apache.commons.codec.language;

// Декомпилировано с демаппингом из: org/apache/commons/codec/language/ColognePhonetic$CologneInputBuffer.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class ColognePhonetic$CologneInputBuffer extends org.apache.commons.codec.language.ColognePhonetic$CologneBuffer {

    // ========== ПОЛЯ ==========
    final org.apache.commons.codec.language.ColognePhonetic this$0;

    // ========== МЕТОДЫ ==========

    public ColognePhonetic$CologneInputBuffer(org.apache.commons.codec.language.ColognePhonetic arg0, char[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.codec.language.ColognePhonetic$CologneBuffer.<init>
        // Доступ к полям: org.apache.commons.codec.language.ColognePhonetic$CologneInputBuffer.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addLeft(char arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.codec.language.ColognePhonetic$CologneInputBuffer.getNextPos
        // Доступ к полям: org.apache.commons.codec.language.ColognePhonetic$CologneInputBuffer.length, org.apache.commons.codec.language.ColognePhonetic$CologneInputBuffer.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected char[] copyData(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.codec.language.ColognePhonetic$CologneInputBuffer.data, org.apache.commons.codec.language.ColognePhonetic$CologneInputBuffer.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char getNextChar() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.language.ColognePhonetic$CologneInputBuffer.getNextPos
        // Доступ к полям: org.apache.commons.codec.language.ColognePhonetic$CologneInputBuffer.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    protected int getNextPos() {
        // Байткод инструкций: 7
        // Доступ к полям: org.apache.commons.codec.language.ColognePhonetic$CologneInputBuffer.data, org.apache.commons.codec.language.ColognePhonetic$CologneInputBuffer.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char removeNext() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.codec.language.ColognePhonetic$CologneInputBuffer.getNextChar
        // Доступ к полям: org.apache.commons.codec.language.ColognePhonetic$CologneInputBuffer.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

}
