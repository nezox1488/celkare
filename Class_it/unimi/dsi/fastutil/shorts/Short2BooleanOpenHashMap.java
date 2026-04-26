package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/Short2BooleanOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Short2BooleanOpenHashMap extends it.unimi.dsi.fastutil.shorts.AbstractShort2BooleanMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient short[] key;
    protected transient boolean[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.shorts.Short2BooleanMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.shorts.ShortSet keys;
    protected transient it.unimi.dsi.fastutil.booleans.BooleanCollection values;

    // ========== МЕТОДЫ ==========

    public Short2BooleanOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShort2BooleanMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.minN, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.mask, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2BooleanOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2BooleanOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2BooleanOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2BooleanOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2BooleanOpenHashMap(it.unimi.dsi.fastutil.shorts.Short2BooleanMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanMap.size, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2BooleanOpenHashMap(it.unimi.dsi.fastutil.shorts.Short2BooleanMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2BooleanOpenHashMap(short[] arg0, boolean[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2BooleanOpenHashMap(short[] arg0, boolean[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.minN, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.shorts.AbstractShort2BooleanMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(short arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, short arg1, boolean arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean put(short arg0, boolean arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.find, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.mask, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean remove(short arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean get(short arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(short arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(boolean arg0) {
        // Байткод инструкций: 39
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getOrDefault(short arg0, boolean arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putIfAbsent(short arg0, boolean arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.find, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(short arg0, boolean arg1) {
        // Байткод инструкций: 86
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(short arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(short arg0, boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeIfAbsent(short arg0, java.util.function.IntPredicate arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.find, java.util.function.IntPredicate.test, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeIfAbsentNullable(short arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.find, java.util.function.IntFunction.apply, java.lang.Boolean.booleanValue, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeIfPresent(short arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.find, java.lang.Short.valueOf, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean compute(short arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.find, java.lang.Short.valueOf, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean merge(short arg0, boolean arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.find, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.insert, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.shorts.Short2BooleanMap$FastEntrySet short2BooleanEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.realSize, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.mask, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [S.clone, [Z.clone
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.keys, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.values, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.entries, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.realSize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeShort, java.io.ObjectOutputStream.writeBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 94
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readShort, java.io.ObjectInputStream.readBoolean и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.maxFill, it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet short2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.short2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$300(it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$400(it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
