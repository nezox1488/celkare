package io.netty.handler.codec.mqtt;

// Декомпилировано с демаппингом из: io/netty/handler/codec/mqtt/MqttPublishMessage.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MqttPublishMessage extends io.netty.handler.codec.mqtt.MqttMessage implements io.netty.buffer.ByteBufHolder {

    // ========== МЕТОДЫ ==========

    public MqttPublishMessage(io.netty.handler.codec.mqtt.MqttFixedHeader arg0, io.netty.handler.codec.mqtt.MqttPublishVariableHeader arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.mqtt.MqttPublishVariableHeader variableHeader() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttMessage.variableHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf payload() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf content() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttMessage.payload, io.netty.buffer.ByteBuf.refCnt, io.netty.util.IllegalReferenceCountException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttPublishMessage copy() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.content, io.netty.buffer.ByteBuf.copy, io.netty.handler.codec.mqtt.MqttPublishMessage.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttPublishMessage duplicate() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.content, io.netty.buffer.ByteBuf.duplicate, io.netty.handler.codec.mqtt.MqttPublishMessage.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttPublishMessage retainedDuplicate() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.content, io.netty.buffer.ByteBuf.retainedDuplicate, io.netty.handler.codec.mqtt.MqttPublishMessage.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttPublishMessage replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.fixedHeader, io.netty.handler.codec.mqtt.MqttPublishMessage.variableHeader, io.netty.handler.codec.mqtt.MqttPublishMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int refCnt() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.content, io.netty.buffer.ByteBuf.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.mqtt.MqttPublishMessage retain() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.content, io.netty.buffer.ByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttPublishMessage retain(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.content, io.netty.buffer.ByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttPublishMessage touch() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.content, io.netty.buffer.ByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.mqtt.MqttPublishMessage touch(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.content, io.netty.buffer.ByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean release() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.content, io.netty.buffer.ByteBuf.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean release(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.content, io.netty.buffer.ByteBuf.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object payload() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.payload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object variableHeader() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.variableHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.mqtt.MqttPublishMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
