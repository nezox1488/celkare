package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/Short2FloatFunction.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Short2FloatFunction implements it.unimi.dsi.fastutil.Function, java.util.function.IntToDoubleFunction {

    // ========== МЕТОДЫ ==========

    public double applyAsDouble(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.SafeMath.safeIntToShort, it.unimi.dsi.fastutil.shorts.Short2FloatFunction.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public float put(short arg0, float arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public abstract float get(short arg0);

    public float remove(short arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.Float put(java.lang.Short arg0, java.lang.Float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Short.shortValue, it.unimi.dsi.fastutil.shorts.Short2FloatFunction.containsKey, java.lang.Float.floatValue, it.unimi.dsi.fastutil.shorts.Short2FloatFunction.put, java.lang.Float.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Float get(java.lang.Object arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Short.shortValue, it.unimi.dsi.fastutil.shorts.Short2FloatFunction.get, it.unimi.dsi.fastutil.shorts.Short2FloatFunction.defaultReturnValue, it.unimi.dsi.fastutil.shorts.Short2FloatFunction.containsKey, java.lang.Float.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Float remove(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Short.shortValue, it.unimi.dsi.fastutil.shorts.Short2FloatFunction.containsKey, it.unimi.dsi.fastutil.shorts.Short2FloatFunction.remove, java.lang.Float.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(short arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Short.shortValue, it.unimi.dsi.fastutil.shorts.Short2FloatFunction.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void defaultReturnValue(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float defaultReturnValue() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2FloatFunction.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2FloatFunction.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2FloatFunction.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
