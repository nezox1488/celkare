package io.netty.handler.codec.mqtt;

// Декомпилировано с демаппингом из: io/netty/handler/codec/mqtt/MqttFixedHeader.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class MqttFixedHeader {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.mqtt.MqttMessageType messageType;
    private final boolean isDup;
    private final io.netty.handler.codec.mqtt.MqttQoS qosLevel;
    private final boolean isRetain;
    private final int remainingLength;

    // ========== МЕТОДЫ ==========

    public MqttFixedHeader(io.netty.handler.codec.mqtt.MqttMessageType arg0, boolean arg1, io.netty.handler.codec.mqtt.MqttQoS arg2, boolean arg3, int arg4) {
        // Байткод инструкций: 24
        // Строковые константы: "messageType", "qosLevel"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttFixedHeader.messageType, io.netty.handler.codec.mqtt.MqttFixedHeader.isDup, io.netty.handler.codec.mqtt.MqttFixedHeader.qosLevel, io.netty.handler.codec.mqtt.MqttFixedHeader.isRetain, io.netty.handler.codec.mqtt.MqttFixedHeader.remainingLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.mqtt.MqttMessageType messageType() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttFixedHeader.messageType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDup() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttFixedHeader.isDup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.mqtt.MqttQoS qosLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttFixedHeader.qosLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isRetain() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttFixedHeader.isRetain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int remainingLength() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttFixedHeader.remainingLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 36
        // Строковые константы: "messageType=", ", isDup=", ", qosLevel=" и еще 2
        // Вызовы методов: io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttFixedHeader.messageType, io.netty.handler.codec.mqtt.MqttFixedHeader.isDup, io.netty.handler.codec.mqtt.MqttFixedHeader.qosLevel, io.netty.handler.codec.mqtt.MqttFixedHeader.isRetain, io.netty.handler.codec.mqtt.MqttFixedHeader.remainingLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
