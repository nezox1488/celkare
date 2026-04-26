package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongBigArrayBigList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LongBigArrayBigList extends it.unimi.dsi.fastutil.longs.AbstractLongBigList implements java.util.RandomAccess, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353130;
    public static final int DEFAULT_INITIAL_CAPACITY = 10;
    protected transient long[][] instance7;
    protected long size;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected LongBigArrayBigList(long[][] arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongBigArrayBigList(long arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "Initial capacity (", ") is negative"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrays.EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongBigArrayBigList() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongBigArrayBigList(it.unimi.dsi.fastutil.longs.LongCollection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongCollection.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.<init>, it.unimi.dsi.fastutil.longs.LongCollection.iterator, it.unimi.dsi.fastutil.longs.LongIterator.hasNext, it.unimi.dsi.fastutil.longs.LongIterator.nextLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongBigArrayBigList(it.unimi.dsi.fastutil.longs.LongBigList arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigList.size64, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.<init>, it.unimi.dsi.fastutil.longs.LongBigList.getElements
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongBigArrayBigList(long[][] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongBigArrayBigList(long[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.<init>, it.unimi.dsi.fastutil.longs.LongBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongBigArrayBigList(java.util.Iterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Long.longValue, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongBigArrayBigList(it.unimi.dsi.fastutil.longs.LongIterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.<init>, it.unimi.dsi.fastutil.longs.LongIterator.hasNext, it.unimi.dsi.fastutil.longs.LongIterator.nextLong, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long[][] elements() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.longs.LongBigArrayBigList wrap(long[][] arg0, long arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "The specified length (", ") is greater than the array si...", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.longs.LongBigArrayBigList wrap(long[][] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void ensureCapacity(long arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.forceCapacity, it.unimi.dsi.fastutil.longs.LongBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a, it.unimi.dsi.fastutil.longs.LongBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void grow(long arg0) {
        // Байткод инструкций: 54
        // Числовые константы: 10, 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.longs.LongBigArrays.forceCapacity, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a, it.unimi.dsi.fastutil.longs.LongBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(long arg0, long arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.grow, it.unimi.dsi.fastutil.longs.LongBigArrays.copy, it.unimi.dsi.fastutil.longs.LongBigArrays.set, it.unimi.dsi.fastutil.longs.LongBigArrays.length и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(long arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.grow, it.unimi.dsi.fastutil.longs.LongBigArrays.set, it.unimi.dsi.fastutil.longs.LongBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getLong(long arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.longs.LongBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long indexOf(long arg0) {
        // Байткод инструкций: 26
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastIndexOf(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long removeLong(long arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.longs.LongBigArrays.get и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean rem(long arg0) {
        // Байткод инструкций: 31
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.indexOf, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.removeLong, it.unimi.dsi.fastutil.longs.LongBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.$assertionsDisabled, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long set(long arg0, long arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.longs.LongBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean removeAll(it.unimi.dsi.fastutil.longs.LongCollection arg0) {
        // Байткод инструкций: 85
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongCollection.contains, it.unimi.dsi.fastutil.BigArrays.index и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 86
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: java.lang.Long.valueOf, java.util.Collection.contains, it.unimi.dsi.fastutil.BigArrays.index и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.$assertionsDisabled, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long size64() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void size(long arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.ensureCapacity, it.unimi.dsi.fastutil.longs.LongBigArrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trim() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim(long arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.longs.LongBigArrays.trim, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(long arg0, long[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeElements(long arg0, long arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureFromTo, it.unimi.dsi.fastutil.longs.LongBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(long arg0, long[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.longs.LongBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.grow, it.unimi.dsi.fastutil.longs.LongBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongBigListIterator listIterator(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.longs.LongBigArrayBigList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongBigArrayBigList clone() {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.<init>, it.unimi.dsi.fastutil.longs.LongBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(it.unimi.dsi.fastutil.longs.LongBigArrayBigList arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size64, it.unimi.dsi.fastutil.longs.LongBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(it.unimi.dsi.fastutil.longs.LongBigArrayBigList arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size64, it.unimi.dsi.fastutil.longs.LongBigArrays.get, java.lang.Long.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.LongBigArrays.get, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.longs.LongBigArrays.newBigArray, java.io.ObjectInputStream.readLong, it.unimi.dsi.fastutil.longs.LongBigArrays.set
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.size, it.unimi.dsi.fastutil.longs.LongBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.BigListIterator listIterator(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrayBigList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
