package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2LongLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2LongLinkedOpenHashMap extends it.unimi.dsi.fastutil.objects.AbstractObject2LongSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient long[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int first;
    protected transient int last;
    protected transient long[] link;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.objects.Object2LongSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.longs.LongCollection values;

    // ========== МЕТОДЫ ==========

    public Object2LongLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2LongSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2LongLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2LongLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2LongLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2LongLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2LongLinkedOpenHashMap(it.unimi.dsi.fastutil.objects.Object2LongMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongMap.size, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2LongLinkedOpenHashMap(it.unimi.dsi.fastutil.objects.Object2LongMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2LongLinkedOpenHashMap(java.lang.Object[] arg0, long[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2LongLinkedOpenHashMap(java.lang.Object[] arg0, long[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long removeNullEntry() {
        // Байткод инструкций: 50
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractObject2LongSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(java.lang.Object arg0) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, java.lang.Object arg1, long arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long put(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.find, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long addToValue(int arg0, long arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long addTo(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 158
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.addToValue, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long removeLong(java.lang.Object arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.removeNullEntry, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long setValue(int arg0, long arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long removeFirstLong() {
        // Байткод инструкций: 87
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long removeLastLong() {
        // Байткод инструкций: 89
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getAndMoveToFirst(java.lang.Object arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.moveIndexToFirst, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getAndMoveToLast(java.lang.Object arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.moveIndexToLast, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long putAndMoveToFirst(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 163
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.setValue, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long putAndMoveToLast(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 163
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.setValue, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getLong(java.lang.Object arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 41
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getOrDefault(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long putIfAbsent(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.find, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean remove(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 92
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.removeNullEntry, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, long arg1, long arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long replace(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeLongIfAbsent(java.lang.Object arg0, java.util.function.ToLongFunction arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.find, java.util.function.ToLongFunction.applyAsLong, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeLongIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.find, java.lang.Long.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.removeNullEntry
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeLong(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 66
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.find, java.lang.Long.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.removeNullEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long mergeLong(java.lang.Object arg0, long arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.find, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.insert, java.lang.Long.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2LongSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2LongSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2LongSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2LongSortedMap$FastSortedEntrySet object2LongEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 185
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.values, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 65
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.realSize, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.long2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 180
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readLong и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet object2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.object2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.object2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$100(it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$200(it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
