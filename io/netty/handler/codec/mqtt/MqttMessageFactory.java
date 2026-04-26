package io.netty.handler.codec.mqtt;

// Декомпилировано с демаппингом из: io/netty/handler/codec/mqtt/MqttMessageFactory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class MqttMessageFactory {

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.mqtt.MqttMessage newMessage(io.netty.handler.codec.mqtt.MqttFixedHeader arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 107
        // Строковые константы: "unknown message type: "
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttFixedHeader.messageType, io.netty.handler.codec.mqtt.MqttMessageType.ordinal, io.netty.handler.codec.mqtt.MqttConnectMessage.<init>, io.netty.handler.codec.mqtt.MqttConnAckMessage.<init>, io.netty.handler.codec.mqtt.MqttSubscribeMessage.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageFactory$1.$SwitchMap$io$netty$handler$codec$mqtt$MqttMessageType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.mqtt.MqttMessage newInvalidMessage(java.lang.Throwable arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.DecoderResult.failure, io.netty.handler.codec.mqtt.MqttMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private MqttMessageFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
