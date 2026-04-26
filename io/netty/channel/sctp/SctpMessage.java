package io.netty.channel.sctp;

// Декомпилировано с демаппингом из: io/netty/channel/sctp/SctpMessage.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class SctpMessage extends io.netty.buffer.DefaultByteBufHolder {

    // ========== ПОЛЯ ==========
    private final int streamIdentifier;
    private final int protocolIdentifier;
    private final boolean unordered;
    private final com.sun.nio.sctp.MessageInfo msgInfo;

    // ========== МЕТОДЫ ==========

    public SctpMessage(int arg0, int arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SctpMessage(int arg0, int arg1, boolean arg2, io.netty.buffer.ByteBuf arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.DefaultByteBufHolder.<init>
        // Доступ к полям: io.netty.channel.sctp.SctpMessage.protocolIdentifier, io.netty.channel.sctp.SctpMessage.streamIdentifier, io.netty.channel.sctp.SctpMessage.unordered, io.netty.channel.sctp.SctpMessage.msgInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SctpMessage(com.sun.nio.sctp.MessageInfo arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "msgInfo"
        // Вызовы методов: io.netty.buffer.DefaultByteBufHolder.<init>, java.lang.NullPointerException.<init>, com.sun.nio.sctp.MessageInfo.streamNumber, com.sun.nio.sctp.MessageInfo.payloadProtocolID, com.sun.nio.sctp.MessageInfo.isUnordered
        // Доступ к полям: io.netty.channel.sctp.SctpMessage.msgInfo, io.netty.channel.sctp.SctpMessage.streamIdentifier, io.netty.channel.sctp.SctpMessage.protocolIdentifier, io.netty.channel.sctp.SctpMessage.unordered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int streamIdentifier() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.sctp.SctpMessage.streamIdentifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int protocolIdentifier() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.sctp.SctpMessage.protocolIdentifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isUnordered() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.sctp.SctpMessage.unordered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.nio.sctp.MessageInfo messageInfo() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.sctp.SctpMessage.msgInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isComplete() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.nio.sctp.MessageInfo.isComplete
        // Доступ к полям: io.netty.channel.sctp.SctpMessage.msgInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.Object.getClass, io.netty.channel.sctp.SctpMessage.content, io.netty.buffer.ByteBuf.equals
        // Доступ к полям: io.netty.channel.sctp.SctpMessage.protocolIdentifier, io.netty.channel.sctp.SctpMessage.streamIdentifier, io.netty.channel.sctp.SctpMessage.unordered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.content, io.netty.buffer.ByteBuf.hashCode
        // Доступ к полям: io.netty.channel.sctp.SctpMessage.streamIdentifier, io.netty.channel.sctp.SctpMessage.protocolIdentifier, io.netty.channel.sctp.SctpMessage.unordered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.sctp.SctpMessage copy() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.DefaultByteBufHolder.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpMessage duplicate() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.DefaultByteBufHolder.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpMessage retainedDuplicate() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.DefaultByteBufHolder.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpMessage replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.<init>
        // Доступ к полям: io.netty.channel.sctp.SctpMessage.msgInfo, io.netty.channel.sctp.SctpMessage.protocolIdentifier, io.netty.channel.sctp.SctpMessage.streamIdentifier, io.netty.channel.sctp.SctpMessage.unordered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpMessage retain() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.DefaultByteBufHolder.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpMessage retain(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.DefaultByteBufHolder.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpMessage touch() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.DefaultByteBufHolder.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.sctp.SctpMessage touch(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.DefaultByteBufHolder.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 27
        // Строковые константы: "SctpFrame{streamIdentifier=", ", protocolIdentifier=", ", unordered=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.channel.sctp.SctpMessage.contentToString, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.channel.sctp.SctpMessage.streamIdentifier, io.netty.channel.sctp.SctpMessage.protocolIdentifier, io.netty.channel.sctp.SctpMessage.unordered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
