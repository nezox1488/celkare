package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharBigArrayBigList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CharBigArrayBigList extends it.unimi.dsi.fastutil.chars.AbstractCharBigList implements java.util.RandomAccess, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353130;
    public static final int DEFAULT_INITIAL_CAPACITY = 10;
    protected transient char[][] instance7;
    protected long size;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected CharBigArrayBigList(char[][] arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractCharBigList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharBigArrayBigList(long arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "Initial capacity (", ") is negative"
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractCharBigList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrays.EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharBigArrayBigList() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractCharBigList.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharBigArrayBigList(it.unimi.dsi.fastutil.chars.CharCollection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharCollection.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.<init>, it.unimi.dsi.fastutil.chars.CharCollection.iterator, it.unimi.dsi.fastutil.chars.CharIterator.hasNext, it.unimi.dsi.fastutil.chars.CharIterator.nextChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharBigArrayBigList(it.unimi.dsi.fastutil.chars.CharBigList arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigList.size64, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.<init>, it.unimi.dsi.fastutil.chars.CharBigList.getElements
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharBigArrayBigList(char[][] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharBigArrayBigList(char[][] arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.<init>, it.unimi.dsi.fastutil.chars.CharBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharBigArrayBigList(java.util.Iterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Character.charValue, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharBigArrayBigList(it.unimi.dsi.fastutil.chars.CharIterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.<init>, it.unimi.dsi.fastutil.chars.CharIterator.hasNext, it.unimi.dsi.fastutil.chars.CharIterator.nextChar, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char[][] elements() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.chars.CharBigArrayBigList wrap(char[][] arg0, long arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "The specified length (", ") is greater than the array si...", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.chars.CharBigArrayBigList wrap(char[][] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void ensureCapacity(long arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.forceCapacity, it.unimi.dsi.fastutil.chars.CharBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a, it.unimi.dsi.fastutil.chars.CharBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void grow(long arg0) {
        // Байткод инструкций: 54
        // Числовые константы: 10, 10
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.chars.CharBigArrays.forceCapacity, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a, it.unimi.dsi.fastutil.chars.CharBigArrays.DEFAULT_EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(long arg0, char arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.grow, it.unimi.dsi.fastutil.chars.CharBigArrays.copy, it.unimi.dsi.fastutil.chars.CharBigArrays.set, it.unimi.dsi.fastutil.chars.CharBigArrays.length и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(char arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.grow, it.unimi.dsi.fastutil.chars.CharBigArrays.set, it.unimi.dsi.fastutil.chars.CharBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char getChar(long arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.chars.CharBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public long indexOf(char arg0) {
        // Байткод инструкций: 25
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastIndexOf(char arg0) {
        // Байткод инструкций: 23
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public char removeChar(long arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.chars.CharBigArrays.get и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean rem(char arg0) {
        // Байткод инструкций: 31
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.indexOf, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.removeChar, it.unimi.dsi.fastutil.chars.CharBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.$assertionsDisabled, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char set(long arg0, char arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.chars.CharBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean removeAll(it.unimi.dsi.fastutil.chars.CharCollection arg0) {
        // Байткод инструкций: 85
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharCollection.contains, it.unimi.dsi.fastutil.BigArrays.index и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 86
        // Числовые константы: 134217728, 134217728, 134217728, 134217728
        // Вызовы методов: java.lang.Character.valueOf, java.util.Collection.contains, it.unimi.dsi.fastutil.BigArrays.index и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.$assertionsDisabled, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long size64() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void size(long arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.ensureCapacity, it.unimi.dsi.fastutil.chars.CharBigArrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trim() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim(long arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.length, java.lang.Math.max, it.unimi.dsi.fastutil.chars.CharBigArrays.trim, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(long arg0, char[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeElements(long arg0, long arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.ensureFromTo, it.unimi.dsi.fastutil.chars.CharBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(long arg0, char[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.chars.CharBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.grow, it.unimi.dsi.fastutil.chars.CharBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.chars.CharBigListIterator listIterator(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.ensureIndex, it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharBigArrayBigList clone() {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.<init>, it.unimi.dsi.fastutil.chars.CharBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(it.unimi.dsi.fastutil.chars.CharBigArrayBigList arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size64, it.unimi.dsi.fastutil.chars.CharBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(it.unimi.dsi.fastutil.chars.CharBigArrayBigList arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size64, it.unimi.dsi.fastutil.chars.CharBigArrays.get, java.lang.Character.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.chars.CharBigArrays.get, java.io.ObjectOutputStream.writeChar
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.chars.CharBigArrays.newBigArray, java.io.ObjectInputStream.readChar, it.unimi.dsi.fastutil.chars.CharBigArrays.set
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.BigListIterator listIterator(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
