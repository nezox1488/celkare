package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2LongAVLTreeMap$Entry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Double2LongAVLTreeMap$Entry extends it.unimi.dsi.fastutil.doubles.AbstractDouble2LongMap$BasicEntry implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final int SUCC_MASK = -2147483648;
    private static final int PRED_MASK = 1073741824;
    private static final int BALANCE_MASK = 255;
    it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry left;
    it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry right;
    int info;

    // ========== МЕТОДЫ ==========

    Double2LongAVLTreeMap$Entry() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2LongMap$BasicEntry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Double2LongAVLTreeMap$Entry(double arg0, long arg1) {
        // Байткод инструкций: 8
        // Числовые константы: -1073741824
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2LongMap$BasicEntry.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry left() {
        // Байткод инструкций: 12
        // Числовые константы: 1073741824
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.info, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry right() {
        // Байткод инструкций: 12
        // Числовые константы: -2147483648
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.info, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean pred() {
        // Байткод инструкций: 11
        // Числовые константы: 1073741824
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean succ() {
        // Байткод инструкций: 11
        // Числовые константы: -2147483648
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void pred(boolean arg0) {
        // Байткод инструкций: 18
        // Числовые константы: 1073741824, -1073741825
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void succ(boolean arg0) {
        // Байткод инструкций: 18
        // Числовые константы: -2147483648, 2147483647
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void pred(it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 10
        // Числовые константы: 1073741824
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.info, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void succ(it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 10
        // Числовые константы: -2147483648
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.info, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void left(it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 10
        // Числовые константы: -1073741825
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.info, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void right(it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 10
        // Числовые константы: 2147483647
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.info, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int balance() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void balance(int arg0) {
        // Байткод инструкций: 15
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void incBalance() {
        // Байткод инструкций: 15
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decBalance() {
        // Байткод инструкций: 15
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry next() {
        // Байткод инструкций: 21
        // Числовые константы: -2147483648, 1073741824
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.info, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry prev() {
        // Байткод инструкций: 21
        // Числовые константы: 1073741824, -2147483648
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.info, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long setValue(long arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry clone() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.value, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.util.Map$Entry.getKey, java.lang.Double.doubleValue, java.util.Map$Entry.getValue, java.lang.Long.longValue
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.double2int, it.unimi.dsi.fastutil.HashCommon.long2int
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: "=>"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
