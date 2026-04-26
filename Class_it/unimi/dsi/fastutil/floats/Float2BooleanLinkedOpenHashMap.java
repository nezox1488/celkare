package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/Float2BooleanLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Float2BooleanLinkedOpenHashMap extends it.unimi.dsi.fastutil.floats.AbstractFloat2BooleanSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient float[] key;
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
    protected transient it.unimi.dsi.fastutil.floats.Float2BooleanSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.floats.FloatSortedSet keys;
    protected transient it.unimi.dsi.fastutil.booleans.BooleanCollection values;

    // ========== МЕТОДЫ ==========

    public Float2BooleanLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloat2BooleanSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2BooleanLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2BooleanLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2BooleanLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2BooleanLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2BooleanLinkedOpenHashMap(it.unimi.dsi.fastutil.floats.Float2BooleanMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanMap.size, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2BooleanLinkedOpenHashMap(it.unimi.dsi.fastutil.floats.Float2BooleanMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2BooleanLinkedOpenHashMap(float[] arg0, boolean[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2BooleanLinkedOpenHashMap(float[] arg0, boolean[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.floats.AbstractFloat2BooleanSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(float arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, float arg1, boolean arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean put(float arg0, boolean arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.find, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean remove(float arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean setValue(int arg0, boolean arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeFirstBoolean() {
        // Байткод инструкций: 81
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.link, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeLastBoolean() {
        // Байткод инструкций: 83
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.link, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getAndMoveToFirst(float arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getAndMoveToLast(float arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putAndMoveToFirst(float arg0, boolean arg1) {
        // Байткод инструкций: 168
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putAndMoveToLast(float arg0, boolean arg1) {
        // Байткод инструкций: 168
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean get(float arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(float arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(boolean arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getOrDefault(float arg0, boolean arg1) {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putIfAbsent(float arg0, boolean arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.find, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(float arg0, boolean arg1) {
        // Байткод инструкций: 94
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(float arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(float arg0, boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeIfAbsent(float arg0, java.util.function.DoublePredicate arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.find, java.util.function.DoublePredicate.test, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeIfAbsentNullable(float arg0, java.util.function.DoubleFunction arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.find, java.util.function.DoubleFunction.apply, java.lang.Boolean.booleanValue, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeIfPresent(float arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.find, java.lang.Float.valueOf, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean compute(float arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 68
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.find, java.lang.Float.valueOf, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean merge(float arg0, boolean arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.find, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.insert, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float firstFloatKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float lastFloatKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public it.unimi.dsi.fastutil.floats.Float2BooleanSortedMap tailMap(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2BooleanSortedMap headMap(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2BooleanSortedMap subMap(float arg0, float arg1) {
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

    public it.unimi.dsi.fastutil.floats.Float2BooleanSortedMap$FastSortedEntrySet float2BooleanEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 187
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.link, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [F.clone, [Z.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.values, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 69
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.realSize, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeFloat, java.io.ObjectOutputStream.writeBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 182
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readFloat, java.io.ObjectInputStream.readBoolean и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet float2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.float2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet float2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.float2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$100(it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$200(it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2BooleanLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
