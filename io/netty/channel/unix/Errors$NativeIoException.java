package io.netty.channel.unix;

// Декомпилировано с демаппингом из: io/netty/channel/unix/Errors$NativeIoException.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Errors$NativeIoException extends java.io.IOException {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 8222160204268655526;
    private final int expectedErr;

    // ========== МЕТОДЫ ==========

    public Errors$NativeIoException(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "(..) failed: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.channel.unix.Errors.access$000, java.lang.StringBuilder.toString, java.io.IOException.<init>
        // Доступ к полям: io.netty.channel.unix.Errors$NativeIoException.expectedErr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int expectedErr() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.unix.Errors$NativeIoException.expectedErr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
