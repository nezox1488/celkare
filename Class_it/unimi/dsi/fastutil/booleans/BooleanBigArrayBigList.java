package it.unimi.dsi.fastutil.booleans;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/booleans/BooleanBigArrayBigList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BooleanBigArrayBigList extends it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList implements java.util.RandomAccess, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353130;
    public static final int DEFAULT_INITIAL_CAPACITY = 10;
    protected transient boolean[][] instance7;
    protected long size;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected BooleanBigArrayBigList(boolean[][] arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanBigArrayBigList(long arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "Initial capacity (", ") is negative"
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrays.EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanBigArrayBigList() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanBigArrayBigList(it.unimi.dsi.fastutil.booleans.BooleanCollection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanCollection.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.<init>, it.unimi.dsi.fastutil.booleans.BooleanCollection.iterator, it.unimi.dsi.fastutil.booleans.BooleanIterator.hasNext, it.unimi.dsi.fastutil.booleans.BooleanIterator.nextBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanBigArrayBigList(it.unimi.dsi.fastutil.booleans.BooleanBigList arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigList.size64, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.<init>, it.unimi.dsi.fastutil.booleans.BooleanBigList.getElements
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanBigArrayBigList(boolean[][] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrays.length, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanBigArrayBigList(boolean[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.<init>, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanBigArrayBigList(java.util.Iterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Boolean.booleanValue, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanBigArrayBigList(it.unimi.dsi.fastutil.booleans.BooleanIterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.<init>, it.unimi.dsi.fastutil.booleans.BooleanIterator.hasNext, it.unimi.dsi.fastutil.booleans.BooleanIterator.nextBoolean, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean[][] elements() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList wrap(boolean[][] arg0, long arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "The specified length (", ") is greater than the array si...", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList wrap(boolean[][] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrays.length, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void ensureCapacity(long arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrays.forceCapacity, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void grow(long arg0) {
        // Байткод инструкций: 54
        // Числовые константы: 10, 10
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.forceCapacity, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(long arg0, boolean arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.grow, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.copy, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.set, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.length и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(boolean arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.grow, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.set, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getBoolean(long arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long indexOf(boolean arg0) {
        // Байткод инструкций: 25
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastIndexOf(boolean arg0) {
        // Байткод инструкций: 23
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean removeBoolean(long arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.get и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean rem(boolean arg0) {
        // Байткод инструкций: 31
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.indexOf, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.removeBoolean, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.$assertionsDisabled, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean set(long arg0, boolean arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(it.unimi.dsi.fastutil.booleans.BooleanCollection arg0) {
        // Байткод инструкций: 85
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanCollection.contains, it.unimi.dsi.fastutil.BigArrays.index и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 86
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: java.lang.Boolean.valueOf, java.util.Collection.contains, it.unimi.dsi.fastutil.BigArrays.index и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.$assertionsDisabled, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long size64() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void size(long arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrays.length, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.ensureCapacity, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trim() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim(long arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.trim, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(long arg0, boolean[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeElements(long arg0, long arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureFromTo, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(long arg0, boolean[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.grow, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.booleans.BooleanBigListIterator listIterator(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList clone() {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.<init>, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size64, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size64, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.get, java.lang.Boolean.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.get, java.io.ObjectOutputStream.writeBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.newBigArray, java.io.ObjectInputStream.readBoolean, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.set
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.BigListIterator listIterator(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrayBigList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
