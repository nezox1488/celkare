package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2BooleanLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Double2BooleanLinkedOpenHashMap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2BooleanSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient double[] key;
    protected transient boolean[] value;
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
    protected transient it.unimi.dsi.fastutil.doubles.Double2BooleanSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSortedSet keys;
    protected transient it.unimi.dsi.fastutil.booleans.BooleanCollection values;

    // ========== МЕТОДЫ ==========

    public Double2BooleanLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2BooleanSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2BooleanLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2BooleanLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2BooleanLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2BooleanLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2BooleanLinkedOpenHashMap(it.unimi.dsi.fastutil.doubles.Double2BooleanMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanMap.size, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2BooleanLinkedOpenHashMap(it.unimi.dsi.fastutil.doubles.Double2BooleanMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2BooleanLinkedOpenHashMap(double[] arg0, boolean[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2BooleanLinkedOpenHashMap(double[] arg0, boolean[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.doubles.AbstractDouble2BooleanSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(double arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, double arg1, boolean arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean put(double arg0, boolean arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean remove(double arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.removeNullEntry, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean setValue(int arg0, boolean arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeFirstBoolean() {
        // Байткод инструкций: 81
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.link, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeLastBoolean() {
        // Байткод инструкций: 83
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.link, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getAndMoveToFirst(double arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.moveIndexToFirst, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getAndMoveToLast(double arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.moveIndexToLast, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putAndMoveToFirst(double arg0, boolean arg1) {
        // Байткод инструкций: 177
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.setValue, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putAndMoveToLast(double arg0, boolean arg1) {
        // Байткод инструкций: 177
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.setValue, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean get(double arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(boolean arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getOrDefault(double arg0, boolean arg1) {
        // Байткод инструкций: 84
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putIfAbsent(double arg0, boolean arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(double arg0, boolean arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.removeNullEntry, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(double arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(double arg0, boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeIfAbsent(double arg0, java.util.function.DoublePredicate arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.find, java.util.function.DoublePredicate.test, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeIfAbsentNullable(double arg0, java.util.function.DoubleFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.find, java.util.function.DoubleFunction.apply, java.lang.Boolean.booleanValue, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeIfPresent(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.find, java.lang.Double.valueOf, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean compute(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.find, java.lang.Double.valueOf, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean merge(double arg0, boolean arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 60
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.insert, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double firstDoubleKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double lastDoubleKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public it.unimi.dsi.fastutil.doubles.Double2BooleanSortedMap tailMap(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2BooleanSortedMap headMap(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2BooleanSortedMap subMap(double arg0, double arg1) {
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

    public it.unimi.dsi.fastutil.doubles.Double2BooleanSortedMap$FastSortedEntrySet double2BooleanEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 192
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.link, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [D.clone, [Z.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.values, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 71
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.realSize, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.HashCommon.double2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeDouble, java.io.ObjectOutputStream.writeBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 187
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readDouble, java.io.ObjectInputStream.readBoolean и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet double2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.double2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.double2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$100(it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$200(it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
