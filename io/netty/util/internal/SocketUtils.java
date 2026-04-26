package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/SocketUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class SocketUtils {

    // ========== МЕТОДЫ ==========

    private SocketUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void connect(java.net.Socket arg0, java.net.SocketAddress arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.util.internal.SocketUtils$1.<init>, java.security.AccessController.doPrivileged, java.security.PrivilegedActionException.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void bind(java.net.Socket arg0, java.net.SocketAddress arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.util.internal.SocketUtils$2.<init>, java.security.AccessController.doPrivileged, java.security.PrivilegedActionException.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean connect(java.nio.channels.SocketChannel arg0, java.net.SocketAddress arg1) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.util.internal.SocketUtils$3.<init>, java.security.AccessController.doPrivileged, java.lang.Boolean.booleanValue, java.security.PrivilegedActionException.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void bind(java.nio.channels.SocketChannel arg0, java.net.SocketAddress arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.util.internal.SocketUtils$4.<init>, java.security.AccessController.doPrivileged, java.security.PrivilegedActionException.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.nio.channels.SocketChannel accept(java.nio.channels.ServerSocketChannel arg0) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.internal.SocketUtils$5.<init>, java.security.AccessController.doPrivileged, java.security.PrivilegedActionException.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void bind(java.nio.channels.DatagramChannel arg0, java.net.SocketAddress arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.util.internal.SocketUtils$6.<init>, java.security.AccessController.doPrivileged, java.security.PrivilegedActionException.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.net.SocketAddress localSocketAddress(java.net.ServerSocket arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.internal.SocketUtils$7.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.InetAddress addressByName(java.lang.String arg0) throws java.net.UnknownHostException {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.internal.SocketUtils$8.<init>, java.security.AccessController.doPrivileged, java.security.PrivilegedActionException.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.InetAddress[] allAddressesByName(java.lang.String arg0) throws java.net.UnknownHostException {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.internal.SocketUtils$9.<init>, java.security.AccessController.doPrivileged, java.security.PrivilegedActionException.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.InetSocketAddress socketAddress(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.internal.SocketUtils$10.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Enumeration addressesFromNetworkInterface(java.net.NetworkInterface arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.internal.SocketUtils$11.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.InetAddress loopbackAddress() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.internal.SocketUtils$12.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] hardwareAddressFromNetworkInterface(java.net.NetworkInterface arg0) throws java.net.SocketException {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.internal.SocketUtils$13.<init>, java.security.AccessController.doPrivileged, java.security.PrivilegedActionException.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
