package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/BinIO$ByteDataInputWrapper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class BinIO$ByteDataInputWrapper implements it.unimi.dsi.fastutil.bytes.ByteIterator {

    // ========== ПОЛЯ ==========
    private final java.io.DataInput dataInput;
    private boolean toAdvance;
    private boolean endOfProcess;
    private byte next;

    // ========== МЕТОДЫ ==========

    public BinIO$ByteDataInputWrapper(java.io.DataInput arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$ByteDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$ByteDataInputWrapper.endOfProcess, it.unimi.dsi.fastutil.io.BinIO$ByteDataInputWrapper.dataInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 47
        // Вызовы методов: java.io.DataInput.readByte, java.lang.RuntimeException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$ByteDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$ByteDataInputWrapper.endOfProcess, it.unimi.dsi.fastutil.io.BinIO$ByteDataInputWrapper.dataInput, it.unimi.dsi.fastutil.io.BinIO$ByteDataInputWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte nextByte() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO$ByteDataInputWrapper.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$ByteDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$ByteDataInputWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
