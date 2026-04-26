package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/ShortBigArrayBigList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ShortBigArrayBigList extends it.unimi.dsi.fastutil.shorts.AbstractShortBigList implements java.util.RandomAccess, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353130;
    public static final int DEFAULT_INITIAL_CAPACITY = 10;
    protected transient short[][] instance7;
    protected long size;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected ShortBigArrayBigList(short[][] arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortBigList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortBigArrayBigList(long arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "Initial capacity (", ") is negative"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortBigList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrays.EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortBigArrayBigList() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortBigList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortBigArrayBigList(it.unimi.dsi.fastutil.shorts.ShortCollection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortCollection.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.<init>, it.unimi.dsi.fastutil.shorts.ShortCollection.iterator, it.unimi.dsi.fastutil.shorts.ShortIterator.hasNext, it.unimi.dsi.fastutil.shorts.ShortIterator.nextShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortBigArrayBigList(it.unimi.dsi.fastutil.shorts.ShortBigList arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigList.size64, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.<init>, it.unimi.dsi.fastutil.shorts.ShortBigList.getElements
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortBigArrayBigList(short[][] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrays.length, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortBigArrayBigList(short[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.<init>, it.unimi.dsi.fastutil.shorts.ShortBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortBigArrayBigList(java.util.Iterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Short.shortValue, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortBigArrayBigList(it.unimi.dsi.fastutil.shorts.ShortIterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.<init>, it.unimi.dsi.fastutil.shorts.ShortIterator.hasNext, it.unimi.dsi.fastutil.shorts.ShortIterator.nextShort, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short[][] elements() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList wrap(short[][] arg0, long arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "The specified length (", ") is greater than the array si...", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList wrap(short[][] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrays.length, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void ensureCapacity(long arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrays.forceCapacity, it.unimi.dsi.fastutil.shorts.ShortBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a, it.unimi.dsi.fastutil.shorts.ShortBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void grow(long arg0) {
        // Байткод инструкций: 54
        // Числовые константы: 10, 10
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.shorts.ShortBigArrays.forceCapacity, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a, it.unimi.dsi.fastutil.shorts.ShortBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(long arg0, short arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.grow, it.unimi.dsi.fastutil.shorts.ShortBigArrays.copy, it.unimi.dsi.fastutil.shorts.ShortBigArrays.set, it.unimi.dsi.fastutil.shorts.ShortBigArrays.length и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(short arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.grow, it.unimi.dsi.fastutil.shorts.ShortBigArrays.set, it.unimi.dsi.fastutil.shorts.ShortBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short getShort(long arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.shorts.ShortBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long indexOf(short arg0) {
        // Байткод инструкций: 25
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastIndexOf(short arg0) {
        // Байткод инструкций: 23
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public short removeShort(long arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.shorts.ShortBigArrays.get и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean rem(short arg0) {
        // Байткод инструкций: 31
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.indexOf, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.removeShort, it.unimi.dsi.fastutil.shorts.ShortBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.$assertionsDisabled, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short set(long arg0, short arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.shorts.ShortBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean removeAll(it.unimi.dsi.fastutil.shorts.ShortCollection arg0) {
        // Байткод инструкций: 85
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortCollection.contains, it.unimi.dsi.fastutil.BigArrays.index и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 86
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: java.lang.Short.valueOf, java.util.Collection.contains, it.unimi.dsi.fastutil.BigArrays.index и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.$assertionsDisabled, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long size64() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void size(long arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrays.length, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.ensureCapacity, it.unimi.dsi.fastutil.shorts.ShortBigArrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trim() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim(long arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.shorts.ShortBigArrays.trim, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(long arg0, short[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeElements(long arg0, long arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureFromTo, it.unimi.dsi.fastutil.shorts.ShortBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(long arg0, short[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.shorts.ShortBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.grow, it.unimi.dsi.fastutil.shorts.ShortBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.shorts.ShortBigListIterator listIterator(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList clone() {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.<init>, it.unimi.dsi.fastutil.shorts.ShortBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size64, it.unimi.dsi.fastutil.shorts.ShortBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size64, it.unimi.dsi.fastutil.shorts.ShortBigArrays.get, java.lang.Short.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.shorts.ShortBigArrays.get, java.io.ObjectOutputStream.writeShort
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.shorts.ShortBigArrays.newBigArray, java.io.ObjectInputStream.readShort, it.unimi.dsi.fastutil.shorts.ShortBigArrays.set
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.size, it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.BigListIterator listIterator(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrayBigList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
