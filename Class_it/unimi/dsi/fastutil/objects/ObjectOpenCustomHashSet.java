package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectOpenCustomHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ObjectOpenCustomHashSet extends it.unimi.dsi.fastutil.objects.AbstractObjectSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected it.unimi.dsi.fastutil.Hash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;

    // ========== МЕТОДЫ ==========

    public ObjectOpenCustomHashSet(int arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 59
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.f, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.minN, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenCustomHashSet(int arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenCustomHashSet(it.unimi.dsi.fastutil.Hash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenCustomHashSet(java.util.Collection arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenCustomHashSet(java.util.Collection arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenCustomHashSet(it.unimi.dsi.fastutil.objects.ObjectCollection arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectCollection.size, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenCustomHashSet(it.unimi.dsi.fastutil.objects.ObjectCollection arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenCustomHashSet(java.util.Iterator arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenCustomHashSet(java.util.Iterator arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenCustomHashSet(java.lang.Object[] arg0, int arg1, int arg2, float arg3, it.unimi.dsi.fastutil.Hash$Strategy arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.objects.ObjectArrays.ensureOffsetLength, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenCustomHashSet(java.lang.Object[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.Hash$Strategy arg3) {
        // Байткод инструкций: 8
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenCustomHashSet(java.lang.Object[] arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenCustomHashSet(java.lang.Object[] arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.Hash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.f, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.f, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractObjectSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 99
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object addOrGet(java.lang.Object arg0) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.mask, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.minN, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.removeNullEntry, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectIterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.f, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.f, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.realSize, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.mask, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet clone() {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.realSize, it.unimi.dsi.fastutil.Hash$Strategy.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.ObjectIterator.next, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 89
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, it.unimi.dsi.fastutil.Hash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.size, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.f, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.maxFill, it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.mask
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
