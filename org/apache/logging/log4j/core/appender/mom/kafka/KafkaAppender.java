package org.apache.logging.log4j.core.appender.mom.kafka;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/mom/kafka/KafkaAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class KafkaAppender extends org.apache.logging.log4j.core.appender.AbstractAppender {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager manager;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.appender.mom.kafka.KafkaAppender createAppender(org.apache.logging.log4j.core.Layout arg0, org.apache.logging.log4j.core.Filter arg1, java.lang.String arg2, boolean arg3, java.lang.String arg4, org.apache.logging.log4j.core.config.Property[] arg5, org.apache.logging.log4j.core.config.Configuration arg6) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.logging.log4j.core.config.Configuration.getLoggerContext, org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.<init>, org.apache.logging.log4j.core.appender.mom.kafka.KafkaAppender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.mom.kafka.KafkaAppender$Builder newBuilder() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.mom.kafka.KafkaAppender$Builder.<init>, org.apache.logging.log4j.core.appender.mom.kafka.KafkaAppender$Builder.asBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private KafkaAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1, org.apache.logging.log4j.core.Filter arg2, boolean arg3, org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager arg4) {
        // Байткод инструкций: 13
        // Строковые константы: "manager"
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.kafka.KafkaAppender.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 99
        // Строковые константы: "org.apache.kafka", "Recursive logging from [{}] fo...", "Unable to write to Kafka [{}] ..." и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getLoggerName, java.lang.String.startsWith, org.apache.logging.log4j.core.appender.mom.kafka.KafkaAppender.getName, org.apache.logging.log4j.Logger.warn, org.apache.logging.log4j.core.appender.mom.kafka.KafkaAppender.getLayout и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.kafka.KafkaAppender.LOGGER, java.nio.charset.StandardCharsets.UTF_8, org.apache.logging.log4j.core.appender.mom.kafka.KafkaAppender.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender.start, org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.startup
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.kafka.KafkaAppender.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.core.appender.mom.kafka.KafkaAppender.setStopping, org.apache.logging.log4j.core.appender.AbstractAppender.stop, org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.stop, org.apache.logging.log4j.core.appender.mom.kafka.KafkaAppender.setStopped
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.kafka.KafkaAppender.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 23
        // Строковые константы: "KafkaAppender{name=", ", state=", ", topic="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.appender.mom.kafka.KafkaAppender.getName, org.apache.logging.log4j.core.appender.mom.kafka.KafkaAppender.getState, org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager.getTopic
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.kafka.KafkaAppender.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    KafkaAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1, org.apache.logging.log4j.core.Filter arg2, boolean arg3, org.apache.logging.log4j.core.appender.mom.kafka.KafkaManager arg4, org.apache.logging.log4j.core.appender.mom.kafka.KafkaAppender$1 arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.appender.mom.kafka.KafkaAppender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
