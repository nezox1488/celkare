package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/CaseMapImpl$StringContextIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CaseMapImpl$StringContextIterator implements com.ibm.icu.impl.UCaseProps$ContextIterator {

    // ========== ПОЛЯ ==========
    protected java.lang.CharSequence s;
    protected int index;
    protected int limit;
    protected int cpStart;
    protected int cpLimit;
    protected int dir;

    // ========== МЕТОДЫ ==========

    public CaseMapImpl$StringContextIterator(java.lang.CharSequence arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.<init>, java.lang.CharSequence.length
        // Доступ к полям: com.ibm.icu.impl.CaseMapImpl$StringContextIterator.s, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.limit, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.index, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.cpLimit, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.cpStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CaseMapImpl$StringContextIterator(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.<init>, java.lang.CharSequence.length
        // Доступ к полям: com.ibm.icu.impl.CaseMapImpl$StringContextIterator.s, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.index, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.limit, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.cpStart, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.cpLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLimit(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.CharSequence.length
        // Доступ к полям: com.ibm.icu.impl.CaseMapImpl$StringContextIterator.s, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void moveToLimit() {
        // Байткод инструкций: 8
        // Доступ к полям: com.ibm.icu.impl.CaseMapImpl$StringContextIterator.limit, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.cpLimit, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.cpStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextCaseMapCP() {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Character.codePointAt, java.lang.Character.charCount
        // Доступ к полям: com.ibm.icu.impl.CaseMapImpl$StringContextIterator.cpLimit, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.cpStart, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.limit, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.s
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setCPStartAndLimit(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.impl.CaseMapImpl$StringContextIterator.cpStart, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.cpLimit, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.dir
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getCPStart() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.CaseMapImpl$StringContextIterator.cpStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getCPLimit() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.CaseMapImpl$StringContextIterator.cpLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getCPLength() {
        // Байткод инструкций: 6
        // Доступ к полям: com.ibm.icu.impl.CaseMapImpl$StringContextIterator.cpLimit, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.cpStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void reset(int arg0) {
        // Байткод инструкций: 30
        // Доступ к полям: com.ibm.icu.impl.CaseMapImpl$StringContextIterator.dir, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.cpLimit, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.index, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.cpStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int next() {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.CharSequence.length, java.lang.Character.codePointAt, java.lang.Character.charCount, java.lang.Character.codePointBefore
        // Доступ к полям: com.ibm.icu.impl.CaseMapImpl$StringContextIterator.dir, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.index, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.s
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
