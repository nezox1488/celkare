package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2FloatLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Long2FloatLinkedOpenHashMap extends it.unimi.dsi.fastutil.longs.AbstractLong2FloatSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient long[] key;
    protected transient float[] value;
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
    protected transient it.unimi.dsi.fastutil.longs.Long2FloatSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSortedSet keys;
    protected transient it.unimi.dsi.fastutil.floats.FloatCollection values;

    // ========== МЕТОДЫ ==========

    public Long2FloatLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2FloatSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.first, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.last, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatLinkedOpenHashMap(it.unimi.dsi.fastutil.longs.Long2FloatMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.size, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatLinkedOpenHashMap(it.unimi.dsi.fastutil.longs.Long2FloatMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatLinkedOpenHashMap(long[] arg0, float[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatLinkedOpenHashMap(long[] arg0, float[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private float removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.longs.AbstractLong2FloatSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(long arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, long arg1, float arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float put(long arg0, float arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.find, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float addToValue(int arg0, float arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float addTo(long arg0, float arg1) {
        // Байткод инструкций: 164
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.addToValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float remove(long arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float setValue(int arg0, float arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float removeFirstFloat() {
        // Байткод инструкций: 81
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.first, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.link, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float removeLastFloat() {
        // Байткод инструкций: 83
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.last, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.link, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.first, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.last, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.last, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.first, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAndMoveToFirst(long arg0) {
        // Байткод инструкций: 88
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getAndMoveToLast(long arg0) {
        // Байткод инструкций: 88
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float putAndMoveToFirst(long arg0, float arg1) {
        // Байткод инструкций: 169
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float putAndMoveToLast(long arg0, float arg1) {
        // Байткод инструкций: 169
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float get(long arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(float arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float getOrDefault(long arg0, float arg1) {
        // Байткод инструкций: 76
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float putIfAbsent(long arg0, float arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.find, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean remove(long arg0, float arg1) {
        // Байткод инструкций: 101
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(long arg0, float arg1, float arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.find, java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float replace(long arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfAbsent(long arg0, java.util.function.LongToDoubleFunction arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.find, java.util.function.LongToDoubleFunction.applyAsDouble, it.unimi.dsi.fastutil.SafeMath.safeDoubleToFloat, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfAbsentNullable(long arg0, java.util.function.LongFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.find, java.util.function.LongFunction.apply, java.lang.Float.floatValue, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfPresent(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.find, java.lang.Long.valueOf, java.lang.Float.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float compute(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 69
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.find, java.lang.Long.valueOf, java.lang.Float.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float merge(long arg0, float arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 59
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.find, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.insert, java.lang.Float.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.last, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.last, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.first, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.last, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.first, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long firstLongKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastLongKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.longs.Long2FloatSortedMap tailMap(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2FloatSortedMap headMap(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2FloatSortedMap subMap(long arg0, long arg1) {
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

    public it.unimi.dsi.fastutil.longs.Long2FloatSortedMap$FastSortedEntrySet long2FloatEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 189
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.first, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.link, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [J.clone, [F.clone
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.values, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 60
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.realSize, it.unimi.dsi.fastutil.HashCommon.long2int, it.unimi.dsi.fastutil.HashCommon.float2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeLong, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 184
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readLong, java.io.ObjectInputStream.readFloat и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet long2FloatEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.long2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2FloatEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.long2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static float access$100(it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    static float access$200(it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
