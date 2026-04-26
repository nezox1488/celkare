package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2ByteLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Long2ByteLinkedOpenHashMap extends it.unimi.dsi.fastutil.longs.AbstractLong2ByteSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient long[] key;
    protected transient byte[] value;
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
    protected transient it.unimi.dsi.fastutil.longs.Long2ByteSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSortedSet keys;
    protected transient it.unimi.dsi.fastutil.bytes.ByteCollection values;

    // ========== МЕТОДЫ ==========

    public Long2ByteLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2ByteSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.first, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.last, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ByteLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ByteLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ByteLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ByteLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ByteLinkedOpenHashMap(it.unimi.dsi.fastutil.longs.Long2ByteMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteMap.size, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ByteLinkedOpenHashMap(it.unimi.dsi.fastutil.longs.Long2ByteMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ByteLinkedOpenHashMap(long[] arg0, byte[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ByteLinkedOpenHashMap(long[] arg0, byte[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private byte removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private byte removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.longs.AbstractLong2ByteSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(long arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, long arg1, byte arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte put(long arg0, byte arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.find, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private byte addToValue(int arg0, byte arg1) {
        // Байткод инструкций: 15
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte addTo(long arg0, byte arg1) {
        // Байткод инструкций: 165
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.addToValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte remove(long arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private byte setValue(int arg0, byte arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte removeFirstByte() {
        // Байткод инструкций: 81
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.first, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.link, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte removeLastByte() {
        // Байткод инструкций: 83
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.last, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.link, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.first, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.last, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.last, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.first, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte getAndMoveToFirst(long arg0) {
        // Байткод инструкций: 88
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte getAndMoveToLast(long arg0) {
        // Байткод инструкций: 88
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte putAndMoveToFirst(long arg0, byte arg1) {
        // Байткод инструкций: 169
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte putAndMoveToLast(long arg0, byte arg1) {
        // Байткод инструкций: 169
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte get(long arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(byte arg0) {
        // Байткод инструкций: 41
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte getOrDefault(long arg0, byte arg1) {
        // Байткод инструкций: 76
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte putIfAbsent(long arg0, byte arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.find, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(long arg0, byte arg1) {
        // Байткод инструкций: 95
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(long arg0, byte arg1, byte arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte replace(long arg0, byte arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte computeIfAbsent(long arg0, java.util.function.LongToIntFunction arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.find, java.util.function.LongToIntFunction.applyAsInt, it.unimi.dsi.fastutil.SafeMath.safeIntToByte, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte computeIfAbsentNullable(long arg0, java.util.function.LongFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.find, java.util.function.LongFunction.apply, java.lang.Byte.byteValue, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte computeIfPresent(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.find, java.lang.Long.valueOf, java.lang.Byte.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte compute(long arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 69
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.find, java.lang.Long.valueOf, java.lang.Byte.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte merge(long arg0, byte arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 59
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.find, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.insert, java.lang.Byte.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.last, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.last, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.first, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.last, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.first, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long firstLongKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastLongKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.longs.Long2ByteSortedMap tailMap(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2ByteSortedMap headMap(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2ByteSortedMap subMap(long arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongComparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2ByteSortedMap$FastSortedEntrySet long2ByteEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 189
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.first, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.link, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [J.clone, [B.clone
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.values, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 58
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.realSize, it.unimi.dsi.fastutil.HashCommon.long2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeLong, java.io.ObjectOutputStream.writeByte
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 184
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readLong, java.io.ObjectInputStream.readByte и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.f, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet long2ByteEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.long2ByteEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2ByteEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.long2ByteEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte access$100(it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static byte access$200(it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
