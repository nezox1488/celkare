package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/Float2LongOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Float2LongOpenHashMap extends it.unimi.dsi.fastutil.floats.AbstractFloat2LongMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient float[] key;
    protected transient long[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.floats.Float2LongMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.floats.FloatSet keys;
    protected transient it.unimi.dsi.fastutil.longs.LongCollection values;

    // ========== МЕТОДЫ ==========

    public Float2LongOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloat2LongMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.minN, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2LongOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2LongOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2LongOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.<init>, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2LongOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2LongOpenHashMap(it.unimi.dsi.fastutil.floats.Float2LongMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongMap.size, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.<init>, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2LongOpenHashMap(it.unimi.dsi.fastutil.floats.Float2LongMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2LongOpenHashMap(float[] arg0, long[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2LongOpenHashMap(float[] arg0, long[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.minN, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.floats.AbstractFloat2LongMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(float arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, float arg1, long arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long put(float arg0, long arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.find, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long addToValue(int arg0, long arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long addTo(float arg0, long arg1) {
        // Байткод инструкций: 110
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.addToValue, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long remove(float arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long get(float arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean containsKey(float arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getOrDefault(float arg0, long arg1) {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long putIfAbsent(float arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.find, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean remove(float arg0, long arg1) {
        // Байткод инструкций: 97
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(float arg0, long arg1, long arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long replace(float arg0, long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeIfAbsent(float arg0, java.util.function.DoubleToLongFunction arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.find, java.util.function.DoubleToLongFunction.applyAsLong, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeIfAbsentNullable(float arg0, java.util.function.DoubleFunction arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.find, java.util.function.DoubleFunction.apply, java.lang.Long.longValue, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeIfPresent(float arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.find, java.lang.Float.valueOf, java.lang.Long.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long compute(float arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 68
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.find, java.lang.Float.valueOf, java.lang.Long.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long merge(float arg0, long arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.find, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.insert, java.lang.Long.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.floats.Float2LongMap$FastEntrySet float2LongEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 107
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.realSize, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [F.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.keys, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.values, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.entries, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 59
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.realSize, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.long2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeFloat, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 97
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readFloat, java.io.ObjectInputStream.readLong и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.maxFill, it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet float2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.float2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$300(it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$400(it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
