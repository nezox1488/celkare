package io.netty.channel.unix;

// Декомпилировано с демаппингом из: io/netty/channel/unix/Errors.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Errors {

    // ========== ПОЛЯ ==========
    public static final int ERRNO_ENOENT_NEGATIVE;
    public static final int ERRNO_ENOTCONN_NEGATIVE;
    public static final int ERRNO_EBADF_NEGATIVE;
    public static final int ERRNO_EPIPE_NEGATIVE;
    public static final int ERRNO_ECONNRESET_NEGATIVE;
    public static final int ERRNO_EAGAIN_NEGATIVE;
    public static final int ERRNO_EWOULDBLOCK_NEGATIVE;
    public static final int ERRNO_EINPROGRESS_NEGATIVE;
    public static final int ERROR_ECONNREFUSED_NEGATIVE;
    public static final int ERROR_EISCONN_NEGATIVE;
    public static final int ERROR_EALREADY_NEGATIVE;
    public static final int ERROR_ENETUNREACH_NEGATIVE;
    private static final java.lang.String[] ERRORS;

    // ========== МЕТОДЫ ==========

    static void throwConnectException(java.lang.String arg0, io.netty.channel.unix.Errors$NativeConnectException arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 56
        // Строковые константы: "(..) failed: "
        // Вызовы методов: io.netty.channel.unix.Errors$NativeConnectException.expectedErr, java.nio.channels.ConnectionPendingException.<init>, java.net.NoRouteToHostException.<init>, java.nio.channels.AlreadyConnectedException.<init>, java.io.FileNotFoundException.<init> и другие...
        // Доступ к полям: io.netty.channel.unix.Errors.ERROR_EALREADY_NEGATIVE, io.netty.channel.unix.Errors.ERROR_ENETUNREACH_NEGATIVE, io.netty.channel.unix.Errors.ERROR_EISCONN_NEGATIVE, io.netty.channel.unix.Errors.ERRNO_ENOENT_NEGATIVE, io.netty.channel.unix.Errors.ERRORS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.channel.unix.Errors$NativeIoException newConnectionResetException(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.unix.Errors.newIOException, io.netty.channel.unix.Errors$NativeIoException.setStackTrace
        // Доступ к полям: io.netty.util.internal.EmptyArrays.EMPTY_STACK_TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.unix.Errors$NativeIoException newIOException(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.unix.Errors$NativeIoException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int ioResult(java.lang.String arg0, int arg1, io.netty.channel.unix.Errors$NativeIoException arg2, java.nio.channels.ClosedChannelException arg3) throws java.io.IOException {
        // Байткод инструкций: 43
        // Вызовы методов: io.netty.channel.unix.Errors$NativeIoException.expectedErr, java.nio.channels.NotYetConnectedException.<init>, java.io.FileNotFoundException.<init>, io.netty.channel.unix.Errors.newIOException
        // Доступ к полям: io.netty.channel.unix.Errors.ERRNO_EAGAIN_NEGATIVE, io.netty.channel.unix.Errors.ERRNO_EWOULDBLOCK_NEGATIVE, io.netty.channel.unix.Errors.ERRNO_EBADF_NEGATIVE, io.netty.channel.unix.Errors.ERRNO_ENOTCONN_NEGATIVE, io.netty.channel.unix.Errors.ERRNO_ENOENT_NEGATIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private Errors() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String[] access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.unix.Errors.ERRORS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
