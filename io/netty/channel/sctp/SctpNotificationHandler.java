package io.netty.channel.sctp;

// Декомпилировано с демаппингом из: io/netty/channel/sctp/SctpNotificationHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class SctpNotificationHandler extends com.sun.nio.sctp.AbstractNotificationHandler {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.sctp.SctpChannel sctpChannel;

    // ========== МЕТОДЫ ==========

    public SctpNotificationHandler(io.netty.channel.sctp.SctpChannel arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "sctpChannel"
        // Вызовы методов: com.sun.nio.sctp.AbstractNotificationHandler.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.channel.sctp.SctpNotificationHandler.sctpChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.nio.sctp.HandlerResult handleNotification(com.sun.nio.sctp.AssociationChangeNotification arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.sctp.SctpNotificationHandler.fireEvent
        // Доступ к полям: com.sun.nio.sctp.HandlerResult.CONTINUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.nio.sctp.HandlerResult handleNotification(com.sun.nio.sctp.PeerAddressChangeNotification arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.sctp.SctpNotificationHandler.fireEvent
        // Доступ к полям: com.sun.nio.sctp.HandlerResult.CONTINUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.nio.sctp.HandlerResult handleNotification(com.sun.nio.sctp.SendFailedNotification arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.sctp.SctpNotificationHandler.fireEvent
        // Доступ к полям: com.sun.nio.sctp.HandlerResult.CONTINUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.nio.sctp.HandlerResult handleNotification(com.sun.nio.sctp.ShutdownNotification arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.sctp.SctpNotificationHandler.fireEvent, io.netty.channel.sctp.SctpChannel.close
        // Доступ к полям: io.netty.channel.sctp.SctpNotificationHandler.sctpChannel, com.sun.nio.sctp.HandlerResult.RETURN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void fireEvent(com.sun.nio.sctp.Notification arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.sctp.SctpChannel.pipeline, io.netty.channel.ChannelPipeline.fireUserEventTriggered
        // Доступ к полям: io.netty.channel.sctp.SctpNotificationHandler.sctpChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
