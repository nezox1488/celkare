package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/ReplaceableContextIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class ReplaceableContextIterator implements com.ibm.icu.impl.UCaseProps$ContextIterator {

    // ========== ПОЛЯ ==========
    protected com.ibm.icu.text.Replaceable rep;
    protected int index;
    protected int limit;
    protected int cpStart;
    protected int cpLimit;
    protected int contextStart;
    protected int contextLimit;
    protected int dir;
    protected boolean reachedLimit;

    // ========== МЕТОДЫ ==========

    ReplaceableContextIterator() {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.ReplaceableContextIterator.rep, com.ibm.icu.text.ReplaceableContextIterator.contextLimit, com.ibm.icu.text.ReplaceableContextIterator.contextStart, com.ibm.icu.text.ReplaceableContextIterator.index, com.ibm.icu.text.ReplaceableContextIterator.cpLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setText(com.ibm.icu.text.Replaceable arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.text.Replaceable.length
        // Доступ к полям: com.ibm.icu.text.ReplaceableContextIterator.rep, com.ibm.icu.text.ReplaceableContextIterator.contextLimit, com.ibm.icu.text.ReplaceableContextIterator.limit, com.ibm.icu.text.ReplaceableContextIterator.contextStart, com.ibm.icu.text.ReplaceableContextIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setIndex(int arg0) {
        // Байткод инструкций: 16
        // Доступ к полям: com.ibm.icu.text.ReplaceableContextIterator.cpLimit, com.ibm.icu.text.ReplaceableContextIterator.cpStart, com.ibm.icu.text.ReplaceableContextIterator.index, com.ibm.icu.text.ReplaceableContextIterator.dir, com.ibm.icu.text.ReplaceableContextIterator.reachedLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getCaseMapCPStart() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.ReplaceableContextIterator.cpStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setLimit(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.Replaceable.length
        // Доступ к полям: com.ibm.icu.text.ReplaceableContextIterator.rep, com.ibm.icu.text.ReplaceableContextIterator.limit, com.ibm.icu.text.ReplaceableContextIterator.reachedLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContextLimits(int arg0, int arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: com.ibm.icu.text.Replaceable.length и другие...
        // Доступ к полям: com.ibm.icu.text.ReplaceableContextIterator.contextStart, com.ibm.icu.text.ReplaceableContextIterator.rep, com.ibm.icu.text.ReplaceableContextIterator.contextLimit, com.ibm.icu.text.ReplaceableContextIterator.reachedLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextCaseMapCP() {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.text.Replaceable.char32At, com.ibm.icu.text.UTF16.getCharCount
        // Доступ к полям: com.ibm.icu.text.ReplaceableContextIterator.cpLimit, com.ibm.icu.text.ReplaceableContextIterator.limit, com.ibm.icu.text.ReplaceableContextIterator.cpStart, com.ibm.icu.text.ReplaceableContextIterator.rep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int replace(java.lang.String arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.Replaceable.replace
        // Доступ к полям: com.ibm.icu.text.ReplaceableContextIterator.cpLimit, com.ibm.icu.text.ReplaceableContextIterator.cpStart, com.ibm.icu.text.ReplaceableContextIterator.rep, com.ibm.icu.text.ReplaceableContextIterator.limit, com.ibm.icu.text.ReplaceableContextIterator.contextLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean didReachLimit() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.ReplaceableContextIterator.reachedLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void reset(int arg0) {
        // Байткод инструкций: 33
        // Доступ к полям: com.ibm.icu.text.ReplaceableContextIterator.dir, com.ibm.icu.text.ReplaceableContextIterator.cpLimit, com.ibm.icu.text.ReplaceableContextIterator.index, com.ibm.icu.text.ReplaceableContextIterator.cpStart, com.ibm.icu.text.ReplaceableContextIterator.reachedLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int next() {
        // Байткод инструкций: 57
        // Вызовы методов: com.ibm.icu.text.Replaceable.char32At, com.ibm.icu.text.UTF16.getCharCount и другие...
        // Доступ к полям: com.ibm.icu.text.ReplaceableContextIterator.dir, com.ibm.icu.text.ReplaceableContextIterator.index, com.ibm.icu.text.ReplaceableContextIterator.contextLimit, com.ibm.icu.text.ReplaceableContextIterator.rep, com.ibm.icu.text.ReplaceableContextIterator.reachedLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
