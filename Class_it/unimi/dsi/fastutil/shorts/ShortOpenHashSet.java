package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/ShortOpenHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ShortOpenHashSet extends it.unimi.dsi.fastutil.shorts.AbstractShortSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient short[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;

    // ========== МЕТОДЫ ==========

    public ShortOpenHashSet(int arg0, float arg1) {
        // Байткод инструкций: 56
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.f, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.n, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.minN, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.mask, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortOpenHashSet(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortOpenHashSet() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortOpenHashSet(java.util.Collection arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.<init>, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortOpenHashSet(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortOpenHashSet(it.unimi.dsi.fastutil.shorts.ShortCollection arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortCollection.size, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.<init>, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortOpenHashSet(it.unimi.dsi.fastutil.shorts.ShortCollection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortOpenHashSet(it.unimi.dsi.fastutil.shorts.ShortIterator arg0, float arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.<init>, it.unimi.dsi.fastutil.shorts.ShortIterator.hasNext, it.unimi.dsi.fastutil.shorts.ShortIterator.nextShort, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortOpenHashSet(it.unimi.dsi.fastutil.shorts.ShortIterator arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortOpenHashSet(java.util.Iterator arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortIterators.asShortIterator, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortOpenHashSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortIterators.asShortIterator, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortOpenHashSet(short[] arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.<init>, it.unimi.dsi.fastutil.shorts.ShortArrays.ensureOffsetLength, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortOpenHashSet(short[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortOpenHashSet(short[] arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortOpenHashSet(short[] arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.containsNull, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.f, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.f, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(it.unimi.dsi.fastutil.shorts.ShortCollection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortCollection.size, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.ensureCapacity, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.tryCapacity, it.unimi.dsi.fastutil.shorts.AbstractShortSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.ensureCapacity, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.tryCapacity, it.unimi.dsi.fastutil.shorts.AbstractShortSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(short arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.containsNull, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.mask, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.shiftKeys, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.n, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.minN, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.containsNull, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.n, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(short arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.containsNull, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(short arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.containsNull, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.containsNull, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.shorts.ShortIterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.f, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.f, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.realSize, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.n, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.mask, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.f, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.shorts.ShortOpenHashSet clone() {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [S.clone
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.containsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.realSize
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.shorts.ShortIterator.nextShort, java.io.ObjectOutputStream.writeShort
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 82
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readShort, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.size, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.f, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.n, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.maxFill, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.mask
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
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
