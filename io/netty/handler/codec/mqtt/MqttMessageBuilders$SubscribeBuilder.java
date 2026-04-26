package io.netty.handler.codec.mqtt;

// Декомпилировано с демаппингом из: io/netty/handler/codec/mqtt/MqttMessageBuilders$SubscribeBuilder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class MqttMessageBuilders$SubscribeBuilder {

    // ========== ПОЛЯ ==========
    private java.util.List subscriptions;
    private int messageId;

    // ========== МЕТОДЫ ==========

    MqttMessageBuilders$SubscribeBuilder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.mqtt.MqttMessageBuilders$SubscribeBuilder addSubscription(io.netty.handler.codec.mqtt.MqttQoS arg0, java.lang.String arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.ArrayList.<init>, io.netty.handler.codec.mqtt.MqttTopicSubscription.<init>, java.util.List.add
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageBuilders$SubscribeBuilder.subscriptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttMessageBuilders$SubscribeBuilder messageId(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageBuilders$SubscribeBuilder.messageId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttSubscribeMessage build() {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttFixedHeader.<init>, io.netty.handler.codec.mqtt.MqttMessageIdVariableHeader.from, io.netty.handler.codec.mqtt.MqttSubscribePayload.<init>, io.netty.handler.codec.mqtt.MqttSubscribeMessage.<init>
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageType.SUBSCRIBE, io.netty.handler.codec.mqtt.MqttQoS.AT_LEAST_ONCE, io.netty.handler.codec.mqtt.MqttMessageBuilders$SubscribeBuilder.messageId, io.netty.handler.codec.mqtt.MqttMessageBuilders$SubscribeBuilder.subscriptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
