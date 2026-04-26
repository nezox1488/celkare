package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/Short2IntOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Short2IntOpenHashMap extends it.unimi.dsi.fastutil.shorts.AbstractShort2IntMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient short[] key;
    protected transient int[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.shorts.Short2IntMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.shorts.ShortSet keys;
    protected transient it.unimi.dsi.fastutil.ints.IntCollection values;

    // ========== МЕТОДЫ ==========

    public Short2IntOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShort2IntMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.minN, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.mask, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2IntOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2IntOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2IntOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.<init>, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2IntOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2IntOpenHashMap(it.unimi.dsi.fastutil.shorts.Short2IntMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntMap.size, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.<init>, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2IntOpenHashMap(it.unimi.dsi.fastutil.shorts.Short2IntMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2IntOpenHashMap(short[] arg0, int[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2IntOpenHashMap(short[] arg0, int[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.minN, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.shorts.AbstractShort2IntMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(short arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, short arg1, int arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int put(short arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.find, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int addToValue(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int addTo(short arg0, int arg1) {
        // Байткод инструкций: 102
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.addToValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.mask, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.mask, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int remove(short arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int get(short arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(short arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(int arg0) {
        // Байткод инструкций: 39
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getOrDefault(short arg0, int arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int putIfAbsent(short arg0, int arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.find, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(short arg0, int arg1) {
        // Байткод инструкций: 86
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(short arg0, int arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int replace(short arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfAbsent(short arg0, java.util.function.IntUnaryOperator arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.find, java.util.function.IntUnaryOperator.applyAsInt, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfAbsentNullable(short arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.find, java.util.function.IntFunction.apply, java.lang.Integer.intValue, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfPresent(short arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.find, java.lang.Short.valueOf, java.lang.Integer.valueOf, java.util.function.BiFunction.apply
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compute(short arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.find, java.lang.Short.valueOf, java.lang.Integer.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int merge(short arg0, int arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.find, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.insert, java.lang.Integer.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.shorts.Short2IntMap$FastEntrySet short2IntEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.realSize, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.mask, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [S.clone, [I.clone
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.keys, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.values, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.entries, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 55
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.realSize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeShort, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 94
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readShort, java.io.ObjectInputStream.readInt и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.maxFill, it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet short2IntEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.short2IntEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$300(it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$400(it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
