package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatConsumer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface FloatConsumer implements java.util.function.Consumer, java.util.function.DoubleConsumer {

    // ========== МЕТОДЫ ==========

    public abstract void accept(float arg0);

    public void accept(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.SafeMath.safeDoubleToFloat, it.unimi.dsi.fastutil.floats.FloatConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void accept(java.lang.Float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Float.floatValue, it.unimi.dsi.fastutil.floats.FloatConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatConsumer andThen(it.unimi.dsi.fastutil.floats.FloatConsumer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Objects.requireNonNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatConsumer andThen(java.util.function.DoubleConsumer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Objects.requireNonNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.function.Consumer andThen(java.util.function.Consumer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.function.Consumer.andThen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void accept(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.function.DoubleConsumer andThen(java.util.function.DoubleConsumer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatConsumer.andThen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$andThen$1(java.util.function.DoubleConsumer arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatConsumer.accept, java.util.function.DoubleConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$andThen$0(it.unimi.dsi.fastutil.floats.FloatConsumer arg0, float arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
