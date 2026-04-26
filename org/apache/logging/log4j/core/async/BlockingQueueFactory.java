package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/BlockingQueueFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface BlockingQueueFactory {

    // ========== ПОЛЯ ==========
    public static final java.lang.String ELEMENT_TYPE = "BlockingQueueFactory";

    // ========== МЕТОДЫ ==========

    public abstract java.util.concurrent.BlockingQueue create(int arg0);

}
