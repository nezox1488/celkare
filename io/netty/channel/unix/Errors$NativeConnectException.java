package io.netty.channel.unix;

// Декомпилировано с демаппингом из: io/netty/channel/unix/Errors$NativeConnectException.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Errors$NativeConnectException extends java.net.ConnectException {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -5532328671712318161;
    private final int expectedErr;

    // ========== МЕТОДЫ ==========

    Errors$NativeConnectException(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "(..) failed: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.channel.unix.Errors.access$000, java.lang.StringBuilder.toString, java.net.ConnectException.<init>
        // Доступ к полям: io.netty.channel.unix.Errors$NativeConnectException.expectedErr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int expectedErr() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.unix.Errors$NativeConnectException.expectedErr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
