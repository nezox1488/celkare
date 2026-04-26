package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/BidiRun.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class BidiRun {

    // ========== ПОЛЯ ==========
    int start;
    int limit;
    int insertRemove;
    byte level;

    // ========== МЕТОДЫ ==========

    BidiRun() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.BidiRun.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    BidiRun(int arg0, int arg1, byte arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.BidiRun.start, com.ibm.icu.text.BidiRun.limit, com.ibm.icu.text.BidiRun.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void copyFrom(com.ibm.icu.text.BidiRun arg0) {
        // Байткод инструкций: 17
        // Доступ к полям: com.ibm.icu.text.BidiRun.start, com.ibm.icu.text.BidiRun.limit, com.ibm.icu.text.BidiRun.level, com.ibm.icu.text.BidiRun.insertRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getStart() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.BidiRun.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLimit() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.BidiRun.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLength() {
        // Байткод инструкций: 6
        // Доступ к полям: com.ibm.icu.text.BidiRun.limit, com.ibm.icu.text.BidiRun.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte getEmbeddingLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.BidiRun.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isOddRun() {
        // Байткод инструкций: 12
        // Доступ к полям: com.ibm.icu.text.BidiRun.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEvenRun() {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.text.BidiRun.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte getDirection() {
        // Байткод инструкций: 6
        // Доступ к полям: com.ibm.icu.text.BidiRun.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 20
        // Строковые константы: "BidiRun ", " - ", " @ "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.text.BidiRun.start, com.ibm.icu.text.BidiRun.limit, com.ibm.icu.text.BidiRun.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
