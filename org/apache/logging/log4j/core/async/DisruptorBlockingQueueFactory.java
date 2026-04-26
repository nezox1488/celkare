package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/DisruptorBlockingQueueFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DisruptorBlockingQueueFactory implements org.apache.logging.log4j.core.async.BlockingQueueFactory {

    // ========== ПОЛЯ ==========
    private final com.conversantmedia.util.concurrent.SpinPolicy spinPolicy;

    // ========== МЕТОДЫ ==========

    private DisruptorBlockingQueueFactory(com.conversantmedia.util.concurrent.SpinPolicy arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.async.DisruptorBlockingQueueFactory.spinPolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.concurrent.BlockingQueue create(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.conversantmedia.util.concurrent.DisruptorBlockingQueue.<init>
        // Доступ к полям: org.apache.logging.log4j.core.async.DisruptorBlockingQueueFactory.spinPolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.async.DisruptorBlockingQueueFactory createFactory(com.conversantmedia.util.concurrent.SpinPolicy arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.async.DisruptorBlockingQueueFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
