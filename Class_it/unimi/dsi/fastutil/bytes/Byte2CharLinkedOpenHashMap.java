package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/Byte2CharLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Byte2CharLinkedOpenHashMap extends it.unimi.dsi.fastutil.bytes.AbstractByte2CharSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient byte[] key;
    protected transient char[] value;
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
    protected transient it.unimi.dsi.fastutil.bytes.Byte2CharSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.bytes.ByteSortedSet keys;
    protected transient it.unimi.dsi.fastutil.chars.CharCollection values;

    // ========== МЕТОДЫ ==========

    public Byte2CharLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByte2CharSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.first, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.last, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2CharLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2CharLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2CharLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2CharLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2CharLinkedOpenHashMap(it.unimi.dsi.fastutil.bytes.Byte2CharMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharMap.size, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2CharLinkedOpenHashMap(it.unimi.dsi.fastutil.bytes.Byte2CharMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2CharLinkedOpenHashMap(byte[] arg0, char[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2CharLinkedOpenHashMap(byte[] arg0, char[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private char removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private char removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.bytes.AbstractByte2CharSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(byte arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, byte arg1, char arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char put(byte arg0, char arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.find, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char remove(byte arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private char setValue(int arg0, char arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char removeFirstChar() {
        // Байткод инструкций: 81
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.first, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.link, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char removeLastChar() {
        // Байткод инструкций: 83
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.last, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.link, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.first, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.last, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.last, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.first, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char getAndMoveToFirst(byte arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char getAndMoveToLast(byte arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char putAndMoveToFirst(byte arg0, char arg1) {
        // Байткод инструкций: 160
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char putAndMoveToLast(byte arg0, char arg1) {
        // Байткод инструкций: 160
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.setValue, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char get(byte arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean containsKey(byte arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(char arg0) {
        // Байткод инструкций: 39
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char getOrDefault(byte arg0, char arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char putIfAbsent(byte arg0, char arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.find, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean remove(byte arg0, char arg1) {
        // Байткод инструкций: 86
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(byte arg0, char arg1, char arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char replace(byte arg0, char arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeIfAbsent(byte arg0, java.util.function.IntUnaryOperator arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.find, java.util.function.IntUnaryOperator.applyAsInt, it.unimi.dsi.fastutil.SafeMath.safeIntToChar, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeIfAbsentNullable(byte arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.find, java.util.function.IntFunction.apply, java.lang.Character.charValue, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeIfPresent(byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.find, java.lang.Byte.valueOf, java.lang.Character.valueOf, java.util.function.BiFunction.apply
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char compute(byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.find, java.lang.Byte.valueOf, java.lang.Character.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char merge(byte arg0, char arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.find, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.insert, java.lang.Character.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.last, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.last, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.first, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.last, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.first, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte firstByteKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte lastByteKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2CharSortedMap tailMap(byte arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2CharSortedMap headMap(byte arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2CharSortedMap subMap(byte arg0, byte arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteComparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2CharSortedMap$FastSortedEntrySet byte2CharEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 184
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.first, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.link, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [B.clone, [C.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.values, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 55
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.realSize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeByte, java.io.ObjectOutputStream.writeChar
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 179
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readByte, java.io.ObjectInputStream.readChar и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet byte2CharEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.byte2CharEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet byte2CharEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.byte2CharEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static char access$100(it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    static char access$200(it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2CharLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

}
