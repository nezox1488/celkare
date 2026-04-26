package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntArrayList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class IntArrayList extends com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList implements java.util.RandomAccess, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353130;
    public static final int DEFAULT_INITIAL_CAPACITY = 10;
    protected transient int[] instance7;
    protected int size;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private static final int[] copyArraySafe(int[] arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Arrays.copyOf
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final int[] copyArrayFromSafe(com.viaversion.viaversion.libs.fastutil.ints.IntArrayList arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.copyArraySafe
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected IntArrayList(int[] arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initArrayFromCapacity(int arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Initial capacity (", ") is negative"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.EMPTY_ARRAY, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntArrayList(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.initArrayFromCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntArrayList() {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.DEFAULT_EMPTY_ARRAY, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntArrayList(java.util.Collection arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.copyArrayFromSafe, java.util.Collection.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.initArrayFromCapacity, com.viaversion.viaversion.libs.fastutil.ints.IntList.getElements
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntArrayList(com.viaversion.viaversion.libs.fastutil.ints.IntCollection arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.copyArrayFromSafe, com.viaversion.viaversion.libs.fastutil.ints.IntCollection.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.initArrayFromCapacity, com.viaversion.viaversion.libs.fastutil.ints.IntList.getElements
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntArrayList(com.viaversion.viaversion.libs.fastutil.ints.IntList arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.copyArrayFromSafe, com.viaversion.viaversion.libs.fastutil.ints.IntList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.initArrayFromCapacity, com.viaversion.viaversion.libs.fastutil.ints.IntList.getElements
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntArrayList(int[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntArrayList(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.<init>, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntArrayList(java.util.Iterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Integer.intValue, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntArrayList(com.viaversion.viaversion.libs.fastutil.ints.IntIterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.hasNext, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.nextInt, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int[] elements() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntArrayList wrap(int[] arg0, int arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "The specified length (", ") is greater than the array si...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntArrayList wrap(int[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntArrayList method7() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntArrayList method7(int[] arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntArrayList toList(java.util.stream.IntStream arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.stream.IntStream.collect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntArrayList toListWithExpectedSize(java.util.stream.IntStream arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.toList, com.viaversion.viaversion.libs.fastutil.ints.IntCollections$SizeDecreasingSupplier.<init>, java.util.stream.IntStream.collect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void ensureCapacity(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureCapacity, java.lang.AssertionError.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.DEFAULT_EMPTY_ARRAY, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void grow(int arg0) {
        // Байткод инструкций: 59
        // Числовые константы: 2147483639
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.forceCapacity, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.DEFAULT_EMPTY_ARRAY, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(int arg0, int arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.ensureIndex, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.grow, java.lang.System.arraycopy, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(int arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.grow, java.lang.AssertionError.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getInt(int arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int indexOf(int arg0) {
        // Байткод инструкций: 21
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(int arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int removeInt(int arg0) {
        // Байткод инструкций: 68
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean rem(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.indexOf, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.removeInt, java.lang.AssertionError.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.$assertionsDisabled, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int set(int arg0, int arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.$assertionsDisabled, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void size(int arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.forceCapacity, java.util.Arrays.fill
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trim() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim(int arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Math.max, java.lang.System.arraycopy, java.lang.AssertionError.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntList subList(int arg0, int arg1) {
        // Байткод инструкций: 44
        // Строковые константы: "Start index (", ") is greater than end index (", ")"
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.ensureIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void getElements(int arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureOffsetLength, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeElements(int arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.Arrays.ensureFromTo, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(int arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.ensureIndex, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.grow, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setElements(int arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 43
        // Строковые константы: "End index (", ") is greater than list size (", ")"
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.ensureIndex, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureOffsetLength, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forEach(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(int arg0, com.viaversion.viaversion.libs.fastutil.ints.IntCollection arg1) {
        // Байткод инструкций: 77
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.addAll, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.ensureIndex, com.viaversion.viaversion.libs.fastutil.ints.IntCollection.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.grow, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(int arg0, com.viaversion.viaversion.libs.fastutil.ints.IntList arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.ensureIndex, com.viaversion.viaversion.libs.fastutil.ints.IntList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.grow, java.lang.System.arraycopy, com.viaversion.viaversion.libs.fastutil.ints.IntList.getElements и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(com.viaversion.viaversion.libs.fastutil.ints.IntCollection arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntCollection.contains
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int[] toArray(int[] arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Arrays.copyOf, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntListIterator listIterator(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.ensureIndex, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator spliterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sort(com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.stableSort
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unstableSort(com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.unstableSort
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntArrayList clone() {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.Object.getClass, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.copyArraySafe, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.<init>, java.lang.Object.clone, java.lang.InternalError.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(com.viaversion.viaversion.libs.fastutil.ints.IntArrayList arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.equals, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$SubList.equals, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(com.viaversion.viaversion.libs.fastutil.ints.IntArrayList arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, java.lang.Integer.compare и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(java.util.List arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.compareTo, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$SubList.compareTo, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntList.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List subList(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.subList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.fastutil.ints.IntArrayList lambda$toListWithExpectedSize$0(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
