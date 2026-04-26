package org.apache.logging.log4j.core.appender.mom.kafka;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/mom/kafka/KafkaManager$2.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class KafkaManager$2 implements org.apache.kafka.clients.producer.Callback {

    // ========== ПОЛЯ ==========
    final org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager this$0;

    // ========== МЕТОДЫ ==========

    KafkaManager$2(org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager$2.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onCompletion(org.apache.kafka.clients.producer.RecordMetadata arg0, java.lang.Exception arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "Unable to write to Kafka [", "]."
        // Вызовы методов: org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.access$100, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.getName, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager$2.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
