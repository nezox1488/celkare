package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/JCToolsBlockingQueueFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class JCToolsBlockingQueueFactory implements org.apache.logging.log4j.core.async.BlockingQueueFactory {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$WaitStrategy waitStrategy;

    // ========== МЕТОДЫ ==========

    private JCToolsBlockingQueueFactory(org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$WaitStrategy arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory.waitStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.concurrent.BlockingQueue create(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$MpscBlockingQueue.<init>
        // Доступ к полям: org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory.waitStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory createFactory(org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$WaitStrategy arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
