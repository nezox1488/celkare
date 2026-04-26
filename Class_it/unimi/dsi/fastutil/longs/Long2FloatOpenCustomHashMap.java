package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2FloatOpenCustomHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Long2FloatOpenCustomHashMap extends it.unimi.dsi.fastutil.longs.AbstractLong2FloatMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient long[] key;
    protected transient float[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected it.unimi.dsi.fastutil.longs.LongHash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.longs.Long2FloatMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSet keys;
    protected transient it.unimi.dsi.fastutil.floats.FloatCollection values;

    // ========== МЕТОДЫ ==========

    public Long2FloatOpenCustomHashMap(int arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2FloatMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.f, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.minN, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatOpenCustomHashMap(int arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatOpenCustomHashMap(it.unimi.dsi.fastutil.longs.LongHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatOpenCustomHashMap(java.util.Map arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatOpenCustomHashMap(java.util.Map arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatOpenCustomHashMap(it.unimi.dsi.fastutil.longs.Long2FloatMap arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatMap.size, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatOpenCustomHashMap(it.unimi.dsi.fastutil.longs.Long2FloatMap arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatOpenCustomHashMap(long[] arg0, float[] arg1, float arg2, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg3) {
        // Байткод инструкций: 52
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatOpenCustomHashMap(long[] arg0, float[] arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.f, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.f, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private float removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.minN, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.ensureCapacity, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.tryCapacity, it.unimi.dsi.fastutil.longs.AbstractLong2FloatMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(long arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, long arg1, float arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float put(long arg0, float arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.find, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float addToValue(int arg0, float arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float addTo(long arg0, float arg1) {
        // Байткод инструкций: 119
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.addToValue, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.mask, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float remove(long arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float get(long arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(float arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float getOrDefault(long arg0, float arg1) {
        // Байткод инструкций: 84
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float putIfAbsent(long arg0, float arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.find, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean remove(long arg0, float arg1) {
        // Байткод инструкций: 109
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(long arg0, float arg1, float arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.find, java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float replace(long arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfAbsent(long arg0, java.util.function.LongToDoubleFunction arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.find, java.util.function.LongToDoubleFunction.applyAsDouble, it.unimi.dsi.fastutil.SafeMath.safeDoubleToFloat, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfAbsentNullable(long arg0, java.util.function.LongFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.find, java.util.function.LongFunction.apply, java.lang.Float.floatValue, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfPresent(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.find, java.lang.Long.valueOf, java.lang.Float.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float compute(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.find, java.lang.Long.valueOf, java.lang.Float.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float merge(long arg0, float arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.find, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.insert, java.lang.Float.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.longs.Long2FloatMap$FastEntrySet long2FloatEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.f, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.f, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 112
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap clone() {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [J.clone, [F.clone
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.keys, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.values, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.entries, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 62
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.float2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeLong, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 103
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readLong, java.io.ObjectInputStream.readFloat и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.size, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.f, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.maxFill, it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.mask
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
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.long2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static float access$300(it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    static float access$400(it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatOpenCustomHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
