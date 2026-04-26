package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongArrayList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LongArrayList extends it.unimi.dsi.fastutil.longs.AbstractLongList implements java.util.RandomAccess, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353130;
    public static final int DEFAULT_INITIAL_CAPACITY = 10;
    protected transient long[] instance7;
    protected int size;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected LongArrayList(long[] arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongArrayList(int arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "Initial capacity (", ") is negative"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.longs.LongArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongArrayList() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrays.DEFAULT_EMPTY_ARRAY, it.unimi.dsi.fastutil.longs.LongArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongArrayList(java.util.Collection arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.longs.LongArrayList.<init>, java.util.Collection.iterator, it.unimi.dsi.fastutil.longs.LongIterators.asLongIterator, it.unimi.dsi.fastutil.longs.LongIterators.unwrap
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.a, it.unimi.dsi.fastutil.longs.LongArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongArrayList(it.unimi.dsi.fastutil.longs.LongCollection arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongCollection.size, it.unimi.dsi.fastutil.longs.LongArrayList.<init>, it.unimi.dsi.fastutil.longs.LongCollection.iterator, it.unimi.dsi.fastutil.longs.LongIterators.unwrap
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.a, it.unimi.dsi.fastutil.longs.LongArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongArrayList(it.unimi.dsi.fastutil.longs.LongList arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongList.size, it.unimi.dsi.fastutil.longs.LongArrayList.<init>, it.unimi.dsi.fastutil.longs.LongList.getElements
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.a, it.unimi.dsi.fastutil.longs.LongArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongArrayList(long[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongArrayList(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayList.<init>, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.a, it.unimi.dsi.fastutil.longs.LongArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongArrayList(java.util.Iterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayList.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Long.longValue, it.unimi.dsi.fastutil.longs.LongArrayList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongArrayList(it.unimi.dsi.fastutil.longs.LongIterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayList.<init>, it.unimi.dsi.fastutil.longs.LongIterator.hasNext, it.unimi.dsi.fastutil.longs.LongIterator.nextLong, it.unimi.dsi.fastutil.longs.LongArrayList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long[] elements() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.longs.LongArrayList wrap(long[] arg0, int arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "The specified length (", ") is greater than the array si...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.longs.LongArrayList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.longs.LongArrayList wrap(long[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayList.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void ensureCapacity(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.ensureCapacity, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.a, it.unimi.dsi.fastutil.longs.LongArrays.DEFAULT_EMPTY_ARRAY, it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void grow(int arg0) {
        // Байткод инструкций: 59
        // Числовые константы: 2147483639
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, it.unimi.dsi.fastutil.longs.LongArrays.forceCapacity, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.a, it.unimi.dsi.fastutil.longs.LongArrays.DEFAULT_EMPTY_ARRAY, it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(int arg0, long arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayList.ensureIndex, it.unimi.dsi.fastutil.longs.LongArrayList.grow, java.lang.System.arraycopy, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.a, it.unimi.dsi.fastutil.longs.LongArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(long arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayList.grow, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.a, it.unimi.dsi.fastutil.longs.LongArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getLong(int arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int indexOf(long arg0) {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(long arg0) {
        // Байткод инструкций: 19
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long removeLong(int arg0) {
        // Байткод инструкций: 68
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.a, it.unimi.dsi.fastutil.longs.LongArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean rem(long arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayList.indexOf, it.unimi.dsi.fastutil.longs.LongArrayList.removeLong, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.$assertionsDisabled, it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long set(int arg0, long arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.$assertionsDisabled, it.unimi.dsi.fastutil.longs.LongArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void size(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayList.ensureCapacity, java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.a, it.unimi.dsi.fastutil.longs.LongArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trim() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayList.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim(int arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Math.max, java.lang.System.arraycopy, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.a, it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(int arg0, long[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.ensureOffsetLength, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeElements(int arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.Arrays.ensureFromTo, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(int arg0, long[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayList.ensureIndex, it.unimi.dsi.fastutil.longs.LongArrays.ensureOffsetLength, it.unimi.dsi.fastutil.longs.LongArrayList.grow, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long[] toArray(long[] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean addAll(int arg0, it.unimi.dsi.fastutil.longs.LongCollection arg1) {
        // Байткод инструкций: 72
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayList.ensureIndex, it.unimi.dsi.fastutil.longs.LongCollection.size, it.unimi.dsi.fastutil.longs.LongArrayList.grow, java.lang.System.arraycopy, it.unimi.dsi.fastutil.longs.LongCollection.iterator и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.a, it.unimi.dsi.fastutil.longs.LongArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(int arg0, it.unimi.dsi.fastutil.longs.LongList arg1) {
        // Байткод инструкций: 63
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayList.ensureIndex, it.unimi.dsi.fastutil.longs.LongList.size, it.unimi.dsi.fastutil.longs.LongArrayList.grow, java.lang.System.arraycopy, it.unimi.dsi.fastutil.longs.LongList.getElements и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.a, it.unimi.dsi.fastutil.longs.LongArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(it.unimi.dsi.fastutil.longs.LongCollection arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongCollection.contains
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.a, it.unimi.dsi.fastutil.longs.LongArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Long.valueOf, java.util.Collection.contains
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.a, it.unimi.dsi.fastutil.longs.LongArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.longs.LongListIterator listIterator(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayList.ensureIndex, it.unimi.dsi.fastutil.longs.LongArrayList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongArrayList clone() {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayList.<init>, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(it.unimi.dsi.fastutil.longs.LongArrayList arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayList.size
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(it.unimi.dsi.fastutil.longs.LongArrayList arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayList.size, java.lang.Long.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readLong
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayList.size, it.unimi.dsi.fastutil.longs.LongArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
