package io.netty.handler.codec.mqtt;

// Декомпилировано с демаппингом из: io/netty/handler/codec/mqtt/MqttMessageIdVariableHeader.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class MqttMessageIdVariableHeader {

    // ========== ПОЛЯ ==========
    private final int messageId;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.mqtt.MqttMessageIdVariableHeader from(int arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "messageId: ", " (expected: 1 ~ 65535)"
        // Числовые константы: 65535
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, io.netty.handler.codec.mqtt.MqttMessageIdVariableHeader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private MqttMessageIdVariableHeader(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageIdVariableHeader.messageId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int messageId() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageIdVariableHeader.messageId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 16
        // Строковые константы: "messageId="
        // Вызовы методов: io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageIdVariableHeader.messageId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
