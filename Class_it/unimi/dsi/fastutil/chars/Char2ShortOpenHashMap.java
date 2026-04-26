package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2ShortOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Char2ShortOpenHashMap extends it.unimi.dsi.fastutil.chars.AbstractChar2ShortMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient char[] key;
    protected transient short[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.chars.Char2ShortMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.chars.CharSet keys;
    protected transient it.unimi.dsi.fastutil.shorts.ShortCollection values;

    // ========== МЕТОДЫ ==========

    public Char2ShortOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2ShortMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.f, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.minN, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.mask, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ShortOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ShortOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ShortOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.<init>, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ShortOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ShortOpenHashMap(it.unimi.dsi.fastutil.chars.Char2ShortMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortMap.size, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.<init>, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ShortOpenHashMap(it.unimi.dsi.fastutil.chars.Char2ShortMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ShortOpenHashMap(char[] arg0, short[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ShortOpenHashMap(char[] arg0, short[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.f, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.f, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private short removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.minN, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private short removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.chars.AbstractChar2ShortMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(char arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, char arg1, short arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short put(char arg0, short arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.find, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private short addToValue(int arg0, short arg1) {
        // Байткод инструкций: 15
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short addTo(char arg0, short arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.addToValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.mask, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.mask, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short remove(char arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short get(char arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(char arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(short arg0) {
        // Байткод инструкций: 39
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short getOrDefault(char arg0, short arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short putIfAbsent(char arg0, short arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.find, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(char arg0, short arg1) {
        // Байткод инструкций: 86
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(char arg0, short arg1, short arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short replace(char arg0, short arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeIfAbsent(char arg0, java.util.function.IntUnaryOperator arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.find, java.util.function.IntUnaryOperator.applyAsInt, it.unimi.dsi.fastutil.SafeMath.safeIntToShort, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeIfAbsentNullable(char arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.find, java.util.function.IntFunction.apply, java.lang.Short.shortValue, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeIfPresent(char arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.find, java.lang.Character.valueOf, java.lang.Short.valueOf, java.util.function.BiFunction.apply
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short compute(char arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.find, java.lang.Character.valueOf, java.lang.Short.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short merge(char arg0, short arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.find, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.insert, java.lang.Short.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.chars.Char2ShortMap$FastEntrySet char2ShortEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.f, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.f, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.realSize, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.mask, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [C.clone, [S.clone
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.keys, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.values, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.entries, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 55
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.realSize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeChar, java.io.ObjectOutputStream.writeShort
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 94
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readChar, java.io.ObjectInputStream.readShort и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.f, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.maxFill, it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet char2ShortEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.char2ShortEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static short access$300(it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static short access$400(it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
