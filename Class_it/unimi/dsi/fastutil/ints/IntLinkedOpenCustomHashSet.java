package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/IntLinkedOpenCustomHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class IntLinkedOpenCustomHashSet extends it.unimi.dsi.fastutil.ints.AbstractIntSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient int[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected it.unimi.dsi.fastutil.ints.IntHash$Strategy strategy;
    protected transient int first;
    protected transient int last;
    protected transient long[] link;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;

    // ========== МЕТОДЫ ==========

    public IntLinkedOpenCustomHashSet(int arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 72
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntSortedSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenCustomHashSet(int arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.ints.IntHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenCustomHashSet(java.util.Collection arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenCustomHashSet(java.util.Collection arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.ints.IntCollection arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntCollection.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.ints.IntCollection arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.ints.IntIterator arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.ints.IntIterator.hasNext, it.unimi.dsi.fastutil.ints.IntIterator.nextInt, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.ints.IntIterator arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenCustomHashSet(java.util.Iterator arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntIterators.asIntIterator, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenCustomHashSet(java.util.Iterator arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntIterators.asIntIterator, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenCustomHashSet(int[] arg0, int arg1, int arg2, float arg3, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.ints.IntArrays.ensureOffsetLength, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenCustomHashSet(int[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg3) {
        // Байткод инструкций: 8
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenCustomHashSet(int[] arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntLinkedOpenCustomHashSet(int[] arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.IntHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(it.unimi.dsi.fastutil.ints.IntCollection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntCollection.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.ints.AbstractIntSortedSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.ints.AbstractIntSortedSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(int arg0) {
        // Байткод инструкций: 155
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.mask, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.fixPointers, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.minN, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.fixPointers, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(int arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.removeNullEntry, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(int arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int removeFirstInt() {
        // Байткод инструкций: 89
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int removeLastInt() {
        // Байткод инструкций: 91
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAndMoveToFirst(int arg0) {
        // Байткод инструкций: 142
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.moveIndexToFirst, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAndMoveToLast(int arg0) {
        // Байткод инструкций: 142
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.moveIndexToLast, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int firstInt() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastInt() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.ints.IntSortedSet tailSet(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntSortedSet headSet(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntSortedSet subSet(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntComparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntListIterator iterator(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntListIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 174
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet clone() {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [I.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 35
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.realSize, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.ints.IntIterator.nextInt, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 174
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readInt, it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.maxFill, it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.IntBidirectionalIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntBidirectionalIterator iterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntLinkedOpenCustomHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
