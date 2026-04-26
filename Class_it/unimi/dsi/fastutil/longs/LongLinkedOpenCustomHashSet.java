package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongLinkedOpenCustomHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LongLinkedOpenCustomHashSet extends it.unimi.dsi.fastutil.longs.AbstractLongSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient long[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected it.unimi.dsi.fastutil.longs.LongHash$Strategy strategy;
    protected transient int first;
    protected transient int last;
    protected transient long[] link;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;

    // ========== МЕТОДЫ ==========

    public LongLinkedOpenCustomHashSet(int arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 72
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongSortedSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongLinkedOpenCustomHashSet(int arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.longs.LongHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongLinkedOpenCustomHashSet(java.util.Collection arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongLinkedOpenCustomHashSet(java.util.Collection arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.longs.LongCollection arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongCollection.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.longs.LongCollection arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.longs.LongIterator arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.longs.LongIterator.hasNext, it.unimi.dsi.fastutil.longs.LongIterator.nextLong, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.longs.LongIterator arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongLinkedOpenCustomHashSet(java.util.Iterator arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongIterators.asLongIterator, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongLinkedOpenCustomHashSet(java.util.Iterator arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongIterators.asLongIterator, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongLinkedOpenCustomHashSet(long[] arg0, int arg1, int arg2, float arg3, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.longs.LongArrays.ensureOffsetLength, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongLinkedOpenCustomHashSet(long[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg3) {
        // Байткод инструкций: 8
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongLinkedOpenCustomHashSet(long[] arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongLinkedOpenCustomHashSet(long[] arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(it.unimi.dsi.fastutil.longs.LongCollection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongCollection.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.longs.AbstractLongSortedSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.longs.AbstractLongSortedSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(long arg0) {
        // Байткод инструкций: 159
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.mask, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.fixPointers, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.minN, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.fixPointers, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(long arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.removeNullEntry, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(long arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long removeFirstLong() {
        // Байткод инструкций: 89
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long removeLastLong() {
        // Байткод инструкций: 91
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAndMoveToFirst(long arg0) {
        // Байткод инструкций: 144
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.moveIndexToFirst, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAndMoveToLast(long arg0) {
        // Байткод инструкций: 144
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.moveIndexToLast, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long firstLong() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastLong() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet tailSet(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet headSet(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet subSet(long arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongComparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongListIterator iterator(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongListIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 176
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet clone() {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.realSize, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.LongIterator.nextLong, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 178
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readLong, it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.maxFill, it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongBidirectionalIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongBidirectionalIterator iterator(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenCustomHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
