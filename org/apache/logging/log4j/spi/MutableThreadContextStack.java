package org.apache.logging.log4j.spi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/spi/MutableThreadContextStack.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MutableThreadContextStack implements org.apache.logging.log4j.spi.ThreadContextStack, org.apache.logging.log4j.util.StringBuilderFormattable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 50505011;
    private final java.util.List list;
    private boolean frozen;

    // ========== МЕТОДЫ ==========

    public MutableThreadContextStack() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.ArrayList.<init>, org.apache.logging.log4j.spi.MutableThreadContextStack.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MutableThreadContextStack(java.util.List arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private MutableThreadContextStack(org.apache.logging.log4j.spi.MutableThreadContextStack arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkInvariants() {
        // Байткод инструкций: 10
        // Строковые константы: "context stack has been frozen"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String pop() {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.spi.MutableThreadContextStack.checkInvariants, java.util.List.isEmpty, java.util.List.size, java.util.List.remove
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String peek() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.List.isEmpty, java.util.List.size, java.util.List.get
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void push(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.MutableThreadContextStack.checkInvariants, java.util.List.add
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getDepth() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.size
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List asList() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void trim(int arg0) {
        // Байткод инструкций: 53
        // Строковые константы: "Maximum stack depth cannot be ..."
        // Вызовы методов: org.apache.logging.log4j.spi.MutableThreadContextStack.checkInvariants, java.lang.IllegalArgumentException.<init>, java.util.List.size, java.util.ArrayList.<init>, java.lang.Math.min и другие...
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.spi.ThreadContextStack copy() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.spi.MutableThreadContextStack.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.spi.MutableThreadContextStack.checkInvariants, java.util.List.clear
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.size
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.isEmpty
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.List.contains
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.iterator
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] toArray() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.toArray
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] toArray(java.lang.Object[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.List.toArray
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean add(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.spi.MutableThreadContextStack.checkInvariants, java.util.List.add
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.spi.MutableThreadContextStack.checkInvariants, java.util.List.remove
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsAll(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.List.containsAll
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.spi.MutableThreadContextStack.checkInvariants, java.util.List.addAll
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.spi.MutableThreadContextStack.checkInvariants, java.util.List.removeAll
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean retainAll(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.spi.MutableThreadContextStack.checkInvariants, java.util.List.retainAll
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.valueOf
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void formatTo(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.StringBuilder.append, java.util.List.size, java.util.List.get
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int hashCode() {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.List.hashCode
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: org.apache.logging.log4j.spi.ThreadContextStack.asList, java.util.List.equals
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.ThreadContext$ContextStack getImmutableStackOrNull() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.spi.MutableThreadContextStack.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void freeze() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isFrozen() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.spi.MutableThreadContextStack.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.ThreadContext$ContextStack copy() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.spi.MutableThreadContextStack.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.spi.MutableThreadContextStack.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
