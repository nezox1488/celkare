package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2IntOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Double2IntOpenHashMap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2IntMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient double[] key;
    protected transient int[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.doubles.Double2IntMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSet keys;
    protected transient it.unimi.dsi.fastutil.ints.IntCollection values;

    // ========== МЕТОДЫ ==========

    public Double2IntOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2IntMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.minN, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2IntOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2IntOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2IntOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2IntOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2IntOpenHashMap(it.unimi.dsi.fastutil.doubles.Double2IntMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntMap.size, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2IntOpenHashMap(it.unimi.dsi.fastutil.doubles.Double2IntMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2IntOpenHashMap(double[] arg0, int[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2IntOpenHashMap(double[] arg0, int[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.minN, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.doubles.AbstractDouble2IntMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(double arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, double arg1, int arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int put(double arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int addToValue(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int addTo(double arg0, int arg1) {
        // Байткод инструкций: 119
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.addToValue, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int remove(double arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.removeNullEntry, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int get(double arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getOrDefault(double arg0, int arg1) {
        // Байткод инструкций: 84
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int putIfAbsent(double arg0, int arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(double arg0, int arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.removeNullEntry, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(double arg0, int arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int replace(double arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfAbsent(double arg0, java.util.function.DoubleToIntFunction arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.find, java.util.function.DoubleToIntFunction.applyAsInt, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfAbsentNullable(double arg0, java.util.function.DoubleFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.find, java.util.function.DoubleFunction.apply, java.lang.Integer.intValue, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfPresent(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.find, java.lang.Double.valueOf, java.lang.Integer.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compute(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.find, java.lang.Double.valueOf, java.lang.Integer.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int merge(double arg0, int arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 60
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.insert, java.lang.Integer.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.doubles.Double2IntMap$FastEntrySet double2IntEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 114
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.realSize, java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [D.clone, [I.clone
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.keys, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.values, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.entries, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 59
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.realSize, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.HashCommon.double2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeDouble, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 102
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readDouble, java.io.ObjectInputStream.readInt и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.maxFill, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2IntEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.double2IntEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$300(it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$400(it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
