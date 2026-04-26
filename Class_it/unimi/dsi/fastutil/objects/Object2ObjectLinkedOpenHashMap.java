package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2ObjectLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2ObjectLinkedOpenHashMap extends it.unimi.dsi.fastutil.objects.AbstractObject2ObjectSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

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
    protected transient it.unimi.dsi.fastutil.objects.Object2ObjectSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ObjectCollection values;

    // ========== МЕТОДЫ ==========

    public Object2ObjectLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2ObjectSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectLinkedOpenHashMap(it.unimi.dsi.fastutil.objects.Object2ObjectMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectMap.size, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectLinkedOpenHashMap(it.unimi.dsi.fastutil.objects.Object2ObjectMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectLinkedOpenHashMap(java.lang.Object[] arg0, java.lang.Object[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectLinkedOpenHashMap(java.lang.Object[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object removeEntry(int arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object removeNullEntry() {
        // Байткод инструкций: 56
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractObject2ObjectSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(java.lang.Object arg0) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.find, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.removeNullEntry, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object setValue(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeFirst() {
        // Байткод инструкций: 93
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeLast() {
        // Байткод инструкций: 95
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getAndMoveToFirst(java.lang.Object arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.moveIndexToFirst, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getAndMoveToLast(java.lang.Object arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.moveIndexToLast, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putAndMoveToFirst(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 163
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.setValue, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putAndMoveToLast(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 163
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.setValue, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ObjectSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ObjectSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ObjectSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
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

    public it.unimi.dsi.fastutil.objects.Object2ObjectSortedMap$FastSortedEntrySet object2ObjectEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 185
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.values, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 91
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.realSize, java.lang.Object.hashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 180
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.lang.Object.hashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet object2ObjectEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.object2ObjectEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2ObjectEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.object2ObjectEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$100(it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$200(it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
