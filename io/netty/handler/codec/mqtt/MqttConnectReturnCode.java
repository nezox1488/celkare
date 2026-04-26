package io.netty.handler.codec.mqtt;

// Декомпилировано с демаппингом из: io/netty/handler/codec/mqtt/MqttConnectReturnCode.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final enum MqttConnectReturnCode extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.mqtt.MqttConnectReturnCode CONNECTION_ACCEPTED;
    public static final io.netty.handler.codec.mqtt.MqttConnectReturnCode CONNECTION_REFUSED_UNACCEPTABLE_PROTOCOL_VERSION;
    public static final io.netty.handler.codec.mqtt.MqttConnectReturnCode CONNECTION_REFUSED_IDENTIFIER_REJECTED;
    public static final io.netty.handler.codec.mqtt.MqttConnectReturnCode CONNECTION_REFUSED_SERVER_UNAVAILABLE;
    public static final io.netty.handler.codec.mqtt.MqttConnectReturnCode CONNECTION_REFUSED_BAD_USER_NAME_OR_PASSWORD;
    public static final io.netty.handler.codec.mqtt.MqttConnectReturnCode CONNECTION_REFUSED_NOT_AUTHORIZED;
    private static final java.util.Map VALUE_TO_CODE_MAP;
    private final byte byteValue;
    private static final io.netty.handler.codec.mqtt.MqttConnectReturnCode[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.mqtt.MqttConnectReturnCode[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lio.netty.handler.codec.mqtt.MqttConnectReturnCode;.clone
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttConnectReturnCode.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.mqtt.MqttConnectReturnCode valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private MqttConnectReturnCode(java.lang.String arg0, int arg1, byte arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttConnectReturnCode.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte byteValue() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttConnectReturnCode.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static io.netty.handler.codec.mqtt.MqttConnectReturnCode valueOf(byte arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "unknown connect return code: "
        // Вызовы методов: java.lang.Byte.valueOf, java.util.Map.containsKey, java.util.Map.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttConnectReturnCode.VALUE_TO_CODE_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
