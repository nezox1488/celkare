package it.unimi.dsi.fastutil.booleans;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/booleans/BooleanConsumer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface BooleanConsumer implements java.util.function.Consumer {

    // ========== МЕТОДЫ ==========

    public abstract void accept(boolean arg0);

    public void accept(java.lang.Boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Boolean.booleanValue, it.unimi.dsi.fastutil.booleans.BooleanConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.booleans.BooleanConsumer andThen(it.unimi.dsi.fastutil.booleans.BooleanConsumer arg0) {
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
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$andThen$0(it.unimi.dsi.fastutil.booleans.BooleanConsumer arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
