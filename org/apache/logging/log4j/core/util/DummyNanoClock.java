package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/DummyNanoClock.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class DummyNanoClock implements org.apache.logging.log4j.core.util.NanoClock {

    // ========== ПОЛЯ ==========
    private final long fixedNanoTime;

    // ========== МЕТОДЫ ==========

    public DummyNanoClock() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.DummyNanoClock.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DummyNanoClock(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.DummyNanoClock.fixedNanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long nanoTime() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.DummyNanoClock.fixedNanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
