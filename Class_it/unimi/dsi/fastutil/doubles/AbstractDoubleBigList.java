package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/AbstractDoubleBigList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractDoubleBigList extends it.unimi.dsi.fastutil.doubles.AbstractDoubleCollection implements it.unimi.dsi.fastutil.doubles.DoubleBigList, it.unimi.dsi.fastutil.doubles.DoubleStack {

    // ========== МЕТОДЫ ==========

    protected AbstractDoubleBigList() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureIndex(long arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.size64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureRestrictedIndex(long arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.size64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(long arg0, double arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(double arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.size64, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double removeDouble(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double set(long arg0, double arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean addAll(long arg0, java.util.Collection arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.ensureIndex, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.size64, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleBigListIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleBigListIterator listIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleBigListIterator listIterator(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.ensureIndex, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(double arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long indexOf(double arg0) {
        // Байткод инструкций: 22
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.listIterator, it.unimi.dsi.fastutil.doubles.DoubleBigListIterator.hasNext, it.unimi.dsi.fastutil.doubles.DoubleBigListIterator.nextDouble, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.DoubleBigListIterator.previousIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastIndexOf(double arg0) {
        // Байткод инструкций: 24
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.size64, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.listIterator, it.unimi.dsi.fastutil.doubles.DoubleBigListIterator.hasPrevious, it.unimi.dsi.fastutil.doubles.DoubleBigListIterator.previousDouble, java.lang.Double.doubleToLongBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void size(long arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.size64, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.add, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.DoubleBigList subList(long arg0, long arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "Start index (", ") is greater than end index (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.ensureIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void removeElements(long arg0, long arg1) {
        // Байткод инструкций: 50
        // Строковые константы: "Start index (", ") is greater than end index (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.ensureIndex, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.listIterator, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(long arg0, double[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.ensureIndex, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addElements(long arg0, double[][] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.length, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.addElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getElements(long arg0, double[][] arg1, long arg2, long arg3) {
        // Байткод инструкций: 57
        // Строковые константы: "End index (", ") is greater than list size (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.listIterator, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.size64, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.size64, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.removeElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 6
        // Числовые константы: 2147483647
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.size64, java.lang.Math.min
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
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.iterator, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.size64, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble, it.unimi.dsi.fastutil.HashCommon.double2int
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 84
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.size64, it.unimi.dsi.fastutil.BigList.size64, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.listIterator, it.unimi.dsi.fastutil.doubles.DoubleBigList.listIterator, it.unimi.dsi.fastutil.doubles.DoubleBigListIterator.nextDouble и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(it.unimi.dsi.fastutil.BigList arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.listIterator, it.unimi.dsi.fastutil.doubles.DoubleBigList.listIterator, it.unimi.dsi.fastutil.doubles.DoubleBigListIterator.hasNext, it.unimi.dsi.fastutil.doubles.DoubleBigListIterator.nextDouble, java.lang.Double.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void push(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double popDouble() {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.isEmpty, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.size64, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.removeDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double topDouble() {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.isEmpty, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.size64, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.getDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double peekDouble(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.size64, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.getDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean rem(double arg0) {
        // Байткод инструкций: 17
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.indexOf, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.removeDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(long arg0, it.unimi.dsi.fastutil.doubles.DoubleCollection arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(long arg0, it.unimi.dsi.fastutil.doubles.DoubleBigList arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.size64, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(it.unimi.dsi.fastutil.doubles.DoubleBigList arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.size64, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void add(long arg0, java.lang.Double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Double.doubleValue, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Double set(long arg0, java.lang.Double arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Double.doubleValue, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.set, java.lang.Double.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Double get(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.getDouble, java.lang.Double.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long indexOf(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Double.doubleValue, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastIndexOf(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Double.doubleValue, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Double remove(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.removeDouble, java.lang.Double.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void push(java.lang.Double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Double.doubleValue, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.push
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Double pop() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.popDouble, java.lang.Double.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Double top() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.topDouble, java.lang.Double.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Double peek(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.peekDouble, java.lang.Double.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 53
        // Строковые константы: "[", ", ", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.iterator, it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.size64, java.lang.StringBuilder.append, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.BigList subList(long arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.subList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.BigListIterator listIterator(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.BigListIterator listIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void add(long arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object set(long arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object peek(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.peek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object top() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object pop() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.pop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void push(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleBigList.push
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
