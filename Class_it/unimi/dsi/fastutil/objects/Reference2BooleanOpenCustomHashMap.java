package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2BooleanOpenCustomHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Reference2BooleanOpenCustomHashMap extends it.unimi.dsi.fastutil.objects.AbstractReference2BooleanMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient boolean[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected it.unimi.dsi.fastutil.Hash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.objects.Reference2BooleanMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceSet keys;
    protected transient it.unimi.dsi.fastutil.booleans.BooleanCollection values;

    // ========== МЕТОДЫ ==========

    public Reference2BooleanOpenCustomHashMap(int arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReference2BooleanMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.minN, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2BooleanOpenCustomHashMap(int arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2BooleanOpenCustomHashMap(it.unimi.dsi.fastutil.Hash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2BooleanOpenCustomHashMap(java.util.Map arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2BooleanOpenCustomHashMap(java.util.Map arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2BooleanOpenCustomHashMap(it.unimi.dsi.fastutil.objects.Reference2BooleanMap arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2BooleanOpenCustomHashMap(it.unimi.dsi.fastutil.objects.Reference2BooleanMap arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2BooleanOpenCustomHashMap(java.lang.Object[] arg0, boolean[] arg1, float arg2, it.unimi.dsi.fastutil.Hash$Strategy arg3) {
        // Байткод инструкций: 52
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2BooleanOpenCustomHashMap(java.lang.Object[] arg0, boolean[] arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.Hash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.minN, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 46
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.ensureCapacity, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractReference2BooleanMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(java.lang.Object arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, java.lang.Object arg1, boolean arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean put(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.find, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean removeBoolean(java.lang.Object arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getBoolean(java.lang.Object arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(boolean arg0) {
        // Байткод инструкций: 40
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getOrDefault(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putIfAbsent(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.find, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 101
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeBooleanIfAbsent(java.lang.Object arg0, java.util.function.Predicate arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.find, java.util.function.Predicate.test, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeBooleanIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.find, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.Hash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeBoolean(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.find, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.Hash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean mergeBoolean(java.lang.Object arg0, boolean arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.find, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.insert, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.Reference2BooleanMap$FastEntrySet reference2BooleanEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 109
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap clone() {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [Z.clone
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.keys, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.values, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.entries, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 78
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.Hash$Strategy.hashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 102
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readBoolean и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.maxFill, it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet reference2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.reference2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$300(it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$400(it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanOpenCustomHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
