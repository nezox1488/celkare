package io.netty.handler.codec.mqtt;

// Декомпилировано с демаппингом из: io/netty/handler/codec/mqtt/MqttVersion.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final enum MqttVersion extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.mqtt.MqttVersion MQTT_3_1;
    public static final io.netty.handler.codec.mqtt.MqttVersion MQTT_3_1_1;
    private final java.lang.String name;
    private final byte level;
    private static final io.netty.handler.codec.mqtt.MqttVersion[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.mqtt.MqttVersion[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lio.netty.handler.codec.mqtt.MqttVersion;.clone
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttVersion.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.mqtt.MqttVersion valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private MqttVersion(java.lang.String arg0, int arg1, java.lang.String arg2, byte arg3) {
        // Байткод инструкций: 14
        // Строковые константы: "protocolName"
        // Вызовы методов: java.lang.Enum.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttVersion.name, io.netty.handler.codec.mqtt.MqttVersion.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String protocolName() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttVersion.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] protocolNameBytes() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.getBytes
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttVersion.name, io.netty.util.CharsetUtil.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte protocolLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttVersion.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static io.netty.handler.codec.mqtt.MqttVersion fromProtocolNameAndLevel(java.lang.String arg0, byte arg1) {
        // Байткод инструкций: 59
        // Строковые константы: " and ", " are not match", "is unknown protocol name"
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttVersion.values, java.lang.String.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttVersion.name, io.netty.handler.codec.mqtt.MqttVersion.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
