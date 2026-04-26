package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2IntOpenCustomHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Long2IntOpenCustomHashMap extends it.unimi.dsi.fastutil.longs.AbstractLong2IntMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient long[] key;
    protected transient int[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected it.unimi.dsi.fastutil.longs.LongHash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.longs.Long2IntMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSet keys;
    protected transient it.unimi.dsi.fastutil.ints.IntCollection values;

    // ========== МЕТОДЫ ==========

    public Long2IntOpenCustomHashMap(int arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2IntMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.f, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.minN, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2IntOpenCustomHashMap(int arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2IntOpenCustomHashMap(it.unimi.dsi.fastutil.longs.LongHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2IntOpenCustomHashMap(java.util.Map arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2IntOpenCustomHashMap(java.util.Map arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2IntOpenCustomHashMap(it.unimi.dsi.fastutil.longs.Long2IntMap arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntMap.size, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2IntOpenCustomHashMap(it.unimi.dsi.fastutil.longs.Long2IntMap arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2IntOpenCustomHashMap(long[] arg0, int[] arg1, float arg2, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg3) {
        // Байткод инструкций: 52
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2IntOpenCustomHashMap(long[] arg0, int[] arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.f, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.f, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.size, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.minN, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.size, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.ensureCapacity, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.size, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.tryCapacity, it.unimi.dsi.fastutil.longs.AbstractLong2IntMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(long arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, long arg1, int arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int put(long arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.find, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int addToValue(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int addTo(long arg0, int arg1) {
        // Байткод инструкций: 119
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.addToValue, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.mask, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int remove(long arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int get(long arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(int arg0) {
        // Байткод инструкций: 41
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getOrDefault(long arg0, int arg1) {
        // Байткод инструкций: 84
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int putIfAbsent(long arg0, int arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.find, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(long arg0, int arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(long arg0, int arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int replace(long arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfAbsent(long arg0, java.util.function.LongToIntFunction arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.find, java.util.function.LongToIntFunction.applyAsInt, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfAbsentNullable(long arg0, java.util.function.LongFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.find, java.util.function.LongFunction.apply, java.lang.Integer.intValue, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfPresent(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.find, java.lang.Long.valueOf, java.lang.Integer.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compute(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.find, java.lang.Long.valueOf, java.lang.Integer.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int merge(long arg0, int arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.find, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.insert, java.lang.Integer.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.size, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.longs.Long2IntMap$FastEntrySet long2IntEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.size, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.f, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.f, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 112
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap clone() {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [J.clone, [I.clone
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.keys, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.values, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.entries, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 60
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeLong, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 103
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readLong, java.io.ObjectInputStream.readInt и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.size, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.f, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.maxFill, it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2IntEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.long2IntEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$300(it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$400(it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntOpenCustomHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
