package io.netty.channel.kqueue;

// Декомпилировано с демаппингом из: io/netty/channel/kqueue/BsdSocket.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class BsdSocket extends io.netty.channel.unix.Socket {

    // ========== ПОЛЯ ==========
    private static final io.netty.channel.unix.Errors$NativeIoException SENDFILE_CONNECTION_RESET_EXCEPTION;
    private static final java.nio.channels.ClosedChannelException SENDFILE_CLOSED_CHANNEL_EXCEPTION;
    private static final int APPLE_SND_LOW_AT_MAX = 131072;
    private static final int FREEBSD_SND_LOW_AT_MAX = 32768;
    static final int BSD_SND_LOW_AT_MAX;

    // ========== МЕТОДЫ ==========

    BsdSocket(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.unix.Socket.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setAcceptFilter(io.netty.channel.kqueue.AcceptFilter arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.intValue, io.netty.channel.kqueue.AcceptFilter.filterName, io.netty.channel.kqueue.AcceptFilter.filterArgs, io.netty.channel.kqueue.BsdSocket.setAcceptFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setTcpNoPush(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.intValue, io.netty.channel.kqueue.BsdSocket.setTcpNoPush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setSndLowAt(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.intValue, io.netty.channel.kqueue.BsdSocket.setSndLowAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isTcpNoPush() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.intValue, io.netty.channel.kqueue.BsdSocket.getTcpNoPush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int getSndLowAt() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.intValue, io.netty.channel.kqueue.BsdSocket.getSndLowAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    io.netty.channel.kqueue.AcceptFilter getAcceptFilter() throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.intValue, io.netty.channel.kqueue.BsdSocket.getAcceptFilter, io.netty.channel.kqueue.AcceptFilter.<init>
        // Доступ к полям: io.netty.channel.kqueue.AcceptFilter.PLATFORM_UNSUPPORTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    io.netty.channel.unix.PeerCredentials getPeerCredentials() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.intValue, io.netty.channel.kqueue.BsdSocket.getPeerCredentials
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    long sendFile(io.netty.channel.DefaultFileRegion arg0, long arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 25
        // Строковые константы: "sendfile"
        // Вызовы методов: io.netty.channel.DefaultFileRegion.open, io.netty.channel.kqueue.BsdSocket.intValue, io.netty.channel.kqueue.BsdSocket.sendFile, io.netty.channel.unix.Errors.ioResult
        // Доступ к полям: io.netty.channel.kqueue.BsdSocket.SENDFILE_CONNECTION_RESET_EXCEPTION, io.netty.channel.kqueue.BsdSocket.SENDFILE_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static io.netty.channel.kqueue.BsdSocket newSocketStream() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.newSocketStream0, io.netty.channel.kqueue.BsdSocket.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.kqueue.BsdSocket newSocketDgram() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.newSocketDgram0, io.netty.channel.kqueue.BsdSocket.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.kqueue.BsdSocket newSocketDomain() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.newSocketDomain0, io.netty.channel.kqueue.BsdSocket.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native long sendFile(int arg0, io.netty.channel.DefaultFileRegion arg1, long arg2, long arg3, long arg4) throws java.io.IOException;

    private static native java.lang.String[] getAcceptFilter(int arg0) throws java.io.IOException;

    private static native int getTcpNoPush(int arg0) throws java.io.IOException;

    private static native int getSndLowAt(int arg0) throws java.io.IOException;

    private static native io.netty.channel.unix.PeerCredentials getPeerCredentials(int arg0) throws java.io.IOException;

    private static native void setAcceptFilter(int arg0, java.lang.String arg1, java.lang.String arg2) throws java.io.IOException;

    private static native void setTcpNoPush(int arg0, int arg1) throws java.io.IOException;

    private static native void setSndLowAt(int arg0, int arg1) throws java.io.IOException;

}
