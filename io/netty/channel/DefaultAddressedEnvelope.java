package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/DefaultAddressedEnvelope.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultAddressedEnvelope implements io.netty.channel.AddressedEnvelope {

    // ========== ПОЛЯ ==========
    private final java.lang.Object message;
    private final java.net.SocketAddress sender;
    private final java.net.SocketAddress recipient;

    // ========== МЕТОДЫ ==========

    public DefaultAddressedEnvelope(java.lang.Object arg0, java.net.SocketAddress arg1, java.net.SocketAddress arg2) {
        // Байткод инструкций: 30
        // Строковые константы: "message", "recipient and sender"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.channel.DefaultAddressedEnvelope.message, io.netty.channel.DefaultAddressedEnvelope.sender, io.netty.channel.DefaultAddressedEnvelope.recipient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultAddressedEnvelope(java.lang.Object arg0, java.net.SocketAddress arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultAddressedEnvelope.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object content() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultAddressedEnvelope.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress sender() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultAddressedEnvelope.sender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress recipient() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultAddressedEnvelope.recipient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int refCnt() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.ReferenceCounted.refCnt
        // Доступ к полям: io.netty.channel.DefaultAddressedEnvelope.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.AddressedEnvelope retain() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.ReferenceCountUtil.retain
        // Доступ к полям: io.netty.channel.DefaultAddressedEnvelope.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.AddressedEnvelope retain(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.ReferenceCountUtil.retain
        // Доступ к полям: io.netty.channel.DefaultAddressedEnvelope.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean release() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.ReferenceCountUtil.release
        // Доступ к полям: io.netty.channel.DefaultAddressedEnvelope.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean release(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.ReferenceCountUtil.release
        // Доступ к полям: io.netty.channel.DefaultAddressedEnvelope.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.AddressedEnvelope touch() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.ReferenceCountUtil.touch
        // Доступ к полям: io.netty.channel.DefaultAddressedEnvelope.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.AddressedEnvelope touch(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.ReferenceCountUtil.touch
        // Доступ к полям: io.netty.channel.DefaultAddressedEnvelope.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 49
        // Строковые константы: " => ", ", ", "(=> " и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.channel.DefaultAddressedEnvelope.sender, io.netty.channel.DefaultAddressedEnvelope.recipient, io.netty.channel.DefaultAddressedEnvelope.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultAddressedEnvelope.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.DefaultAddressedEnvelope.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultAddressedEnvelope.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.DefaultAddressedEnvelope.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
