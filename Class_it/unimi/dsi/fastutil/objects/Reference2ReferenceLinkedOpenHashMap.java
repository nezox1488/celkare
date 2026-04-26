package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2ReferenceLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Reference2ReferenceLinkedOpenHashMap extends it.unimi.dsi.fastutil.objects.AbstractReference2ReferenceSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient java.lang.Object[] value;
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
    protected transient it.unimi.dsi.fastutil.objects.Reference2ReferenceSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceSortedSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceCollection values;

    // ========== МЕТОДЫ ==========

    public Reference2ReferenceLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReference2ReferenceSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ReferenceLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ReferenceLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ReferenceLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ReferenceLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ReferenceLinkedOpenHashMap(it.unimi.dsi.fastutil.objects.Reference2ReferenceMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceMap.size, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ReferenceLinkedOpenHashMap(it.unimi.dsi.fastutil.objects.Reference2ReferenceMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ReferenceLinkedOpenHashMap(java.lang.Object[] arg0, java.lang.Object[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ReferenceLinkedOpenHashMap(java.lang.Object[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object removeEntry(int arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object removeNullEntry() {
        // Байткод инструкций: 56
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractReference2ReferenceSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(java.lang.Object arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.find, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 84
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.removeNullEntry, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object setValue(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeFirst() {
        // Байткод инструкций: 93
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeLast() {
        // Байткод инструкций: 95
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getAndMoveToFirst(java.lang.Object arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.moveIndexToFirst, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getAndMoveToLast(java.lang.Object arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.moveIndexToLast, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putAndMoveToFirst(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 164
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.setValue, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putAndMoveToLast(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 164
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.setValue, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 40
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Reference2ReferenceSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Reference2ReferenceSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Reference2ReferenceSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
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

    public it.unimi.dsi.fastutil.objects.Reference2ReferenceSortedMap$FastSortedEntrySet reference2ReferenceEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 187
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.values, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 92
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.realSize, java.lang.System.identityHashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 182
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.lang.System.identityHashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet reference2ReferenceEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.reference2ReferenceEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet reference2ReferenceEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.reference2ReferenceEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$100(it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$200(it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
