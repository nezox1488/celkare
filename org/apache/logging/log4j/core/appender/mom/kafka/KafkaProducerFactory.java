package org.apache.logging.log4j.core.appender.mom.kafka;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/mom/kafka/KafkaProducerFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface KafkaProducerFactory {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.kafka.clients.producer.Producer newKafkaProducer(java.util.Properties arg0);

}
