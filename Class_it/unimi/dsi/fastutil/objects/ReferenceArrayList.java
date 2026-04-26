package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ReferenceArrayList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ReferenceArrayList extends it.unimi.dsi.fastutil.objects.AbstractReferenceList implements java.util.RandomAccess, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353131;
    public static final int DEFAULT_INITIAL_CAPACITY = 10;
    protected final boolean wrapped;
    protected transient java.lang.Object[] instance7;
    protected int size;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected ReferenceArrayList(java.lang.Object[] arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReferenceList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.a, it.unimi.dsi.fastutil.objects.ReferenceArrayList.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceArrayList(int arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "Initial capacity (", ") is negative"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReferenceList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.objects.ReferenceArrayList.a, it.unimi.dsi.fastutil.objects.ReferenceArrayList.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceArrayList() {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReferenceList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrays.DEFAULT_EMPTY_ARRAY, it.unimi.dsi.fastutil.objects.ReferenceArrayList.a, it.unimi.dsi.fastutil.objects.ReferenceArrayList.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceArrayList(java.util.Collection arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.<init>, java.util.Collection.iterator, it.unimi.dsi.fastutil.objects.ObjectIterators.unwrap
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.a, it.unimi.dsi.fastutil.objects.ReferenceArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceArrayList(it.unimi.dsi.fastutil.objects.ReferenceCollection arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceCollection.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.<init>, it.unimi.dsi.fastutil.objects.ReferenceCollection.iterator, it.unimi.dsi.fastutil.objects.ObjectIterators.unwrap
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.a, it.unimi.dsi.fastutil.objects.ReferenceArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceArrayList(it.unimi.dsi.fastutil.objects.ReferenceList arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceList.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.<init>, it.unimi.dsi.fastutil.objects.ReferenceList.getElements
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.a, it.unimi.dsi.fastutil.objects.ReferenceArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceArrayList(java.lang.Object[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceArrayList(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceArrayList.<init>, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.a, it.unimi.dsi.fastutil.objects.ReferenceArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceArrayList(java.util.Iterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceArrayList.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, it.unimi.dsi.fastutil.objects.ReferenceArrayList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceArrayList(it.unimi.dsi.fastutil.objects.ObjectIterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceArrayList.<init>, it.unimi.dsi.fastutil.objects.ObjectIterator.hasNext, it.unimi.dsi.fastutil.objects.ObjectIterator.next, it.unimi.dsi.fastutil.objects.ReferenceArrayList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object[] elements() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.objects.ReferenceArrayList wrap(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "The specified length (", ") is greater than the array si...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.objects.ReferenceArrayList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.objects.ReferenceArrayList wrap(java.lang.Object[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceArrayList.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void ensureCapacity(int arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.ensureCapacity, java.lang.System.arraycopy, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.a, it.unimi.dsi.fastutil.objects.ObjectArrays.DEFAULT_EMPTY_ARRAY, it.unimi.dsi.fastutil.objects.ReferenceArrayList.wrapped, it.unimi.dsi.fastutil.objects.ReferenceArrayList.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void grow(int arg0) {
        // Байткод инструкций: 79
        // Числовые константы: 2147483639
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, it.unimi.dsi.fastutil.objects.ObjectArrays.forceCapacity, java.lang.System.arraycopy, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.a, it.unimi.dsi.fastutil.objects.ObjectArrays.DEFAULT_EMPTY_ARRAY, it.unimi.dsi.fastutil.objects.ReferenceArrayList.wrapped, it.unimi.dsi.fastutil.objects.ReferenceArrayList.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceArrayList.ensureIndex, it.unimi.dsi.fastutil.objects.ReferenceArrayList.grow, java.lang.System.arraycopy, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.a, it.unimi.dsi.fastutil.objects.ReferenceArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceArrayList.grow, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.a, it.unimi.dsi.fastutil.objects.ReferenceArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int indexOf(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object remove(int arg0) {
        // Байткод инструкций: 74
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.a, it.unimi.dsi.fastutil.objects.ReferenceArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceArrayList.indexOf, it.unimi.dsi.fastutil.objects.ReferenceArrayList.remove, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.$assertionsDisabled, it.unimi.dsi.fastutil.objects.ReferenceArrayList.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object set(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Arrays.fill, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.a, it.unimi.dsi.fastutil.objects.ReferenceArrayList.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void size(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceArrayList.ensureCapacity, java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.a, it.unimi.dsi.fastutil.objects.ReferenceArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trim() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceArrayList.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim(int arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Math.max, java.lang.System.arraycopy, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.a, it.unimi.dsi.fastutil.objects.ReferenceArrayList.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(int arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.ensureOffsetLength, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeElements(int arg0, int arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: it.unimi.dsi.fastutil.Arrays.ensureFromTo, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(int arg0, java.lang.Object[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceArrayList.ensureIndex, it.unimi.dsi.fastutil.objects.ObjectArrays.ensureOffsetLength, it.unimi.dsi.fastutil.objects.ReferenceArrayList.grow, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Collection.contains, java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.a, it.unimi.dsi.fastutil.objects.ReferenceArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectListIterator listIterator(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceArrayList.ensureIndex, it.unimi.dsi.fastutil.objects.ReferenceArrayList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceArrayList clone() {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceArrayList.<init>, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(it.unimi.dsi.fastutil.objects.ReferenceArrayList arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceArrayList.size
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceArrayList.size, it.unimi.dsi.fastutil.objects.ReferenceArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceArrayList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceArrayList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
