package it.unimi.dsi.fastutil.booleans;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/booleans/BooleanOpenHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BooleanOpenHashSet extends it.unimi.dsi.fastutil.booleans.AbstractBooleanSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient boolean[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;

    // ========== МЕТОДЫ ==========

    public BooleanOpenHashSet(int arg0, float arg1) {
        // Байткод инструкций: 56
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.f, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.n, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.minN, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.mask, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanOpenHashSet(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanOpenHashSet() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanOpenHashSet(java.util.Collection arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.<init>, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanOpenHashSet(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanOpenHashSet(it.unimi.dsi.fastutil.booleans.BooleanCollection arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanCollection.size, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.<init>, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanOpenHashSet(it.unimi.dsi.fastutil.booleans.BooleanCollection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanOpenHashSet(it.unimi.dsi.fastutil.booleans.BooleanIterator arg0, float arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.<init>, it.unimi.dsi.fastutil.booleans.BooleanIterator.hasNext, it.unimi.dsi.fastutil.booleans.BooleanIterator.nextBoolean, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanOpenHashSet(it.unimi.dsi.fastutil.booleans.BooleanIterator arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanOpenHashSet(java.util.Iterator arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanIterators.asBooleanIterator, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanOpenHashSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanIterators.asBooleanIterator, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanOpenHashSet(boolean[] arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.<init>, it.unimi.dsi.fastutil.booleans.BooleanArrays.ensureOffsetLength, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanOpenHashSet(boolean[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanOpenHashSet(boolean[] arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanOpenHashSet(boolean[] arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.containsNull, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.f, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.f, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(it.unimi.dsi.fastutil.booleans.BooleanCollection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanCollection.size, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.ensureCapacity, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.size, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.tryCapacity, it.unimi.dsi.fastutil.booleans.AbstractBooleanSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.ensureCapacity, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.size, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.tryCapacity, it.unimi.dsi.fastutil.booleans.AbstractBooleanSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(boolean arg0) {
        // Байткод инструкций: 85
        // Числовые константы: 262886248, -878682501
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.containsNull, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.key, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.mask, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.size, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 70
        // Числовые константы: 262886248, -878682501
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.key, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.shiftKeys, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.size, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.n, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.minN, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.containsNull, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.key, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.n, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.size, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(boolean arg0) {
        // Байткод инструкций: 66
        // Числовые константы: 262886248, -878682501
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.removeNullEntry, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.containsNull, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.key, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(boolean arg0) {
        // Байткод инструкций: 56
        // Числовые константы: 262886248, -878682501
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.containsNull, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.key, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.size, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.containsNull, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanIterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.size, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.f, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.f, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 84
        // Числовые константы: 262886248, -878682501
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.realSize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.key, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.n, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.mask, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.f, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet clone() {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Z.clone
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.key, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.containsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 38
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.realSize
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.booleans.BooleanIterator.nextBoolean, java.io.ObjectOutputStream.writeBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 87
        // Числовые константы: 262886248, -878682501
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readBoolean и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.size, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.f, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.n, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.maxFill, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.mask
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
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
