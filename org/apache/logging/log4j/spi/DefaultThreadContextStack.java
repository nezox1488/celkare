package org.apache.logging.log4j.spi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/spi/DefaultThreadContextStack.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DefaultThreadContextStack implements org.apache.logging.log4j.spi.ThreadContextStack, org.apache.logging.log4j.util.StringBuilderFormattable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 5050501;
    private static final java.lang.ThreadLocal STACK;
    private final boolean useStack;

    // ========== МЕТОДЫ ==========

    public DefaultThreadContextStack(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.useStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.logging.log4j.spi.MutableThreadContextStack getNonNullStackCopy() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.MutableThreadContextStack.<init>, org.apache.logging.log4j.spi.MutableThreadContextStack.copy
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean add(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.spi.DefaultThreadContextStack.getNonNullStackCopy, org.apache.logging.log4j.spi.MutableThreadContextStack.add, org.apache.logging.log4j.spi.MutableThreadContextStack.freeze, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.useStack, org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Collection.isEmpty, org.apache.logging.log4j.spi.DefaultThreadContextStack.getNonNullStackCopy, org.apache.logging.log4j.spi.MutableThreadContextStack.addAll, org.apache.logging.log4j.spi.MutableThreadContextStack.freeze, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.useStack, org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.List asList() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.ThreadLocal.get, java.util.Collections.emptyList, org.apache.logging.log4j.spi.MutableThreadContextStack.asList
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.ThreadLocal.remove
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.MutableThreadContextStack.contains
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsAll(java.util.Collection arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Collection.isEmpty, java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.MutableThreadContextStack.containsAll
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.spi.ThreadContextStack copy() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.MutableThreadContextStack.<init>, org.apache.logging.log4j.spi.MutableThreadContextStack.copy
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.useStack, org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.MutableThreadContextStack.equals
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.useStack, org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getDepth() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.MutableThreadContextStack.getDepth
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int hashCode() {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.MutableThreadContextStack.hashCode
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.MutableThreadContextStack.isEmpty
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.ThreadLocal.get, java.util.Collections.emptyList, java.util.List.iterator, org.apache.logging.log4j.spi.MutableThreadContextStack.iterator
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String peek() {
        // Байткод инструкций: 16
        // Строковые константы: ""
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.MutableThreadContextStack.size, org.apache.logging.log4j.spi.MutableThreadContextStack.peek
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String pop() {
        // Байткод инструкций: 33
        // Строковые константы: "", ""
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.MutableThreadContextStack.size, org.apache.logging.log4j.spi.MutableThreadContextStack.copy, org.apache.logging.log4j.spi.MutableThreadContextStack.pop, org.apache.logging.log4j.spi.MutableThreadContextStack.freeze
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.useStack, org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void push(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.spi.DefaultThreadContextStack.add
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.useStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.MutableThreadContextStack.size, org.apache.logging.log4j.spi.MutableThreadContextStack.copy, org.apache.logging.log4j.spi.MutableThreadContextStack.remove, org.apache.logging.log4j.spi.MutableThreadContextStack.freeze
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.useStack, org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.Collection.isEmpty, java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.MutableThreadContextStack.isEmpty, org.apache.logging.log4j.spi.MutableThreadContextStack.copy, org.apache.logging.log4j.spi.MutableThreadContextStack.removeAll
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.useStack, org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean retainAll(java.util.Collection arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.Collection.isEmpty, java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.MutableThreadContextStack.isEmpty, org.apache.logging.log4j.spi.MutableThreadContextStack.copy, org.apache.logging.log4j.spi.MutableThreadContextStack.retainAll
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.useStack, org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.MutableThreadContextStack.size
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object[] toArray() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.MutableThreadContextStack.size, org.apache.logging.log4j.spi.MutableThreadContextStack.toArray
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] toArray(java.lang.Object[] arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.MutableThreadContextStack.toArray
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: "[]"
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.MutableThreadContextStack.toString
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void formatTo(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "[]"
        // Вызовы методов: java.lang.ThreadLocal.get, java.lang.StringBuilder.append, org.apache.logging.log4j.util.StringBuilders.appendValue
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim(int arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "Maximum stack depth cannot be ..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.MutableThreadContextStack.copy, org.apache.logging.log4j.spi.MutableThreadContextStack.trim, org.apache.logging.log4j.spi.MutableThreadContextStack.freeze
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.ThreadContext$ContextStack getImmutableStackOrNull() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.ThreadLocal.get
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextStack.STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.ThreadContext$ContextStack copy() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.spi.DefaultThreadContextStack.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.spi.DefaultThreadContextStack.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
