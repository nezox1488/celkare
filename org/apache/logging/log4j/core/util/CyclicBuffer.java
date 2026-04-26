package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/CyclicBuffer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CyclicBuffer {

    // ========== ПОЛЯ ==========
    private final java.lang.Object[] ring;
    private int first;
    private int last;
    private int numElems;
    private final java.lang.Class clazz;

    // ========== МЕТОДЫ ==========

    public CyclicBuffer(java.lang.Class arg0, int arg1) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 39
        // Строковые константы: "The maxSize argument (", ") is not a positive integer."
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.CyclicBuffer.first, org.apache.logging.log4j.core.util.CyclicBuffer.last, org.apache.logging.log4j.core.util.CyclicBuffer.numElems, org.apache.logging.log4j.core.util.CyclicBuffer.ring, org.apache.logging.log4j.core.util.CyclicBuffer.clazz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object[] makeArray(java.lang.Class arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.reflect.Array.newInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void add(java.lang.Object arg0) {
        // Байткод инструкций: 51
        // Доступ к полям: org.apache.logging.log4j.core.util.CyclicBuffer.ring, org.apache.logging.log4j.core.util.CyclicBuffer.last, org.apache.logging.log4j.core.util.CyclicBuffer.numElems, org.apache.logging.log4j.core.util.CyclicBuffer.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized java.lang.Object[] removeAll() {
        // Байткод инструкций: 52
        // Вызовы методов: org.apache.logging.log4j.core.util.CyclicBuffer.makeArray и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.CyclicBuffer.clazz, org.apache.logging.log4j.core.util.CyclicBuffer.numElems, org.apache.logging.log4j.core.util.CyclicBuffer.ring, org.apache.logging.log4j.core.util.CyclicBuffer.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.logging.log4j.core.util.CyclicBuffer.numElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
