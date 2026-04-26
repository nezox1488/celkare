package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2ObjectOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Double2ObjectOpenHashMap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2ObjectMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient double[] key;
    protected transient java.lang.Object[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.doubles.Double2ObjectMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ObjectCollection values;

    // ========== МЕТОДЫ ==========

    public Double2ObjectOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2ObjectMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.minN, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ObjectOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ObjectOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ObjectOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ObjectOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ObjectOpenHashMap(it.unimi.dsi.fastutil.doubles.Double2ObjectMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectMap.size, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ObjectOpenHashMap(it.unimi.dsi.fastutil.doubles.Double2ObjectMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ObjectOpenHashMap(double[] arg0, java.lang.Object[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ObjectOpenHashMap(double[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object removeEntry(int arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.minN, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object removeNullEntry() {
        // Байткод инструкций: 46
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.doubles.AbstractDouble2ObjectMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(double arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, double arg1, java.lang.Object arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object put(double arg0, java.lang.Object arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(double arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.removeNullEntry, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(double arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.Objects.equals, java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object getOrDefault(double arg0, java.lang.Object arg1) {
        // Байткод инструкций: 84
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putIfAbsent(double arg0, java.lang.Object arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(double arg0, java.lang.Object arg1) {
        // Байткод инструкций: 106
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.util.Objects.equals, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.removeNullEntry, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(double arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.find, java.util.Objects.equals
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object replace(double arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(double arg0, java.util.function.DoubleFunction arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.find, java.util.function.DoubleFunction.apply, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.find, java.lang.Double.valueOf, java.util.function.BiFunction.apply, java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.find, java.lang.Double.valueOf, java.util.function.BiFunction.apply, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(double arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 68
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.insert, java.util.function.BiFunction.apply, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ObjectMap$FastEntrySet double2ObjectEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 114
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.realSize, java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [D.clone, [Ljava.lang.Object;.clone
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.keys, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.values, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.entries, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 87
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.realSize, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.HashCommon.double2int, java.lang.Object.hashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeDouble, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 102
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readDouble, java.io.ObjectInputStream.readObject и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.maxFill, it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2ObjectEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.double2ObjectEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$300(it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$400(it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
