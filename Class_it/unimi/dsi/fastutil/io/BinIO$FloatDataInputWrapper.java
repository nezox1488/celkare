package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/BinIO$FloatDataInputWrapper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class BinIO$FloatDataInputWrapper implements it.unimi.dsi.fastutil.floats.FloatIterator {

    // ========== ПОЛЯ ==========
    private final java.io.DataInput dataInput;
    private boolean toAdvance;
    private boolean endOfProcess;
    private float next;

    // ========== МЕТОДЫ ==========

    public BinIO$FloatDataInputWrapper(java.io.DataInput arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$FloatDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$FloatDataInputWrapper.endOfProcess, it.unimi.dsi.fastutil.io.BinIO$FloatDataInputWrapper.dataInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 47
        // Вызовы методов: java.io.DataInput.readFloat, java.lang.RuntimeException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$FloatDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$FloatDataInputWrapper.endOfProcess, it.unimi.dsi.fastutil.io.BinIO$FloatDataInputWrapper.dataInput, it.unimi.dsi.fastutil.io.BinIO$FloatDataInputWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float nextFloat() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO$FloatDataInputWrapper.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.BinIO$FloatDataInputWrapper.toAdvance, it.unimi.dsi.fastutil.io.BinIO$FloatDataInputWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
