package org.apache.logging.log4j.core.jmx;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jmx/RingBufferAdmin.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class RingBufferAdmin implements org.apache.logging.log4j.core.jmx.RingBufferAdminMBean {

    // ========== ПОЛЯ ==========
    private final com.lmax.disruptor.RingBuffer ringBuffer;
    private final javax.management.ObjectName objectName;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.jmx.RingBufferAdmin forAsyncLogger(com.lmax.disruptor.RingBuffer arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "org.apache.logging.log4j2:type..."
        // Вызовы методов: org.apache.logging.log4j.core.jmx.Server.escape, java.lang.String.format, org.apache.logging.log4j.core.jmx.RingBufferAdmin.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.jmx.RingBufferAdmin forAsyncLoggerConfig(com.lmax.disruptor.RingBuffer arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 25
        // Строковые константы: "org.apache.logging.log4j2:type..."
        // Вызовы методов: org.apache.logging.log4j.core.jmx.Server.escape, java.lang.String.format, org.apache.logging.log4j.core.jmx.RingBufferAdmin.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected RingBufferAdmin(com.lmax.disruptor.RingBuffer arg0, java.lang.String arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>, javax.management.ObjectName.<init>, java.lang.IllegalStateException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.jmx.RingBufferAdmin.ringBuffer, org.apache.logging.log4j.core.jmx.RingBufferAdmin.objectName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getBufferSize() {
        // Байткод инструкций: 12
        // Вызовы методов: com.lmax.disruptor.RingBuffer.getBufferSize
        // Доступ к полям: org.apache.logging.log4j.core.jmx.RingBufferAdmin.ringBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getRemainingCapacity() {
        // Байткод инструкций: 11
        // Вызовы методов: com.lmax.disruptor.RingBuffer.remainingCapacity
        // Доступ к полям: org.apache.logging.log4j.core.jmx.RingBufferAdmin.ringBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public javax.management.ObjectName getObjectName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.jmx.RingBufferAdmin.objectName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
