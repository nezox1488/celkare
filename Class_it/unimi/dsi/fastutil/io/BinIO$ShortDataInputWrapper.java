package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/BinIO$ShortDataInputWrapper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class BinIO$ShortDataInputWrapper implements it.unimi.dsi.fastutil.shorts.ShortIterator {

    // ========== ПОЛЯ ==========
    private final java.io.DataInput dataInput;
    private boolean toAdvance;
    private boolean endOfProcess;
    private short next;

    // ========== МЕТОДЫ ==========

    public BinIO$ShortDataInputWrapper(java.io.DataInput arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$ShortDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$ShortDataInputWrapper.endOfProcess, it.unimi.dsi.fastutil.io.BinIO$ShortDataInputWrapper.dataInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 47
        // Вызовы методов: java.io.DataInput.readShort, java.lang.RuntimeException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$ShortDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$ShortDataInputWrapper.endOfProcess, it.unimi.dsi.fastutil.io.BinIO$ShortDataInputWrapper.dataInput, it.unimi.dsi.fastutil.io.BinIO$ShortDataInputWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short nextShort() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO$ShortDataInputWrapper.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$ShortDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$ShortDataInputWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
