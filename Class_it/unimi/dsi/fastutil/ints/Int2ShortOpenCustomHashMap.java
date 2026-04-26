package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/Int2ShortOpenCustomHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Int2ShortOpenCustomHashMap extends it.unimi.dsi.fastutil.ints.AbstractInt2ShortMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient int[] key;
    protected transient short[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected it.unimi.dsi.fastutil.ints.IntHash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.ints.Int2ShortMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.ints.IntSet keys;
    protected transient it.unimi.dsi.fastutil.shorts.ShortCollection values;

    // ========== МЕТОДЫ ==========

    public Int2ShortOpenCustomHashMap(int arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractInt2ShortMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.f, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.minN, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ShortOpenCustomHashMap(int arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ShortOpenCustomHashMap(it.unimi.dsi.fastutil.ints.IntHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ShortOpenCustomHashMap(java.util.Map arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ShortOpenCustomHashMap(java.util.Map arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ShortOpenCustomHashMap(it.unimi.dsi.fastutil.ints.Int2ShortMap arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortMap.size, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ShortOpenCustomHashMap(it.unimi.dsi.fastutil.ints.Int2ShortMap arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ShortOpenCustomHashMap(int[] arg0, short[] arg1, float arg2, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg3) {
        // Байткод инструкций: 52
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ShortOpenCustomHashMap(int[] arg0, short[] arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.IntHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.f, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.f, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private short removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.size, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.minN, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private short removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.size, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.ensureCapacity, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.size, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.tryCapacity, it.unimi.dsi.fastutil.ints.AbstractInt2ShortMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(int arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, int arg1, short arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short put(int arg0, short arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.find, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private short addToValue(int arg0, short arg1) {
        // Байткод инструкций: 15
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short addTo(int arg0, short arg1) {
        // Байткод инструкций: 116
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.addToValue, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.mask, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short remove(int arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short get(int arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(int arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(short arg0) {
        // Байткод инструкций: 39
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short getOrDefault(int arg0, short arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short putIfAbsent(int arg0, short arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.find, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(int arg0, short arg1) {
        // Байткод инструкций: 99
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(int arg0, short arg1, short arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short replace(int arg0, short arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeIfAbsent(int arg0, java.util.function.IntUnaryOperator arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.find, java.util.function.IntUnaryOperator.applyAsInt, it.unimi.dsi.fastutil.SafeMath.safeIntToShort, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeIfAbsentNullable(int arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.find, java.util.function.IntFunction.apply, java.lang.Short.shortValue, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeIfPresent(int arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.find, java.lang.Integer.valueOf, java.lang.Short.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short compute(int arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.find, java.lang.Integer.valueOf, java.lang.Short.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short merge(int arg0, short arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.find, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.insert, java.lang.Short.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.size, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.ints.Int2ShortMap$FastEntrySet int2ShortEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.size, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.f, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.f, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 106
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap clone() {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [I.clone, [S.clone
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.keys, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.values, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.entries, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 58
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeShort
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 101
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readInt, java.io.ObjectInputStream.readShort и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.size, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.f, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.maxFill, it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet int2ShortEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.int2ShortEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static short access$300(it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static short access$400(it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortOpenCustomHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
