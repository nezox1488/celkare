package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/AbstractShortList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractShortList extends it.unimi.dsi.fastutil.shorts.AbstractShortCollection implements it.unimi.dsi.fastutil.shorts.ShortList, it.unimi.dsi.fastutil.shorts.ShortStack {

    // ========== МЕТОДЫ ==========

    protected AbstractShortList() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureIndex(int arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.shorts.AbstractShortList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureRestrictedIndex(int arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.shorts.AbstractShortList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(int arg0, short arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(short arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.size, it.unimi.dsi.fastutil.shorts.AbstractShortList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short removeShort(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short set(int arg0, short arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean addAll(int arg0, java.util.Collection arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.ensureIndex, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Short.shortValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.size, it.unimi.dsi.fastutil.shorts.AbstractShortList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.shorts.ShortListIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortListIterator listIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortListIterator listIterator(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.ensureIndex, it.unimi.dsi.fastutil.shorts.AbstractShortList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(short arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int indexOf(short arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.listIterator, it.unimi.dsi.fastutil.shorts.ShortListIterator.hasNext, it.unimi.dsi.fastutil.shorts.ShortListIterator.nextShort, it.unimi.dsi.fastutil.shorts.ShortListIterator.previousIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(short arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.size, it.unimi.dsi.fastutil.shorts.AbstractShortList.listIterator, it.unimi.dsi.fastutil.shorts.ShortListIterator.hasPrevious, it.unimi.dsi.fastutil.shorts.ShortListIterator.previousShort, it.unimi.dsi.fastutil.shorts.ShortListIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void size(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.size, it.unimi.dsi.fastutil.shorts.AbstractShortList.add, it.unimi.dsi.fastutil.shorts.AbstractShortList.removeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.shorts.ShortList subList(int arg0, int arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "Start index (", ") is greater than end index (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.ensureIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void removeElements(int arg0, int arg1) {
        // Байткод инструкций: 43
        // Строковые константы: "Start index (", ") is greater than end index (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.ensureIndex, it.unimi.dsi.fastutil.shorts.AbstractShortList.listIterator, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(int arg0, short[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 62
        // Строковые константы: "Offset (", ") is negative", "End index (" и еще 2
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.ensureIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArrayIndexOutOfBoundsException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(int arg0, short[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.addElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(int arg0, short[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 89
        // Строковые константы: "Offset (", ") is negative", "End index (" и еще 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.listIterator, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArrayIndexOutOfBoundsException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.size, it.unimi.dsi.fastutil.shorts.AbstractShortList.removeElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean valEquals(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.iterator, it.unimi.dsi.fastutil.shorts.AbstractShortList.size, it.unimi.dsi.fastutil.shorts.ShortIterator.nextShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.size, java.util.List.size, it.unimi.dsi.fastutil.shorts.AbstractShortList.listIterator, it.unimi.dsi.fastutil.shorts.ShortList.listIterator, it.unimi.dsi.fastutil.shorts.ShortListIterator.nextShort и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(java.util.List arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.listIterator, it.unimi.dsi.fastutil.shorts.ShortList.listIterator, it.unimi.dsi.fastutil.shorts.ShortListIterator.hasNext, it.unimi.dsi.fastutil.shorts.ShortListIterator.nextShort, java.lang.Short.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void push(short arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short popShort() {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.isEmpty, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.AbstractShortList.size, it.unimi.dsi.fastutil.shorts.AbstractShortList.removeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short topShort() {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.isEmpty, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.AbstractShortList.size, it.unimi.dsi.fastutil.shorts.AbstractShortList.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short peekShort(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.size, it.unimi.dsi.fastutil.shorts.AbstractShortList.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean rem(short arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.indexOf, it.unimi.dsi.fastutil.shorts.AbstractShortList.removeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(int arg0, it.unimi.dsi.fastutil.shorts.ShortCollection arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.ensureIndex, it.unimi.dsi.fastutil.shorts.ShortCollection.iterator, it.unimi.dsi.fastutil.shorts.ShortIterator.hasNext, it.unimi.dsi.fastutil.shorts.ShortIterator.nextShort, it.unimi.dsi.fastutil.shorts.AbstractShortList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(int arg0, it.unimi.dsi.fastutil.shorts.ShortList arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(it.unimi.dsi.fastutil.shorts.ShortCollection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.size, it.unimi.dsi.fastutil.shorts.AbstractShortList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(it.unimi.dsi.fastutil.shorts.ShortList arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.size, it.unimi.dsi.fastutil.shorts.AbstractShortList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 48
        // Строковые константы: "[", ", ", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, it.unimi.dsi.fastutil.shorts.AbstractShortList.iterator, it.unimi.dsi.fastutil.shorts.AbstractShortList.size, java.lang.StringBuilder.append, it.unimi.dsi.fastutil.shorts.ShortIterator.nextShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List subList(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.subList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortList.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
