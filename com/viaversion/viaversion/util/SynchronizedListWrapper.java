package com.viaversion.viaversion.util;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/util/SynchronizedListWrapper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class SynchronizedListWrapper implements java.util.List {

    // ========== ПОЛЯ ==========
    private final java.util.List list;
    private final java.util.function.Consumer addHandler;

    // ========== МЕТОДЫ ==========

    public SynchronizedListWrapper(java.util.List arg0, java.util.function.Consumer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list, com.viaversion.viaversion.util.SynchronizedListWrapper.addHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List originalList() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void handleAdd(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.addHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.List.size
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.List.isEmpty
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.List.contains
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.util.SynchronizedListWrapper.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] toArray() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.List.toArray
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.util.SynchronizedListWrapper.handleAdd, java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.List.remove
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.util.SynchronizedListWrapper.handleAdd, java.util.List.addAll
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(int arg0, java.util.Collection arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.util.SynchronizedListWrapper.handleAdd, java.util.List.addAll
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.List.clear
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.List.get
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object set(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.List.set
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void add(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.List.remove
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int indexOf(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.List.indexOf
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.List.lastIndexOf
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.ListIterator listIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.listIterator
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.List.listIterator
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List subList(int arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.List.subList
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean retainAll(java.util.Collection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.List.retainAll
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.List.removeAll
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsAll(java.util.Collection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.List.containsAll
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object[] toArray(java.lang.Object[] arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.List.toArray
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sort(java.util.Comparator arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.List.sort
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forEach(java.util.function.Consumer arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.List.forEach
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean removeIf(java.util.function.Predicate arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.List.removeIf
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.List.equals
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.List.hashCode
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: com.viaversion.viaversion.util.SynchronizedListWrapper.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
