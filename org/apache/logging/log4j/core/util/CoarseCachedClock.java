package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/CoarseCachedClock.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CoarseCachedClock implements org.apache.logging.log4j.core.util.Clock {

    // ========== ПОЛЯ ==========
    private static volatile org.apache.logging.log4j.core.util.CoarseCachedClock instance;
    private static final java.lang.Object INSTANCE_LOCK;
    private volatile long millis;
    private final java.lang.Thread updater;

    // ========== МЕТОДЫ ==========

    private CoarseCachedClock() {
        // Байткод инструкций: 20
        // Строковые константы: "CoarseCachedClock Updater Thre..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.System.currentTimeMillis, org.apache.logging.log4j.core.util.CoarseCachedClock$1.<init>, java.lang.Thread.setDaemon, java.lang.Thread.start
        // Доступ к полям: org.apache.logging.log4j.core.util.CoarseCachedClock.millis, org.apache.logging.log4j.core.util.CoarseCachedClock.updater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.util.CoarseCachedClock instance() {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.logging.log4j.core.util.CoarseCachedClock.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.CoarseCachedClock.instance, org.apache.logging.log4j.core.util.CoarseCachedClock.INSTANCE_LOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long currentTimeMillis() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.CoarseCachedClock.millis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$002(org.apache.logging.log4j.core.util.CoarseCachedClock arg0, long arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.util.CoarseCachedClock.millis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
