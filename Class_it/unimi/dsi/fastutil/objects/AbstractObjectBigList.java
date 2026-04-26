package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/AbstractObjectBigList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractObjectBigList extends it.unimi.dsi.fastutil.objects.AbstractObjectCollection implements it.unimi.dsi.fastutil.objects.ObjectBigList, it.unimi.dsi.fastutil.Stack {

    // ========== МЕТОДЫ ==========

    protected AbstractObjectBigList() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureIndex(long arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.size64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureRestrictedIndex(long arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.size64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(long arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.size64, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object remove(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object set(long arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean addAll(long arg0, java.util.Collection arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.ensureIndex, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.size64, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectBigListIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectBigListIterator listIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectBigListIterator listIterator(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.ensureIndex, it.unimi.dsi.fastutil.objects.AbstractObjectBigList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long indexOf(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.listIterator, it.unimi.dsi.fastutil.objects.ObjectBigListIterator.hasNext, it.unimi.dsi.fastutil.objects.ObjectBigListIterator.next, java.util.Objects.equals, it.unimi.dsi.fastutil.objects.ObjectBigListIterator.previousIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastIndexOf(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.size64, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.listIterator, it.unimi.dsi.fastutil.objects.ObjectBigListIterator.hasPrevious, it.unimi.dsi.fastutil.objects.ObjectBigListIterator.previous, java.util.Objects.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void size(long arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.size64, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.add, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectBigList subList(long arg0, long arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "Start index (", ") is greater than end index (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.ensureIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void removeElements(long arg0, long arg1) {
        // Байткод инструкций: 50
        // Строковые константы: "Start index (", ") is greater than end index (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.ensureIndex, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.listIterator, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(long arg0, java.lang.Object[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.ensureIndex, it.unimi.dsi.fastutil.objects.ObjectBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(long arg0, java.lang.Object[][] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.addElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(long arg0, java.lang.Object[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 57
        // Строковые константы: "End index (", ") is greater than list size (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.listIterator, it.unimi.dsi.fastutil.objects.ObjectBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.size64, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.size64, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.removeElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 6
        // Числовые константы: 2147483647
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.size64, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean valEquals(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.iterator, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.size64, it.unimi.dsi.fastutil.objects.ObjectIterator.next, java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.size64, it.unimi.dsi.fastutil.BigList.size64, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.listIterator, it.unimi.dsi.fastutil.BigList.listIterator, it.unimi.dsi.fastutil.BigListIterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(it.unimi.dsi.fastutil.BigList arg0) {
        // Байткод инструкций: 95
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.listIterator, it.unimi.dsi.fastutil.objects.ObjectBigList.listIterator, it.unimi.dsi.fastutil.objects.ObjectBigListIterator.hasNext, it.unimi.dsi.fastutil.objects.ObjectBigListIterator.next, java.lang.Comparable.compareTo и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void push(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object pop() {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.isEmpty, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.size64, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object top() {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.isEmpty, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.size64, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peek(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.size64, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 62
        // Строковые константы: "[", ", ", "(this big list)" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.iterator, it.unimi.dsi.fastutil.objects.AbstractObjectBigList.size64, java.lang.StringBuilder.append, it.unimi.dsi.fastutil.objects.ObjectIterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.BigList subList(long arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.subList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.BigListIterator listIterator(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.BigListIterator listIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
