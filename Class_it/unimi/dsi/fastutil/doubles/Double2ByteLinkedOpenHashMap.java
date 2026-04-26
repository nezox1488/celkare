package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2ByteLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Double2ByteLinkedOpenHashMap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2ByteSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient double[] key;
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
    protected transient it.unimi.dsi.fastutil.doubles.Double2ByteSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSortedSet keys;
    protected transient it.unimi.dsi.fastutil.bytes.ByteCollection values;

    // ========== МЕТОДЫ ==========

    public Double2ByteLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2ByteSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ByteLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ByteLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ByteLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ByteLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ByteLinkedOpenHashMap(it.unimi.dsi.fastutil.doubles.Double2ByteMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ByteLinkedOpenHashMap(it.unimi.dsi.fastutil.doubles.Double2ByteMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ByteLinkedOpenHashMap(double[] arg0, byte[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ByteLinkedOpenHashMap(double[] arg0, byte[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private byte removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private byte removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.doubles.AbstractDouble2ByteSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(double arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, double arg1, byte arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte put(double arg0, byte arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private byte addToValue(int arg0, byte arg1) {
        // Байткод инструкций: 15
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte addTo(double arg0, byte arg1) {
        // Байткод инструкций: 173
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.addToValue, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte remove(double arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.removeNullEntry, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private byte setValue(int arg0, byte arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte removeFirstByte() {
        // Байткод инструкций: 81
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.link, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte removeLastByte() {
        // Байткод инструкций: 83
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.link, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte getAndMoveToFirst(double arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.moveIndexToFirst, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte getAndMoveToLast(double arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.moveIndexToLast, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte putAndMoveToFirst(double arg0, byte arg1) {
        // Байткод инструкций: 177
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.setValue, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte putAndMoveToLast(double arg0, byte arg1) {
        // Байткод инструкций: 177
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.setValue, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte get(double arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(byte arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte getOrDefault(double arg0, byte arg1) {
        // Байткод инструкций: 84
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte putIfAbsent(double arg0, byte arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(double arg0, byte arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.removeNullEntry, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(double arg0, byte arg1, byte arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte replace(double arg0, byte arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte computeIfAbsent(double arg0, java.util.function.DoubleToIntFunction arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.find, java.util.function.DoubleToIntFunction.applyAsInt, it.unimi.dsi.fastutil.SafeMath.safeIntToByte, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte computeIfAbsentNullable(double arg0, java.util.function.DoubleFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.find, java.util.function.DoubleFunction.apply, java.lang.Byte.byteValue, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte computeIfPresent(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.find, java.lang.Double.valueOf, java.lang.Byte.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte compute(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.find, java.lang.Double.valueOf, java.lang.Byte.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte merge(double arg0, byte arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 60
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.insert, java.lang.Byte.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double firstDoubleKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double lastDoubleKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ByteSortedMap tailMap(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ByteSortedMap headMap(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ByteSortedMap subMap(double arg0, double arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleComparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ByteSortedMap$FastSortedEntrySet double2ByteEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 192
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.link, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [D.clone, [B.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.values, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 59
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.realSize, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.HashCommon.double2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeDouble, java.io.ObjectOutputStream.writeByte
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 187
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readDouble, java.io.ObjectInputStream.readByte и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet double2ByteEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.double2ByteEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2ByteEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.double2ByteEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte access$100(it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static byte access$200(it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
