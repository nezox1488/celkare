package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/Int2BooleanOpenCustomHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Int2BooleanOpenCustomHashMap extends it.unimi.dsi.fastutil.ints.AbstractInt2BooleanMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient int[] key;
    protected transient boolean[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected it.unimi.dsi.fastutil.ints.IntHash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.ints.Int2BooleanMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.ints.IntSet keys;
    protected transient it.unimi.dsi.fastutil.booleans.BooleanCollection values;

    // ========== МЕТОДЫ ==========

    public Int2BooleanOpenCustomHashMap(int arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractInt2BooleanMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.f, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.minN, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2BooleanOpenCustomHashMap(int arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2BooleanOpenCustomHashMap(it.unimi.dsi.fastutil.ints.IntHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2BooleanOpenCustomHashMap(java.util.Map arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2BooleanOpenCustomHashMap(java.util.Map arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2BooleanOpenCustomHashMap(it.unimi.dsi.fastutil.ints.Int2BooleanMap arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanMap.size, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2BooleanOpenCustomHashMap(it.unimi.dsi.fastutil.ints.Int2BooleanMap arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2BooleanOpenCustomHashMap(int[] arg0, boolean[] arg1, float arg2, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg3) {
        // Байткод инструкций: 52
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2BooleanOpenCustomHashMap(int[] arg0, boolean[] arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.IntHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.f, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.f, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.size, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.minN, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.size, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.ensureCapacity, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.size, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.tryCapacity, it.unimi.dsi.fastutil.ints.AbstractInt2BooleanMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(int arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean put(int arg0, boolean arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.find, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.mask, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean remove(int arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean get(int arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(int arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(boolean arg0) {
        // Байткод инструкций: 39
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getOrDefault(int arg0, boolean arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putIfAbsent(int arg0, boolean arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.find, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(int arg0, boolean arg1) {
        // Байткод инструкций: 99
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(int arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(int arg0, boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeIfAbsent(int arg0, java.util.function.IntPredicate arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.find, java.util.function.IntPredicate.test, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeIfAbsentNullable(int arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.find, java.util.function.IntFunction.apply, java.lang.Boolean.booleanValue, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeIfPresent(int arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.find, java.lang.Integer.valueOf, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean compute(int arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.find, java.lang.Integer.valueOf, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean merge(int arg0, boolean arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.find, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.insert, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.size, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.ints.Int2BooleanMap$FastEntrySet int2BooleanEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.size, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.f, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.f, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 106
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap clone() {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [I.clone, [Z.clone
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.keys, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.values, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.entries, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 70
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 101
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readInt, java.io.ObjectInputStream.readBoolean и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.size, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.f, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.maxFill, it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet int2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.int2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$300(it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$400(it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2BooleanOpenCustomHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
