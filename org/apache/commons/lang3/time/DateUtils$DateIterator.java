package org.apache.commons.lang3.time;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/time/DateUtils$DateIterator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class DateUtils$DateIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private final java.util.Calendar endFinal;
    private final java.util.Calendar spot;

    // ========== МЕТОДЫ ==========

    DateUtils$DateIterator(java.util.Calendar arg0, java.util.Calendar arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, java.util.Calendar.add
        // Доступ к полям: org.apache.commons.lang3.time.DateUtils$DateIterator.endFinal, org.apache.commons.lang3.time.DateUtils$DateIterator.spot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Calendar.before
        // Доступ к полям: org.apache.commons.lang3.time.DateUtils$DateIterator.spot, org.apache.commons.lang3.time.DateUtils$DateIterator.endFinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Calendar next() {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Calendar.equals, java.util.NoSuchElementException.<init>, java.util.Calendar.add, java.util.Calendar.clone
        // Доступ к полям: org.apache.commons.lang3.time.DateUtils$DateIterator.spot, org.apache.commons.lang3.time.DateUtils$DateIterator.endFinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils$DateIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
