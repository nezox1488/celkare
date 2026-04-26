package io.netty.handler.codec.mqtt;

// Декомпилировано с демаппингом из: io/netty/handler/codec/mqtt/MqttDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class MqttDecoder extends io.netty.handler.codec.ReplayingDecoder {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_MAX_BYTES_IN_MESSAGE = 8092;
    private io.netty.handler.codec.mqtt.MqttFixedHeader mqttFixedHeader;
    private java.lang.Object variableHeader;
    private int bytesRemainingInVariablePart;
    private final int maxBytesInMessage;

    // ========== МЕТОДЫ ==========

    public MqttDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MqttDecoder(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttDecoder$DecoderState.READ_FIXED_HEADER, io.netty.handler.codec.mqtt.MqttDecoder.maxBytesInMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 172
        // Строковые константы: "too large message: ", " bytes", "non-zero remaining payload byt..." и еще 1
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttDecoder.state, io.netty.handler.codec.mqtt.MqttDecoder$DecoderState.ordinal, io.netty.handler.codec.mqtt.MqttDecoder.decodeFixedHeader, io.netty.handler.codec.mqtt.MqttFixedHeader.remainingLength, io.netty.handler.codec.mqtt.MqttDecoder.checkpoint и другие...
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttDecoder$1.$SwitchMap$io$netty$handler$codec$mqtt$MqttDecoder$DecoderState, io.netty.handler.codec.mqtt.MqttDecoder.mqttFixedHeader, io.netty.handler.codec.mqtt.MqttDecoder.bytesRemainingInVariablePart, io.netty.handler.codec.mqtt.MqttDecoder$DecoderState.READ_VARIABLE_HEADER, io.netty.handler.codec.mqtt.MqttDecoder.maxBytesInMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.mqtt.MqttMessage invalidMessage(java.lang.Throwable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttDecoder.checkpoint, io.netty.handler.codec.mqtt.MqttMessageFactory.newInvalidMessage
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttDecoder$DecoderState.BAD_MESSAGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.mqtt.MqttFixedHeader decodeFixedHeader(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 102
        // Строковые константы: "remaining length exceeds 4 dig..."
        // Вызовы методов: io.netty.buffer.ByteBuf.readUnsignedByte, io.netty.handler.codec.mqtt.MqttMessageType.valueOf, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.mqtt.MqttDecoder$Result decodeVariableHeader(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.mqtt.MqttFixedHeader arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttFixedHeader.messageType, io.netty.handler.codec.mqtt.MqttMessageType.ordinal, io.netty.handler.codec.mqtt.MqttDecoder.decodeConnectionVariableHeader, io.netty.handler.codec.mqtt.MqttDecoder.decodeConnAckVariableHeader, io.netty.handler.codec.mqtt.MqttDecoder.decodeMessageIdVariableHeader
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttDecoder$1.$SwitchMap$io$netty$handler$codec$mqtt$MqttMessageType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.mqtt.MqttDecoder$Result decodeConnectionVariableHeader(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 134
        // Строковые константы: "non-zero reserved flag"
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttDecoder.decodeString, io.netty.handler.codec.mqtt.MqttDecoder$Result.access$100, io.netty.buffer.ByteBuf.readByte, io.netty.handler.codec.mqtt.MqttDecoder$Result.access$000, io.netty.handler.codec.mqtt.MqttVersion.fromProtocolNameAndLevel и другие...
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttVersion.MQTT_3_1_1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.mqtt.MqttDecoder$Result decodeConnAckVariableHeader(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.buffer.ByteBuf.readUnsignedByte, io.netty.buffer.ByteBuf.readByte, io.netty.handler.codec.mqtt.MqttConnectReturnCode.valueOf, io.netty.handler.codec.mqtt.MqttConnAckVariableHeader.<init>, io.netty.handler.codec.mqtt.MqttDecoder$Result.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.mqtt.MqttDecoder$Result decodeMessageIdVariableHeader(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttDecoder.decodeMessageId, io.netty.handler.codec.mqtt.MqttDecoder$Result.access$000, java.lang.Integer.intValue, io.netty.handler.codec.mqtt.MqttMessageIdVariableHeader.from, io.netty.handler.codec.mqtt.MqttDecoder$Result.access$100
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.mqtt.MqttDecoder$Result decodePublishVariableHeader(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.mqtt.MqttFixedHeader arg1) {
        // Байткод инструкций: 62
        // Строковые константы: "invalid publish topic name: ", " (contains wildcards)"
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttDecoder.decodeString, io.netty.handler.codec.mqtt.MqttDecoder$Result.access$000, io.netty.handler.codec.mqtt.MqttCodecUtil.isValidPublishTopicName, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.mqtt.MqttDecoder$Result decodeMessageId(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "invalid messageId: "
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttDecoder.decodeMsbLsb, io.netty.handler.codec.mqtt.MqttDecoder$Result.access$000, java.lang.Integer.intValue, io.netty.handler.codec.mqtt.MqttCodecUtil.isValidMessageId, java.lang.StringBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.mqtt.MqttDecoder$Result decodePayload(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.mqtt.MqttMessageType arg1, int arg2, java.lang.Object arg3) {
        // Байткод инструкций: 38
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttMessageType.ordinal, io.netty.handler.codec.mqtt.MqttDecoder.decodeConnectionPayload, io.netty.handler.codec.mqtt.MqttDecoder.decodeSubscribePayload, io.netty.handler.codec.mqtt.MqttDecoder.decodeSubackPayload, io.netty.handler.codec.mqtt.MqttDecoder.decodeUnsubscribePayload
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttDecoder$1.$SwitchMap$io$netty$handler$codec$mqtt$MqttMessageType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.mqtt.MqttDecoder$Result decodeConnectionPayload(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.mqtt.MqttConnectVariableHeader arg1) {
        // Байткод инструкций: 137
        // Строковые константы: "invalid clientIdentifier: "
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttDecoder.decodeString, io.netty.handler.codec.mqtt.MqttDecoder$Result.access$000, io.netty.handler.codec.mqtt.MqttConnectVariableHeader.name, io.netty.handler.codec.mqtt.MqttConnectVariableHeader.version, io.netty.handler.codec.mqtt.MqttVersion.fromProtocolNameAndLevel и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.mqtt.MqttDecoder$Result decodeSubscribePayload(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 46
        // Вызовы методов: java.util.ArrayList.<init>, io.netty.handler.codec.mqtt.MqttDecoder.decodeString, io.netty.handler.codec.mqtt.MqttDecoder$Result.access$100, io.netty.buffer.ByteBuf.readUnsignedByte, io.netty.handler.codec.mqtt.MqttDecoder$Result.access$000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.mqtt.MqttDecoder$Result decodeSubackPayload(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.ArrayList.<init>, io.netty.buffer.ByteBuf.readUnsignedByte, io.netty.handler.codec.mqtt.MqttQoS.value, java.lang.Integer.valueOf, java.util.List.add
        // Доступ к полям: io.netty.handler.codec.mqtt.MqttQoS.FAILURE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.mqtt.MqttDecoder$Result decodeUnsubscribePayload(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.ArrayList.<init>, io.netty.handler.codec.mqtt.MqttDecoder.decodeString, io.netty.handler.codec.mqtt.MqttDecoder$Result.access$100, io.netty.handler.codec.mqtt.MqttDecoder$Result.access$000, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.mqtt.MqttDecoder$Result decodePublishPayload(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.ByteBuf.readRetainedSlice, io.netty.handler.codec.mqtt.MqttDecoder$Result.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.mqtt.MqttDecoder$Result decodeString(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttDecoder.decodeString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.mqtt.MqttDecoder$Result decodeString(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 54
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttDecoder.decodeMsbLsb, io.netty.handler.codec.mqtt.MqttDecoder$Result.access$000, java.lang.Integer.intValue, io.netty.handler.codec.mqtt.MqttDecoder$Result.access$100, io.netty.buffer.ByteBuf.skipBytes и другие...
        // Доступ к полям: io.netty.util.CharsetUtil.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.mqtt.MqttDecoder$Result decodeByteArray(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttDecoder.decodeMsbLsb, io.netty.handler.codec.mqtt.MqttDecoder$Result.access$000, java.lang.Integer.intValue, io.netty.buffer.ByteBuf.readBytes, io.netty.handler.codec.mqtt.MqttDecoder$Result.access$100
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.mqtt.MqttDecoder$Result decodeMsbLsb(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 65535
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttDecoder.decodeMsbLsb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.mqtt.MqttDecoder$Result decodeMsbLsb(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.buffer.ByteBuf.readUnsignedByte, java.lang.Integer.valueOf, io.netty.handler.codec.mqtt.MqttDecoder$Result.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
