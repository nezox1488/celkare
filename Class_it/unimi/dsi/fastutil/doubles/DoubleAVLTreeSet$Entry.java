package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleAVLTreeSet$Entry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class DoubleAVLTreeSet$Entry implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final int SUCC_MASK = -2147483648;
    private static final int PRED_MASK = 1073741824;
    private static final int BALANCE_MASK = 255;
    double key;
    it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry left;
    it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry right;
    int info;

    // ========== МЕТОДЫ ==========

    DoubleAVLTreeSet$Entry() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DoubleAVLTreeSet$Entry(double arg0) {
        // Байткод инструкций: 9
        // Числовые константы: -1073741824
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.key, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry left() {
        // Байткод инструкций: 12
        // Числовые константы: 1073741824
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.info, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry right() {
        // Байткод инструкций: 12
        // Числовые константы: -2147483648
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.info, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean pred() {
        // Байткод инструкций: 11
        // Числовые константы: 1073741824
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean succ() {
        // Байткод инструкций: 11
        // Числовые константы: -2147483648
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void pred(boolean arg0) {
        // Байткод инструкций: 18
        // Числовые константы: 1073741824, -1073741825
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void succ(boolean arg0) {
        // Байткод инструкций: 18
        // Числовые константы: -2147483648, 2147483647
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void pred(it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry arg0) {
        // Байткод инструкций: 10
        // Числовые константы: 1073741824
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.info, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void succ(it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry arg0) {
        // Байткод инструкций: 10
        // Числовые константы: -2147483648
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.info, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void left(it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry arg0) {
        // Байткод инструкций: 10
        // Числовые константы: -1073741825
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.info, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void right(it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry arg0) {
        // Байткод инструкций: 10
        // Числовые константы: 2147483647
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.info, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int balance() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void balance(int arg0) {
        // Байткод инструкций: 15
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void incBalance() {
        // Байткод инструкций: 15
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decBalance() {
        // Байткод инструкций: 15
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry next() {
        // Байткод инструкций: 21
        // Числовые константы: -2147483648, 1073741824
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.info, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry prev() {
        // Байткод инструкций: 21
        // Числовые константы: 1073741824, -2147483648
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.info, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry clone() {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.key, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.double2int
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.valueOf
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
