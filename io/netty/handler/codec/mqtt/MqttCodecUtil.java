package io.netty.handler.codec.mqtt;

// Декомпилировано с демаппингом из: io/netty/handler/codec/mqtt/MqttCodecUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class MqttCodecUtil {

    // ========== ПОЛЯ ==========
    private static final char[] TOPIC_WILDCARDS;
    private static final int MIN_CLIENT_ID_LENGTH = 1;
    private static final int MAX_CLIENT_ID_LENGTH = 23;

    // ========== МЕТОДЫ ==========

    static boolean isValidPublishTopicName(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.String.indexOf
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttCodecUtil.TOPIC_WILDCARDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isValidMessageId(int arg0) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isValidClientId(io.netty.handler.codec.mqtt.MqttVersion arg0, java.lang.String arg1) {
        // Байткод инструкций: 44
        // Строковые константы: " is unknown mqtt version"
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttVersion.MQTT_3_1, io.netty.handler.codec.mqtt.MqttVersion.MQTT_3_1_1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static io.netty.handler.codec.mqtt.MqttFixedHeader validateFixedHeader(io.netty.handler.codec.mqtt.MqttFixedHeader arg0) {
        // Байткод инструкций: 28
        // Строковые константы: " message must have QoS 1"
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttFixedHeader.messageType, io.netty.handler.codec.mqtt.MqttMessageType.ordinal, io.netty.handler.codec.mqtt.MqttFixedHeader.qosLevel, java.lang.StringBuilder.<init>, io.netty.handler.codec.mqtt.MqttMessageType.name
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttCodecUtil$1.$SwitchMap$io$netty$handler$codec$mqtt$MqttMessageType, io.netty.handler.codec.mqtt.MqttQoS.AT_LEAST_ONCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.mqtt.MqttFixedHeader resetUnusedFields(io.netty.handler.codec.mqtt.MqttFixedHeader arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttFixedHeader.messageType, io.netty.handler.codec.mqtt.MqttMessageType.ordinal, io.netty.handler.codec.mqtt.MqttFixedHeader.isDup, io.netty.handler.codec.mqtt.MqttFixedHeader.qosLevel, io.netty.handler.codec.mqtt.MqttFixedHeader.isRetain и другие...
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttCodecUtil$1.$SwitchMap$io$netty$handler$codec$mqtt$MqttMessageType, io.netty.handler.codec.mqtt.MqttQoS.AT_MOST_ONCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private MqttCodecUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
