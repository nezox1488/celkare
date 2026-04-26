package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectArrayList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ObjectArrayList extends com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectList implements java.util.RandomAccess, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353131;
    public static final int DEFAULT_INITIAL_CAPACITY = 10;
    protected final boolean wrapped;
    protected transient java.lang.Object[] instance7;
    protected int size;
    private static final java.util.stream.Collector TO_LIST_COLLECTOR;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private static final java.lang.Object[] copyArraySafe(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Arrays.copyOf
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final java.lang.Object[] copyArrayFromSafe(com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.copyArraySafe
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected ObjectArrayList(java.lang.Object[] arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectList.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initArrayFromCapacity(int arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Initial capacity (", ") is negative"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.EMPTY_ARRAY, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectArrayList(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectList.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.initArrayFromCapacity
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectArrayList() {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectList.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.DEFAULT_EMPTY_ARRAY, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectArrayList(java.util.Collection arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectList.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.copyArrayFromSafe, java.util.Collection.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.initArrayFromCapacity, com.viaversion.viaversion.libs.fastutil.objects.ObjectList.getElements
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectArrayList(com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectList.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.copyArrayFromSafe, com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.initArrayFromCapacity, com.viaversion.viaversion.libs.fastutil.objects.ObjectList.getElements
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectArrayList(com.viaversion.viaversion.libs.fastutil.objects.ObjectList arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectList.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.copyArrayFromSafe, com.viaversion.viaversion.libs.fastutil.objects.ObjectList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.initArrayFromCapacity, com.viaversion.viaversion.libs.fastutil.objects.ObjectList.getElements
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectArrayList(java.lang.Object[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectArrayList(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.<init>, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectArrayList(java.util.Iterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectArrayList(com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.hasNext, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.next, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object[] elements() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList wrap(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "The specified length (", ") is greater than the array si...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList wrap(java.lang.Object[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList method7() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList method7(java.lang.Object[] arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList combine(com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Collector toList() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.TO_LIST_COLLECTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Collector toListWithExpectedSize(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.toList, com.viaversion.viaversion.libs.fastutil.objects.ObjectCollections$SizeDecreasingSupplier.<init>, java.util.stream.Collector.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void ensureCapacity(int arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.ensureCapacity, java.lang.System.arraycopy, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.DEFAULT_EMPTY_ARRAY, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.wrapped, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void grow(int arg0) {
        // Байткод инструкций: 79
        // Числовые константы: 2147483639
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.forceCapacity, java.lang.System.arraycopy, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.DEFAULT_EMPTY_ARRAY, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.wrapped, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.ensureIndex, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.grow, java.lang.System.arraycopy, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.grow, java.lang.AssertionError.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int indexOf(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object remove(int arg0) {
        // Байткод инструкций: 74
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.indexOf, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.remove, java.lang.AssertionError.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.$assertionsDisabled, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object set(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Arrays.fill, java.lang.AssertionError.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void size(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.forceCapacity, java.util.Arrays.fill
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trim() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim(int arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Math.max, java.lang.System.arraycopy, java.lang.AssertionError.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectList subList(int arg0, int arg1) {
        // Байткод инструкций: 44
        // Строковые константы: "Start index (", ") is greater than end index (", ")"
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.ensureIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void getElements(int arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.ensureOffsetLength, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeElements(int arg0, int arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.Arrays.ensureFromTo, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(int arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.ensureIndex, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.grow, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setElements(int arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 43
        // Строковые константы: "End index (", ") is greater than list size (", ")"
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.ensureIndex, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.ensureOffsetLength, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forEach(java.util.function.Consumer arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(int arg0, java.util.Collection arg1) {
        // Байткод инструкций: 77
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.addAll, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.ensureIndex, java.util.Collection.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.grow, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(int arg0, com.viaversion.viaversion.libs.fastutil.objects.ObjectList arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.ensureIndex, com.viaversion.viaversion.libs.fastutil.objects.ObjectList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.grow, java.lang.System.arraycopy, com.viaversion.viaversion.libs.fastutil.objects.ObjectList.getElements и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Collection.contains, java.util.Arrays.fill
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object[] toArray() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, java.util.Arrays.copyOf
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] toArray(java.lang.Object[] arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, java.lang.Object.getClass, java.lang.Class.getComponentType, java.lang.reflect.Array.newInstance, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectListIterator listIterator(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.ensureIndex, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator spliterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$Spliterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sort(java.util.Comparator arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.stableSort
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unstableSort(java.util.Comparator arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.unstableSort
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList clone() {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.Object.getClass, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.copyArraySafe, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.<init>, java.lang.Object.clone, java.lang.InternalError.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, java.util.Objects.equals
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.equals, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$SubList.equals, com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectList.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, java.lang.Comparable.compareTo и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(java.util.List arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.compareTo, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList$SubList.compareTo, com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectList.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readObject
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List subList(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.subList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList lambda$toListWithExpectedSize$0(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
