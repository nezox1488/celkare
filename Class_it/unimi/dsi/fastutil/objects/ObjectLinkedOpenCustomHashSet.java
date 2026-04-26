package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectLinkedOpenCustomHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ObjectLinkedOpenCustomHashSet extends it.unimi.dsi.fastutil.objects.AbstractObjectSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected it.unimi.dsi.fastutil.Hash$Strategy strategy;
    protected transient int first;
    protected transient int last;
    protected transient long[] link;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;

    // ========== МЕТОДЫ ==========

    public ObjectLinkedOpenCustomHashSet(int arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 72
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectSortedSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenCustomHashSet(int arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.Hash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenCustomHashSet(java.util.Collection arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenCustomHashSet(java.util.Collection arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.objects.ObjectCollection arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectCollection.size, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.objects.ObjectCollection arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenCustomHashSet(java.util.Iterator arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenCustomHashSet(java.util.Iterator arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenCustomHashSet(java.lang.Object[] arg0, int arg1, int arg2, float arg3, it.unimi.dsi.fastutil.Hash$Strategy arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.objects.ObjectArrays.ensureOffsetLength, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenCustomHashSet(java.lang.Object[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.Hash$Strategy arg3) {
        // Байткод инструкций: 8
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenCustomHashSet(java.lang.Object[] arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectLinkedOpenCustomHashSet(java.lang.Object[] arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.Hash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractObjectSortedSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 155
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object addOrGet(java.lang.Object arg0) {
        // Байткод инструкций: 159
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.mask, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.fixPointers, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.minN, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.fixPointers, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.removeNullEntry, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeFirst() {
        // Байткод инструкций: 89
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeLast() {
        // Байткод инструкций: 91
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAndMoveToFirst(java.lang.Object arg0) {
        // Байткод инструкций: 142
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.moveIndexToFirst, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAndMoveToLast(java.lang.Object arg0) {
        // Байткод инструкций: 142
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.moveIndexToLast, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object first() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object last() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet tailSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet headSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet subSet(java.lang.Object arg0, java.lang.Object arg1) {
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

    public it.unimi.dsi.fastutil.objects.ObjectListIterator iterator(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectListIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 174
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet clone() {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.realSize, it.unimi.dsi.fastutil.Hash$Strategy.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.ObjectIterator.next, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 174
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, it.unimi.dsi.fastutil.Hash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.maxFill, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator iterator(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet tailSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.tailSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet headSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.headSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet subSet(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.subSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
