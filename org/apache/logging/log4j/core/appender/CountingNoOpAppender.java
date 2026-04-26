package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/CountingNoOpAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CountingNoOpAppender extends org.apache.logging.log4j.core.appender.AbstractAppender {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.atomic.AtomicLong total;

    // ========== МЕТОДЫ ==========

    public CountingNoOpAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender.<init>, java.util.concurrent.atomic.AtomicLong.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.CountingNoOpAppender.total
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getCount() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: org.apache.logging.log4j.core.appender.CountingNoOpAppender.total
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void append(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.incrementAndGet
        // Доступ к полям: org.apache.logging.log4j.core.appender.CountingNoOpAppender.total
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.CountingNoOpAppender createAppender(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Objects.requireNonNull, org.apache.logging.log4j.core.appender.CountingNoOpAppender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
