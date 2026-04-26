package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/AbstractIntList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractIntList extends com.viaversion.viaversion.libs.fastutil.ints.AbstractIntCollection implements com.viaversion.viaversion.libs.fastutil.ints.IntList, com.viaversion.viaversion.libs.fastutil.ints.IntStack {

    // ========== МЕТОДЫ ==========

    protected AbstractIntList() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureIndex(int arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureRestrictedIndex(int arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.size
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
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.size, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.add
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
        // Байткод инструкций: 35
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.addAll, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.ensureIndex, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.size, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntListIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntListIterator listIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntListIterator listIterator(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.ensureIndex, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int indexOf(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.listIterator, com.viaversion.viaversion.libs.fastutil.ints.IntListIterator.hasNext, com.viaversion.viaversion.libs.fastutil.ints.IntListIterator.nextInt, com.viaversion.viaversion.libs.fastutil.ints.IntListIterator.previousIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.size, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.listIterator, com.viaversion.viaversion.libs.fastutil.ints.IntListIterator.hasPrevious, com.viaversion.viaversion.libs.fastutil.ints.IntListIterator.previousInt, com.viaversion.viaversion.libs.fastutil.ints.IntListIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void size(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.size, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.add, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.removeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntList subList(int arg0, int arg1) {
        // Байткод инструкций: 47
        // Строковые константы: "Start index (", ") is greater than end index (", ")"
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.ensureIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.size, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.getInt, java.util.function.IntConsumer.accept, com.viaversion.viaversion.libs.fastutil.ints.IntList.forEach
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeElements(int arg0, int arg1) {
        // Байткод инструкций: 43
        // Строковые константы: "Start index (", ") is greater than end index (", ")"
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.ensureIndex, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.listIterator, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(int arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 41
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.ensureIndex, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.add, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.listIterator, com.viaversion.viaversion.libs.fastutil.ints.IntListIterator.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(int arg0, int[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.addElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(int arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 73
        // Строковые константы: "End index (", ") is greater than list size (", ")"
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.ensureIndex, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.size, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setElements(int arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 84
        // Строковые константы: "End index (", ") is greater than list size (", ")"
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.ensureIndex, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.size, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.size, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.removeElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int hashCode() {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.iterator, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.size, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 71
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.size, java.util.List.size, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.listIterator, com.viaversion.viaversion.libs.fastutil.ints.IntList.listIterator, com.viaversion.viaversion.libs.fastutil.ints.IntListIterator.nextInt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(java.util.List arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.listIterator, com.viaversion.viaversion.libs.fastutil.ints.IntList.listIterator, com.viaversion.viaversion.libs.fastutil.ints.IntListIterator.hasNext, com.viaversion.viaversion.libs.fastutil.ints.IntListIterator.nextInt, java.lang.Integer.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void push(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int popInt() {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.isEmpty, java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.size, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.removeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int topInt() {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.isEmpty, java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.size, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int peekInt(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.size, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean rem(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.indexOf, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.removeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int[] toIntArray() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.size, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.getElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int[] toArray(int[] arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.size, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.getElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean addAll(int arg0, com.viaversion.viaversion.libs.fastutil.ints.IntCollection arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.ensureIndex, com.viaversion.viaversion.libs.fastutil.ints.IntCollection.iterator, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.hasNext, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.nextInt, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(com.viaversion.viaversion.libs.fastutil.ints.IntCollection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.size, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void replaceAll(com.viaversion.viaversion.libs.fastutil.ints.IntUnaryOperator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.replaceAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 48
        // Строковые константы: "[", ", ", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.iterator, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.size, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List subList(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.subList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
