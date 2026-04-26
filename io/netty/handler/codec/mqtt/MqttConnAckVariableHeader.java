package io.netty.handler.codec.mqtt;

// Декомпилировано с демаппингом из: io/netty/handler/codec/mqtt/MqttConnAckVariableHeader.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class MqttConnAckVariableHeader {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.mqtt.MqttConnectReturnCode connectReturnCode;
    private final boolean sessionPresent;

    // ========== МЕТОДЫ ==========

    public MqttConnAckVariableHeader(io.netty.handler.codec.mqtt.MqttConnectReturnCode arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttConnAckVariableHeader.connectReturnCode, io.netty.handler.codec.mqtt.MqttConnAckVariableHeader.sessionPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.mqtt.MqttConnectReturnCode connectReturnCode() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttConnAckVariableHeader.connectReturnCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isSessionPresent() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttConnAckVariableHeader.sessionPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 21
        // Строковые константы: "connectReturnCode=", ", sessionPresent="
        // Вызовы методов: io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttConnAckVariableHeader.connectReturnCode, io.netty.handler.codec.mqtt.MqttConnAckVariableHeader.sessionPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
