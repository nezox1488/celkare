package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/ByteOpenCustomHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ByteOpenCustomHashSet extends it.unimi.dsi.fastutil.bytes.AbstractByteSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient byte[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected it.unimi.dsi.fastutil.bytes.ByteHash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;

    // ========== МЕТОДЫ ==========

    public ByteOpenCustomHashSet(int arg0, float arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 59
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByteSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.f, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.n, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.minN, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteOpenCustomHashSet(int arg0, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteOpenCustomHashSet(it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteOpenCustomHashSet(java.util.Collection arg0, float arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteOpenCustomHashSet(java.util.Collection arg0, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteOpenCustomHashSet(it.unimi.dsi.fastutil.bytes.ByteCollection arg0, float arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteCollection.size, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteOpenCustomHashSet(it.unimi.dsi.fastutil.bytes.ByteCollection arg0, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteOpenCustomHashSet(it.unimi.dsi.fastutil.bytes.ByteIterator arg0, float arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteOpenCustomHashSet(it.unimi.dsi.fastutil.bytes.ByteIterator arg0, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteOpenCustomHashSet(java.util.Iterator arg0, float arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators.asByteIterator, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteOpenCustomHashSet(java.util.Iterator arg0, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators.asByteIterator, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteOpenCustomHashSet(byte[] arg0, int arg1, int arg2, float arg3, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.bytes.ByteArrays.ensureOffsetLength, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteOpenCustomHashSet(byte[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg3) {
        // Байткод инструкций: 8
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteOpenCustomHashSet(byte[] arg0, float arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteOpenCustomHashSet(byte[] arg0, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.ByteHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.f, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.f, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(it.unimi.dsi.fastutil.bytes.ByteCollection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteCollection.size, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.bytes.AbstractByteSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.bytes.AbstractByteSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(byte arg0) {
        // Байткод инструкций: 99
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.n, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.mask, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.n, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.minN, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.n, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(byte arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.removeNullEntry, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(byte arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.bytes.ByteIterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.f, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.f, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.realSize, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.n, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.mask, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet clone() {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [B.clone
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 35
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.realSize, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte, java.io.ObjectOutputStream.writeByte
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 89
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readByte, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.size, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.f, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.n, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.maxFill, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.mask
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
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
