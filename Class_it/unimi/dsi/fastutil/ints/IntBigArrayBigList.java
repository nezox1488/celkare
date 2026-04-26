package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/IntBigArrayBigList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class IntBigArrayBigList extends it.unimi.dsi.fastutil.ints.AbstractIntBigList implements java.util.RandomAccess, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353130;
    public static final int DEFAULT_INITIAL_CAPACITY = 10;
    protected transient int[][] instance7;
    protected long size;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected IntBigArrayBigList(int[][] arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntBigList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntBigArrayBigList(long arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "Initial capacity (", ") is negative"
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntBigList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrays.EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntBigArrayBigList() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntBigList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntBigArrayBigList(it.unimi.dsi.fastutil.ints.IntCollection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntCollection.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.<init>, it.unimi.dsi.fastutil.ints.IntCollection.iterator, it.unimi.dsi.fastutil.ints.IntIterator.hasNext, it.unimi.dsi.fastutil.ints.IntIterator.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntBigArrayBigList(it.unimi.dsi.fastutil.ints.IntBigList arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigList.size64, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.<init>, it.unimi.dsi.fastutil.ints.IntBigList.getElements
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntBigArrayBigList(int[][] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrays.length, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntBigArrayBigList(int[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.<init>, it.unimi.dsi.fastutil.ints.IntBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntBigArrayBigList(java.util.Iterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Integer.intValue, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntBigArrayBigList(it.unimi.dsi.fastutil.ints.IntIterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.<init>, it.unimi.dsi.fastutil.ints.IntIterator.hasNext, it.unimi.dsi.fastutil.ints.IntIterator.nextInt, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int[][] elements() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.ints.IntBigArrayBigList wrap(int[][] arg0, long arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "The specified length (", ") is greater than the array si...", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.ints.IntBigArrayBigList wrap(int[][] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrays.length, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void ensureCapacity(long arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrays.forceCapacity, it.unimi.dsi.fastutil.ints.IntBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a, it.unimi.dsi.fastutil.ints.IntBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void grow(long arg0) {
        // Байткод инструкций: 54
        // Числовые константы: 10, 10
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.ints.IntBigArrays.forceCapacity, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a, it.unimi.dsi.fastutil.ints.IntBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(long arg0, int arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.grow, it.unimi.dsi.fastutil.ints.IntBigArrays.copy, it.unimi.dsi.fastutil.ints.IntBigArrays.set, it.unimi.dsi.fastutil.ints.IntBigArrays.length и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(int arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.grow, it.unimi.dsi.fastutil.ints.IntBigArrays.set, it.unimi.dsi.fastutil.ints.IntBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getInt(long arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.ints.IntBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long indexOf(int arg0) {
        // Байткод инструкций: 25
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastIndexOf(int arg0) {
        // Байткод инструкций: 23
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int removeInt(long arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.ints.IntBigArrays.get и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean rem(int arg0) {
        // Байткод инструкций: 31
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.indexOf, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.removeInt, it.unimi.dsi.fastutil.ints.IntBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.$assertionsDisabled, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int set(long arg0, int arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.ints.IntBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean removeAll(it.unimi.dsi.fastutil.ints.IntCollection arg0) {
        // Байткод инструкций: 85
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntCollection.contains, it.unimi.dsi.fastutil.BigArrays.index и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 86
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Collection.contains, it.unimi.dsi.fastutil.BigArrays.index и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.$assertionsDisabled, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long size64() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void size(long arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrays.length, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.ensureCapacity, it.unimi.dsi.fastutil.ints.IntBigArrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trim() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim(long arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.ints.IntBigArrays.trim, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(long arg0, int[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeElements(long arg0, long arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureFromTo, it.unimi.dsi.fastutil.ints.IntBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(long arg0, int[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.ints.IntBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.grow, it.unimi.dsi.fastutil.ints.IntBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.IntBigListIterator listIterator(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.ints.IntBigArrayBigList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntBigArrayBigList clone() {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.<init>, it.unimi.dsi.fastutil.ints.IntBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(it.unimi.dsi.fastutil.ints.IntBigArrayBigList arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size64, it.unimi.dsi.fastutil.ints.IntBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(it.unimi.dsi.fastutil.ints.IntBigArrayBigList arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size64, it.unimi.dsi.fastutil.ints.IntBigArrays.get, java.lang.Integer.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.ints.IntBigArrays.get, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.ints.IntBigArrays.newBigArray, java.io.ObjectInputStream.readInt, it.unimi.dsi.fastutil.ints.IntBigArrays.set
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.size, it.unimi.dsi.fastutil.ints.IntBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.BigListIterator listIterator(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrayBigList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
