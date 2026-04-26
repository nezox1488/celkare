package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/Float2IntOpenCustomHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Float2IntOpenCustomHashMap extends it.unimi.dsi.fastutil.floats.AbstractFloat2IntMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient float[] key;
    protected transient int[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected it.unimi.dsi.fastutil.floats.FloatHash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.floats.Float2IntMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.floats.FloatSet keys;
    protected transient it.unimi.dsi.fastutil.ints.IntCollection values;

    // ========== МЕТОДЫ ==========

    public Float2IntOpenCustomHashMap(int arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloat2IntMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.f, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.minN, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2IntOpenCustomHashMap(int arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2IntOpenCustomHashMap(it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2IntOpenCustomHashMap(java.util.Map arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2IntOpenCustomHashMap(java.util.Map arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2IntOpenCustomHashMap(it.unimi.dsi.fastutil.floats.Float2IntMap arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntMap.size, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2IntOpenCustomHashMap(it.unimi.dsi.fastutil.floats.Float2IntMap arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2IntOpenCustomHashMap(float[] arg0, int[] arg1, float arg2, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg3) {
        // Байткод инструкций: 52
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2IntOpenCustomHashMap(float[] arg0, int[] arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.f, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.f, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.size, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.minN, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.size, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.ensureCapacity, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.size, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.tryCapacity, it.unimi.dsi.fastutil.floats.AbstractFloat2IntMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(float arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, float arg1, int arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int put(float arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.find, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int addToValue(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int addTo(float arg0, int arg1) {
        // Байткод инструкций: 117
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.addToValue, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.mask, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int remove(float arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int get(float arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(float arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(int arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getOrDefault(float arg0, int arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int putIfAbsent(float arg0, int arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.find, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(float arg0, int arg1) {
        // Байткод инструкций: 101
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(float arg0, int arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int replace(float arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfAbsent(float arg0, java.util.function.DoubleToIntFunction arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.find, java.util.function.DoubleToIntFunction.applyAsInt, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfAbsentNullable(float arg0, java.util.function.DoubleFunction arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.find, java.util.function.DoubleFunction.apply, java.lang.Integer.intValue, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfPresent(float arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.find, java.lang.Float.valueOf, java.lang.Integer.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compute(float arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.find, java.lang.Float.valueOf, java.lang.Integer.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int merge(float arg0, int arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.find, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.insert, java.lang.Integer.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.size, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.floats.Float2IntMap$FastEntrySet float2IntEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.size, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.f, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.f, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 109
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.realSize, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap clone() {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [F.clone, [I.clone
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.keys, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.values, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.entries, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 59
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.realSize, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeFloat, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 102
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readFloat, java.io.ObjectInputStream.readInt и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.size, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.f, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.maxFill, it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet float2IntEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.float2IntEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$300(it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$400(it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntOpenCustomHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
