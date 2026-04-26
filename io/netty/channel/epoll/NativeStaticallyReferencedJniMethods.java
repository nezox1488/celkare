package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/NativeStaticallyReferencedJniMethods.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class NativeStaticallyReferencedJniMethods {

    // ========== МЕТОДЫ ==========

    private NativeStaticallyReferencedJniMethods() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static native int epollin();

    static native int epollout();

    static native int epollrdhup();

    static native int epollet();

    static native int epollerr();

    static native long ssizeMax();

    static native int tcpMd5SigMaxKeyLen();

    static native int iovMax();

    static native int uioMaxIov();

    static native boolean isSupportingSendmmsg();

    static native boolean isSupportingTcpFastopen();

    static native java.lang.String kernelVersion();

}
