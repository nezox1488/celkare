package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/Native.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Native {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    public static final int EPOLLIN;
    public static final int EPOLLOUT;
    public static final int EPOLLRDHUP;
    public static final int EPOLLET;
    public static final int EPOLLERR;
    public static final boolean IS_SUPPORTING_SENDMMSG;
    public static final boolean IS_SUPPORTING_TCP_FASTOPEN;
    public static final int TCP_MD5SIG_MAXKEYLEN;
    public static final java.lang.String KERNEL_VERSION;
    private static final io.netty.channel.unix.Errors$NativeIoException SENDMMSG_CONNECTION_RESET_EXCEPTION;
    private static final io.netty.channel.unix.Errors$NativeIoException SPLICE_CONNECTION_RESET_EXCEPTION;
    private static final java.nio.channels.ClosedChannelException SENDMMSG_CLOSED_CHANNEL_EXCEPTION;
    private static final java.nio.channels.ClosedChannelException SPLICE_CLOSED_CHANNEL_EXCEPTION;

    // ========== МЕТОДЫ ==========

    public static io.netty.channel.unix.FileDescriptor newEventFd() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.Native.eventFd, io.netty.channel.unix.FileDescriptor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.unix.FileDescriptor newTimerFd() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.Native.timerFd, io.netty.channel.unix.FileDescriptor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native int eventFd();

    private static native int timerFd();

    public static native void eventFdWrite(int arg0, long arg1);

    public static native void eventFdRead(int arg0);

    static native void timerFdRead(int arg0);

    public static io.netty.channel.unix.FileDescriptor newEpollCreate() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.Native.epollCreate, io.netty.channel.unix.FileDescriptor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native int epollCreate();

    public static int epollWait(io.netty.channel.unix.FileDescriptor arg0, io.netty.channel.epoll.EpollEventArray arg1, io.netty.channel.unix.FileDescriptor arg2, int arg3, int arg4) throws java.io.IOException {
        // Байткод инструкций: 21
        // Строковые константы: "epoll_wait"
        // Вызовы методов: io.netty.channel.unix.FileDescriptor.intValue, io.netty.channel.epoll.EpollEventArray.memoryAddress, io.netty.channel.epoll.EpollEventArray.length, io.netty.channel.epoll.Native.epollWait0, io.netty.channel.unix.Errors.newIOException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static native int epollWait0(int arg0, long arg1, int arg2, int arg3, int arg4, int arg5);

    public static void epollCtlAdd(int arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 13
        // Строковые константы: "epoll_ctl"
        // Вызовы методов: io.netty.channel.epoll.Native.epollCtlAdd0, io.netty.channel.unix.Errors.newIOException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static native int epollCtlAdd0(int arg0, int arg1, int arg2);

    public static void epollCtlMod(int arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 13
        // Строковые константы: "epoll_ctl"
        // Вызовы методов: io.netty.channel.epoll.Native.epollCtlMod0, io.netty.channel.unix.Errors.newIOException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static native int epollCtlMod0(int arg0, int arg1, int arg2);

    public static void epollCtlDel(int arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 12
        // Строковые константы: "epoll_ctl"
        // Вызовы методов: io.netty.channel.epoll.Native.epollCtlDel0, io.netty.channel.unix.Errors.newIOException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static native int epollCtlDel0(int arg0, int arg1);

    public static int splice(int arg0, long arg1, int arg2, long arg3, long arg4) throws java.io.IOException {
        // Байткод инструкций: 18
        // Строковые константы: "splice"
        // Вызовы методов: io.netty.channel.epoll.Native.splice0, io.netty.channel.unix.Errors.ioResult
        // Доступ к полям: io.netty.channel.epoll.Native.SPLICE_CONNECTION_RESET_EXCEPTION, io.netty.channel.epoll.Native.SPLICE_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static native int splice0(int arg0, long arg1, int arg2, long arg3, long arg4);

    public static int sendmmsg(int arg0, io.netty.channel.epoll.NativeDatagramPacketArray$NativeDatagramPacket[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 17
        // Строковые константы: "sendmmsg"
        // Вызовы методов: io.netty.channel.epoll.Native.sendmmsg0, io.netty.channel.unix.Errors.ioResult
        // Доступ к полям: io.netty.channel.epoll.Native.SENDMMSG_CONNECTION_RESET_EXCEPTION, io.netty.channel.epoll.Native.SENDMMSG_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static native int sendmmsg0(int arg0, io.netty.channel.epoll.NativeDatagramPacketArray$NativeDatagramPacket[] arg1, int arg2, int arg3);

    public static native int sizeofEpollEvent();

    public static native int offsetofEpollData();

    private static void loadNativeLibrary() {
        // Байткод инструкций: 60
        // Строковые константы: "os.name", "linux", "Only supported on Linux" и еще 2
        // Вызовы методов: io.netty.util.internal.SystemPropertyUtil.get, java.lang.String.toLowerCase, java.lang.String.trim, java.lang.String.startsWith, java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: java.util.Locale.UK, io.netty.channel.epoll.Native.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Native() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
