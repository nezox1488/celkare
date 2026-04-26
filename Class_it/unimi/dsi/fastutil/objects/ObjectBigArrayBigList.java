package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectBigArrayBigList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ObjectBigArrayBigList extends it.unimi.dsi.fastutil.objects.AbstractObjectBigList implements java.util.RandomAccess, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353131;
    public static final int DEFAULT_INITIAL_CAPACITY = 10;
    protected final boolean wrapped;
    protected transient java.lang.Object[][] instance7;
    protected long size;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected ObjectBigArrayBigList(java.lang.Object[][] arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectBigArrayBigList(long arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "Initial capacity (", ") is negative"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrays.EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectBigArrayBigList() {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectBigList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectBigArrayBigList(it.unimi.dsi.fastutil.objects.ObjectCollection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectCollection.size, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.<init>, it.unimi.dsi.fastutil.objects.ObjectCollection.iterator, it.unimi.dsi.fastutil.objects.ObjectIterator.hasNext, it.unimi.dsi.fastutil.objects.ObjectIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectBigArrayBigList(it.unimi.dsi.fastutil.objects.ObjectBigList arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigList.size64, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.<init>, it.unimi.dsi.fastutil.objects.ObjectBigList.getElements
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectBigArrayBigList(java.lang.Object[][] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectBigArrayBigList(java.lang.Object[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.<init>, it.unimi.dsi.fastutil.objects.ObjectBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectBigArrayBigList(java.util.Iterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectBigArrayBigList(it.unimi.dsi.fastutil.objects.ObjectIterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.<init>, it.unimi.dsi.fastutil.objects.ObjectIterator.hasNext, it.unimi.dsi.fastutil.objects.ObjectIterator.next, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object[][] elements() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList wrap(java.lang.Object[][] arg0, long arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "The specified length (", ") is greater than the array si...", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList wrap(java.lang.Object[][] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void ensureCapacity(long arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.forceCapacity, it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, it.unimi.dsi.fastutil.objects.ObjectBigArrays.newBigArray, it.unimi.dsi.fastutil.objects.ObjectBigArrays.copy, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a, it.unimi.dsi.fastutil.objects.ObjectBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.wrapped, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void grow(long arg0) {
        // Байткод инструкций: 74
        // Числовые константы: 10, 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.objects.ObjectBigArrays.forceCapacity, it.unimi.dsi.fastutil.objects.ObjectBigArrays.newBigArray, it.unimi.dsi.fastutil.objects.ObjectBigArrays.copy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a, it.unimi.dsi.fastutil.objects.ObjectBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.wrapped, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(long arg0, java.lang.Object arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.grow, it.unimi.dsi.fastutil.objects.ObjectBigArrays.copy, it.unimi.dsi.fastutil.objects.ObjectBigArrays.set, it.unimi.dsi.fastutil.objects.ObjectBigArrays.length и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.grow, it.unimi.dsi.fastutil.objects.ObjectBigArrays.set, it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(long arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.objects.ObjectBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long indexOf(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, java.util.Objects.equals
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastIndexOf(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, java.util.Objects.equals
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Object remove(long arg0) {
        // Байткод инструкций: 77
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.objects.ObjectBigArrays.get и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 31
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.indexOf, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.remove, it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.$assertionsDisabled, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object set(long arg0, java.lang.Object arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.objects.ObjectBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 92
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: java.util.Collection.contains, it.unimi.dsi.fastutil.BigArrays.index, it.unimi.dsi.fastutil.objects.ObjectBigArrays.fill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.fill, it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long size64() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void size(long arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.ensureCapacity, it.unimi.dsi.fastutil.objects.ObjectBigArrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trim() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim(long arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.objects.ObjectBigArrays.trim, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(long arg0, java.lang.Object[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeElements(long arg0, long arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureFromTo, it.unimi.dsi.fastutil.objects.ObjectBigArrays.copy, it.unimi.dsi.fastutil.objects.ObjectBigArrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(long arg0, java.lang.Object[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.objects.ObjectBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.grow, it.unimi.dsi.fastutil.objects.ObjectBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectBigListIterator listIterator(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList clone() {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.<init>, it.unimi.dsi.fastutil.objects.ObjectBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean valEquals(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size64, it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.valEquals
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size64, it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, java.lang.Comparable.compareTo и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.objects.ObjectBigArrays.newBigArray, java.io.ObjectInputStream.readObject, it.unimi.dsi.fastutil.objects.ObjectBigArrays.set
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.size, it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.BigListIterator listIterator(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrayBigList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
