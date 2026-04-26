package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntLinkedOpenHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class IntLinkedOpenHashSet extends com.viaversion.viaversion.libs.fastutil.ints.AbstractIntSortedSet implements java.io.Serializable, java.lang.Cloneable, com.viaversion.viaversion.libs.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient int[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected transient int first;
    protected transient int last;
    protected transient long[] link;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    private static final int SPLITERATOR_CHARACTERISTICS = 337;

    // ========== МЕТОДЫ ==========

    public IntLinkedOpenHashSet(int arg0, float arg1) {
        // Байткод инструкций: 69
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntSortedSet.<init>, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.first, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.last, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenHashSet(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenHashSet() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenHashSet(java.util.Collection arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Collection.size, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenHashSet(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenHashSet(com.viaversion.viaversion.libs.fastutil.ints.IntCollection arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntCollection.size, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenHashSet(com.viaversion.viaversion.libs.fastutil.ints.IntCollection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenHashSet(com.viaversion.viaversion.libs.fastutil.ints.IntIterator arg0, float arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.hasNext, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.nextInt, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenHashSet(com.viaversion.viaversion.libs.fastutil.ints.IntIterator arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenHashSet(java.util.Iterator arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterators.asIntIterator, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenHashSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterators.asIntIterator, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenHashSet(int[] arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenHashSet(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenHashSet(int[] arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenHashSet(int[] arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet method7() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet method7(int arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet method7(int arg0, int arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "Duplicate element: "
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.add, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet method7(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 46
        // Строковые константы: "Duplicate element: ", "Duplicate element: "
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.add, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet method7(int[] arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "Duplicate element "
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.add, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet toSet(java.util.stream.IntStream arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.stream.IntStream.collect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet toSetWithExpectedSize(java.util.stream.IntStream arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.toSet, com.viaversion.viaversion.libs.fastutil.ints.IntCollections$SizeDecreasingSupplier.<init>, java.util.stream.IntStream.collect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, com.viaversion.viaversion.libs.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(com.viaversion.viaversion.libs.fastutil.ints.IntCollection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntCollection.size, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.ensureCapacity, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.tryCapacity, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntSortedSet.addAll
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.ensureCapacity, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.tryCapacity, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntSortedSet.addAll
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(int arg0) {
        // Байткод инструкций: 136
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.rehash и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.mask, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 69
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.fixPointers и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.fixPointers, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.shiftKeys, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.minN, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.fixPointers, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(int arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.removeNullEntry, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.removeEntry и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(int arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.mix и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int removeFirstInt() {
        // Байткод инструкций: 85
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.shiftKeys, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.rehash и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.first, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.link, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.containsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int removeLastInt() {
        // Байткод инструкций: 87
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.shiftKeys, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.rehash и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.last, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.link, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.containsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.first, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.last, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.last, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.first, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAndMoveToFirst(int arg0) {
        // Байткод инструкций: 132
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.moveIndexToFirst, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.rehash и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.mask, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAndMoveToLast(int arg0) {
        // Байткод инструкций: 132
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.moveIndexToLast, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.rehash и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.mask, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.last, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.last, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.first, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.last, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.first, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int firstInt() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastInt() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSortedSet tailSet(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSortedSet headSet(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSortedSet subSet(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntComparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntListIterator iterator(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntListIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator spliterator() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.iterator, com.viaversion.viaversion.libs.fastutil.Size64.sizeOf, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators.asSpliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.first, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.link, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean trim() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.trim
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Math.ceil, com.viaversion.viaversion.libs.fastutil.HashCommon.nextPowerOfTwo, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 167
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.first, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.link, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet clone() {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [I.clone, [J.clone
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.realSize
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.nextInt, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 167
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readInt, com.viaversion.viaversion.libs.fastutil.HashCommon.mix и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.maxFill, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntBidirectionalIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntBidirectionalIterator iterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet lambda$toSetWithExpectedSize$0(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
