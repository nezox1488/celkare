package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/Float2DoubleLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Float2DoubleLinkedOpenHashMap extends it.unimi.dsi.fastutil.floats.AbstractFloat2DoubleSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient float[] key;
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
    protected transient it.unimi.dsi.fastutil.floats.Float2DoubleSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.floats.FloatSortedSet keys;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleCollection values;

    // ========== МЕТОДЫ ==========

    public Float2DoubleLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloat2DoubleSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2DoubleLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2DoubleLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2DoubleLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2DoubleLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2DoubleLinkedOpenHashMap(it.unimi.dsi.fastutil.floats.Float2DoubleMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleMap.size, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2DoubleLinkedOpenHashMap(it.unimi.dsi.fastutil.floats.Float2DoubleMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2DoubleLinkedOpenHashMap(float[] arg0, double[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2DoubleLinkedOpenHashMap(float[] arg0, double[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private double removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.floats.AbstractFloat2DoubleSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(float arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, float arg1, double arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double put(float arg0, double arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.find, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double addToValue(int arg0, double arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double addTo(float arg0, double arg1) {
        // Байткод инструкций: 163
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.addToValue, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double remove(float arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double setValue(int arg0, double arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double removeFirstDouble() {
        // Байткод инструкций: 81
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.link, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double removeLastDouble() {
        // Байткод инструкций: 83
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.link, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getAndMoveToFirst(float arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getAndMoveToLast(float arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double putAndMoveToFirst(float arg0, double arg1) {
        // Байткод инструкций: 168
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double putAndMoveToLast(float arg0, double arg1) {
        // Байткод инструкций: 168
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double get(float arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean containsKey(float arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(double arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double getOrDefault(float arg0, double arg1) {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double putIfAbsent(float arg0, double arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.find, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean remove(float arg0, double arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: java.lang.Float.floatToIntBits, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(float arg0, double arg1, double arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.find, java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double replace(float arg0, double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeIfAbsent(float arg0, java.util.function.DoubleUnaryOperator arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.find, java.util.function.DoubleUnaryOperator.applyAsDouble, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeIfAbsentNullable(float arg0, java.util.function.DoubleFunction arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.find, java.util.function.DoubleFunction.apply, java.lang.Double.doubleValue, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeIfPresent(float arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.find, java.lang.Float.valueOf, java.lang.Double.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double compute(float arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 68
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.find, java.lang.Float.valueOf, java.lang.Double.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double merge(float arg0, double arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.find, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.insert, java.lang.Double.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float firstFloatKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float lastFloatKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public it.unimi.dsi.fastutil.floats.Float2DoubleSortedMap tailMap(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2DoubleSortedMap headMap(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2DoubleSortedMap subMap(float arg0, float arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatComparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2DoubleSortedMap$FastSortedEntrySet float2DoubleEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 187
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.link, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [F.clone, [D.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.values, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 59
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.realSize, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.double2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeFloat, java.io.ObjectOutputStream.writeDouble
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 182
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readFloat, java.io.ObjectInputStream.readDouble и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet float2DoubleEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.float2DoubleEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet float2DoubleEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.float2DoubleEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static double access$100(it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double access$200(it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
