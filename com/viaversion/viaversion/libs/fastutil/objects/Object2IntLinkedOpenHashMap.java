package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/Object2IntLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2IntLinkedOpenHashMap extends com.viaversion.viaversion.libs.fastutil.objects.AbstractObject2IntSortedMap implements java.io.Serializable, java.lang.Cloneable, com.viaversion.viaversion.libs.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient int[] value;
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
    protected transient com.viaversion.viaversion.libs.fastutil.objects.Object2IntSortedMap$FastSortedEntrySet entries;
    protected transient com.viaversion.viaversion.libs.fastutil.objects.ObjectSortedSet keys;
    protected transient com.viaversion.viaversion.libs.fastutil.ints.IntCollection values;

    // ========== МЕТОДЫ ==========

    public Object2IntLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObject2IntSortedMap.<init>, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.first, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.last, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.f, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.<init>, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntLinkedOpenHashMap(com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.<init>, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntLinkedOpenHashMap(com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntLinkedOpenHashMap(java.lang.Object[] arg0, int[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntLinkedOpenHashMap(java.lang.Object[] arg0, int[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.f, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, com.viaversion.viaversion.libs.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.f, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.fixPointers, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.shiftKeys, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.minN, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int removeNullEntry() {
        // Байткод инструкций: 50
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.fixPointers, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.ensureCapacity, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.tryCapacity, com.viaversion.viaversion.libs.fastutil.objects.AbstractObject2IntSortedMap.putAll
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(java.lang.Object arg0) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, java.lang.Object arg1, int arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int put(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.find, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.insert
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.defRetValue, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int addToValue(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int addTo(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 158
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.addToValue, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.mask, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.mask, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int removeInt(java.lang.Object arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.removeNullEntry, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.defRetValue, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int setValue(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int removeFirstInt() {
        // Байткод инструкций: 87
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.shiftKeys, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.first, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.link, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int removeLastInt() {
        // Байткод инструкций: 89
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.shiftKeys, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.last, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.link, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.first, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.last, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.last, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.first, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getAndMoveToFirst(java.lang.Object arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.moveIndexToFirst, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.defRetValue, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getAndMoveToLast(java.lang.Object arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.moveIndexToLast, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.defRetValue, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int putAndMoveToFirst(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 163
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.moveIndexToFirst, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.setValue, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.mask, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int putAndMoveToLast(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 163
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.moveIndexToLast, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.setValue, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.mask, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getInt(java.lang.Object arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.defRetValue, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(int arg0) {
        // Байткод инструкций: 39
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getOrDefault(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int putIfAbsent(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.find, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.insert
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 89
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.removeNullEntry, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, int arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.find
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int replace(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.find
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.defRetValue, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfAbsent(java.lang.Object arg0, java.util.function.ToIntFunction arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.find, java.util.function.ToIntFunction.applyAsInt, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.insert
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfAbsent(java.lang.Object arg0, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.find, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.containsKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.insert
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIntIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.find, java.lang.Integer.valueOf, java.util.function.BiFunction.apply, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.removeNullEntry
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.defRetValue, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeInt(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 66
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.find, java.lang.Integer.valueOf, java.util.function.BiFunction.apply, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.removeNullEntry и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int merge(java.lang.Object arg0, int arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.find, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.insert, java.lang.Integer.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.last, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.last, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.first, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.last, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.first, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2IntSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2IntSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2IntSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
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

    public com.viaversion.viaversion.libs.fastutil.objects.Object2IntSortedMap$FastSortedEntrySet object2IntEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$1.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.trim
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Math.ceil, com.viaversion.viaversion.libs.fastutil.HashCommon.nextPowerOfTwo, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.f, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 185
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.first, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.link, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [I.clone, [J.clone
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.keys, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.values, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.entries, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 63
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.realSize, java.lang.Object.hashCode и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 180
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readInt и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.f, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.maxFill, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSortedSet object2IntEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.object2IntEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSet object2IntEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.object2IntEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$100(com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$200(com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
