package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/ByteConsumer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ByteConsumer implements java.util.function.Consumer, java.util.function.IntConsumer {

    // ========== МЕТОДЫ ==========

    public abstract void accept(byte arg0);

    public void accept(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.SafeMath.safeIntToByte, it.unimi.dsi.fastutil.bytes.ByteConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void accept(java.lang.Byte arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Byte.byteValue, it.unimi.dsi.fastutil.bytes.ByteConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.ByteConsumer andThen(it.unimi.dsi.fastutil.bytes.ByteConsumer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Objects.requireNonNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteConsumer andThen(java.util.function.IntConsumer arg0) {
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
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.function.IntConsumer andThen(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteConsumer.andThen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$andThen$1(java.util.function.IntConsumer arg0, byte arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteConsumer.accept, java.util.function.IntConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$andThen$0(it.unimi.dsi.fastutil.bytes.ByteConsumer arg0, byte arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
