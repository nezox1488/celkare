package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleArrayList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class DoubleArrayList extends it.unimi.dsi.fastutil.doubles.AbstractDoubleList implements java.util.RandomAccess, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353130;
    public static final int DEFAULT_INITIAL_CAPACITY = 10;
    protected transient double[] instance7;
    protected int size;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected DoubleArrayList(double[] arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleArrayList(int arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "Initial capacity (", ") is negative"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.doubles.DoubleArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleArrayList() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrays.DEFAULT_EMPTY_ARRAY, it.unimi.dsi.fastutil.doubles.DoubleArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleArrayList(java.util.Collection arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.<init>, java.util.Collection.iterator, it.unimi.dsi.fastutil.doubles.DoubleIterators.asDoubleIterator, it.unimi.dsi.fastutil.doubles.DoubleIterators.unwrap
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.a, it.unimi.dsi.fastutil.doubles.DoubleArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleArrayList(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleCollection.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.<init>, it.unimi.dsi.fastutil.doubles.DoubleCollection.iterator, it.unimi.dsi.fastutil.doubles.DoubleIterators.unwrap
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.a, it.unimi.dsi.fastutil.doubles.DoubleArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleArrayList(it.unimi.dsi.fastutil.doubles.DoubleList arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.<init>, it.unimi.dsi.fastutil.doubles.DoubleList.getElements
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.a, it.unimi.dsi.fastutil.doubles.DoubleArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleArrayList(double[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleArrayList(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrayList.<init>, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.a, it.unimi.dsi.fastutil.doubles.DoubleArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleArrayList(java.util.Iterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrayList.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Double.doubleValue, it.unimi.dsi.fastutil.doubles.DoubleArrayList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleArrayList(it.unimi.dsi.fastutil.doubles.DoubleIterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrayList.<init>, it.unimi.dsi.fastutil.doubles.DoubleIterator.hasNext, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble, it.unimi.dsi.fastutil.doubles.DoubleArrayList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double[] elements() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.doubles.DoubleArrayList wrap(double[] arg0, int arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "The specified length (", ") is greater than the array si...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrayList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.doubles.DoubleArrayList wrap(double[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrayList.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void ensureCapacity(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.ensureCapacity, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.a, it.unimi.dsi.fastutil.doubles.DoubleArrays.DEFAULT_EMPTY_ARRAY, it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void grow(int arg0) {
        // Байткод инструкций: 59
        // Числовые константы: 2147483639
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, it.unimi.dsi.fastutil.doubles.DoubleArrays.forceCapacity, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.a, it.unimi.dsi.fastutil.doubles.DoubleArrays.DEFAULT_EMPTY_ARRAY, it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(int arg0, double arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrayList.ensureIndex, it.unimi.dsi.fastutil.doubles.DoubleArrayList.grow, java.lang.System.arraycopy, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.a, it.unimi.dsi.fastutil.doubles.DoubleArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(double arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrayList.grow, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.a, it.unimi.dsi.fastutil.doubles.DoubleArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double getDouble(int arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public int indexOf(double arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public double removeDouble(int arg0) {
        // Байткод инструкций: 68
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.a, it.unimi.dsi.fastutil.doubles.DoubleArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean rem(double arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrayList.indexOf, it.unimi.dsi.fastutil.doubles.DoubleArrayList.removeDouble, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.$assertionsDisabled, it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double set(int arg0, double arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.$assertionsDisabled, it.unimi.dsi.fastutil.doubles.DoubleArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void size(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrayList.ensureCapacity, java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.a, it.unimi.dsi.fastutil.doubles.DoubleArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trim() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrayList.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim(int arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Math.max, java.lang.System.arraycopy, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.a, it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(int arg0, double[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.ensureOffsetLength, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeElements(int arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.Arrays.ensureFromTo, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(int arg0, double[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrayList.ensureIndex, it.unimi.dsi.fastutil.doubles.DoubleArrays.ensureOffsetLength, it.unimi.dsi.fastutil.doubles.DoubleArrayList.grow, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double[] toArray(double[] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean addAll(int arg0, it.unimi.dsi.fastutil.doubles.DoubleCollection arg1) {
        // Байткод инструкций: 72
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrayList.ensureIndex, it.unimi.dsi.fastutil.doubles.DoubleCollection.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.grow, java.lang.System.arraycopy, it.unimi.dsi.fastutil.doubles.DoubleCollection.iterator и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.a, it.unimi.dsi.fastutil.doubles.DoubleArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(int arg0, it.unimi.dsi.fastutil.doubles.DoubleList arg1) {
        // Байткод инструкций: 63
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrayList.ensureIndex, it.unimi.dsi.fastutil.doubles.DoubleList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.grow, java.lang.System.arraycopy, it.unimi.dsi.fastutil.doubles.DoubleList.getElements и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.a, it.unimi.dsi.fastutil.doubles.DoubleArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleCollection.contains
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.a, it.unimi.dsi.fastutil.doubles.DoubleArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Double.valueOf, java.util.Collection.contains
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.a, it.unimi.dsi.fastutil.doubles.DoubleArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleListIterator listIterator(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrayList.ensureIndex, it.unimi.dsi.fastutil.doubles.DoubleArrayList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleArrayList clone() {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrayList.<init>, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(it.unimi.dsi.fastutil.doubles.DoubleArrayList arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(it.unimi.dsi.fastutil.doubles.DoubleArrayList arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, java.lang.Double.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeDouble
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readDouble
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrayList.size, it.unimi.dsi.fastutil.doubles.DoubleArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrayList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrayList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
