package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2LongLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Double2LongLinkedOpenHashMap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2LongSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient double[] key;
    protected transient long[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int first;
    protected transient int last;
    protected transient long[] link;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.doubles.Double2LongSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSortedSet keys;
    protected transient it.unimi.dsi.fastutil.longs.LongCollection values;

    // ========== МЕТОДЫ ==========

    public Double2LongLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2LongSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongLinkedOpenHashMap(it.unimi.dsi.fastutil.doubles.Double2LongMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongMap.size, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongLinkedOpenHashMap(it.unimi.dsi.fastutil.doubles.Double2LongMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongLinkedOpenHashMap(double[] arg0, long[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongLinkedOpenHashMap(double[] arg0, long[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.doubles.AbstractDouble2LongSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(double arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, double arg1, long arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long put(double arg0, long arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long addToValue(int arg0, long arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long addTo(double arg0, long arg1) {
        // Байткод инструкций: 172
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.addToValue, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long remove(double arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.removeNullEntry, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long setValue(int arg0, long arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long removeFirstLong() {
        // Байткод инструкций: 81
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.link, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long removeLastLong() {
        // Байткод инструкций: 83
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.link, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getAndMoveToFirst(double arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.moveIndexToFirst, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getAndMoveToLast(double arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.moveIndexToLast, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long putAndMoveToFirst(double arg0, long arg1) {
        // Байткод инструкций: 177
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.setValue, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long putAndMoveToLast(double arg0, long arg1) {
        // Байткод инструкций: 177
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.setValue, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long get(double arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getOrDefault(double arg0, long arg1) {
        // Байткод инструкций: 84
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long putIfAbsent(double arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean remove(double arg0, long arg1) {
        // Байткод инструкций: 106
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.removeNullEntry, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(double arg0, long arg1, long arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long replace(double arg0, long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeIfAbsent(double arg0, java.util.function.DoubleToLongFunction arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.find, java.util.function.DoubleToLongFunction.applyAsLong, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeIfAbsentNullable(double arg0, java.util.function.DoubleFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.find, java.util.function.DoubleFunction.apply, java.lang.Long.longValue, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeIfPresent(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.find, java.lang.Double.valueOf, java.lang.Long.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long compute(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.find, java.lang.Double.valueOf, java.lang.Long.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long merge(double arg0, long arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 60
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.insert, java.lang.Long.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double firstDoubleKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double lastDoubleKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongSortedMap tailMap(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongSortedMap headMap(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongSortedMap subMap(double arg0, double arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleComparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongSortedMap$FastSortedEntrySet double2LongEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 192
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.link, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [D.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.values, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 61
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.realSize, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.HashCommon.double2int, it.unimi.dsi.fastutil.HashCommon.long2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeDouble, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 187
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readDouble, java.io.ObjectInputStream.readLong и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet double2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.double2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.double2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$100(it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$200(it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
