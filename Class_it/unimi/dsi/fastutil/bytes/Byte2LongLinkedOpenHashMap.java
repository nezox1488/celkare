package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/Byte2LongLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Byte2LongLinkedOpenHashMap extends it.unimi.dsi.fastutil.bytes.AbstractByte2LongSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient byte[] key;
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
    protected transient it.unimi.dsi.fastutil.bytes.Byte2LongSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.bytes.ByteSortedSet keys;
    protected transient it.unimi.dsi.fastutil.longs.LongCollection values;

    // ========== МЕТОДЫ ==========

    public Byte2LongLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByte2LongSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2LongLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2LongLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2LongLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2LongLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2LongLinkedOpenHashMap(it.unimi.dsi.fastutil.bytes.Byte2LongMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2LongLinkedOpenHashMap(it.unimi.dsi.fastutil.bytes.Byte2LongMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2LongLinkedOpenHashMap(byte[] arg0, long[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2LongLinkedOpenHashMap(byte[] arg0, long[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.bytes.AbstractByte2LongSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(byte arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, byte arg1, long arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long put(byte arg0, long arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.find, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long addToValue(int arg0, long arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long addTo(byte arg0, long arg1) {
        // Байткод инструкций: 155
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.addToValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long remove(byte arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long setValue(int arg0, long arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long removeFirstLong() {
        // Байткод инструкций: 81
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.link, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long removeLastLong() {
        // Байткод инструкций: 83
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.link, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getAndMoveToFirst(byte arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getAndMoveToLast(byte arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long putAndMoveToFirst(byte arg0, long arg1) {
        // Байткод инструкций: 160
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long putAndMoveToLast(byte arg0, long arg1) {
        // Байткод инструкций: 160
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long get(byte arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean containsKey(byte arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 41
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getOrDefault(byte arg0, long arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long putIfAbsent(byte arg0, long arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.find, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean remove(byte arg0, long arg1) {
        // Байткод инструкций: 89
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(byte arg0, long arg1, long arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long replace(byte arg0, long arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeIfAbsent(byte arg0, java.util.function.IntToLongFunction arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.find, java.util.function.IntToLongFunction.applyAsLong, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeIfAbsentNullable(byte arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.find, java.util.function.IntFunction.apply, java.lang.Long.longValue, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long computeIfPresent(byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.find, java.lang.Byte.valueOf, java.lang.Long.valueOf, java.util.function.BiFunction.apply
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long compute(byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.find, java.lang.Byte.valueOf, java.lang.Long.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long merge(byte arg0, long arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.find, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.insert, java.lang.Long.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.last, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte firstByteKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte lastByteKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2LongSortedMap tailMap(byte arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2LongSortedMap headMap(byte arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2LongSortedMap subMap(byte arg0, byte arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteComparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2LongSortedMap$FastSortedEntrySet byte2LongEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 184
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.first, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.link, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [B.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.values, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 57
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.realSize, it.unimi.dsi.fastutil.HashCommon.long2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeByte, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 179
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readByte, java.io.ObjectInputStream.readLong и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet byte2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.byte2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet byte2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.byte2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$100(it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$200(it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
