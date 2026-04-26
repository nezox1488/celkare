package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/UVector32.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class UVector32 {

    // ========== ПОЛЯ ==========
    private int[] buffer;
    private int length;

    // ========== МЕТОДЫ ==========

    public UVector32() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.UVector32.buffer, com.ibm.icu.impl.coll.UVector32.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.impl.coll.UVector32.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.coll.UVector32.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int elementAti(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.coll.UVector32.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int[] getBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.coll.UVector32.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addElement(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.coll.UVector32.ensureAppendCapacity
        // Доступ к полям: com.ibm.icu.impl.coll.UVector32.buffer, com.ibm.icu.impl.coll.UVector32.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setElementAt(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: com.ibm.icu.impl.coll.UVector32.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void insertElementAt(int arg0, int arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.impl.coll.UVector32.ensureAppendCapacity, java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.impl.coll.UVector32.buffer, com.ibm.icu.impl.coll.UVector32.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeAllElements() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.coll.UVector32.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureAppendCapacity() {
        // Байткод инструкций: 41
        // Числовые константы: 65535
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.impl.coll.UVector32.length, com.ibm.icu.impl.coll.UVector32.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
