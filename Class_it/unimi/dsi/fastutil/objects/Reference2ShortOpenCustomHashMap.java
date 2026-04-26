package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2ShortOpenCustomHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Reference2ShortOpenCustomHashMap extends it.unimi.dsi.fastutil.objects.AbstractReference2ShortMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient short[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected it.unimi.dsi.fastutil.Hash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.objects.Reference2ShortMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceSet keys;
    protected transient it.unimi.dsi.fastutil.shorts.ShortCollection values;

    // ========== МЕТОДЫ ==========

    public Reference2ShortOpenCustomHashMap(int arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReference2ShortMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.minN, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ShortOpenCustomHashMap(int arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ShortOpenCustomHashMap(it.unimi.dsi.fastutil.Hash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ShortOpenCustomHashMap(java.util.Map arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ShortOpenCustomHashMap(java.util.Map arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ShortOpenCustomHashMap(it.unimi.dsi.fastutil.objects.Reference2ShortMap arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortMap.size, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ShortOpenCustomHashMap(it.unimi.dsi.fastutil.objects.Reference2ShortMap arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ShortOpenCustomHashMap(java.lang.Object[] arg0, short[] arg1, float arg2, it.unimi.dsi.fastutil.Hash$Strategy arg3) {
        // Байткод инструкций: 52
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ShortOpenCustomHashMap(java.lang.Object[] arg0, short[] arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.Hash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private short removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.minN, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private short removeNullEntry() {
        // Байткод инструкций: 46
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.ensureCapacity, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractReference2ShortMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(java.lang.Object arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, java.lang.Object arg1, short arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short put(java.lang.Object arg0, short arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.find, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private short addToValue(int arg0, short arg1) {
        // Байткод инструкций: 15
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short addTo(java.lang.Object arg0, short arg1) {
        // Байткод инструкций: 118
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.addToValue, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short removeShort(java.lang.Object arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShort(java.lang.Object arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(short arg0) {
        // Байткод инструкций: 40
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short getOrDefault(java.lang.Object arg0, short arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short putIfAbsent(java.lang.Object arg0, short arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.find, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(java.lang.Object arg0, short arg1) {
        // Байткод инструкций: 101
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, short arg1, short arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short replace(java.lang.Object arg0, short arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeShortIfAbsent(java.lang.Object arg0, java.util.function.ToIntFunction arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.find, java.util.function.ToIntFunction.applyAsInt, it.unimi.dsi.fastutil.SafeMath.safeIntToShort, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeShortIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.find, java.lang.Short.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.Hash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeShort(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.find, java.lang.Short.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.Hash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short mergeShort(java.lang.Object arg0, short arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.find, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.insert, java.lang.Short.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.Reference2ShortMap$FastEntrySet reference2ShortEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 109
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap clone() {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [S.clone
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.keys, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.values, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.entries, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 66
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.Hash$Strategy.hashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeShort
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 102
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readShort и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.maxFill, it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet reference2ShortEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.reference2ShortEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static short access$300(it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static short access$400(it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ShortOpenCustomHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
