package io.netty.handler.codec.mqtt;

// Декомпилировано с демаппингом из: io/netty/handler/codec/mqtt/MqttMessageType.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final enum MqttMessageType extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.mqtt.MqttMessageType CONNECT;
    public static final io.netty.handler.codec.mqtt.MqttMessageType CONNACK;
    public static final io.netty.handler.codec.mqtt.MqttMessageType PUBLISH;
    public static final io.netty.handler.codec.mqtt.MqttMessageType PUBACK;
    public static final io.netty.handler.codec.mqtt.MqttMessageType PUBREC;
    public static final io.netty.handler.codec.mqtt.MqttMessageType PUBREL;
    public static final io.netty.handler.codec.mqtt.MqttMessageType PUBCOMP;
    public static final io.netty.handler.codec.mqtt.MqttMessageType SUBSCRIBE;
    public static final io.netty.handler.codec.mqtt.MqttMessageType SUBACK;
    public static final io.netty.handler.codec.mqtt.MqttMessageType UNSUBSCRIBE;
    public static final io.netty.handler.codec.mqtt.MqttMessageType UNSUBACK;
    public static final io.netty.handler.codec.mqtt.MqttMessageType PINGREQ;
    public static final io.netty.handler.codec.mqtt.MqttMessageType PINGRESP;
    public static final io.netty.handler.codec.mqtt.MqttMessageType DISCONNECT;
    private final int value;
    private static final io.netty.handler.codec.mqtt.MqttMessageType[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.mqtt.MqttMessageType[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lio.netty.handler.codec.mqtt.MqttMessageType;.clone
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageType.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.mqtt.MqttMessageType valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private MqttMessageType(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageType.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int value() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageType.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static io.netty.handler.codec.mqtt.MqttMessageType valueOf(int arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "unknown message type: "
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttMessageType.values, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageType.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
