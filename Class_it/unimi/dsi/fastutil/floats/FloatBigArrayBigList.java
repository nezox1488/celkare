package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatBigArrayBigList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FloatBigArrayBigList extends it.unimi.dsi.fastutil.floats.AbstractFloatBigList implements java.util.RandomAccess, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353130;
    public static final int DEFAULT_INITIAL_CAPACITY = 10;
    protected transient float[][] instance7;
    protected long size;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected FloatBigArrayBigList(float[][] arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatBigList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatBigArrayBigList(long arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "Initial capacity (", ") is negative"
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatBigList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrays.EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatBigArrayBigList() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatBigList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatBigArrayBigList(it.unimi.dsi.fastutil.floats.FloatCollection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatCollection.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.<init>, it.unimi.dsi.fastutil.floats.FloatCollection.iterator, it.unimi.dsi.fastutil.floats.FloatIterator.hasNext, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatBigArrayBigList(it.unimi.dsi.fastutil.floats.FloatBigList arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigList.size64, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.<init>, it.unimi.dsi.fastutil.floats.FloatBigList.getElements
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatBigArrayBigList(float[][] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatBigArrayBigList(float[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.<init>, it.unimi.dsi.fastutil.floats.FloatBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatBigArrayBigList(java.util.Iterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Float.floatValue, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatBigArrayBigList(it.unimi.dsi.fastutil.floats.FloatIterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.<init>, it.unimi.dsi.fastutil.floats.FloatIterator.hasNext, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float[][] elements() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.floats.FloatBigArrayBigList wrap(float[][] arg0, long arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "The specified length (", ") is greater than the array si...", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.floats.FloatBigArrayBigList wrap(float[][] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void ensureCapacity(long arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.forceCapacity, it.unimi.dsi.fastutil.floats.FloatBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a, it.unimi.dsi.fastutil.floats.FloatBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void grow(long arg0) {
        // Байткод инструкций: 54
        // Числовые константы: 10, 10
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.floats.FloatBigArrays.forceCapacity, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a, it.unimi.dsi.fastutil.floats.FloatBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(long arg0, float arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.grow, it.unimi.dsi.fastutil.floats.FloatBigArrays.copy, it.unimi.dsi.fastutil.floats.FloatBigArrays.set, it.unimi.dsi.fastutil.floats.FloatBigArrays.length и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(float arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.grow, it.unimi.dsi.fastutil.floats.FloatBigArrays.set, it.unimi.dsi.fastutil.floats.FloatBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float getFloat(long arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.floats.FloatBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public long indexOf(float arg0) {
        // Байткод инструкций: 27
        // Числовые константы: -1
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastIndexOf(float arg0) {
        // Байткод инструкций: 25
        // Числовые константы: -1
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public float removeFloat(long arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.floats.FloatBigArrays.get и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean rem(float arg0) {
        // Байткод инструкций: 31
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.indexOf, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.removeFloat, it.unimi.dsi.fastutil.floats.FloatBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.$assertionsDisabled, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float set(long arg0, float arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.floats.FloatBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean removeAll(it.unimi.dsi.fastutil.floats.FloatCollection arg0) {
        // Байткод инструкций: 85
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatCollection.contains, it.unimi.dsi.fastutil.BigArrays.index и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 86
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: java.lang.Float.valueOf, java.util.Collection.contains, it.unimi.dsi.fastutil.BigArrays.index и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.$assertionsDisabled, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long size64() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void size(long arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.ensureCapacity, it.unimi.dsi.fastutil.floats.FloatBigArrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trim() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim(long arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.floats.FloatBigArrays.trim, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(long arg0, float[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeElements(long arg0, long arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureFromTo, it.unimi.dsi.fastutil.floats.FloatBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(long arg0, float[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.floats.FloatBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.grow, it.unimi.dsi.fastutil.floats.FloatBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatBigListIterator listIterator(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatBigArrayBigList clone() {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.<init>, it.unimi.dsi.fastutil.floats.FloatBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(it.unimi.dsi.fastutil.floats.FloatBigArrayBigList arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size64, it.unimi.dsi.fastutil.floats.FloatBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(it.unimi.dsi.fastutil.floats.FloatBigArrayBigList arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size64, it.unimi.dsi.fastutil.floats.FloatBigArrays.get, java.lang.Float.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.floats.FloatBigArrays.get, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.floats.FloatBigArrays.newBigArray, java.io.ObjectInputStream.readFloat, it.unimi.dsi.fastutil.floats.FloatBigArrays.set
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.size, it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.BigListIterator listIterator(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrayBigList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
