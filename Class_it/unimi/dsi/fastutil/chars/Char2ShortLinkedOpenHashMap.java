package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2ShortLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Char2ShortLinkedOpenHashMap extends it.unimi.dsi.fastutil.chars.AbstractChar2ShortSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient char[] key;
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
    protected transient it.unimi.dsi.fastutil.chars.Char2ShortSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.chars.CharSortedSet keys;
    protected transient it.unimi.dsi.fastutil.shorts.ShortCollection values;

    // ========== МЕТОДЫ ==========

    public Char2ShortLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2ShortSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.first, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.last, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.f, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ShortLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ShortLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ShortLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ShortLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ShortLinkedOpenHashMap(it.unimi.dsi.fastutil.chars.Char2ShortMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortMap.size, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ShortLinkedOpenHashMap(it.unimi.dsi.fastutil.chars.Char2ShortMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ShortLinkedOpenHashMap(char[] arg0, short[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ShortLinkedOpenHashMap(char[] arg0, short[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.f, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.f, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private short removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private short removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.chars.AbstractChar2ShortSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(char arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, char arg1, short arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short put(char arg0, short arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.find, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private short addToValue(int arg0, short arg1) {
        // Байткод инструкций: 15
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short addTo(char arg0, short arg1) {
        // Байткод инструкций: 156
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.addToValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short remove(char arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private short setValue(int arg0, short arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short removeFirstShort() {
        // Байткод инструкций: 81
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.first, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.link, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short removeLastShort() {
        // Байткод инструкций: 83
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.last, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.link, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.first, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.last, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.last, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.first, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short getAndMoveToFirst(char arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getAndMoveToLast(char arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short putAndMoveToFirst(char arg0, short arg1) {
        // Байткод инструкций: 160
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short putAndMoveToLast(char arg0, short arg1) {
        // Байткод инструкций: 160
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short get(char arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(char arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(short arg0) {
        // Байткод инструкций: 39
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short getOrDefault(char arg0, short arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short putIfAbsent(char arg0, short arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.find, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(char arg0, short arg1) {
        // Байткод инструкций: 86
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(char arg0, short arg1, short arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short replace(char arg0, short arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeIfAbsent(char arg0, java.util.function.IntUnaryOperator arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.find, java.util.function.IntUnaryOperator.applyAsInt, it.unimi.dsi.fastutil.SafeMath.safeIntToShort, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeIfAbsentNullable(char arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.find, java.util.function.IntFunction.apply, java.lang.Short.shortValue, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short computeIfPresent(char arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.find, java.lang.Character.valueOf, java.lang.Short.valueOf, java.util.function.BiFunction.apply
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short compute(char arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.find, java.lang.Character.valueOf, java.lang.Short.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short merge(char arg0, short arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.find, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.insert, java.lang.Short.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.last, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.last, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.first, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.last, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.first, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char firstCharKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char lastCharKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public it.unimi.dsi.fastutil.chars.Char2ShortSortedMap tailMap(char arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ShortSortedMap headMap(char arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ShortSortedMap subMap(char arg0, char arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharComparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ShortSortedMap$FastSortedEntrySet char2ShortEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.f, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.f, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 184
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.first, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.link, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [C.clone, [S.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.values, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 55
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.realSize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeChar, java.io.ObjectOutputStream.writeShort
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 179
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readChar, java.io.ObjectInputStream.readShort и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.f, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet char2ShortEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.char2ShortEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet char2ShortEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.char2ShortEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static short access$100(it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static short access$200(it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
