package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/CollationKeys$SortKeyByteSink.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class CollationKeys$SortKeyByteSink {

    // ========== ПОЛЯ ==========
    protected byte[] buffer_;
    private int appended_;

    // ========== МЕТОДЫ ==========

    public CollationKeys$SortKeyByteSink(byte[] arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink.appended_, com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink.buffer_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setBufferAndAppended(byte[] arg0, int arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink.buffer_, com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink.appended_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void Append(byte[] arg0, int arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.System.arraycopy, com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink.AppendBeyondCapacity
        // Доступ к полям: com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink.appended_, com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink.buffer_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void Append(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink.Resize
        // Доступ к полям: com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink.appended_, com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink.buffer_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int NumberOfBytesAppended() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink.appended_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int GetRemainingCapacity() {
        // Байткод инструкций: 7
        // Доступ к полям: com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink.buffer_, com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink.appended_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean Overflowed() {
        // Байткод инструкций: 12
        // Доступ к полям: com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink.appended_, com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink.buffer_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract void AppendBeyondCapacity(byte[] arg0, int arg1, int arg2, int arg3);

    protected abstract boolean Resize(int arg0, int arg1);

}
