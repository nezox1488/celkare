package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2FloatOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Long2FloatOpenHashMap extends it.unimi.dsi.fastutil.longs.AbstractLong2FloatMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient long[] key;
    protected transient float[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.longs.Long2FloatMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSet keys;
    protected transient it.unimi.dsi.fastutil.floats.FloatCollection values;

    // ========== МЕТОДЫ ==========

    public Long2FloatOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2FloatMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.minN, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.mask, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.<init>, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatOpenHashMap(it.unimi.dsi.fastutil.longs.Long2FloatMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.size, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.<init>, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatOpenHashMap(it.unimi.dsi.fastutil.longs.Long2FloatMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatOpenHashMap(long[] arg0, float[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatOpenHashMap(long[] arg0, float[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private float removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.minN, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.longs.AbstractLong2FloatMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(long arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, long arg1, float arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float put(long arg0, float arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.find, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float addToValue(int arg0, float arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float addTo(long arg0, float arg1) {
        // Байткод инструкций: 111
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.addToValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.mask, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.mask, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float remove(long arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float get(long arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(float arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float getOrDefault(long arg0, float arg1) {
        // Байткод инструкций: 76
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float putIfAbsent(long arg0, float arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.find, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean remove(long arg0, float arg1) {
        // Байткод инструкций: 101
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(long arg0, float arg1, float arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.find, java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float replace(long arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfAbsent(long arg0, java.util.function.LongToDoubleFunction arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.find, java.util.function.LongToDoubleFunction.applyAsDouble, it.unimi.dsi.fastutil.SafeMath.safeDoubleToFloat, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfAbsentNullable(long arg0, java.util.function.LongFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.find, java.util.function.LongFunction.apply, java.lang.Float.floatValue, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfPresent(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.find, java.lang.Long.valueOf, java.lang.Float.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float compute(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 69
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.find, java.lang.Long.valueOf, java.lang.Float.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float merge(long arg0, float arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 59
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.find, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.insert, java.lang.Float.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.longs.Long2FloatMap$FastEntrySet long2FloatEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 110
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.realSize, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.mask, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [J.clone, [F.clone
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.keys, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.values, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.entries, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 60
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.realSize, it.unimi.dsi.fastutil.HashCommon.long2int, it.unimi.dsi.fastutil.HashCommon.float2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeLong, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 99
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readLong, java.io.ObjectInputStream.readFloat и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.maxFill, it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2FloatEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.long2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static float access$300(it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    static float access$400(it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
