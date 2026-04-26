package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface IntList implements java.util.List, java.lang.Comparable, com.viaversion.viaversion.libs.fastutil.ints.IntCollection {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.libs.fastutil.ints.IntListIterator iterator();

    public com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator spliterator() {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList$IndexBasedSpliterator.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntList.iterator, com.viaversion.viaversion.libs.fastutil.Size64.sizeOf, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators.asSpliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.fastutil.ints.IntListIterator listIterator();

    public abstract com.viaversion.viaversion.libs.fastutil.ints.IntListIterator listIterator(int arg0);

    public abstract com.viaversion.viaversion.libs.fastutil.ints.IntList subList(int arg0, int arg1);

    public abstract void size(int arg0);

    public abstract void getElements(int arg0, int[] arg1, int arg2, int arg3);

    public abstract void removeElements(int arg0, int arg1);

    public abstract void addElements(int arg0, int[] arg1);

    public abstract void addElements(int arg0, int[] arg1, int arg2, int arg3);

    public void setElements(int[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.setElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setElements(int arg0, int[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.setElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setElements(int arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 97
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 5
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntList.size и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract boolean add(int arg0);

    public abstract void add(int arg0, int arg1);

    public void add(int arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Integer.intValue, com.viaversion.viaversion.libs.fastutil.ints.IntList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract boolean addAll(int arg0, com.viaversion.viaversion.libs.fastutil.ints.IntCollection arg1);

    public abstract int set(int arg0, int arg1);

    public void replaceAll(java.util.function.IntUnaryOperator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.listIterator, com.viaversion.viaversion.libs.fastutil.ints.IntListIterator.hasNext, com.viaversion.viaversion.libs.fastutil.ints.IntListIterator.nextInt, java.util.function.IntUnaryOperator.applyAsInt, com.viaversion.viaversion.libs.fastutil.ints.IntListIterator.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(com.viaversion.viaversion.libs.fastutil.ints.IntUnaryOperator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.replaceAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.UnaryOperator arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.ints.IntList.replaceAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int getInt(int arg0);

    public abstract int indexOf(int arg0);

    public abstract int lastIndexOf(int arg0);

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Integer get(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.getInt, java.lang.Integer.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int indexOf(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Integer.intValue, com.viaversion.viaversion.libs.fastutil.ints.IntList.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Integer.intValue, com.viaversion.viaversion.libs.fastutil.ints.IntList.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean add(java.lang.Integer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Integer.intValue, com.viaversion.viaversion.libs.fastutil.ints.IntList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract int removeInt(int arg0);

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntCollection.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Integer remove(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.removeInt, java.lang.Integer.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer set(int arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Integer.intValue, com.viaversion.viaversion.libs.fastutil.ints.IntList.set, java.lang.Integer.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean addAll(int arg0, com.viaversion.viaversion.libs.fastutil.ints.IntList arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(com.viaversion.viaversion.libs.fastutil.ints.IntList arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.size, com.viaversion.viaversion.libs.fastutil.ints.IntList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntList method7() {
        // Байткод инструкций: 2
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntList method7(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLists.singleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntList method7(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntList method7(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntList method7(int[] arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.of, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sort(java.util.Comparator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntComparators.asIntComparator, com.viaversion.viaversion.libs.fastutil.ints.IntList.sort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sort(com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.unstableSort, com.viaversion.viaversion.libs.fastutil.ints.IntList.toIntArray, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.stableSort, com.viaversion.viaversion.libs.fastutil.ints.IntList.setElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unstableSort(java.util.Comparator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntComparators.asIntComparator, com.viaversion.viaversion.libs.fastutil.ints.IntList.unstableSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unstableSort(com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.toIntArray, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.unstableSort, com.viaversion.viaversion.libs.fastutil.ints.IntList.setElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List subList(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.subList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void add(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object set(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
