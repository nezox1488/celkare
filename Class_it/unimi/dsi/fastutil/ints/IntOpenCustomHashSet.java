package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/IntOpenCustomHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class IntOpenCustomHashSet extends it.unimi.dsi.fastutil.ints.AbstractIntSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient int[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected it.unimi.dsi.fastutil.ints.IntHash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;

    // ========== МЕТОДЫ ==========

    public IntOpenCustomHashSet(int arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 59
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.f, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.n, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.minN, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenCustomHashSet(int arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenCustomHashSet(it.unimi.dsi.fastutil.ints.IntHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenCustomHashSet(java.util.Collection arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenCustomHashSet(java.util.Collection arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenCustomHashSet(it.unimi.dsi.fastutil.ints.IntCollection arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntCollection.size, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenCustomHashSet(it.unimi.dsi.fastutil.ints.IntCollection arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenCustomHashSet(it.unimi.dsi.fastutil.ints.IntIterator arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.ints.IntIterator.hasNext, it.unimi.dsi.fastutil.ints.IntIterator.nextInt, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenCustomHashSet(it.unimi.dsi.fastutil.ints.IntIterator arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenCustomHashSet(java.util.Iterator arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntIterators.asIntIterator, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenCustomHashSet(java.util.Iterator arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntIterators.asIntIterator, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenCustomHashSet(int[] arg0, int arg1, int arg2, float arg3, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.ints.IntArrays.ensureOffsetLength, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenCustomHashSet(int[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg3) {
        // Байткод инструкций: 8
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenCustomHashSet(int[] arg0, float arg1, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntOpenCustomHashSet(int[] arg0, it.unimi.dsi.fastutil.ints.IntHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.IntHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.f, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.f, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(it.unimi.dsi.fastutil.ints.IntCollection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntCollection.size, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.ints.AbstractIntSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.ints.AbstractIntSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(int arg0) {
        // Байткод инструкций: 99
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.n, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.mask, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.n, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.minN, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.n, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(int arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.removeNullEntry, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(int arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.ints.IntIterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.f, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.f, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.realSize, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.n, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.mask, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet clone() {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [I.clone
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 35
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.realSize, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.ints.IntIterator.nextInt, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 89
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readInt, it.unimi.dsi.fastutil.ints.IntHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.size, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.f, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.n, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.maxFill, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
