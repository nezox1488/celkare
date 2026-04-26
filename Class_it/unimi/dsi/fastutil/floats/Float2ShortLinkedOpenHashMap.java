package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/Float2ShortLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Float2ShortLinkedOpenHashMap extends it.unimi.dsi.fastutil.floats.AbstractFloat2ShortSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient float[] key;
    protected transient short[] value;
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
    protected transient it.unimi.dsi.fastutil.floats.Float2ShortSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.floats.FloatSortedSet keys;
    protected transient it.unimi.dsi.fastutil.shorts.ShortCollection values;

    // ========== МЕТОДЫ ==========

    public Float2ShortLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloat2ShortSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ShortLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ShortLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ShortLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ShortLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ShortLinkedOpenHashMap(it.unimi.dsi.fastutil.floats.Float2ShortMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortMap.size, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ShortLinkedOpenHashMap(it.unimi.dsi.fastutil.floats.Float2ShortMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ShortLinkedOpenHashMap(float[] arg0, short[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ShortLinkedOpenHashMap(float[] arg0, short[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private short removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private short removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.floats.AbstractFloat2ShortSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(float arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, float arg1, short arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short put(float arg0, short arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.find, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private short addToValue(int arg0, short arg1) {
        // Байткод инструкций: 15
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short addTo(float arg0, short arg1) {
        // Байткод инструкций: 164
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.addToValue, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short remove(float arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private short setValue(int arg0, short arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short removeFirstShort() {
        // Байткод инструкций: 81
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.link, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short removeLastShort() {
        // Байткод инструкций: 83
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.link, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short getAndMoveToFirst(float arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getAndMoveToLast(float arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short putAndMoveToFirst(float arg0, short arg1) {
        // Байткод инструкций: 168
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short putAndMoveToLast(float arg0, short arg1) {
        // Байткод инструкций: 168
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short get(float arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(float arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(short arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short getOrDefault(float arg0, short arg1) {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short putIfAbsent(float arg0, short arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.find, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(float arg0, short arg1) {
        // Байткод инструкций: 94
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(float arg0, short arg1, short arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short replace(float arg0, short arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeIfAbsent(float arg0, java.util.function.DoubleToIntFunction arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.find, java.util.function.DoubleToIntFunction.applyAsInt, it.unimi.dsi.fastutil.SafeMath.safeIntToShort, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeIfAbsentNullable(float arg0, java.util.function.DoubleFunction arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.find, java.util.function.DoubleFunction.apply, java.lang.Short.shortValue, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeIfPresent(float arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.find, java.lang.Float.valueOf, java.lang.Short.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short compute(float arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 68
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.find, java.lang.Float.valueOf, java.lang.Short.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short merge(float arg0, short arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.find, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.insert, java.lang.Short.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.last, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float firstFloatKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float lastFloatKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public it.unimi.dsi.fastutil.floats.Float2ShortSortedMap tailMap(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2ShortSortedMap headMap(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2ShortSortedMap subMap(float arg0, float arg1) {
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

    public it.unimi.dsi.fastutil.floats.Float2ShortSortedMap$FastSortedEntrySet float2ShortEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 187
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.first, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.link, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [F.clone, [S.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.values, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 57
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.realSize, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeFloat, java.io.ObjectOutputStream.writeShort
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 182
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readFloat, java.io.ObjectInputStream.readShort и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.f, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet float2ShortEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.float2ShortEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet float2ShortEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.float2ShortEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static short access$100(it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static short access$200(it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ShortLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
