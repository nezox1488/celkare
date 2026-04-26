package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/BinIO$IntDataInputWrapper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class BinIO$IntDataInputWrapper implements it.unimi.dsi.fastutil.ints.IntIterator {

    // ========== ПОЛЯ ==========
    private final java.io.DataInput dataInput;
    private boolean toAdvance;
    private boolean endOfProcess;
    private int next;

    // ========== МЕТОДЫ ==========

    public BinIO$IntDataInputWrapper(java.io.DataInput arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$IntDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$IntDataInputWrapper.endOfProcess, it.unimi.dsi.fastutil.io.BinIO$IntDataInputWrapper.dataInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 47
        // Вызовы методов: java.io.DataInput.readInt, java.lang.RuntimeException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$IntDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$IntDataInputWrapper.endOfProcess, it.unimi.dsi.fastutil.io.BinIO$IntDataInputWrapper.dataInput, it.unimi.dsi.fastutil.io.BinIO$IntDataInputWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextInt() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO$IntDataInputWrapper.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$IntDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$IntDataInputWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
