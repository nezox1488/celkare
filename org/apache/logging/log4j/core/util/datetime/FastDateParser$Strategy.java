package org.apache.logging.log4j.core.util.datetime;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/datetime/FastDateParser$Strategy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class FastDateParser$Strategy {

    // ========== МЕТОДЫ ==========

    private FastDateParser$Strategy() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isNumber() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    abstract boolean parse(org.apache.logging.log4j.core.util.datetime.FastDateParser arg0, java.util.Calendar arg1, java.lang.String arg2, java.text.ParsePosition arg3, int arg4);

    FastDateParser$Strategy(org.apache.logging.log4j.core.util.datetime.FastDateParser$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
