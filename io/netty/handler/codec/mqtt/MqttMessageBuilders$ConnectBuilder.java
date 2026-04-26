package io.netty.handler.codec.mqtt;

// Декомпилировано с демаппингом из: io/netty/handler/codec/mqtt/MqttMessageBuilders$ConnectBuilder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class MqttMessageBuilders$ConnectBuilder {

    // ========== ПОЛЯ ==========
    private io.netty.handler.codec.mqtt.MqttVersion version;
    private java.lang.String clientId;
    private boolean cleanSession;
    private boolean hasUser;
    private boolean hasPassword;
    private int keepAliveSecs;
    private boolean willFlag;
    private boolean willRetain;
    private io.netty.handler.codec.mqtt.MqttQoS willQos;
    private java.lang.String willTopic;
    private byte[] willMessage;
    private java.lang.String username;
    private byte[] password;

    // ========== МЕТОДЫ ==========

    MqttMessageBuilders$ConnectBuilder() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttVersion.MQTT_3_1_1, io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.version, io.netty.handler.codec.mqtt.MqttQoS.AT_MOST_ONCE, io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.willQos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder protocolVersion(io.netty.handler.codec.mqtt.MqttVersion arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder clientId(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.clientId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder cleanSession(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.cleanSession
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder keepAlive(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.keepAliveSecs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder willFlag(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.willFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder willQoS(io.netty.handler.codec.mqtt.MqttQoS arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.willQos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder willTopic(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.willTopic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder willMessage(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.String.getBytes, io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.willMessage
        // Доступ к полям: io.netty.util.CharsetUtil.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder willMessage(byte[] arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.willMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder willRetain(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.willRetain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder hasUser(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.hasUser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder hasPassword(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.hasPassword
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder username(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.hasUser, io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.username
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder password(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.String.getBytes, io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.password
        // Доступ к полям: io.netty.util.CharsetUtil.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder password(byte[] arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.hasPassword, io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttConnectMessage build() {
        // Байткод инструкций: 55
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttFixedHeader.<init>, io.netty.handler.codec.mqtt.MqttVersion.protocolName, io.netty.handler.codec.mqtt.MqttVersion.protocolLevel, io.netty.handler.codec.mqtt.MqttQoS.value, io.netty.handler.codec.mqtt.MqttConnectVariableHeader.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttMessageType.CONNECT, io.netty.handler.codec.mqtt.MqttQoS.AT_MOST_ONCE, io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.version, io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.hasUser, io.netty.handler.codec.mqtt.MqttMessageBuilders$ConnectBuilder.hasPassword
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
