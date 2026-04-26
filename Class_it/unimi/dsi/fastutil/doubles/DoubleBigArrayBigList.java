package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleBigArrayBigList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class DoubleBigArrayBigList extends it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList implements java.util.RandomAccess, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353130;
    public static final int DEFAULT_INITIAL_CAPACITY = 10;
    protected transient double[][] instance7;
    protected long size;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected DoubleBigArrayBigList(double[][] arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleBigArrayBigList(long arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "Initial capacity (", ") is negative"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleBigArrayBigList() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleBigArrayBigList(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleCollection.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.<init>, it.unimi.dsi.fastutil.doubles.DoubleCollection.iterator, it.unimi.dsi.fastutil.doubles.DoubleIterator.hasNext, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleBigArrayBigList(it.unimi.dsi.fastutil.doubles.DoubleBigList arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigList.size64, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.<init>, it.unimi.dsi.fastutil.doubles.DoubleBigList.getElements
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleBigArrayBigList(double[][] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleBigArrayBigList(double[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.<init>, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleBigArrayBigList(java.util.Iterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Double.doubleValue, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleBigArrayBigList(it.unimi.dsi.fastutil.doubles.DoubleIterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.<init>, it.unimi.dsi.fastutil.doubles.DoubleIterator.hasNext, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double[][] elements() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList wrap(double[][] arg0, long arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "The specified length (", ") is greater than the array si...", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList wrap(double[][] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void ensureCapacity(long arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.forceCapacity, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void grow(long arg0) {
        // Байткод инструкций: 54
        // Числовые константы: 10, 10
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.forceCapacity, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(long arg0, double arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.grow, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.copy, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.set, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(double arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.grow, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.set, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double getDouble(long arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public long indexOf(double arg0) {
        // Байткод инструкций: 28
        // Числовые константы: -1
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastIndexOf(double arg0) {
        // Байткод инструкций: 26
        // Числовые константы: -1
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public double removeDouble(long arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean rem(double arg0) {
        // Байткод инструкций: 31
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.indexOf, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.removeDouble, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.$assertionsDisabled, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double set(long arg0, double arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean removeAll(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0) {
        // Байткод инструкций: 85
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleCollection.contains, it.unimi.dsi.fastutil.BigArrays.index и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 86
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: java.lang.Double.valueOf, java.util.Collection.contains, it.unimi.dsi.fastutil.BigArrays.index и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.$assertionsDisabled, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long size64() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void size(long arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.ensureCapacity, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trim() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim(long arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.trim, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(long arg0, double[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeElements(long arg0, long arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureFromTo, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(long arg0, double[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.grow, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.DoubleBigListIterator listIterator(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList clone() {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.<init>, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size64, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size64, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get, java.lang.Double.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get, java.io.ObjectOutputStream.writeDouble
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.newBigArray, java.io.ObjectInputStream.readDouble, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.set
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.BigListIterator listIterator(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
