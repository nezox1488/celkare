package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/UnicodeSetIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class UnicodeSetIterator {

    // ========== ПОЛЯ ==========
    public static int IS_STRING;
    public int codepoint;
    public int codepointEnd;
    public java.lang.String string;
    private com.ibm.icu.text.UnicodeSet set;
    private int endRange;
    private int range;
    protected int endElement;
    protected int nextElement;
    private java.util.Iterator stringIterator;

    // ========== МЕТОДЫ ==========

    public UnicodeSetIterator(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.UnicodeSetIterator.reset
        // Доступ к полям: com.ibm.icu.text.UnicodeSetIterator.endRange, com.ibm.icu.text.UnicodeSetIterator.range, com.ibm.icu.text.UnicodeSetIterator.stringIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UnicodeSetIterator() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSetIterator.reset
        // Доступ к полям: com.ibm.icu.text.UnicodeSetIterator.endRange, com.ibm.icu.text.UnicodeSetIterator.range, com.ibm.icu.text.UnicodeSetIterator.stringIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean next() {
        // Байткод инструкций: 74
        // Вызовы методов: com.ibm.icu.text.UnicodeSetIterator.loadRange, java.util.Iterator.next, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSetIterator.nextElement, com.ibm.icu.text.UnicodeSetIterator.endElement, com.ibm.icu.text.UnicodeSetIterator.codepointEnd, com.ibm.icu.text.UnicodeSetIterator.codepoint, com.ibm.icu.text.UnicodeSetIterator.range
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean nextRange() {
        // Байткод инструкций: 78
        // Вызовы методов: com.ibm.icu.text.UnicodeSetIterator.loadRange, java.util.Iterator.next, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSetIterator.nextElement, com.ibm.icu.text.UnicodeSetIterator.endElement, com.ibm.icu.text.UnicodeSetIterator.codepointEnd, com.ibm.icu.text.UnicodeSetIterator.codepoint, com.ibm.icu.text.UnicodeSetIterator.range
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void reset(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.UnicodeSetIterator.reset
        // Доступ к полям: com.ibm.icu.text.UnicodeSetIterator.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 41
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.getRangeCount, com.ibm.icu.text.UnicodeSetIterator.loadRange, com.ibm.icu.text.UnicodeSet.hasStrings, java.util.SortedSet.iterator
        // Доступ к полям: com.ibm.icu.text.UnicodeSetIterator.set, com.ibm.icu.text.UnicodeSetIterator.endRange, com.ibm.icu.text.UnicodeSetIterator.range, com.ibm.icu.text.UnicodeSetIterator.endElement, com.ibm.icu.text.UnicodeSetIterator.nextElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getString() {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.UTF16.valueOf
        // Доступ к полям: com.ibm.icu.text.UnicodeSetIterator.codepoint, com.ibm.icu.text.UnicodeSetIterator.IS_STRING, com.ibm.icu.text.UnicodeSetIterator.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet getSet() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.UnicodeSetIterator.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void loadRange(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.getRangeStart, com.ibm.icu.text.UnicodeSet.getRangeEnd
        // Доступ к полям: com.ibm.icu.text.UnicodeSetIterator.set, com.ibm.icu.text.UnicodeSetIterator.nextElement, com.ibm.icu.text.UnicodeSetIterator.endElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
