package it.unimi.dsi.fastutil.booleans;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/booleans/AbstractBooleanList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractBooleanList extends it.unimi.dsi.fastutil.booleans.AbstractBooleanCollection implements it.unimi.dsi.fastutil.booleans.BooleanList, it.unimi.dsi.fastutil.booleans.BooleanStack {

    // ========== МЕТОДЫ ==========

    protected AbstractBooleanList() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureIndex(int arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureRestrictedIndex(int arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(int arg0, boolean arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.size, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeBoolean(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean set(int arg0, boolean arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(int arg0, java.util.Collection arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.ensureIndex, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Boolean.booleanValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.size, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanListIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanListIterator listIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanListIterator listIterator(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.ensureIndex, it.unimi.dsi.fastutil.booleans.AbstractBooleanList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(boolean arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int indexOf(boolean arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.listIterator, it.unimi.dsi.fastutil.booleans.BooleanListIterator.hasNext, it.unimi.dsi.fastutil.booleans.BooleanListIterator.nextBoolean, it.unimi.dsi.fastutil.booleans.BooleanListIterator.previousIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(boolean arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.size, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.listIterator, it.unimi.dsi.fastutil.booleans.BooleanListIterator.hasPrevious, it.unimi.dsi.fastutil.booleans.BooleanListIterator.previousBoolean, it.unimi.dsi.fastutil.booleans.BooleanListIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void size(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.size, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.add, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.removeBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.booleans.BooleanList subList(int arg0, int arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "Start index (", ") is greater than end index (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.ensureIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void removeElements(int arg0, int arg1) {
        // Байткод инструкций: 43
        // Строковые константы: "Start index (", ") is greater than end index (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.ensureIndex, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.listIterator, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(int arg0, boolean[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 62
        // Строковые константы: "Offset (", ") is negative", "End index (" и еще 2
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.ensureIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArrayIndexOutOfBoundsException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(int arg0, boolean[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.addElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(int arg0, boolean[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 89
        // Строковые константы: "Offset (", ") is negative", "End index (" и еще 5
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.listIterator, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArrayIndexOutOfBoundsException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.size, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.removeElements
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
        // Байткод инструкций: 31
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.iterator, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.size, it.unimi.dsi.fastutil.booleans.BooleanIterator.nextBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.size, java.util.List.size, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.listIterator, it.unimi.dsi.fastutil.booleans.BooleanList.listIterator, it.unimi.dsi.fastutil.booleans.BooleanListIterator.nextBoolean и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(java.util.List arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.listIterator, it.unimi.dsi.fastutil.booleans.BooleanList.listIterator, it.unimi.dsi.fastutil.booleans.BooleanListIterator.hasNext, it.unimi.dsi.fastutil.booleans.BooleanListIterator.nextBoolean, java.lang.Boolean.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void push(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean popBoolean() {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.isEmpty, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.size, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.removeBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean topBoolean() {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.isEmpty, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.size, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean peekBoolean(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.size, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean rem(boolean arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.indexOf, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.removeBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(int arg0, it.unimi.dsi.fastutil.booleans.BooleanCollection arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.ensureIndex, it.unimi.dsi.fastutil.booleans.BooleanCollection.iterator, it.unimi.dsi.fastutil.booleans.BooleanIterator.hasNext, it.unimi.dsi.fastutil.booleans.BooleanIterator.nextBoolean, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(int arg0, it.unimi.dsi.fastutil.booleans.BooleanList arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(it.unimi.dsi.fastutil.booleans.BooleanCollection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.size, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(it.unimi.dsi.fastutil.booleans.BooleanList arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.size, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 48
        // Строковые константы: "[", ", ", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.iterator, it.unimi.dsi.fastutil.booleans.AbstractBooleanList.size, java.lang.StringBuilder.append, it.unimi.dsi.fastutil.booleans.BooleanIterator.nextBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List subList(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.subList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanList.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
