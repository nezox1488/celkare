package org.apache.logging.log4j.core.filter;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/filter/BurstFilter$LogDelay.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class BurstFilter$LogDelay implements java.util.concurrent.Delayed {

    // ========== ПОЛЯ ==========
    private long expireTime;

    // ========== МЕТОДЫ ==========

    BurstFilter$LogDelay(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.filter.BurstFilter$LogDelay.expireTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDelay(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.System.nanoTime
        // Доступ к полям: org.apache.logging.log4j.core.filter.BurstFilter$LogDelay.expireTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getDelay(java.util.concurrent.TimeUnit arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.System.nanoTime, java.util.concurrent.TimeUnit.convert
        // Доступ к полям: org.apache.logging.log4j.core.filter.BurstFilter$LogDelay.expireTime, java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int compareTo(java.util.concurrent.Delayed arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Long.signum
        // Доступ к полям: org.apache.logging.log4j.core.filter.BurstFilter$LogDelay.expireTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.Object.getClass
        // Доступ к полям: org.apache.logging.log4j.core.filter.BurstFilter$LogDelay.expireTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.logging.log4j.core.filter.BurstFilter$LogDelay.expireTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.filter.BurstFilter$LogDelay.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
