package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/ShortLinkedOpenHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ShortLinkedOpenHashSet extends it.unimi.dsi.fastutil.shorts.AbstractShortSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient short[] key;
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

    // ========== МЕТОДЫ ==========

    public ShortLinkedOpenHashSet(int arg0, float arg1) {
        // Байткод инструкций: 69
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortSortedSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.first, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.last, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.f, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.n, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortLinkedOpenHashSet(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortLinkedOpenHashSet() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortLinkedOpenHashSet(java.util.Collection arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.<init>, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortLinkedOpenHashSet(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortLinkedOpenHashSet(it.unimi.dsi.fastutil.shorts.ShortCollection arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortCollection.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.<init>, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortLinkedOpenHashSet(it.unimi.dsi.fastutil.shorts.ShortCollection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortLinkedOpenHashSet(it.unimi.dsi.fastutil.shorts.ShortIterator arg0, float arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.<init>, it.unimi.dsi.fastutil.shorts.ShortIterator.hasNext, it.unimi.dsi.fastutil.shorts.ShortIterator.nextShort, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortLinkedOpenHashSet(it.unimi.dsi.fastutil.shorts.ShortIterator arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortLinkedOpenHashSet(java.util.Iterator arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortIterators.asShortIterator, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortLinkedOpenHashSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortIterators.asShortIterator, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortLinkedOpenHashSet(short[] arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.<init>, it.unimi.dsi.fastutil.shorts.ShortArrays.ensureOffsetLength, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortLinkedOpenHashSet(short[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortLinkedOpenHashSet(short[] arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortLinkedOpenHashSet(short[] arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.containsNull, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.f, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.f, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(it.unimi.dsi.fastutil.shorts.ShortCollection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortCollection.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.ensureCapacity, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.tryCapacity, it.unimi.dsi.fastutil.shorts.AbstractShortSortedSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.ensureCapacity, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.tryCapacity, it.unimi.dsi.fastutil.shorts.AbstractShortSortedSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(short arg0) {
        // Байткод инструкций: 136
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.containsNull, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.n, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.mask, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 69
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.fixPointers, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.shiftKeys, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.n, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.minN, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.fixPointers, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.containsNull, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.n, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(short arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.containsNull, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(short arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.containsNull, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short removeFirstShort() {
        // Байткод инструкций: 85
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.shiftKeys, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.first, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.link, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.containsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short removeLastShort() {
        // Байткод инструкций: 87
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.shiftKeys, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.last, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.link, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.containsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.first, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.last, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.last, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.first, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAndMoveToFirst(short arg0) {
        // Байткод инструкций: 132
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.moveIndexToFirst, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.containsNull, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.n, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.mask, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAndMoveToLast(short arg0) {
        // Байткод инструкций: 132
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.moveIndexToLast, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.containsNull, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.n, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.mask, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.containsNull, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.last, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.last, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.first, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.last, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.first, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short firstShort() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short lastShort() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet tailSet(short arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet headSet(short arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet subSet(short arg0, short arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortComparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortListIterator iterator(short arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortListIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.f, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.f, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 167
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.first, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.link, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet clone() {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [S.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.containsNull, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.realSize
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.shorts.ShortIterator.nextShort, java.io.ObjectOutputStream.writeShort
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 167
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readShort, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.f, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.n, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.maxFill, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.shorts.ShortBidirectionalIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortBidirectionalIterator iterator(short arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
