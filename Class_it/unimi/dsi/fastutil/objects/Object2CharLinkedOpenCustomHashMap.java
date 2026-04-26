package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2CharLinkedOpenCustomHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2CharLinkedOpenCustomHashMap extends it.unimi.dsi.fastutil.objects.AbstractObject2CharSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient char[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected it.unimi.dsi.fastutil.Hash$Strategy strategy;
    protected transient int first;
    protected transient int last;
    protected transient long[] link;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.objects.Object2CharSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.chars.CharCollection values;

    // ========== МЕТОДЫ ==========

    public Object2CharLinkedOpenCustomHashMap(int arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 79
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2CharSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2CharLinkedOpenCustomHashMap(int arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2CharLinkedOpenCustomHashMap(it.unimi.dsi.fastutil.Hash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2CharLinkedOpenCustomHashMap(java.util.Map arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2CharLinkedOpenCustomHashMap(java.util.Map arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2CharLinkedOpenCustomHashMap(it.unimi.dsi.fastutil.objects.Object2CharMap arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharMap.size, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2CharLinkedOpenCustomHashMap(it.unimi.dsi.fastutil.objects.Object2CharMap arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2CharLinkedOpenCustomHashMap(java.lang.Object[] arg0, char[] arg1, float arg2, it.unimi.dsi.fastutil.Hash$Strategy arg3) {
        // Байткод инструкций: 52
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2CharLinkedOpenCustomHashMap(java.lang.Object[] arg0, char[] arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.Hash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private char removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.minN, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private char removeNullEntry() {
        // Байткод инструкций: 50
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.ensureCapacity, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractObject2CharSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(java.lang.Object arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, java.lang.Object arg1, char arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char put(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.find, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.mask, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char removeChar(java.lang.Object arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private char setValue(int arg0, char arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char removeFirstChar() {
        // Байткод инструкций: 87
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.link, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char removeLastChar() {
        // Байткод инструкций: 89
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.link, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char getAndMoveToFirst(java.lang.Object arg0) {
        // Байткод инструкций: 92
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char getAndMoveToLast(java.lang.Object arg0) {
        // Байткод инструкций: 92
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.moveIndexToLast, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char putAndMoveToFirst(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 173
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.setValue, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char putAndMoveToLast(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 173
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.moveIndexToLast, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.setValue, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char getChar(java.lang.Object arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(char arg0) {
        // Байткод инструкций: 39
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char getOrDefault(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char putIfAbsent(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.find, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean remove(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 99
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, char arg1, char arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char replace(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeCharIfAbsent(java.lang.Object arg0, java.util.function.ToIntFunction arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.find, java.util.function.ToIntFunction.applyAsInt, it.unimi.dsi.fastutil.SafeMath.safeIntToChar, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeCharIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.find, java.lang.Character.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.Hash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeChar(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.find, java.lang.Character.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.Hash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char mergeChar(java.lang.Object arg0, char arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.find, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.insert, java.lang.Character.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2CharSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2CharSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2CharSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2CharSortedMap$FastSortedEntrySet object2CharEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 191
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.link, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap clone() {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [C.clone, [J.clone и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.keys, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.values, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.entries, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 65
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.Hash$Strategy.hashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeChar
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 186
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readChar и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.maxFill, it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet object2CharEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.object2CharEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2CharEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.object2CharEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static char access$100(it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    static char access$200(it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharLinkedOpenCustomHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

}
