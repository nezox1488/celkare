package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/Byte2LongOpenCustomHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Byte2LongOpenCustomHashMap extends it.unimi.dsi.fastutil.bytes.AbstractByte2LongMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient byte[] key;
    protected transient long[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected it.unimi.dsi.fastutil.bytes.ByteHash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.bytes.Byte2LongMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.bytes.ByteSet keys;
    protected transient it.unimi.dsi.fastutil.longs.LongCollection values;

    // ========== МЕТОДЫ ==========

    public Byte2LongOpenCustomHashMap(int arg0, float arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByte2LongMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.minN, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2LongOpenCustomHashMap(int arg0, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2LongOpenCustomHashMap(it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2LongOpenCustomHashMap(java.util.Map arg0, float arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2LongOpenCustomHashMap(java.util.Map arg0, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2LongOpenCustomHashMap(it.unimi.dsi.fastutil.bytes.Byte2LongMap arg0, float arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2LongOpenCustomHashMap(it.unimi.dsi.fastutil.bytes.Byte2LongMap arg0, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2LongOpenCustomHashMap(byte[] arg0, long[] arg1, float arg2, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg3) {
        // Байткод инструкций: 52
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2LongOpenCustomHashMap(byte[] arg0, long[] arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.ByteHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.minN, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.ensureCapacity, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.tryCapacity, it.unimi.dsi.fastutil.bytes.AbstractByte2LongMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(byte arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, byte arg1, long arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long put(byte arg0, long arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.find, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long addToValue(int arg0, long arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long addTo(byte arg0, long arg1) {
        // Байткод инструкций: 115
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.addToValue, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.mask, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long remove(byte arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long get(byte arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean containsKey(byte arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 41
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getOrDefault(byte arg0, long arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long putIfAbsent(byte arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.find, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean remove(byte arg0, long arg1) {
        // Байткод инструкций: 102
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(byte arg0, long arg1, long arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long replace(byte arg0, long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeIfAbsent(byte arg0, java.util.function.IntToLongFunction arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.find, java.util.function.IntToLongFunction.applyAsLong, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeIfAbsentNullable(byte arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.find, java.util.function.IntFunction.apply, java.lang.Long.longValue, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeIfPresent(byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.find, java.lang.Byte.valueOf, java.lang.Long.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long compute(byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.find, java.lang.Byte.valueOf, java.lang.Long.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long merge(byte arg0, long arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.find, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.insert, java.lang.Long.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2LongMap$FastEntrySet byte2LongEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 106
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap clone() {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [B.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.keys, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.values, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.entries, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 60
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.long2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeByte, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 101
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readByte, java.io.ObjectInputStream.readLong и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.maxFill, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet byte2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.byte2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$300(it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$400(it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
