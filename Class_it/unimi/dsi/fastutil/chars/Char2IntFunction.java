package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2IntFunction.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Char2IntFunction implements it.unimi.dsi.fastutil.Function, java.util.function.IntUnaryOperator {

    // ========== МЕТОДЫ ==========

    public int applyAsInt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.SafeMath.safeIntToChar, it.unimi.dsi.fastutil.chars.Char2IntFunction.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int put(char arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract int get(char arg0);

    public int remove(char arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Integer put(java.lang.Character arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Character.charValue, it.unimi.dsi.fastutil.chars.Char2IntFunction.containsKey, java.lang.Integer.intValue, it.unimi.dsi.fastutil.chars.Char2IntFunction.put, java.lang.Integer.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer get(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Character.charValue, it.unimi.dsi.fastutil.chars.Char2IntFunction.get, it.unimi.dsi.fastutil.chars.Char2IntFunction.defaultReturnValue, it.unimi.dsi.fastutil.chars.Char2IntFunction.containsKey, java.lang.Integer.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer remove(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Character.charValue, it.unimi.dsi.fastutil.chars.Char2IntFunction.containsKey, it.unimi.dsi.fastutil.chars.Char2IntFunction.remove, java.lang.Integer.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(char arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Character.charValue, it.unimi.dsi.fastutil.chars.Char2IntFunction.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void defaultReturnValue(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int defaultReturnValue() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntFunction.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntFunction.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntFunction.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
