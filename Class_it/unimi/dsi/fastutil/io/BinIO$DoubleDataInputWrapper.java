package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/BinIO$DoubleDataInputWrapper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class BinIO$DoubleDataInputWrapper implements it.unimi.dsi.fastutil.doubles.DoubleIterator {

    // ========== ПОЛЯ ==========
    private final java.io.DataInput dataInput;
    private boolean toAdvance;
    private boolean endOfProcess;
    private double next;

    // ========== МЕТОДЫ ==========

    public BinIO$DoubleDataInputWrapper(java.io.DataInput arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$DoubleDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$DoubleDataInputWrapper.endOfProcess, it.unimi.dsi.fastutil.io.BinIO$DoubleDataInputWrapper.dataInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 47
        // Вызовы методов: java.io.DataInput.readDouble, java.lang.RuntimeException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$DoubleDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$DoubleDataInputWrapper.endOfProcess, it.unimi.dsi.fastutil.io.BinIO$DoubleDataInputWrapper.dataInput, it.unimi.dsi.fastutil.io.BinIO$DoubleDataInputWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double nextDouble() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO$DoubleDataInputWrapper.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$DoubleDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$DoubleDataInputWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
