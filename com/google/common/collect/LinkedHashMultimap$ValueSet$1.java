package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/LinkedHashMultimap$ValueSet$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LinkedHashMultimap$ValueSet$1 implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    com.google.common.collect.LinkedHashMultimap$ValueSetLink nextEntry;
    com.google.common.collect.LinkedHashMultimap$ValueEntry toRemove;
    int expectedModCount;
    final com.google.common.collect.LinkedHashMultimap$ValueSet this$1;

    // ========== МЕТОДЫ ==========

    LinkedHashMultimap$ValueSet$1(com.google.common.collect.LinkedHashMultimap$ValueSet arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.LinkedHashMultimap$ValueSet.access$000, com.google.common.collect.LinkedHashMultimap$ValueSet.access$100
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet$1.this$1, com.google.common.collect.LinkedHashMultimap$ValueSet$1.nextEntry, com.google.common.collect.LinkedHashMultimap$ValueSet$1.expectedModCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkForComodification() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap$ValueSet.access$100, java.util.ConcurrentModificationException.<init>
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet$1.this$1, com.google.common.collect.LinkedHashMultimap$ValueSet$1.expectedModCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap$ValueSet$1.checkForComodification
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet$1.nextEntry, com.google.common.collect.LinkedHashMultimap$ValueSet$1.this$1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap$ValueSet$1.hasNext, java.util.NoSuchElementException.<init>, com.google.common.collect.LinkedHashMultimap$ValueEntry.getValue, com.google.common.collect.LinkedHashMultimap$ValueEntry.getSuccessorInValueSet
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet$1.nextEntry, com.google.common.collect.LinkedHashMultimap$ValueSet$1.toRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap$ValueSet$1.checkForComodification, com.google.common.collect.CollectPreconditions.checkRemove, com.google.common.collect.LinkedHashMultimap$ValueEntry.getValue, com.google.common.collect.LinkedHashMultimap$ValueSet.remove, com.google.common.collect.LinkedHashMultimap$ValueSet.access$100
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet$1.toRemove, com.google.common.collect.LinkedHashMultimap$ValueSet$1.this$1, com.google.common.collect.LinkedHashMultimap$ValueSet$1.expectedModCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
