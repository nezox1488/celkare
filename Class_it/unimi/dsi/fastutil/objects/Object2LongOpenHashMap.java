package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2LongOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2LongOpenHashMap extends it.unimi.dsi.fastutil.objects.AbstractObject2LongMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient long[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.objects.Object2LongMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSet keys;
    protected transient it.unimi.dsi.fastutil.longs.LongCollection values;

    // ========== МЕТОДЫ ==========

    public Object2LongOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2LongMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.minN, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2LongOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2LongOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2LongOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2LongOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2LongOpenHashMap(it.unimi.dsi.fastutil.objects.Object2LongMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongMap.size, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2LongOpenHashMap(it.unimi.dsi.fastutil.objects.Object2LongMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2LongOpenHashMap(java.lang.Object[] arg0, long[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2LongOpenHashMap(java.lang.Object[] arg0, long[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.minN, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long removeNullEntry() {
        // Байткод инструкций: 46
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractObject2LongMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(java.lang.Object arg0) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, java.lang.Object arg1, long arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long put(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.find, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long addToValue(int arg0, long arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long addTo(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 105
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.addToValue, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long removeLong(java.lang.Object arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.removeNullEntry, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getLong(java.lang.Object arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 41
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getOrDefault(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long putIfAbsent(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.find, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean remove(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 92
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.removeNullEntry, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, long arg1, long arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long replace(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeLongIfAbsent(java.lang.Object arg0, java.util.function.ToLongFunction arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.find, java.util.function.ToLongFunction.applyAsLong, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeLongIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.find, java.lang.Long.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.removeNullEntry
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeLong(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 66
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.find, java.lang.Long.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.removeNullEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long mergeLong(java.lang.Object arg0, long arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.find, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.insert, java.lang.Long.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.Object2LongMap$FastEntrySet object2LongEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 104
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.realSize, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.keys, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.values, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.entries, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 65
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.realSize, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.long2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 95
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readLong и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.maxFill, it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.object2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$300(it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$400(it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
