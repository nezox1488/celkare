package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/Short2DoubleLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Short2DoubleLinkedOpenHashMap extends it.unimi.dsi.fastutil.shorts.AbstractShort2DoubleSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient short[] key;
    protected transient double[] value;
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
    protected transient it.unimi.dsi.fastutil.shorts.Short2DoubleSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.shorts.ShortSortedSet keys;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleCollection values;

    // ========== МЕТОДЫ ==========

    public Short2DoubleLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShort2DoubleSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.first, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.last, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2DoubleLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2DoubleLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2DoubleLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2DoubleLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2DoubleLinkedOpenHashMap(it.unimi.dsi.fastutil.shorts.Short2DoubleMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleMap.size, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2DoubleLinkedOpenHashMap(it.unimi.dsi.fastutil.shorts.Short2DoubleMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2DoubleLinkedOpenHashMap(short[] arg0, double[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2DoubleLinkedOpenHashMap(short[] arg0, double[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private double removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.shorts.AbstractShort2DoubleSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(short arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, short arg1, double arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double put(short arg0, double arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.find, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double addToValue(int arg0, double arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double addTo(short arg0, double arg1) {
        // Байткод инструкций: 155
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.addToValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double remove(short arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double setValue(int arg0, double arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double removeFirstDouble() {
        // Байткод инструкций: 81
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.first, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.link, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double removeLastDouble() {
        // Байткод инструкций: 83
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.last, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.link, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.first, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.last, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.last, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.first, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getAndMoveToFirst(short arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getAndMoveToLast(short arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double putAndMoveToFirst(short arg0, double arg1) {
        // Байткод инструкций: 160
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double putAndMoveToLast(short arg0, double arg1) {
        // Байткод инструкций: 160
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double get(short arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean containsKey(short arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(double arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double getOrDefault(short arg0, double arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double putIfAbsent(short arg0, double arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.find, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean remove(short arg0, double arg1) {
        // Байткод инструкций: 95
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(short arg0, double arg1, double arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.find, java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double replace(short arg0, double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeIfAbsent(short arg0, java.util.function.IntToDoubleFunction arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.find, java.util.function.IntToDoubleFunction.applyAsDouble, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeIfAbsentNullable(short arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.find, java.util.function.IntFunction.apply, java.lang.Double.doubleValue, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeIfPresent(short arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.find, java.lang.Short.valueOf, java.lang.Double.valueOf, java.util.function.BiFunction.apply
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double compute(short arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.find, java.lang.Short.valueOf, java.lang.Double.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double merge(short arg0, double arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.find, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.insert, java.lang.Double.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.last, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.last, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.first, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.last, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.first, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short firstShortKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short lastShortKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.shorts.Short2DoubleSortedMap tailMap(short arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2DoubleSortedMap headMap(short arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2DoubleSortedMap subMap(short arg0, short arg1) {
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

    public it.unimi.dsi.fastutil.shorts.Short2DoubleSortedMap$FastSortedEntrySet short2DoubleEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 184
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.first, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.link, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [S.clone, [D.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.values, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 57
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.realSize, it.unimi.dsi.fastutil.HashCommon.double2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeShort, java.io.ObjectOutputStream.writeDouble
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 179
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readShort, java.io.ObjectInputStream.readDouble и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet short2DoubleEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.short2DoubleEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet short2DoubleEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.short2DoubleEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static double access$100(it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double access$200(it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2DoubleLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
