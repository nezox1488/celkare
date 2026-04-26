package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/Float2ShortOpenCustomHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Float2ShortOpenCustomHashMap extends it.unimi.dsi.fastutil.floats.AbstractFloat2ShortMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient float[] key;
    protected transient short[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected it.unimi.dsi.fastutil.floats.FloatHash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.floats.Float2ShortMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.floats.FloatSet keys;
    protected transient it.unimi.dsi.fastutil.shorts.ShortCollection values;

    // ========== МЕТОДЫ ==========

    public Float2ShortOpenCustomHashMap(int arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloat2ShortMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.f, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.minN, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ShortOpenCustomHashMap(int arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ShortOpenCustomHashMap(it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ShortOpenCustomHashMap(java.util.Map arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ShortOpenCustomHashMap(java.util.Map arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ShortOpenCustomHashMap(it.unimi.dsi.fastutil.floats.Float2ShortMap arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortMap.size, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ShortOpenCustomHashMap(it.unimi.dsi.fastutil.floats.Float2ShortMap arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ShortOpenCustomHashMap(float[] arg0, short[] arg1, float arg2, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg3) {
        // Байткод инструкций: 52
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ShortOpenCustomHashMap(float[] arg0, short[] arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.f, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.f, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private short removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.minN, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private short removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.ensureCapacity, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.tryCapacity, it.unimi.dsi.fastutil.floats.AbstractFloat2ShortMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(float arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, float arg1, short arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short put(float arg0, short arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.find, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private short addToValue(int arg0, short arg1) {
        // Байткод инструкций: 15
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short addTo(float arg0, short arg1) {
        // Байткод инструкций: 118
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.addToValue, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.mask, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short remove(float arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short get(float arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(float arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(short arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short getOrDefault(float arg0, short arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short putIfAbsent(float arg0, short arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.find, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(float arg0, short arg1) {
        // Байткод инструкций: 101
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(float arg0, short arg1, short arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short replace(float arg0, short arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeIfAbsent(float arg0, java.util.function.DoubleToIntFunction arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.find, java.util.function.DoubleToIntFunction.applyAsInt, it.unimi.dsi.fastutil.SafeMath.safeIntToShort, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeIfAbsentNullable(float arg0, java.util.function.DoubleFunction arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.find, java.util.function.DoubleFunction.apply, java.lang.Short.shortValue, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeIfPresent(float arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.find, java.lang.Float.valueOf, java.lang.Short.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short compute(float arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.find, java.lang.Float.valueOf, java.lang.Short.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short merge(float arg0, short arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.find, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.insert, java.lang.Short.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.floats.Float2ShortMap$FastEntrySet float2ShortEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.f, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.f, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 109
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.realSize, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap clone() {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [F.clone, [S.clone
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.keys, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.values, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.entries, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 59
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.realSize, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeFloat, java.io.ObjectOutputStream.writeShort
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 102
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readFloat, java.io.ObjectInputStream.readShort и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.f, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.maxFill, it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet float2ShortEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.float2ShortEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static short access$300(it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static short access$400(it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortOpenCustomHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
