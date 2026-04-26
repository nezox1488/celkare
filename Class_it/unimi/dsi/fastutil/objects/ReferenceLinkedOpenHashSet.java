package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ReferenceLinkedOpenHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ReferenceLinkedOpenHashSet extends it.unimi.dsi.fastutil.objects.AbstractReferenceSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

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

    // ========== МЕТОДЫ ==========

    public ReferenceLinkedOpenHashSet(int arg0, float arg1) {
        // Байткод инструкций: 69
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReferenceSortedSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.first, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.last, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.f, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.n, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceLinkedOpenHashSet(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceLinkedOpenHashSet() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceLinkedOpenHashSet(java.util.Collection arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.<init>, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceLinkedOpenHashSet(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceLinkedOpenHashSet(it.unimi.dsi.fastutil.objects.ReferenceCollection arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceCollection.size, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.<init>, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceLinkedOpenHashSet(it.unimi.dsi.fastutil.objects.ReferenceCollection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceLinkedOpenHashSet(java.util.Iterator arg0, float arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceLinkedOpenHashSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceLinkedOpenHashSet(java.lang.Object[] arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.<init>, it.unimi.dsi.fastutil.objects.ObjectArrays.ensureOffsetLength, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceLinkedOpenHashSet(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceLinkedOpenHashSet(java.lang.Object[] arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceLinkedOpenHashSet(java.lang.Object[] arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.f, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.f, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.ensureCapacity, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractReferenceSortedSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 140
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.n, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.mask, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.fixPointers, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.shiftKeys, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.n, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.minN, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.fixPointers, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.n, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.removeNullEntry, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object removeFirst() {
        // Байткод инструкций: 86
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.shiftKeys, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.first, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.link, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.containsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeLast() {
        // Байткод инструкций: 88
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.shiftKeys, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.last, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.link, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.containsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.first, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.last, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.last, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.first, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAndMoveToFirst(java.lang.Object arg0) {
        // Байткод инструкций: 135
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.moveIndexToFirst, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.n, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.mask, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAndMoveToLast(java.lang.Object arg0) {
        // Байткод инструкций: 135
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.moveIndexToLast, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.n, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.mask, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.last, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.last, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.first, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.last, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.first, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object first() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object last() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSortedSet tailSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSortedSet headSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSortedSet subSet(java.lang.Object arg0, java.lang.Object arg1) {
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectListIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.f, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.f, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 170
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.first, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.link, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet clone() {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.realSize, java.lang.System.identityHashCode
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.ObjectIterator.next, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 171
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.lang.System.identityHashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.f, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.n, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.maxFill, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.mask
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator iterator(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet tailSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.tailSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet headSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.headSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet subSet(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.subSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
