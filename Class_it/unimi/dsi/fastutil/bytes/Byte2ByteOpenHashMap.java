package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/Byte2ByteOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Byte2ByteOpenHashMap extends it.unimi.dsi.fastutil.bytes.AbstractByte2ByteMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient byte[] key;
    protected transient byte[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.bytes.Byte2ByteMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.bytes.ByteSet keys;
    protected transient it.unimi.dsi.fastutil.bytes.ByteCollection values;

    // ========== МЕТОДЫ ==========

    public Byte2ByteOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByte2ByteMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.minN, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.mask, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ByteOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ByteOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ByteOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ByteOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ByteOpenHashMap(it.unimi.dsi.fastutil.bytes.Byte2ByteMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteMap.size, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ByteOpenHashMap(it.unimi.dsi.fastutil.bytes.Byte2ByteMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ByteOpenHashMap(byte[] arg0, byte[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ByteOpenHashMap(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private byte removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.minN, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private byte removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.bytes.AbstractByte2ByteMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(byte arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, byte arg1, byte arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte put(byte arg0, byte arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.find, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private byte addToValue(int arg0, byte arg1) {
        // Байткод инструкций: 15
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte addTo(byte arg0, byte arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.addToValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.mask, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.mask, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte remove(byte arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte get(byte arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(byte arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(byte arg0) {
        // Байткод инструкций: 39
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte getOrDefault(byte arg0, byte arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte putIfAbsent(byte arg0, byte arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.find, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(byte arg0, byte arg1) {
        // Байткод инструкций: 86
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(byte arg0, byte arg1, byte arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte replace(byte arg0, byte arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte computeIfAbsent(byte arg0, java.util.function.IntUnaryOperator arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.find, java.util.function.IntUnaryOperator.applyAsInt, it.unimi.dsi.fastutil.SafeMath.safeIntToByte, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte computeIfAbsentNullable(byte arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.find, java.util.function.IntFunction.apply, java.lang.Byte.byteValue, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte computeIfPresent(byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.find, java.lang.Byte.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.removeNullEntry
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte compute(byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.find, java.lang.Byte.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.removeNullEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte merge(byte arg0, byte arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.find, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.insert, java.lang.Byte.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ByteMap$FastEntrySet byte2ByteEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.realSize, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.mask, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [B.clone
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.keys, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.values, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.entries, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 55
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.realSize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeByte
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 94
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readByte, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.maxFill, it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet byte2ByteEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.byte2ByteEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte access$300(it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static byte access$400(it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
