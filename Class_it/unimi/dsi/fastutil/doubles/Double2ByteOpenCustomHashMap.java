package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2ByteOpenCustomHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Double2ByteOpenCustomHashMap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2ByteMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient double[] key;
    protected transient byte[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.doubles.Double2ByteMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSet keys;
    protected transient it.unimi.dsi.fastutil.bytes.ByteCollection values;

    // ========== МЕТОДЫ ==========

    public Double2ByteOpenCustomHashMap(int arg0, float arg1, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2ByteMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.minN, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ByteOpenCustomHashMap(int arg0, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ByteOpenCustomHashMap(it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ByteOpenCustomHashMap(java.util.Map arg0, float arg1, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ByteOpenCustomHashMap(java.util.Map arg0, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ByteOpenCustomHashMap(it.unimi.dsi.fastutil.doubles.Double2ByteMap arg0, float arg1, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ByteOpenCustomHashMap(it.unimi.dsi.fastutil.doubles.Double2ByteMap arg0, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ByteOpenCustomHashMap(double[] arg0, byte[] arg1, float arg2, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg3) {
        // Байткод инструкций: 52
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ByteOpenCustomHashMap(double[] arg0, byte[] arg1, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private byte removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.minN, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private byte removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.ensureCapacity, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.tryCapacity, it.unimi.dsi.fastutil.doubles.AbstractDouble2ByteMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(double arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, double arg1, byte arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte put(double arg0, byte arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.find, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private byte addToValue(int arg0, byte arg1) {
        // Байткод инструкций: 15
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte addTo(double arg0, byte arg1) {
        // Байткод инструкций: 122
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.addToValue, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte remove(double arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte get(double arg0) {
        // Байткод инструкций: 89
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(byte arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte getOrDefault(double arg0, byte arg1) {
        // Байткод инструкций: 86
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte putIfAbsent(double arg0, byte arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.find, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(double arg0, byte arg1) {
        // Байткод инструкций: 105
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(double arg0, byte arg1, byte arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte replace(double arg0, byte arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte computeIfAbsent(double arg0, java.util.function.DoubleToIntFunction arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.find, java.util.function.DoubleToIntFunction.applyAsInt, it.unimi.dsi.fastutil.SafeMath.safeIntToByte, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte computeIfAbsentNullable(double arg0, java.util.function.DoubleFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.find, java.util.function.DoubleFunction.apply, java.lang.Byte.byteValue, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte computeIfPresent(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.find, java.lang.Double.valueOf, java.lang.Byte.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte compute(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.find, java.lang.Double.valueOf, java.lang.Byte.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte merge(double arg0, byte arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.find, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.insert, java.lang.Byte.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ByteMap$FastEntrySet double2ByteEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 115
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.realSize, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap clone() {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [D.clone, [B.clone
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.keys, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.values, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.entries, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 61
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.realSize, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeDouble, java.io.ObjectOutputStream.writeByte
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 104
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readDouble, java.io.ObjectInputStream.readByte и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.maxFill, it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2ByteEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.double2ByteEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte access$300(it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static byte access$400(it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteOpenCustomHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
