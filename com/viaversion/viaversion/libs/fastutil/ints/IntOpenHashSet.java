package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntOpenHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class IntOpenHashSet extends com.viaversion.viaversion.libs.fastutil.ints.AbstractIntSet implements java.io.Serializable, java.lang.Cloneable, com.viaversion.viaversion.libs.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient int[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;

    // ========== МЕТОДЫ ==========

    public IntOpenHashSet(int arg0, float arg1) {
        // Байткод инструкций: 56
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntSet.<init>, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.minN, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.mask, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenHashSet(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenHashSet() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenHashSet(java.util.Collection arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Collection.size, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenHashSet(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenHashSet(com.viaversion.viaversion.libs.fastutil.ints.IntCollection arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntCollection.size, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenHashSet(com.viaversion.viaversion.libs.fastutil.ints.IntCollection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenHashSet(com.viaversion.viaversion.libs.fastutil.ints.IntIterator arg0, float arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.hasNext, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.nextInt, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenHashSet(com.viaversion.viaversion.libs.fastutil.ints.IntIterator arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenHashSet(java.util.Iterator arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterators.asIntIterator, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenHashSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterators.asIntIterator, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenHashSet(int[] arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenHashSet(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenHashSet(int[] arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenHashSet(int[] arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet method7() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet method7(int arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet method7(int arg0, int arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "Duplicate element: "
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.add, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet method7(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 46
        // Строковые константы: "Duplicate element: ", "Duplicate element: "
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.add, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet method7(int[] arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "Duplicate element "
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.add, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet toSet(java.util.stream.IntStream arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.stream.IntStream.collect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet toSetWithExpectedSize(java.util.stream.IntStream arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.toSet, com.viaversion.viaversion.libs.fastutil.ints.IntCollections$SizeDecreasingSupplier.<init>, java.util.stream.IntStream.collect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, com.viaversion.viaversion.libs.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(com.viaversion.viaversion.libs.fastutil.ints.IntCollection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntCollection.size, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.ensureCapacity, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.tryCapacity, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntSet.addAll
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.ensureCapacity, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.tryCapacity, com.viaversion.viaversion.libs.fastutil.ints.AbstractIntSet.addAll
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(int arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.rehash и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.mask, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.mix и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.shiftKeys, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.minN, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(int arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.removeNullEntry, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.removeEntry и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(int arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.mix и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntIterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator spliterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean trim() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.trim
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Math.ceil, com.viaversion.viaversion.libs.fastutil.HashCommon.nextPowerOfTwo, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.realSize, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.mask, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet clone() {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [I.clone
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.containsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.realSize
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.nextInt, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 82
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readInt, com.viaversion.viaversion.libs.fastutil.HashCommon.mix и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.maxFill, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet lambda$toSetWithExpectedSize$0(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$100(com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.realSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
