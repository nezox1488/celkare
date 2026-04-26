package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatLinkedOpenCustomHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FloatLinkedOpenCustomHashSet extends it.unimi.dsi.fastutil.floats.AbstractFloatSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient float[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected it.unimi.dsi.fastutil.floats.FloatHash$Strategy strategy;
    protected transient int first;
    protected transient int last;
    protected transient long[] link;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;

    // ========== МЕТОДЫ ==========

    public FloatLinkedOpenCustomHashSet(int arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 72
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatSortedSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatLinkedOpenCustomHashSet(int arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatLinkedOpenCustomHashSet(java.util.Collection arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatLinkedOpenCustomHashSet(java.util.Collection arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.floats.FloatCollection arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatCollection.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.floats.FloatCollection arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.floats.FloatIterator arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.floats.FloatIterator.hasNext, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.floats.FloatIterator arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatLinkedOpenCustomHashSet(java.util.Iterator arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatIterators.asFloatIterator, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatLinkedOpenCustomHashSet(java.util.Iterator arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatIterators.asFloatIterator, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatLinkedOpenCustomHashSet(float[] arg0, int arg1, int arg2, float arg3, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.floats.FloatArrays.ensureOffsetLength, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatLinkedOpenCustomHashSet(float[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg3) {
        // Байткод инструкций: 8
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatLinkedOpenCustomHashSet(float[] arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatLinkedOpenCustomHashSet(float[] arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(it.unimi.dsi.fastutil.floats.FloatCollection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatCollection.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.floats.AbstractFloatSortedSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.floats.AbstractFloatSortedSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(float arg0) {
        // Байткод инструкций: 157
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.mask, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.fixPointers, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.minN, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.fixPointers, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(float arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.removeNullEntry, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(float arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float removeFirstFloat() {
        // Байткод инструкций: 89
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float removeLastFloat() {
        // Байткод инструкций: 91
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAndMoveToFirst(float arg0) {
        // Байткод инструкций: 143
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.moveIndexToFirst, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAndMoveToLast(float arg0) {
        // Байткод инструкций: 143
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.moveIndexToLast, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float firstFloat() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float lastFloat() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public it.unimi.dsi.fastutil.floats.FloatSortedSet tailSet(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSortedSet headSet(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSortedSet subSet(float arg0, float arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatComparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatListIterator iterator(float arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatListIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 175
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet clone() {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [F.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.realSize, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 176
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readFloat, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.maxFill, it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatBidirectionalIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatBidirectionalIterator iterator(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenCustomHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
