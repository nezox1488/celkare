package org.apache.logging.log4j.core.appender.mom.kafka;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/mom/kafka/KafkaManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class KafkaManager extends org.apache.logging.log4j.core.appender.AbstractManager {

    // ========== ПОЛЯ ==========
    public static final java.lang.String DEFAULT_TIMEOUT_MILLIS = "30000";
    static org.apache.logging.log4j.core.appender.mom.kafka.KafkaProducerFactory producerFactory;
    private final java.util.Properties config;
    private org.apache.kafka.clients.producer.Producer producer;
    private final int timeoutMillis;
    private final java.lang.String topic;
    private final boolean syncSend;

    // ========== МЕТОДЫ ==========

    public KafkaManager(org.apache.logging.log4j.core.LoggerContext arg0, java.lang.String arg1, java.lang.String arg2, boolean arg3, org.apache.logging.log4j.core.config.Property[] arg4) {
        // Байткод инструкций: 71
        // Строковые константы: "topic", "key.serializer", "org.apache.kafka.common.serial..." и еще 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractManager.<init>, java.util.Properties.<init>, java.util.Objects.requireNonNull, java.util.Properties.setProperty, org.apache.logging.log4j.core.config.Property.getName и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.config, org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.topic, org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.syncSend, org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.timeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean releaseSub(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.closeProducer
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.timeoutMillis, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void closeProducer(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "KafkaManager-CloseThread"
        // Вызовы методов: org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager$1.<init>, org.apache.logging.log4j.core.util.Log4jThread.<init>, java.lang.Thread.setDaemon, java.lang.Thread.start, java.util.concurrent.TimeUnit.toMillis
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.producer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void send(byte[] arg0) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        // Байткод инструкций: 38
        // Вызовы методов: org.apache.kafka.clients.producer.ProducerRecord.<init>, org.apache.kafka.clients.producer.Producer.send, java.util.concurrent.Future.get, org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager$2.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.producer, org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.topic, org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.syncSend, org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.timeoutMillis, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void startup() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.mom.kafka.KafkaProducerFactory.newKafkaProducer
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.producerFactory, org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.config, org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.producer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getTopic() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.topic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.kafka.clients.producer.Producer access$000(org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.producer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
