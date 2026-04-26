package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongOpenCustomHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LongOpenCustomHashSet extends it.unimi.dsi.fastutil.longs.AbstractLongSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient long[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected it.unimi.dsi.fastutil.longs.LongHash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;

    // ========== МЕТОДЫ ==========

    public LongOpenCustomHashSet(int arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 59
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.f, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.n, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.minN, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenCustomHashSet(int arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenCustomHashSet(it.unimi.dsi.fastutil.longs.LongHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenCustomHashSet(java.util.Collection arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenCustomHashSet(java.util.Collection arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenCustomHashSet(it.unimi.dsi.fastutil.longs.LongCollection arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongCollection.size, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenCustomHashSet(it.unimi.dsi.fastutil.longs.LongCollection arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenCustomHashSet(it.unimi.dsi.fastutil.longs.LongIterator arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.longs.LongIterator.hasNext, it.unimi.dsi.fastutil.longs.LongIterator.nextLong, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenCustomHashSet(it.unimi.dsi.fastutil.longs.LongIterator arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenCustomHashSet(java.util.Iterator arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongIterators.asLongIterator, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenCustomHashSet(java.util.Iterator arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongIterators.asLongIterator, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenCustomHashSet(long[] arg0, int arg1, int arg2, float arg3, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.longs.LongArrays.ensureOffsetLength, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenCustomHashSet(long[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg3) {
        // Байткод инструкций: 8
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenCustomHashSet(long[] arg0, float arg1, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenCustomHashSet(long[] arg0, it.unimi.dsi.fastutil.longs.LongHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.f, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.f, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(it.unimi.dsi.fastutil.longs.LongCollection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongCollection.size, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.longs.AbstractLongSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.longs.AbstractLongSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(long arg0) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.n, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.mask, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.n, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.minN, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.n, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(long arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.removeNullEntry, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(long arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.longs.LongIterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.f, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.f, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 88
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.realSize, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.n, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.mask, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet clone() {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.realSize, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.LongIterator.nextLong, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 93
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readLong, it.unimi.dsi.fastutil.longs.LongHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.size, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.f, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.n, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.maxFill, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.mask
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
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
