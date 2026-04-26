package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/ByteLinkedOpenCustomHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ByteLinkedOpenCustomHashSet extends it.unimi.dsi.fastutil.bytes.AbstractByteSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient byte[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected it.unimi.dsi.fastutil.bytes.ByteHash$Strategy strategy;
    protected transient int first;
    protected transient int last;
    protected transient long[] link;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;

    // ========== МЕТОДЫ ==========

    public ByteLinkedOpenCustomHashSet(int arg0, float arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 72
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByteSortedSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteLinkedOpenCustomHashSet(int arg0, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteLinkedOpenCustomHashSet(java.util.Collection arg0, float arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteLinkedOpenCustomHashSet(java.util.Collection arg0, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.bytes.ByteCollection arg0, float arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteCollection.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.bytes.ByteCollection arg0, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.bytes.ByteIterator arg0, float arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.bytes.ByteIterator arg0, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteLinkedOpenCustomHashSet(java.util.Iterator arg0, float arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators.asByteIterator, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteLinkedOpenCustomHashSet(java.util.Iterator arg0, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators.asByteIterator, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteLinkedOpenCustomHashSet(byte[] arg0, int arg1, int arg2, float arg3, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.bytes.ByteArrays.ensureOffsetLength, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteLinkedOpenCustomHashSet(byte[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg3) {
        // Байткод инструкций: 8
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteLinkedOpenCustomHashSet(byte[] arg0, float arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteLinkedOpenCustomHashSet(byte[] arg0, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.ByteHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(it.unimi.dsi.fastutil.bytes.ByteCollection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteCollection.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.bytes.AbstractByteSortedSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.bytes.AbstractByteSortedSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(byte arg0) {
        // Байткод инструкций: 155
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.mask, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.fixPointers, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.minN, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.fixPointers, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(byte arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.removeNullEntry, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(byte arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte removeFirstByte() {
        // Байткод инструкций: 89
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte removeLastByte() {
        // Байткод инструкций: 91
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAndMoveToFirst(byte arg0) {
        // Байткод инструкций: 142
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.moveIndexToFirst, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAndMoveToLast(byte arg0) {
        // Байткод инструкций: 142
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.moveIndexToLast, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte firstByte() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte lastByte() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSortedSet tailSet(byte arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSortedSet headSet(byte arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSortedSet subSet(byte arg0, byte arg1) {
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

    public it.unimi.dsi.fastutil.bytes.ByteListIterator iterator(byte arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteListIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 174
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet clone() {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [B.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 35
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.realSize, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte, java.io.ObjectOutputStream.writeByte
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 174
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readByte, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.maxFill, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.ByteBidirectionalIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteBidirectionalIterator iterator(byte arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
