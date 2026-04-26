package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/AbstractIntList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractIntList extends it.unimi.dsi.fastutil.ints.AbstractIntCollection implements it.unimi.dsi.fastutil.ints.IntList, it.unimi.dsi.fastutil.ints.IntStack {

    // ========== МЕТОДЫ ==========

    protected AbstractIntList() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureIndex(int arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.ints.AbstractIntList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureRestrictedIndex(int arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.ints.AbstractIntList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.size, it.unimi.dsi.fastutil.ints.AbstractIntList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int removeInt(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int set(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean addAll(int arg0, java.util.Collection arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.ensureIndex, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Integer.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.size, it.unimi.dsi.fastutil.ints.AbstractIntList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.ints.IntListIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntListIterator listIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntListIterator listIterator(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.ensureIndex, it.unimi.dsi.fastutil.ints.AbstractIntList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int indexOf(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.listIterator, it.unimi.dsi.fastutil.ints.IntListIterator.hasNext, it.unimi.dsi.fastutil.ints.IntListIterator.nextInt, it.unimi.dsi.fastutil.ints.IntListIterator.previousIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.size, it.unimi.dsi.fastutil.ints.AbstractIntList.listIterator, it.unimi.dsi.fastutil.ints.IntListIterator.hasPrevious, it.unimi.dsi.fastutil.ints.IntListIterator.previousInt, it.unimi.dsi.fastutil.ints.IntListIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void size(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.size, it.unimi.dsi.fastutil.ints.AbstractIntList.add, it.unimi.dsi.fastutil.ints.AbstractIntList.removeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.IntList subList(int arg0, int arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "Start index (", ") is greater than end index (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.ensureIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void removeElements(int arg0, int arg1) {
        // Байткод инструкций: 43
        // Строковые константы: "Start index (", ") is greater than end index (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.ensureIndex, it.unimi.dsi.fastutil.ints.AbstractIntList.listIterator, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(int arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 62
        // Строковые константы: "Offset (", ") is negative", "End index (" и еще 2
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.ensureIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArrayIndexOutOfBoundsException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(int arg0, int[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.addElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(int arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 89
        // Строковые константы: "Offset (", ") is negative", "End index (" и еще 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.listIterator, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArrayIndexOutOfBoundsException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.size, it.unimi.dsi.fastutil.ints.AbstractIntList.removeElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean valEquals(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.iterator, it.unimi.dsi.fastutil.ints.AbstractIntList.size, it.unimi.dsi.fastutil.ints.IntIterator.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.size, java.util.List.size, it.unimi.dsi.fastutil.ints.AbstractIntList.listIterator, it.unimi.dsi.fastutil.ints.IntList.listIterator, it.unimi.dsi.fastutil.ints.IntListIterator.nextInt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(java.util.List arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.listIterator, it.unimi.dsi.fastutil.ints.IntList.listIterator, it.unimi.dsi.fastutil.ints.IntListIterator.hasNext, it.unimi.dsi.fastutil.ints.IntListIterator.nextInt, java.lang.Integer.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void push(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int popInt() {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.isEmpty, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.ints.AbstractIntList.size, it.unimi.dsi.fastutil.ints.AbstractIntList.removeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int topInt() {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.isEmpty, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.ints.AbstractIntList.size, it.unimi.dsi.fastutil.ints.AbstractIntList.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int peekInt(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.size, it.unimi.dsi.fastutil.ints.AbstractIntList.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean rem(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.indexOf, it.unimi.dsi.fastutil.ints.AbstractIntList.removeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(int arg0, it.unimi.dsi.fastutil.ints.IntCollection arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.ensureIndex, it.unimi.dsi.fastutil.ints.IntCollection.iterator, it.unimi.dsi.fastutil.ints.IntIterator.hasNext, it.unimi.dsi.fastutil.ints.IntIterator.nextInt, it.unimi.dsi.fastutil.ints.AbstractIntList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(int arg0, it.unimi.dsi.fastutil.ints.IntList arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(it.unimi.dsi.fastutil.ints.IntCollection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.size, it.unimi.dsi.fastutil.ints.AbstractIntList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(it.unimi.dsi.fastutil.ints.IntList arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.size, it.unimi.dsi.fastutil.ints.AbstractIntList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 48
        // Строковые константы: "[", ", ", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, it.unimi.dsi.fastutil.ints.AbstractIntList.iterator, it.unimi.dsi.fastutil.ints.AbstractIntList.size, java.lang.StringBuilder.append, it.unimi.dsi.fastutil.ints.IntIterator.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List subList(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.subList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
