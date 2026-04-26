package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/Short2IntLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Short2IntLinkedOpenHashMap extends it.unimi.dsi.fastutil.shorts.AbstractShort2IntSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient short[] key;
    protected transient int[] value;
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
    protected transient it.unimi.dsi.fastutil.shorts.Short2IntSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.shorts.ShortSortedSet keys;
    protected transient it.unimi.dsi.fastutil.ints.IntCollection values;

    // ========== МЕТОДЫ ==========

    public Short2IntLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShort2IntSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.first, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.last, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2IntLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2IntLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2IntLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2IntLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2IntLinkedOpenHashMap(it.unimi.dsi.fastutil.shorts.Short2IntMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntMap.size, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2IntLinkedOpenHashMap(it.unimi.dsi.fastutil.shorts.Short2IntMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2IntLinkedOpenHashMap(short[] arg0, int[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2IntLinkedOpenHashMap(short[] arg0, int[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.shorts.AbstractShort2IntSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(short arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, short arg1, int arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int put(short arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.find, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int addToValue(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int addTo(short arg0, int arg1) {
        // Байткод инструкций: 155
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.addToValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int remove(short arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int setValue(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int removeFirstInt() {
        // Байткод инструкций: 81
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.first, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.link, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int removeLastInt() {
        // Байткод инструкций: 83
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.last, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.link, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.first, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.last, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.last, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.first, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getAndMoveToFirst(short arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getAndMoveToLast(short arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int putAndMoveToFirst(short arg0, int arg1) {
        // Байткод инструкций: 160
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int putAndMoveToLast(short arg0, int arg1) {
        // Байткод инструкций: 160
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int get(short arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(short arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(int arg0) {
        // Байткод инструкций: 39
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getOrDefault(short arg0, int arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int putIfAbsent(short arg0, int arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.find, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(short arg0, int arg1) {
        // Байткод инструкций: 86
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(short arg0, int arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int replace(short arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfAbsent(short arg0, java.util.function.IntUnaryOperator arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.find, java.util.function.IntUnaryOperator.applyAsInt, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfAbsentNullable(short arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.find, java.util.function.IntFunction.apply, java.lang.Integer.intValue, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfPresent(short arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.find, java.lang.Short.valueOf, java.lang.Integer.valueOf, java.util.function.BiFunction.apply
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compute(short arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.find, java.lang.Short.valueOf, java.lang.Integer.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int merge(short arg0, int arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.find, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.insert, java.lang.Integer.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.last, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.last, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.first, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.last, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.first, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short firstShortKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short lastShortKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.shorts.Short2IntSortedMap tailMap(short arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2IntSortedMap headMap(short arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2IntSortedMap subMap(short arg0, short arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortComparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2IntSortedMap$FastSortedEntrySet short2IntEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 184
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.first, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.link, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [S.clone, [I.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.values, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 55
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.realSize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeShort, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 179
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readShort, java.io.ObjectInputStream.readInt и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet short2IntEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.short2IntEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet short2IntEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.short2IntEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$100(it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$200(it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2IntLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
