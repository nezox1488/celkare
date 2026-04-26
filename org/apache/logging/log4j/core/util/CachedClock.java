package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/CachedClock.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CachedClock implements org.apache.logging.log4j.core.util.Clock {

    // ========== ПОЛЯ ==========
    private static final int UPDATE_THRESHOLD = 1000;
    private static volatile org.apache.logging.log4j.core.util.CachedClock instance;
    private static final java.lang.Object INSTANCE_LOCK;
    private volatile long millis;
    private short count;

    // ========== МЕТОДЫ ==========

    private CachedClock() {
        // Байткод инструкций: 23
        // Строковые константы: "CachedClock Updater Thread"
        // Вызовы методов: java.lang.Object.<init>, java.lang.System.currentTimeMillis, org.apache.logging.log4j.core.util.CachedClock$1.<init>, org.apache.logging.log4j.core.util.Log4jThread.<init>, java.lang.Thread.setDaemon
        // Доступ к полям: org.apache.logging.log4j.core.util.CachedClock.millis, org.apache.logging.log4j.core.util.CachedClock.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.util.CachedClock instance() {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.logging.log4j.core.util.CachedClock.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.CachedClock.instance, org.apache.logging.log4j.core.util.CachedClock.INSTANCE_LOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long currentTimeMillis() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.System.currentTimeMillis
        // Доступ к полям: org.apache.logging.log4j.core.util.CachedClock.count, org.apache.logging.log4j.core.util.CachedClock.millis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$002(org.apache.logging.log4j.core.util.CachedClock arg0, long arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.util.CachedClock.millis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
