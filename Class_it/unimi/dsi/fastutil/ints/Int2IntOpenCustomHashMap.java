package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/Int2IntOpenCustomHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Int2IntOpenCustomHashMap extends it.unimi.dsi.fastutil.ints.AbstractInt2IntMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient int[] key;
    protected transient int[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected it.unimi.dsi.fastutil.ints.IntHash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.ints.Int2IntMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.ints.IntSet keys;
    protected transient it.unimi.dsi.fastutil.ints.IntCollection values;

    // ========== МЕТОДЫ ==========

    public Int2IntOpenCustomHashMap(int arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractInt2IntMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.f, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.minN, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2IntOpenCustomHashMap(int arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2IntOpenCustomHashMap(it.unimi.dsi.fastutil.ints.IntHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2IntOpenCustomHashMap(java.util.Map arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2IntOpenCustomHashMap(java.util.Map arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2IntOpenCustomHashMap(it.unimi.dsi.fastutil.ints.Int2IntMap arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntMap.size, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2IntOpenCustomHashMap(it.unimi.dsi.fastutil.ints.Int2IntMap arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2IntOpenCustomHashMap(int[] arg0, int[] arg1, float arg2, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg3) {
        // Байткод инструкций: 52
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2IntOpenCustomHashMap(int[] arg0, int[] arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.IntHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.f, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.f, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.size, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.minN, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.size, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.ensureCapacity, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.size, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.tryCapacity, it.unimi.dsi.fastutil.ints.AbstractInt2IntMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(int arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int put(int arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.find, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int addToValue(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int addTo(int arg0, int arg1) {
        // Байткод инструкций: 115
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.addToValue, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.mask, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int remove(int arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int get(int arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(int arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(int arg0) {
        // Байткод инструкций: 39
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getOrDefault(int arg0, int arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int putIfAbsent(int arg0, int arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.find, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(int arg0, int arg1) {
        // Байткод инструкций: 99
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int replace(int arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfAbsent(int arg0, java.util.function.IntUnaryOperator arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.find, java.util.function.IntUnaryOperator.applyAsInt, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfAbsentNullable(int arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.find, java.util.function.IntFunction.apply, java.lang.Integer.intValue, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfPresent(int arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.find, java.lang.Integer.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compute(int arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.find, java.lang.Integer.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int merge(int arg0, int arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.find, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.insert, java.lang.Integer.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.size, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.ints.Int2IntMap$FastEntrySet int2IntEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.size, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.f, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.f, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 106
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap clone() {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [I.clone
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.keys, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.values, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.entries, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 58
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 101
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readInt, it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.size, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.f, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.maxFill, it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet int2IntEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.int2IntEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$300(it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$400(it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenCustomHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
