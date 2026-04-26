package io.netty.handler.codec.mqtt;

// Декомпилировано с демаппингом из: io/netty/handler/codec/mqtt/MqttQoS.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final enum MqttQoS extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.mqtt.MqttQoS AT_MOST_ONCE;
    public static final io.netty.handler.codec.mqtt.MqttQoS AT_LEAST_ONCE;
    public static final io.netty.handler.codec.mqtt.MqttQoS EXACTLY_ONCE;
    public static final io.netty.handler.codec.mqtt.MqttQoS FAILURE;
    private final int value;
    private static final io.netty.handler.codec.mqtt.MqttQoS[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.mqtt.MqttQoS[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lio.netty.handler.codec.mqtt.MqttQoS;.clone
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttQoS.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.mqtt.MqttQoS valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private MqttQoS(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttQoS.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int value() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttQoS.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static io.netty.handler.codec.mqtt.MqttQoS valueOf(int arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "invalid QoS: "
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttQoS.values, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttQoS.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
