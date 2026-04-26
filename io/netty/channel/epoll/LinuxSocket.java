package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/LinuxSocket.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class LinuxSocket extends io.netty.channel.unix.Socket {

    // ========== ПОЛЯ ==========
    private static final long MAX_UINT32_T = 4294967295;
    private static final io.netty.channel.unix.Errors$NativeIoException SENDFILE_CONNECTION_RESET_EXCEPTION;
    private static final java.nio.channels.ClosedChannelException SENDFILE_CLOSED_CHANNEL_EXCEPTION;

    // ========== МЕТОДЫ ==========

    public LinuxSocket(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.unix.Socket.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setTcpDeferAccept(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.setTcpDeferAccept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setTcpQuickAck(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.setTcpQuickAck
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setTcpCork(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.setTcpCork
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setTcpNotSentLowAt(long arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Строковые константы: "tcpNotSentLowAt must be a uint..."
        // Числовые константы: 4294967295
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.setTcpNotSentLowAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setTcpFastOpen(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.setTcpFastOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setTcpFastOpenConnect(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.setTcpFastOpenConnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isTcpFastOpenConnect() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.isTcpFastOpenConnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void setTcpKeepIdle(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.setTcpKeepIdle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setTcpKeepIntvl(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.setTcpKeepIntvl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setTcpKeepCnt(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.setTcpKeepCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setTcpUserTimeout(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.setTcpUserTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setIpFreeBind(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.setIpFreeBind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setIpTransparent(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.setIpTransparent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setIpRecvOrigDestAddr(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.setIpRecvOrigDestAddr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void getTcpInfo(io.netty.channel.epoll.EpollTcpInfo arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.getTcpInfo
        // Доступ к полям: io.netty.channel.epoll.EpollTcpInfo.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setTcpMd5Sig(java.net.InetAddress arg0, byte[] arg1) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.unix.NativeInetAddress.newInstance, io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.unix.NativeInetAddress.address, io.netty.channel.unix.NativeInetAddress.scopeId, io.netty.channel.epoll.LinuxSocket.setTcpMd5Sig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isTcpCork() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.isTcpCork
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int getTcpDeferAccept() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.getTcpDeferAccept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean isTcpQuickAck() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.isTcpQuickAck
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    long getTcpNotSentLowAt() throws java.io.IOException {
        // Байткод инструкций: 7
        // Числовые константы: 4294967295
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.getTcpNotSentLowAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    int getTcpKeepIdle() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.getTcpKeepIdle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int getTcpKeepIntvl() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.getTcpKeepIntvl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int getTcpKeepCnt() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.getTcpKeepCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int getTcpUserTimeout() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.getTcpUserTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean isIpFreeBind() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.isIpFreeBind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isIpTransparent() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.isIpTransparent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isIpRecvOrigDestAddr() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.isIpRecvOrigDestAddr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    io.netty.channel.unix.PeerCredentials getPeerCredentials() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.getPeerCredentials
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    long sendFile(io.netty.channel.DefaultFileRegion arg0, long arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 25
        // Строковые константы: "sendfile"
        // Вызовы методов: io.netty.channel.DefaultFileRegion.open, io.netty.channel.epoll.LinuxSocket.intValue, io.netty.channel.epoll.LinuxSocket.sendFile, io.netty.channel.unix.Errors.ioResult
        // Доступ к полям: io.netty.channel.epoll.LinuxSocket.SENDFILE_CONNECTION_RESET_EXCEPTION, io.netty.channel.epoll.LinuxSocket.SENDFILE_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static io.netty.channel.epoll.LinuxSocket newSocketStream() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.newSocketStream0, io.netty.channel.epoll.LinuxSocket.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.epoll.LinuxSocket newSocketDgram() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.newSocketDgram0, io.netty.channel.epoll.LinuxSocket.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.epoll.LinuxSocket newSocketDomain() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.newSocketDomain0, io.netty.channel.epoll.LinuxSocket.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native long sendFile(int arg0, io.netty.channel.DefaultFileRegion arg1, long arg2, long arg3, long arg4) throws java.io.IOException;

    private static native int getTcpDeferAccept(int arg0) throws java.io.IOException;

    private static native int isTcpQuickAck(int arg0) throws java.io.IOException;

    private static native int isTcpCork(int arg0) throws java.io.IOException;

    private static native int getTcpNotSentLowAt(int arg0) throws java.io.IOException;

    private static native int getTcpKeepIdle(int arg0) throws java.io.IOException;

    private static native int getTcpKeepIntvl(int arg0) throws java.io.IOException;

    private static native int getTcpKeepCnt(int arg0) throws java.io.IOException;

    private static native int getTcpUserTimeout(int arg0) throws java.io.IOException;

    private static native int isIpFreeBind(int arg0) throws java.io.IOException;

    private static native int isIpTransparent(int arg0) throws java.io.IOException;

    private static native int isIpRecvOrigDestAddr(int arg0) throws java.io.IOException;

    private static native void getTcpInfo(int arg0, long[] arg1) throws java.io.IOException;

    private static native io.netty.channel.unix.PeerCredentials getPeerCredentials(int arg0) throws java.io.IOException;

    private static native int isTcpFastOpenConnect(int arg0) throws java.io.IOException;

    private static native void setTcpDeferAccept(int arg0, int arg1) throws java.io.IOException;

    private static native void setTcpQuickAck(int arg0, int arg1) throws java.io.IOException;

    private static native void setTcpCork(int arg0, int arg1) throws java.io.IOException;

    private static native void setTcpNotSentLowAt(int arg0, int arg1) throws java.io.IOException;

    private static native void setTcpFastOpen(int arg0, int arg1) throws java.io.IOException;

    private static native void setTcpFastOpenConnect(int arg0, int arg1) throws java.io.IOException;

    private static native void setTcpKeepIdle(int arg0, int arg1) throws java.io.IOException;

    private static native void setTcpKeepIntvl(int arg0, int arg1) throws java.io.IOException;

    private static native void setTcpKeepCnt(int arg0, int arg1) throws java.io.IOException;

    private static native void setTcpUserTimeout(int arg0, int arg1) throws java.io.IOException;

    private static native void setIpFreeBind(int arg0, int arg1) throws java.io.IOException;

    private static native void setIpTransparent(int arg0, int arg1) throws java.io.IOException;

    private static native void setIpRecvOrigDestAddr(int arg0, int arg1) throws java.io.IOException;

    private static native void setTcpMd5Sig(int arg0, byte[] arg1, int arg2, byte[] arg3) throws java.io.IOException;

}
