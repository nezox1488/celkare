package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectOpenHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ObjectOpenHashSet extends com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectSet implements java.io.Serializable, java.lang.Cloneable, com.viaversion.viaversion.libs.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    private static final java.util.stream.Collector TO_SET_COLLECTOR;

    // ========== МЕТОДЫ ==========

    public ObjectOpenHashSet(int arg0, float arg1) {
        // Байткод инструкций: 56
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectSet.<init>, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.minN, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.mask, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashSet(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashSet() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashSet(java.util.Collection arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Collection.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashSet(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashSet(com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashSet(com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashSet(java.util.Iterator arg0, float arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashSet(java.lang.Object[] arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashSet(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashSet(java.lang.Object[] arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashSet(java.lang.Object[] arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet method7() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet method7(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet method7(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "Duplicate element: "
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.add, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet method7(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 46
        // Строковые константы: "Duplicate element: ", "Duplicate element: "
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.add, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet method7(java.lang.Object[] arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "Duplicate element "
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.add, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet combine(com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Collector toSet() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.TO_SET_COLLECTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Collector toSetWithExpectedSize(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.toSet, com.viaversion.viaversion.libs.fastutil.objects.ObjectCollections$SizeDecreasingSupplier.<init>, java.util.stream.Collector.of
        // Доступ к полям: java.util.stream.Collector$Characteristics.UNORDERED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, com.viaversion.viaversion.libs.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.ensureCapacity, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.tryCapacity, com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectSet.addAll
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.rehash и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.mask, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object addOrGet(java.lang.Object arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.rehash и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.mask, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.shiftKeys, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.minN, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.removeNullEntry, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.removeEntry и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator spliterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.Consumer arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.containsNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean trim() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.trim
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Math.ceil, com.viaversion.viaversion.libs.fastutil.HashCommon.nextPowerOfTwo, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.realSize, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.mask, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet clone() {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.containsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 40
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.realSize, java.lang.Object.hashCode
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.next, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 83
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.lang.Object.hashCode и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.f, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.maxFill, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet lambda$toSetWithExpectedSize$0(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$100(com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.realSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
