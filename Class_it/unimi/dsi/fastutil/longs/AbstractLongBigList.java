package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/AbstractLongBigList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractLongBigList extends it.unimi.dsi.fastutil.longs.AbstractLongCollection implements it.unimi.dsi.fastutil.longs.LongBigList, it.unimi.dsi.fastutil.longs.LongStack {

    // ========== МЕТОДЫ ==========

    protected AbstractLongBigList() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureIndex(long arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.longs.AbstractLongBigList.size64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureRestrictedIndex(long arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.longs.AbstractLongBigList.size64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(long arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(long arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.size64, it.unimi.dsi.fastutil.longs.AbstractLongBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long removeLong(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long set(long arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean addAll(long arg0, java.util.Collection arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.ensureIndex, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, it.unimi.dsi.fastutil.longs.AbstractLongBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.size64, it.unimi.dsi.fastutil.longs.AbstractLongBigList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.longs.LongBigListIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongBigListIterator listIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongBigListIterator listIterator(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.ensureIndex, it.unimi.dsi.fastutil.longs.AbstractLongBigList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long indexOf(long arg0) {
        // Байткод инструкций: 20
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.listIterator, it.unimi.dsi.fastutil.longs.LongBigListIterator.hasNext, it.unimi.dsi.fastutil.longs.LongBigListIterator.nextLong, it.unimi.dsi.fastutil.longs.LongBigListIterator.previousIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastIndexOf(long arg0) {
        // Байткод инструкций: 22
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.size64, it.unimi.dsi.fastutil.longs.AbstractLongBigList.listIterator, it.unimi.dsi.fastutil.longs.LongBigListIterator.hasPrevious, it.unimi.dsi.fastutil.longs.LongBigListIterator.previousLong, it.unimi.dsi.fastutil.longs.LongBigListIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void size(long arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.size64, it.unimi.dsi.fastutil.longs.AbstractLongBigList.add, it.unimi.dsi.fastutil.longs.AbstractLongBigList.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongBigList subList(long arg0, long arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "Start index (", ") is greater than end index (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.ensureIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void removeElements(long arg0, long arg1) {
        // Байткод инструкций: 50
        // Строковые константы: "Start index (", ") is greater than end index (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.ensureIndex, it.unimi.dsi.fastutil.longs.AbstractLongBigList.listIterator, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(long arg0, long[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.ensureIndex, it.unimi.dsi.fastutil.longs.LongBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.longs.LongBigArrays.get, it.unimi.dsi.fastutil.longs.AbstractLongBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(long arg0, long[][] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.length, it.unimi.dsi.fastutil.longs.AbstractLongBigList.addElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(long arg0, long[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 57
        // Строковые константы: "End index (", ") is greater than list size (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.listIterator, it.unimi.dsi.fastutil.longs.LongBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.longs.AbstractLongBigList.size64, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.size64, it.unimi.dsi.fastutil.longs.AbstractLongBigList.removeElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 6
        // Числовые константы: 2147483647
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.size64, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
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
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.iterator, it.unimi.dsi.fastutil.longs.AbstractLongBigList.size64, it.unimi.dsi.fastutil.longs.LongIterator.nextLong, it.unimi.dsi.fastutil.HashCommon.long2int
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 84
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.size64, it.unimi.dsi.fastutil.BigList.size64, it.unimi.dsi.fastutil.longs.AbstractLongBigList.listIterator, it.unimi.dsi.fastutil.longs.LongBigList.listIterator, it.unimi.dsi.fastutil.longs.LongBigListIterator.nextLong и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(it.unimi.dsi.fastutil.BigList arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.listIterator, it.unimi.dsi.fastutil.longs.LongBigList.listIterator, it.unimi.dsi.fastutil.longs.LongBigListIterator.hasNext, it.unimi.dsi.fastutil.longs.LongBigListIterator.nextLong, java.lang.Long.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void push(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long popLong() {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.isEmpty, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.AbstractLongBigList.size64, it.unimi.dsi.fastutil.longs.AbstractLongBigList.removeLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long topLong() {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.isEmpty, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.AbstractLongBigList.size64, it.unimi.dsi.fastutil.longs.AbstractLongBigList.getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long peekLong(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.size64, it.unimi.dsi.fastutil.longs.AbstractLongBigList.getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean rem(long arg0) {
        // Байткод инструкций: 17
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.indexOf, it.unimi.dsi.fastutil.longs.AbstractLongBigList.removeLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(long arg0, it.unimi.dsi.fastutil.longs.LongCollection arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(long arg0, it.unimi.dsi.fastutil.longs.LongBigList arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(it.unimi.dsi.fastutil.longs.LongCollection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.size64, it.unimi.dsi.fastutil.longs.AbstractLongBigList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(it.unimi.dsi.fastutil.longs.LongBigList arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.size64, it.unimi.dsi.fastutil.longs.AbstractLongBigList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void add(long arg0, java.lang.Long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Long.longValue, it.unimi.dsi.fastutil.longs.AbstractLongBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Long set(long arg0, java.lang.Long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Long.longValue, it.unimi.dsi.fastutil.longs.AbstractLongBigList.set, java.lang.Long.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long get(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.getLong, java.lang.Long.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long indexOf(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Long.longValue, it.unimi.dsi.fastutil.longs.AbstractLongBigList.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastIndexOf(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Long.longValue, it.unimi.dsi.fastutil.longs.AbstractLongBigList.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Long remove(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.removeLong, java.lang.Long.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void push(java.lang.Long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Long.longValue, it.unimi.dsi.fastutil.longs.AbstractLongBigList.push
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Long pop() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.popLong, java.lang.Long.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long top() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.topLong, java.lang.Long.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long peek(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.peekLong, java.lang.Long.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 53
        // Строковые константы: "[", ", ", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, it.unimi.dsi.fastutil.longs.AbstractLongBigList.iterator, it.unimi.dsi.fastutil.longs.AbstractLongBigList.size64, java.lang.StringBuilder.append, it.unimi.dsi.fastutil.longs.LongIterator.nextLong и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.BigList subList(long arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.subList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.BigListIterator listIterator(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.BigListIterator listIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void add(long arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object set(long arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object peek(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.peek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object top() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object pop() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.pop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void push(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongBigList.push
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
