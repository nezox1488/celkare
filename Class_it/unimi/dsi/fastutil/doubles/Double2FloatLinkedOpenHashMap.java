package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2FloatLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Double2FloatLinkedOpenHashMap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2FloatSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient double[] key;
    protected transient float[] value;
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
    protected transient it.unimi.dsi.fastutil.doubles.Double2FloatSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSortedSet keys;
    protected transient it.unimi.dsi.fastutil.floats.FloatCollection values;

    // ========== МЕТОДЫ ==========

    public Double2FloatLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2FloatSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2FloatLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2FloatLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2FloatLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2FloatLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2FloatLinkedOpenHashMap(it.unimi.dsi.fastutil.doubles.Double2FloatMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatMap.size, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2FloatLinkedOpenHashMap(it.unimi.dsi.fastutil.doubles.Double2FloatMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2FloatLinkedOpenHashMap(double[] arg0, float[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2FloatLinkedOpenHashMap(double[] arg0, float[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private float removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.doubles.AbstractDouble2FloatSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(double arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, double arg1, float arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float put(double arg0, float arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float addToValue(int arg0, float arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float addTo(double arg0, float arg1) {
        // Байткод инструкций: 172
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.addToValue, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float remove(double arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.removeNullEntry, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float setValue(int arg0, float arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float removeFirstFloat() {
        // Байткод инструкций: 81
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.link, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float removeLastFloat() {
        // Байткод инструкций: 83
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.link, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAndMoveToFirst(double arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.moveIndexToFirst, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getAndMoveToLast(double arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.moveIndexToLast, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float putAndMoveToFirst(double arg0, float arg1) {
        // Байткод инструкций: 177
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.setValue, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float putAndMoveToLast(double arg0, float arg1) {
        // Байткод инструкций: 177
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.setValue, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float get(double arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(float arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.Float.floatToIntBits, java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float getOrDefault(double arg0, float arg1) {
        // Байткод инструкций: 84
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float putIfAbsent(double arg0, float arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean remove(double arg0, float arg1) {
        // Байткод инструкций: 109
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.removeNullEntry, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(double arg0, float arg1, float arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.find, java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float replace(double arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfAbsent(double arg0, java.util.function.DoubleUnaryOperator arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.find, java.util.function.DoubleUnaryOperator.applyAsDouble, it.unimi.dsi.fastutil.SafeMath.safeDoubleToFloat, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfAbsentNullable(double arg0, java.util.function.DoubleFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.find, java.util.function.DoubleFunction.apply, java.lang.Float.floatValue, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeIfPresent(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.find, java.lang.Double.valueOf, java.lang.Float.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float compute(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.find, java.lang.Double.valueOf, java.lang.Float.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float merge(double arg0, float arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 60
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.insert, java.lang.Float.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double firstDoubleKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double lastDoubleKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public it.unimi.dsi.fastutil.doubles.Double2FloatSortedMap tailMap(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2FloatSortedMap headMap(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2FloatSortedMap subMap(double arg0, double arg1) {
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

    public it.unimi.dsi.fastutil.doubles.Double2FloatSortedMap$FastSortedEntrySet double2FloatEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 192
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.link, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [D.clone, [F.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.values, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 61
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.realSize, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.HashCommon.double2int, it.unimi.dsi.fastutil.HashCommon.float2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeDouble, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 187
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readDouble, java.io.ObjectInputStream.readFloat и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet double2FloatEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.double2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2FloatEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.double2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static float access$100(it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    static float access$200(it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
