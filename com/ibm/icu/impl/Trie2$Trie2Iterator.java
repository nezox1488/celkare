package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/Trie2$Trie2Iterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class Trie2$Trie2Iterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.impl.Trie2$ValueMapper mapper;
    private com.ibm.icu.impl.Trie2$Range returnValue;
    private int nextStart;
    private int limitCP;
    private boolean doingCodePoints;
    private boolean doLeadSurrogates;
    final com.ibm.icu.impl.Trie2 this$0;

    // ========== МЕТОДЫ ==========

    Trie2$Trie2Iterator(com.ibm.icu.impl.Trie2 arg0, com.ibm.icu.impl.Trie2$ValueMapper arg1) {
        // Байткод инструкций: 29
        // Числовые константы: 1114112
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.Trie2$Range.<init>
        // Доступ к полям: com.ibm.icu.impl.Trie2$Trie2Iterator.this$0, com.ibm.icu.impl.Trie2$Trie2Iterator.returnValue, com.ibm.icu.impl.Trie2$Trie2Iterator.doingCodePoints, com.ibm.icu.impl.Trie2$Trie2Iterator.doLeadSurrogates, com.ibm.icu.impl.Trie2$Trie2Iterator.mapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Trie2$Trie2Iterator(com.ibm.icu.impl.Trie2 arg0, char arg1, com.ibm.icu.impl.Trie2$ValueMapper arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "Bad lead surrogate value."
        // Числовые константы: 55296, 56319, 55232
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.Trie2$Range.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.impl.Trie2$Trie2Iterator.this$0, com.ibm.icu.impl.Trie2$Trie2Iterator.returnValue, com.ibm.icu.impl.Trie2$Trie2Iterator.doingCodePoints, com.ibm.icu.impl.Trie2$Trie2Iterator.doLeadSurrogates, com.ibm.icu.impl.Trie2$Trie2Iterator.mapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.Trie2$Range next() {
        // Байткод инструкций: 166
        // Числовые константы: 55296, 56319
        // Вызовы методов: com.ibm.icu.impl.Trie2$Trie2Iterator.hasNext, java.util.NoSuchElementException.<init>, com.ibm.icu.impl.Trie2.get, com.ibm.icu.impl.Trie2$ValueMapper.map, com.ibm.icu.impl.Trie2.rangeEnd и другие...
        // Доступ к полям: com.ibm.icu.impl.Trie2$Trie2Iterator.nextStart, com.ibm.icu.impl.Trie2$Trie2Iterator.limitCP, com.ibm.icu.impl.Trie2$Trie2Iterator.doingCodePoints, com.ibm.icu.impl.Trie2$Trie2Iterator.this$0, com.ibm.icu.impl.Trie2$Trie2Iterator.mapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasNext() {
        // Байткод инструкций: 23
        // Числовые константы: 56320
        // Доступ к полям: com.ibm.icu.impl.Trie2$Trie2Iterator.doingCodePoints, com.ibm.icu.impl.Trie2$Trie2Iterator.doLeadSurrogates, com.ibm.icu.impl.Trie2$Trie2Iterator.nextStart, com.ibm.icu.impl.Trie2$Trie2Iterator.limitCP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void remove() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int rangeEndLS(char arg0) {
        // Байткод инструкций: 35
        // Числовые константы: 56319, 56319, 56319
        // Вызовы методов: com.ibm.icu.impl.Trie2.getFromU16SingleLead
        // Доступ к полям: com.ibm.icu.impl.Trie2$Trie2Iterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.Trie2$Trie2Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
