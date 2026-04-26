package io.netty.handler.codec.mqtt;

// Декомпилировано с демаппингом из: io/netty/handler/codec/mqtt/MqttMessageBuilders$UnsubscribeBuilder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class MqttMessageBuilders$UnsubscribeBuilder {

    // ========== ПОЛЯ ==========
    private java.util.List topicFilters;
    private int messageId;

    // ========== МЕТОДЫ ==========

    MqttMessageBuilders$UnsubscribeBuilder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.mqtt.MqttMessageBuilders$UnsubscribeBuilder addTopicFilter(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.add
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageBuilders$UnsubscribeBuilder.topicFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttMessageBuilders$UnsubscribeBuilder messageId(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageBuilders$UnsubscribeBuilder.messageId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttUnsubscribeMessage build() {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttFixedHeader.<init>, io.netty.handler.codec.mqtt.MqttMessageIdVariableHeader.from, io.netty.handler.codec.mqtt.MqttUnsubscribePayload.<init>, io.netty.handler.codec.mqtt.MqttUnsubscribeMessage.<init>
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageType.UNSUBSCRIBE, io.netty.handler.codec.mqtt.MqttQoS.AT_LEAST_ONCE, io.netty.handler.codec.mqtt.MqttMessageBuilders$UnsubscribeBuilder.messageId, io.netty.handler.codec.mqtt.MqttMessageBuilders$UnsubscribeBuilder.topicFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
