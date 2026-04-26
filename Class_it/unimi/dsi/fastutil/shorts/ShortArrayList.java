package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/ShortArrayList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ShortArrayList extends it.unimi.dsi.fastutil.shorts.AbstractShortList implements java.util.RandomAccess, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353130;
    public static final int DEFAULT_INITIAL_CAPACITY = 10;
    protected transient short[] instance7;
    protected int size;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected ShortArrayList(short[] arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayList(int arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "Initial capacity (", ") is negative"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.shorts.ShortArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayList() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrays.DEFAULT_EMPTY_ARRAY, it.unimi.dsi.fastutil.shorts.ShortArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayList(java.util.Collection arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.<init>, java.util.Collection.iterator, it.unimi.dsi.fastutil.shorts.ShortIterators.asShortIterator, it.unimi.dsi.fastutil.shorts.ShortIterators.unwrap
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.a, it.unimi.dsi.fastutil.shorts.ShortArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayList(it.unimi.dsi.fastutil.shorts.ShortCollection arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortCollection.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.<init>, it.unimi.dsi.fastutil.shorts.ShortCollection.iterator, it.unimi.dsi.fastutil.shorts.ShortIterators.unwrap
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.a, it.unimi.dsi.fastutil.shorts.ShortArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayList(it.unimi.dsi.fastutil.shorts.ShortList arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.<init>, it.unimi.dsi.fastutil.shorts.ShortList.getElements
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.a, it.unimi.dsi.fastutil.shorts.ShortArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayList(short[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayList(short[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayList.<init>, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.a, it.unimi.dsi.fastutil.shorts.ShortArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayList(java.util.Iterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayList.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Short.shortValue, it.unimi.dsi.fastutil.shorts.ShortArrayList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayList(it.unimi.dsi.fastutil.shorts.ShortIterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayList.<init>, it.unimi.dsi.fastutil.shorts.ShortIterator.hasNext, it.unimi.dsi.fastutil.shorts.ShortIterator.nextShort, it.unimi.dsi.fastutil.shorts.ShortArrayList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short[] elements() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.shorts.ShortArrayList wrap(short[] arg0, int arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "The specified length (", ") is greater than the array si...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.shorts.ShortArrayList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.shorts.ShortArrayList wrap(short[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayList.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void ensureCapacity(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrays.ensureCapacity, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.a, it.unimi.dsi.fastutil.shorts.ShortArrays.DEFAULT_EMPTY_ARRAY, it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void grow(int arg0) {
        // Байткод инструкций: 59
        // Числовые константы: 2147483639
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, it.unimi.dsi.fastutil.shorts.ShortArrays.forceCapacity, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.a, it.unimi.dsi.fastutil.shorts.ShortArrays.DEFAULT_EMPTY_ARRAY, it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(int arg0, short arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayList.ensureIndex, it.unimi.dsi.fastutil.shorts.ShortArrayList.grow, java.lang.System.arraycopy, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.a, it.unimi.dsi.fastutil.shorts.ShortArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(short arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayList.grow, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.a, it.unimi.dsi.fastutil.shorts.ShortArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short getShort(int arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int indexOf(short arg0) {
        // Байткод инструкций: 21
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(short arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short removeShort(int arg0) {
        // Байткод инструкций: 68
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.a, it.unimi.dsi.fastutil.shorts.ShortArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean rem(short arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayList.indexOf, it.unimi.dsi.fastutil.shorts.ShortArrayList.removeShort, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.$assertionsDisabled, it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short set(int arg0, short arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.$assertionsDisabled, it.unimi.dsi.fastutil.shorts.ShortArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void size(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayList.ensureCapacity, java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.a, it.unimi.dsi.fastutil.shorts.ShortArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trim() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayList.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim(int arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Math.max, java.lang.System.arraycopy, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.a, it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(int arg0, short[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrays.ensureOffsetLength, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeElements(int arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.Arrays.ensureFromTo, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(int arg0, short[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayList.ensureIndex, it.unimi.dsi.fastutil.shorts.ShortArrays.ensureOffsetLength, it.unimi.dsi.fastutil.shorts.ShortArrayList.grow, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short[] toArray(short[] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean addAll(int arg0, it.unimi.dsi.fastutil.shorts.ShortCollection arg1) {
        // Байткод инструкций: 72
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayList.ensureIndex, it.unimi.dsi.fastutil.shorts.ShortCollection.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.grow, java.lang.System.arraycopy, it.unimi.dsi.fastutil.shorts.ShortCollection.iterator и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.a, it.unimi.dsi.fastutil.shorts.ShortArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(int arg0, it.unimi.dsi.fastutil.shorts.ShortList arg1) {
        // Байткод инструкций: 63
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayList.ensureIndex, it.unimi.dsi.fastutil.shorts.ShortList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.grow, java.lang.System.arraycopy, it.unimi.dsi.fastutil.shorts.ShortList.getElements и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.a, it.unimi.dsi.fastutil.shorts.ShortArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(it.unimi.dsi.fastutil.shorts.ShortCollection arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortCollection.contains
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.a, it.unimi.dsi.fastutil.shorts.ShortArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Short.valueOf, java.util.Collection.contains
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.a, it.unimi.dsi.fastutil.shorts.ShortArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.shorts.ShortListIterator listIterator(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayList.ensureIndex, it.unimi.dsi.fastutil.shorts.ShortArrayList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortArrayList clone() {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayList.<init>, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(it.unimi.dsi.fastutil.shorts.ShortArrayList arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayList.size
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(it.unimi.dsi.fastutil.shorts.ShortArrayList arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayList.size, java.lang.Short.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeShort
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readShort
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayList.size, it.unimi.dsi.fastutil.shorts.ShortArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
