package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/ObjectArrayIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ObjectArrayIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    final java.lang.Object[] array;
    final int startIndex;
    final int endIndex;
    int index;

    // ========== МЕТОДЫ ==========

    public ObjectArrayIterator(java.lang.Object[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.ObjectArrayIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectArrayIterator(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.ObjectArrayIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectArrayIterator(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 55
        // Строковые константы: "Start index must not be less t...", "End index must not be greater ...", "Start index must not be greate..." и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.ObjectArrayIterator.index, org.apache.logging.log4j.core.util.ObjectArrayIterator.array, org.apache.logging.log4j.core.util.ObjectArrayIterator.startIndex, org.apache.logging.log4j.core.util.ObjectArrayIterator.endIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.logging.log4j.core.util.ObjectArrayIterator.index, org.apache.logging.log4j.core.util.ObjectArrayIterator.endIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.logging.log4j.core.util.ObjectArrayIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.ObjectArrayIterator.array, org.apache.logging.log4j.core.util.ObjectArrayIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 5
        // Строковые константы: "remove() method is not support..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object[] getArray() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.ObjectArrayIterator.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getStartIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.ObjectArrayIterator.startIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getEndIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.ObjectArrayIterator.endIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void reset() {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.util.ObjectArrayIterator.startIndex, org.apache.logging.log4j.core.util.ObjectArrayIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
