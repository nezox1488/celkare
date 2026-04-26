package it.unimi.dsi.fastutil.booleans;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/booleans/BooleanArrayList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BooleanArrayList extends it.unimi.dsi.fastutil.booleans.AbstractBooleanList implements java.util.RandomAccess, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353130;
    public static final int DEFAULT_INITIAL_CAPACITY = 10;
    protected transient boolean[] instance7;
    protected int size;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected BooleanArrayList(boolean[] arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanArrayList(int arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "Initial capacity (", ") is negative"
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.booleans.BooleanArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanArrayList() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrays.DEFAULT_EMPTY_ARRAY, it.unimi.dsi.fastutil.booleans.BooleanArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanArrayList(java.util.Collection arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.<init>, java.util.Collection.iterator, it.unimi.dsi.fastutil.booleans.BooleanIterators.asBooleanIterator, it.unimi.dsi.fastutil.booleans.BooleanIterators.unwrap
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.a, it.unimi.dsi.fastutil.booleans.BooleanArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanArrayList(it.unimi.dsi.fastutil.booleans.BooleanCollection arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanCollection.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.<init>, it.unimi.dsi.fastutil.booleans.BooleanCollection.iterator, it.unimi.dsi.fastutil.booleans.BooleanIterators.unwrap
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.a, it.unimi.dsi.fastutil.booleans.BooleanArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanArrayList(it.unimi.dsi.fastutil.booleans.BooleanList arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.<init>, it.unimi.dsi.fastutil.booleans.BooleanList.getElements
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.a, it.unimi.dsi.fastutil.booleans.BooleanArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanArrayList(boolean[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanArrayList(boolean[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.<init>, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.a, it.unimi.dsi.fastutil.booleans.BooleanArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanArrayList(java.util.Iterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Boolean.booleanValue, it.unimi.dsi.fastutil.booleans.BooleanArrayList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanArrayList(it.unimi.dsi.fastutil.booleans.BooleanIterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.<init>, it.unimi.dsi.fastutil.booleans.BooleanIterator.hasNext, it.unimi.dsi.fastutil.booleans.BooleanIterator.nextBoolean, it.unimi.dsi.fastutil.booleans.BooleanArrayList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean[] elements() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.booleans.BooleanArrayList wrap(boolean[] arg0, int arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "The specified length (", ") is greater than the array si...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.booleans.BooleanArrayList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.booleans.BooleanArrayList wrap(boolean[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void ensureCapacity(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrays.ensureCapacity, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.a, it.unimi.dsi.fastutil.booleans.BooleanArrays.DEFAULT_EMPTY_ARRAY, it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void grow(int arg0) {
        // Байткод инструкций: 59
        // Числовые константы: 2147483639
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, it.unimi.dsi.fastutil.booleans.BooleanArrays.forceCapacity, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.a, it.unimi.dsi.fastutil.booleans.BooleanArrays.DEFAULT_EMPTY_ARRAY, it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(int arg0, boolean arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.ensureIndex, it.unimi.dsi.fastutil.booleans.BooleanArrayList.grow, java.lang.System.arraycopy, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.a, it.unimi.dsi.fastutil.booleans.BooleanArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(boolean arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.grow, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.a, it.unimi.dsi.fastutil.booleans.BooleanArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getBoolean(int arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int indexOf(boolean arg0) {
        // Байткод инструкций: 21
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(boolean arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean removeBoolean(int arg0) {
        // Байткод инструкций: 68
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.a, it.unimi.dsi.fastutil.booleans.BooleanArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean rem(boolean arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.indexOf, it.unimi.dsi.fastutil.booleans.BooleanArrayList.removeBoolean, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.$assertionsDisabled, it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean set(int arg0, boolean arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.$assertionsDisabled, it.unimi.dsi.fastutil.booleans.BooleanArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void size(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.ensureCapacity, java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.a, it.unimi.dsi.fastutil.booleans.BooleanArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trim() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim(int arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Math.max, java.lang.System.arraycopy, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.a, it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(int arg0, boolean[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrays.ensureOffsetLength, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeElements(int arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.Arrays.ensureFromTo, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(int arg0, boolean[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.ensureIndex, it.unimi.dsi.fastutil.booleans.BooleanArrays.ensureOffsetLength, it.unimi.dsi.fastutil.booleans.BooleanArrayList.grow, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean[] toArray(boolean[] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean addAll(int arg0, it.unimi.dsi.fastutil.booleans.BooleanCollection arg1) {
        // Байткод инструкций: 72
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.ensureIndex, it.unimi.dsi.fastutil.booleans.BooleanCollection.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.grow, java.lang.System.arraycopy, it.unimi.dsi.fastutil.booleans.BooleanCollection.iterator и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.a, it.unimi.dsi.fastutil.booleans.BooleanArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(int arg0, it.unimi.dsi.fastutil.booleans.BooleanList arg1) {
        // Байткод инструкций: 63
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.ensureIndex, it.unimi.dsi.fastutil.booleans.BooleanList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.grow, java.lang.System.arraycopy, it.unimi.dsi.fastutil.booleans.BooleanList.getElements и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.a, it.unimi.dsi.fastutil.booleans.BooleanArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(it.unimi.dsi.fastutil.booleans.BooleanCollection arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanCollection.contains
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.a, it.unimi.dsi.fastutil.booleans.BooleanArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Boolean.valueOf, java.util.Collection.contains
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.a, it.unimi.dsi.fastutil.booleans.BooleanArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanListIterator listIterator(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.ensureIndex, it.unimi.dsi.fastutil.booleans.BooleanArrayList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanArrayList clone() {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.<init>, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(it.unimi.dsi.fastutil.booleans.BooleanArrayList arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(it.unimi.dsi.fastutil.booleans.BooleanArrayList arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, java.lang.Boolean.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrayList.size, it.unimi.dsi.fastutil.booleans.BooleanArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
