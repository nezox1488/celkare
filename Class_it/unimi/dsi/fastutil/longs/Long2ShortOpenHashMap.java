package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2ShortOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Long2ShortOpenHashMap extends it.unimi.dsi.fastutil.longs.AbstractLong2ShortMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient long[] key;
    protected transient short[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.longs.Long2ShortMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSet keys;
    protected transient it.unimi.dsi.fastutil.shorts.ShortCollection values;

    // ========== МЕТОДЫ ==========

    public Long2ShortOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2ShortMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.minN, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.mask, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ShortOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ShortOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ShortOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.<init>, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ShortOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ShortOpenHashMap(it.unimi.dsi.fastutil.longs.Long2ShortMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortMap.size, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.<init>, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ShortOpenHashMap(it.unimi.dsi.fastutil.longs.Long2ShortMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ShortOpenHashMap(long[] arg0, short[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ShortOpenHashMap(long[] arg0, short[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private short removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.minN, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private short removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.longs.AbstractLong2ShortMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(long arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, long arg1, short arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short put(long arg0, short arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.find, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private short addToValue(int arg0, short arg1) {
        // Байткод инструкций: 15
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short addTo(long arg0, short arg1) {
        // Байткод инструкций: 112
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.addToValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.mask, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.mask, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short remove(long arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short get(long arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(short arg0) {
        // Байткод инструкций: 41
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short getOrDefault(long arg0, short arg1) {
        // Байткод инструкций: 76
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short putIfAbsent(long arg0, short arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.find, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(long arg0, short arg1) {
        // Байткод инструкций: 95
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(long arg0, short arg1, short arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short replace(long arg0, short arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeIfAbsent(long arg0, java.util.function.LongToIntFunction arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.find, java.util.function.LongToIntFunction.applyAsInt, it.unimi.dsi.fastutil.SafeMath.safeIntToShort, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeIfAbsentNullable(long arg0, java.util.function.LongFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.find, java.util.function.LongFunction.apply, java.lang.Short.shortValue, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeIfPresent(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.find, java.lang.Long.valueOf, java.lang.Short.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short compute(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 69
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.find, java.lang.Long.valueOf, java.lang.Short.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short merge(long arg0, short arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 59
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.find, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.insert, java.lang.Short.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.longs.Long2ShortMap$FastEntrySet long2ShortEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 110
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.realSize, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.mask, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [J.clone, [S.clone
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.keys, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.values, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.entries, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 58
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.realSize, it.unimi.dsi.fastutil.HashCommon.long2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeLong, java.io.ObjectOutputStream.writeShort
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 99
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readLong, java.io.ObjectInputStream.readShort и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.maxFill, it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2ShortEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.long2ShortEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static short access$300(it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static short access$400(it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
