package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/ByteBigArrayBigList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ByteBigArrayBigList extends it.unimi.dsi.fastutil.bytes.AbstractByteBigList implements java.util.RandomAccess, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353130;
    public static final int DEFAULT_INITIAL_CAPACITY = 10;
    protected transient byte[][] instance7;
    protected long size;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected ByteBigArrayBigList(byte[][] arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByteBigList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteBigArrayBigList(long arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "Initial capacity (", ") is negative"
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByteBigList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrays.EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteBigArrayBigList() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByteBigList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteBigArrayBigList(it.unimi.dsi.fastutil.bytes.ByteCollection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteCollection.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.<init>, it.unimi.dsi.fastutil.bytes.ByteCollection.iterator, it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteBigArrayBigList(it.unimi.dsi.fastutil.bytes.ByteBigList arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigList.size64, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.<init>, it.unimi.dsi.fastutil.bytes.ByteBigList.getElements
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteBigArrayBigList(byte[][] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.length, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteBigArrayBigList(byte[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.<init>, it.unimi.dsi.fastutil.bytes.ByteBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteBigArrayBigList(java.util.Iterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Byte.byteValue, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteBigArrayBigList(it.unimi.dsi.fastutil.bytes.ByteIterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.<init>, it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[][] elements() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList wrap(byte[][] arg0, long arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "The specified length (", ") is greater than the array si...", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList wrap(byte[][] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.length, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void ensureCapacity(long arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.forceCapacity, it.unimi.dsi.fastutil.bytes.ByteBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a, it.unimi.dsi.fastutil.bytes.ByteBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void grow(long arg0) {
        // Байткод инструкций: 54
        // Числовые константы: 10, 10
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.bytes.ByteBigArrays.forceCapacity, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a, it.unimi.dsi.fastutil.bytes.ByteBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(long arg0, byte arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.grow, it.unimi.dsi.fastutil.bytes.ByteBigArrays.copy, it.unimi.dsi.fastutil.bytes.ByteBigArrays.set, it.unimi.dsi.fastutil.bytes.ByteBigArrays.length и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(byte arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.grow, it.unimi.dsi.fastutil.bytes.ByteBigArrays.set, it.unimi.dsi.fastutil.bytes.ByteBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte getByte(long arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.bytes.ByteBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long indexOf(byte arg0) {
        // Байткод инструкций: 25
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastIndexOf(byte arg0) {
        // Байткод инструкций: 23
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public byte removeByte(long arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.bytes.ByteBigArrays.get и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean rem(byte arg0) {
        // Байткод инструкций: 31
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.indexOf, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.removeByte, it.unimi.dsi.fastutil.bytes.ByteBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.$assertionsDisabled, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte set(long arg0, byte arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.bytes.ByteBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean removeAll(it.unimi.dsi.fastutil.bytes.ByteCollection arg0) {
        // Байткод инструкций: 85
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteCollection.contains, it.unimi.dsi.fastutil.BigArrays.index и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 86
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: java.lang.Byte.valueOf, java.util.Collection.contains, it.unimi.dsi.fastutil.BigArrays.index и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.$assertionsDisabled, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long size64() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void size(long arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.length, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.ensureCapacity, it.unimi.dsi.fastutil.bytes.ByteBigArrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trim() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim(long arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.bytes.ByteBigArrays.trim, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(long arg0, byte[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeElements(long arg0, long arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureFromTo, it.unimi.dsi.fastutil.bytes.ByteBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(long arg0, byte[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.bytes.ByteBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.grow, it.unimi.dsi.fastutil.bytes.ByteBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.ByteBigListIterator listIterator(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList clone() {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.<init>, it.unimi.dsi.fastutil.bytes.ByteBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size64, it.unimi.dsi.fastutil.bytes.ByteBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size64, it.unimi.dsi.fastutil.bytes.ByteBigArrays.get, java.lang.Byte.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.bytes.ByteBigArrays.get, java.io.ObjectOutputStream.writeByte
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.bytes.ByteBigArrays.newBigArray, java.io.ObjectInputStream.readByte, it.unimi.dsi.fastutil.bytes.ByteBigArrays.set
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.size, it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.BigListIterator listIterator(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrayBigList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
