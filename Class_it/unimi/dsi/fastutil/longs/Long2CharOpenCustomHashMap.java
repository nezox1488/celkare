package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2CharOpenCustomHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Long2CharOpenCustomHashMap extends it.unimi.dsi.fastutil.longs.AbstractLong2CharMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient long[] key;
    protected transient char[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected it.unimi.dsi.fastutil.longs.LongHash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.longs.Long2CharMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSet keys;
    protected transient it.unimi.dsi.fastutil.chars.CharCollection values;

    // ========== МЕТОДЫ ==========

    public Long2CharOpenCustomHashMap(int arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2CharMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.f, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.minN, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2CharOpenCustomHashMap(int arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2CharOpenCustomHashMap(it.unimi.dsi.fastutil.longs.LongHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2CharOpenCustomHashMap(java.util.Map arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2CharOpenCustomHashMap(java.util.Map arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2CharOpenCustomHashMap(it.unimi.dsi.fastutil.longs.Long2CharMap arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharMap.size, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2CharOpenCustomHashMap(it.unimi.dsi.fastutil.longs.Long2CharMap arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2CharOpenCustomHashMap(long[] arg0, char[] arg1, float arg2, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg3) {
        // Байткод инструкций: 52
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2CharOpenCustomHashMap(long[] arg0, char[] arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.f, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.f, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private char removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.size, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.minN, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private char removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.size, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.ensureCapacity, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.size, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.tryCapacity, it.unimi.dsi.fastutil.longs.AbstractLong2CharMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(long arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, long arg1, char arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char put(long arg0, char arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.find, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.mask, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char remove(long arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char get(long arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(char arg0) {
        // Байткод инструкций: 41
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char getOrDefault(long arg0, char arg1) {
        // Байткод инструкций: 84
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char putIfAbsent(long arg0, char arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.find, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean remove(long arg0, char arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(long arg0, char arg1, char arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char replace(long arg0, char arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeIfAbsent(long arg0, java.util.function.LongToIntFunction arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.find, java.util.function.LongToIntFunction.applyAsInt, it.unimi.dsi.fastutil.SafeMath.safeIntToChar, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeIfAbsentNullable(long arg0, java.util.function.LongFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.find, java.util.function.LongFunction.apply, java.lang.Character.charValue, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeIfPresent(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.find, java.lang.Long.valueOf, java.lang.Character.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char compute(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.find, java.lang.Long.valueOf, java.lang.Character.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char merge(long arg0, char arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.find, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.insert, java.lang.Character.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.size, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.longs.Long2CharMap$FastEntrySet long2CharEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.size, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.f, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.f, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 112
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap clone() {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [J.clone, [C.clone
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.keys, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.values, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.entries, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 60
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeLong, java.io.ObjectOutputStream.writeChar
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.value, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 103
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readLong, java.io.ObjectInputStream.readChar и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.size, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.f, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.maxFill, it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2CharEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.long2CharEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static char access$300(it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    static char access$400(it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharOpenCustomHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

}
