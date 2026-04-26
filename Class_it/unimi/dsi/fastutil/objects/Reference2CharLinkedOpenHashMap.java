package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2CharLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Reference2CharLinkedOpenHashMap extends it.unimi.dsi.fastutil.objects.AbstractReference2CharSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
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
    protected transient it.unimi.dsi.fastutil.objects.Reference2CharSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceSortedSet keys;
    protected transient it.unimi.dsi.fastutil.chars.CharCollection values;

    // ========== МЕТОДЫ ==========

    public Reference2CharLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReference2CharSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2CharLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2CharLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2CharLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2CharLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2CharLinkedOpenHashMap(it.unimi.dsi.fastutil.objects.Reference2CharMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.size, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2CharLinkedOpenHashMap(it.unimi.dsi.fastutil.objects.Reference2CharMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2CharLinkedOpenHashMap(java.lang.Object[] arg0, char[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2CharLinkedOpenHashMap(java.lang.Object[] arg0, char[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private char removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private char removeNullEntry() {
        // Байткод инструкций: 50
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractReference2CharSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(java.lang.Object arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, java.lang.Object arg1, char arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char put(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.find, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char removeChar(java.lang.Object arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.removeNullEntry, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private char setValue(int arg0, char arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char removeFirstChar() {
        // Байткод инструкций: 87
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char removeLastChar() {
        // Байткод инструкций: 89
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char getAndMoveToFirst(java.lang.Object arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.moveIndexToFirst, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char getAndMoveToLast(java.lang.Object arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.moveIndexToLast, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char putAndMoveToFirst(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 164
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.setValue, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char putAndMoveToLast(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 164
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.setValue, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char getChar(java.lang.Object arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(char arg0) {
        // Байткод инструкций: 40
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char getOrDefault(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char putIfAbsent(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.find, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean remove(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 90
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.removeNullEntry, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, char arg1, char arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char replace(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeCharIfAbsent(java.lang.Object arg0, java.util.function.ToIntFunction arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.find, java.util.function.ToIntFunction.applyAsInt, it.unimi.dsi.fastutil.SafeMath.safeIntToChar, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeCharIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.find, java.lang.Character.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.removeNullEntry
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeChar(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.find, java.lang.Character.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.removeNullEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char mergeChar(java.lang.Object arg0, char arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.find, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.insert, java.lang.Character.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Reference2CharSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Reference2CharSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Reference2CharSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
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

    public it.unimi.dsi.fastutil.objects.Reference2CharSortedMap$FastSortedEntrySet reference2CharEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 187
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [C.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.values, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.realSize, java.lang.System.identityHashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeChar
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 182
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readChar и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet reference2CharEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.reference2CharEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet reference2CharEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.reference2CharEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static char access$100(it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    static char access$200(it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

}
