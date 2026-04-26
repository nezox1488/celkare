package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectLinkedOpenHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ObjectLinkedOpenHashSet extends com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectSortedSet implements java.io.Serializable, java.lang.Cloneable, com.viaversion.viaversion.libs.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected transient int first;
    protected transient int last;
    protected transient long[] link;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    private static final java.util.stream.Collector TO_SET_COLLECTOR;
    private static final int SPLITERATOR_CHARACTERISTICS = 81;

    // ========== МЕТОДЫ ==========

    public ObjectLinkedOpenHashSet(int arg0, float arg1) {
        // Байткод инструкций: 69
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectSortedSet.<init>, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.first, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.last, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenHashSet(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenHashSet() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenHashSet(java.util.Collection arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Collection.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenHashSet(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenHashSet(com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenHashSet(com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenHashSet(java.util.Iterator arg0, float arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenHashSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenHashSet(java.lang.Object[] arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenHashSet(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenHashSet(java.lang.Object[] arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenHashSet(java.lang.Object[] arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet method7() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet method7(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet method7(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "Duplicate element: "
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.add, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet method7(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 46
        // Строковые константы: "Duplicate element: ", "Duplicate element: "
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.add, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet method7(java.lang.Object[] arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "Duplicate element "
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.add, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet combine(com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Collector toSet() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.TO_SET_COLLECTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Collector toSetWithExpectedSize(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.toSet, com.viaversion.viaversion.libs.fastutil.objects.ObjectCollections$SizeDecreasingSupplier.<init>, java.util.stream.Collector.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, com.viaversion.viaversion.libs.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.ensureCapacity, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.tryCapacity, com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectSortedSet.addAll
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 139
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.rehash и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.mask, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object addOrGet(java.lang.Object arg0) {
        // Байткод инструкций: 143
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.rehash и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.mask, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.fixPointers и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.fixPointers, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.shiftKeys, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.minN, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.fixPointers, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.removeNullEntry, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.removeEntry и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeFirst() {
        // Байткод инструкций: 85
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.shiftKeys, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.rehash и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.first, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.link, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.containsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeLast() {
        // Байткод инструкций: 87
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.shiftKeys, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.rehash и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.last, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.link, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.containsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.first, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.last, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.last, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.first, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAndMoveToFirst(java.lang.Object arg0) {
        // Байткод инструкций: 134
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.moveIndexToFirst, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.mask, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAndMoveToLast(java.lang.Object arg0) {
        // Байткод инструкций: 134
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.moveIndexToLast, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.mask, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.last, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.last, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.first, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.last, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.first, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object first() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object last() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSortedSet tailSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSortedSet headSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSortedSet subSet(java.lang.Object arg0, java.lang.Object arg1) {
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

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectListIterator iterator(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectListIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator spliterator() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.iterator, com.viaversion.viaversion.libs.fastutil.Size64.sizeOf, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators.asSpliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.Consumer arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.first, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.link, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean trim() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.trim
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Math.ceil, com.viaversion.viaversion.libs.fastutil.HashCommon.nextPowerOfTwo, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 168
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.first, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.link, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet clone() {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [J.clone
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 40
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.realSize, java.lang.Object.hashCode
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.next, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 168
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.lang.Object.hashCode и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.maxFill, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectBidirectionalIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectBidirectionalIterator iterator(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet tailSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.tailSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet headSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.headSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet subSet(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.subSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet lambda$toSetWithExpectedSize$0(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
