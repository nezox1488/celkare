package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/Float2FloatOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Float2FloatOpenHashMap extends it.unimi.dsi.fastutil.floats.AbstractFloat2FloatMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient float[] key;
    protected transient float[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.floats.Float2FloatMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.floats.FloatSet keys;
    protected transient it.unimi.dsi.fastutil.floats.FloatCollection values;

    // ========== МЕТОДЫ ==========

    public Float2FloatOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloat2FloatMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.minN, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2FloatOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2FloatOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2FloatOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.<init>, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2FloatOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2FloatOpenHashMap(it.unimi.dsi.fastutil.floats.Float2FloatMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatMap.size, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.<init>, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2FloatOpenHashMap(it.unimi.dsi.fastutil.floats.Float2FloatMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2FloatOpenHashMap(float[] arg0, float[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2FloatOpenHashMap(float[] arg0, float[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private float removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.minN, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.floats.AbstractFloat2FloatMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(float arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, float arg1, float arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float put(float arg0, float arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.find, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float addToValue(int arg0, float arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float addTo(float arg0, float arg1) {
        // Байткод инструкций: 110
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.addToValue, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float remove(float arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float get(float arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean containsKey(float arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(float arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float getOrDefault(float arg0, float arg1) {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float putIfAbsent(float arg0, float arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.find, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean remove(float arg0, float arg1) {
        // Байткод инструкций: 100
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.find, java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float replace(float arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfAbsent(float arg0, java.util.function.DoubleUnaryOperator arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.find, java.util.function.DoubleUnaryOperator.applyAsDouble, it.unimi.dsi.fastutil.SafeMath.safeDoubleToFloat, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfAbsentNullable(float arg0, java.util.function.DoubleFunction arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.find, java.util.function.DoubleFunction.apply, java.lang.Float.floatValue, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfPresent(float arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.find, java.lang.Float.valueOf, java.util.function.BiFunction.apply, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float compute(float arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 68
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.find, java.lang.Float.valueOf, java.util.function.BiFunction.apply, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float merge(float arg0, float arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.find, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.insert, java.lang.Float.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.floats.Float2FloatMap$FastEntrySet float2FloatEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 107
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.realSize, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [F.clone
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.keys, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.values, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.entries, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 59
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.realSize, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 97
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readFloat, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.maxFill, it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet float2FloatEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.float2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static float access$300(it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    static float access$400(it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
