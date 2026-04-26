package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2DoubleOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Double2DoubleOpenHashMap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2DoubleMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient double[] key;
    protected transient double[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.doubles.Double2DoubleMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSet keys;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleCollection values;

    // ========== МЕТОДЫ ==========

    public Double2DoubleOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2DoubleMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.minN, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2DoubleOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2DoubleOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2DoubleOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2DoubleOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2DoubleOpenHashMap(it.unimi.dsi.fastutil.doubles.Double2DoubleMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleMap.size, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2DoubleOpenHashMap(it.unimi.dsi.fastutil.doubles.Double2DoubleMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2DoubleOpenHashMap(double[] arg0, double[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2DoubleOpenHashMap(double[] arg0, double[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private double removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.minN, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.doubles.AbstractDouble2DoubleMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(double arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, double arg1, double arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double put(double arg0, double arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double addToValue(int arg0, double arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double addTo(double arg0, double arg1) {
        // Байткод инструкций: 119
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.addToValue, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double remove(double arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.removeNullEntry, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double get(double arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(double arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double getOrDefault(double arg0, double arg1) {
        // Байткод инструкций: 84
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double putIfAbsent(double arg0, double arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean remove(double arg0, double arg1) {
        // Байткод инструкций: 112
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.removeNullEntry, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.find, java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double replace(double arg0, double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeIfAbsent(double arg0, java.util.function.DoubleUnaryOperator arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.find, java.util.function.DoubleUnaryOperator.applyAsDouble, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeIfAbsentNullable(double arg0, java.util.function.DoubleFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.find, java.util.function.DoubleFunction.apply, java.lang.Double.doubleValue, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeIfPresent(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.find, java.lang.Double.valueOf, java.util.function.BiFunction.apply, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double compute(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.find, java.lang.Double.valueOf, java.util.function.BiFunction.apply, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double merge(double arg0, double arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 60
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.insert, java.lang.Double.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.doubles.Double2DoubleMap$FastEntrySet double2DoubleEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 114
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.realSize, java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [D.clone
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.keys, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.values, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.entries, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 61
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.realSize, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.HashCommon.double2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeDouble
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 102
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readDouble, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.maxFill, it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.mask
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
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.double2DoubleEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static double access$300(it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double access$400(it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
