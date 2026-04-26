package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2DoubleOpenCustomHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Double2DoubleOpenCustomHashMap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2DoubleMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient double[] key;
    protected transient double[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.doubles.Double2DoubleMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSet keys;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleCollection values;

    // ========== МЕТОДЫ ==========

    public Double2DoubleOpenCustomHashMap(int arg0, float arg1, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2DoubleMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.f, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.minN, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2DoubleOpenCustomHashMap(int arg0, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2DoubleOpenCustomHashMap(it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2DoubleOpenCustomHashMap(java.util.Map arg0, float arg1, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2DoubleOpenCustomHashMap(java.util.Map arg0, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2DoubleOpenCustomHashMap(it.unimi.dsi.fastutil.doubles.Double2DoubleMap arg0, float arg1, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleMap.size, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2DoubleOpenCustomHashMap(it.unimi.dsi.fastutil.doubles.Double2DoubleMap arg0, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2DoubleOpenCustomHashMap(double[] arg0, double[] arg1, float arg2, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg3) {
        // Байткод инструкций: 52
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2DoubleOpenCustomHashMap(double[] arg0, double[] arg1, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.f, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.f, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private double removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.size, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.minN, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.size, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.ensureCapacity, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.size, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.tryCapacity, it.unimi.dsi.fastutil.doubles.AbstractDouble2DoubleMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(double arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, double arg1, double arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double put(double arg0, double arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.find, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double addToValue(int arg0, double arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double addTo(double arg0, double arg1) {
        // Байткод инструкций: 121
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.addToValue, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double remove(double arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double get(double arg0) {
        // Байткод инструкций: 89
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(double arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double getOrDefault(double arg0, double arg1) {
        // Байткод инструкций: 86
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double putIfAbsent(double arg0, double arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.find, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean remove(double arg0, double arg1) {
        // Байткод инструкций: 114
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.find, java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double replace(double arg0, double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeIfAbsent(double arg0, java.util.function.DoubleUnaryOperator arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.find, java.util.function.DoubleUnaryOperator.applyAsDouble, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeIfAbsentNullable(double arg0, java.util.function.DoubleFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.find, java.util.function.DoubleFunction.apply, java.lang.Double.doubleValue, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeIfPresent(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.find, java.lang.Double.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double compute(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.find, java.lang.Double.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double merge(double arg0, double arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.find, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.insert, java.lang.Double.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.size, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.doubles.Double2DoubleMap$FastEntrySet double2DoubleEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.size, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.f, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.f, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 115
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.realSize, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap clone() {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [D.clone
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.keys, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.values, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.entries, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 63
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.realSize, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.double2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeDouble
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 104
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readDouble, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.size, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.f, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.maxFill, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2DoubleEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.double2DoubleEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static double access$300(it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double access$400(it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenCustomHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
