package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/BinIO$LongDataInputWrapper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class BinIO$LongDataInputWrapper implements it.unimi.dsi.fastutil.longs.LongIterator {

    // ========== ПОЛЯ ==========
    private final java.io.DataInput dataInput;
    private boolean toAdvance;
    private boolean endOfProcess;
    private long next;

    // ========== МЕТОДЫ ==========

    public BinIO$LongDataInputWrapper(java.io.DataInput arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$LongDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$LongDataInputWrapper.endOfProcess, it.unimi.dsi.fastutil.io.BinIO$LongDataInputWrapper.dataInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 47
        // Вызовы методов: java.io.DataInput.readLong, java.lang.RuntimeException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$LongDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$LongDataInputWrapper.endOfProcess, it.unimi.dsi.fastutil.io.BinIO$LongDataInputWrapper.dataInput, it.unimi.dsi.fastutil.io.BinIO$LongDataInputWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long nextLong() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO$LongDataInputWrapper.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$LongDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$LongDataInputWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
