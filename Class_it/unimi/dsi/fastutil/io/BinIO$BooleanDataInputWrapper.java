package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/BinIO$BooleanDataInputWrapper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class BinIO$BooleanDataInputWrapper implements it.unimi.dsi.fastutil.booleans.BooleanIterator {

    // ========== ПОЛЯ ==========
    private final java.io.DataInput dataInput;
    private boolean toAdvance;
    private boolean endOfProcess;
    private boolean next;

    // ========== МЕТОДЫ ==========

    public BinIO$BooleanDataInputWrapper(java.io.DataInput arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$BooleanDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$BooleanDataInputWrapper.endOfProcess, it.unimi.dsi.fastutil.io.BinIO$BooleanDataInputWrapper.dataInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 47
        // Вызовы методов: java.io.DataInput.readBoolean, java.lang.RuntimeException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$BooleanDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$BooleanDataInputWrapper.endOfProcess, it.unimi.dsi.fastutil.io.BinIO$BooleanDataInputWrapper.dataInput, it.unimi.dsi.fastutil.io.BinIO$BooleanDataInputWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean nextBoolean() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO$BooleanDataInputWrapper.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$BooleanDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$BooleanDataInputWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
