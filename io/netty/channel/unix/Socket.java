package io.netty.channel.unix;

// Декомпилировано с демаппингом из: io/netty/channel/unix/Socket.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Socket extends io.netty.channel.unix.FileDescriptor {

    // ========== ПОЛЯ ==========
    private static final java.nio.channels.ClosedChannelException SHUTDOWN_CLOSED_CHANNEL_EXCEPTION;
    private static final java.nio.channels.ClosedChannelException SEND_TO_CLOSED_CHANNEL_EXCEPTION;
    private static final java.nio.channels.ClosedChannelException SEND_TO_ADDRESS_CLOSED_CHANNEL_EXCEPTION;
    private static final java.nio.channels.ClosedChannelException SEND_TO_ADDRESSES_CLOSED_CHANNEL_EXCEPTION;
    private static final io.netty.channel.unix.Errors$NativeIoException SEND_TO_CONNECTION_RESET_EXCEPTION;
    private static final io.netty.channel.unix.Errors$NativeIoException SEND_TO_ADDRESS_CONNECTION_RESET_EXCEPTION;
    private static final io.netty.channel.unix.Errors$NativeIoException CONNECTION_RESET_EXCEPTION_SENDMSG;
    private static final io.netty.channel.unix.Errors$NativeIoException CONNECTION_RESET_SHUTDOWN_EXCEPTION;
    private static final io.netty.channel.unix.Errors$NativeConnectException FINISH_CONNECT_REFUSED_EXCEPTION;
    private static final io.netty.channel.unix.Errors$NativeConnectException CONNECT_REFUSED_EXCEPTION;
    public static final int UDS_SUN_PATH_SIZE;
    private static final java.util.concurrent.atomic.AtomicBoolean INITIALIZED;

    // ========== МЕТОДЫ ==========

    public Socket(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.unix.FileDescriptor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void shutdown() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.unix.Socket.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void shutdown(boolean arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 62
        // Строковые константы: "shutdown"
        // Вызовы методов: io.netty.channel.unix.Socket.isClosed, java.nio.channels.ClosedChannelException.<init>, io.netty.channel.unix.Socket.isInputShutdown, io.netty.channel.unix.Socket.inputShutdown, io.netty.channel.unix.Socket.isOutputShutdown и другие...
        // Доступ к полям: io.netty.channel.unix.Socket.state, io.netty.channel.unix.Socket.fd, io.netty.channel.unix.Socket.CONNECTION_RESET_SHUTDOWN_EXCEPTION, io.netty.channel.unix.Socket.SHUTDOWN_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isShutdown() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.unix.Socket.isInputShutdown, io.netty.channel.unix.Socket.isOutputShutdown
        // Доступ к полям: io.netty.channel.unix.Socket.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isInputShutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.unix.Socket.isInputShutdown
        // Доступ к полям: io.netty.channel.unix.Socket.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isOutputShutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.unix.Socket.isOutputShutdown
        // Доступ к полям: io.netty.channel.unix.Socket.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int sendTo(java.nio.ByteBuffer arg0, int arg1, int arg2, java.net.InetAddress arg3, int arg4) throws java.io.IOException {
        // Байткод инструкций: 49
        // Строковые константы: "sendTo failed", "sendTo"
        // Вызовы методов: java.net.InetAddress.getAddress, java.net.Inet6Address.getScopeId, io.netty.channel.unix.NativeInetAddress.ipv4MappedIpv6Address, io.netty.channel.unix.Socket.sendTo, java.net.PortUnreachableException.<init>
        // Доступ к полям: io.netty.channel.unix.Socket.fd, io.netty.channel.unix.Errors.ERROR_ECONNREFUSED_NEGATIVE, io.netty.channel.unix.Socket.SEND_TO_CONNECTION_RESET_EXCEPTION, io.netty.channel.unix.Socket.SEND_TO_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int sendToAddress(long arg0, int arg1, int arg2, java.net.InetAddress arg3, int arg4) throws java.io.IOException {
        // Байткод инструкций: 49
        // Строковые константы: "sendToAddress failed", "sendToAddress"
        // Вызовы методов: java.net.InetAddress.getAddress, java.net.Inet6Address.getScopeId, io.netty.channel.unix.NativeInetAddress.ipv4MappedIpv6Address, io.netty.channel.unix.Socket.sendToAddress, java.net.PortUnreachableException.<init>
        // Доступ к полям: io.netty.channel.unix.Socket.fd, io.netty.channel.unix.Errors.ERROR_ECONNREFUSED_NEGATIVE, io.netty.channel.unix.Socket.SEND_TO_ADDRESS_CONNECTION_RESET_EXCEPTION, io.netty.channel.unix.Socket.SEND_TO_ADDRESS_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int sendToAddresses(long arg0, int arg1, java.net.InetAddress arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 48
        // Строковые константы: "sendToAddresses failed", "sendToAddresses"
        // Вызовы методов: java.net.InetAddress.getAddress, java.net.Inet6Address.getScopeId, io.netty.channel.unix.NativeInetAddress.ipv4MappedIpv6Address, io.netty.channel.unix.Socket.sendToAddresses, java.net.PortUnreachableException.<init>
        // Доступ к полям: io.netty.channel.unix.Socket.fd, io.netty.channel.unix.Errors.ERROR_ECONNREFUSED_NEGATIVE, io.netty.channel.unix.Socket.CONNECTION_RESET_EXCEPTION_SENDMSG, io.netty.channel.unix.Socket.SEND_TO_ADDRESSES_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final io.netty.channel.unix.DatagramSocketAddress recvFrom(java.nio.ByteBuffer arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.unix.Socket.recvFrom
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.unix.DatagramSocketAddress recvFromAddress(long arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.unix.Socket.recvFromAddress
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int recvFd() throws java.io.IOException {
        // Байткод инструкций: 28
        // Строковые константы: "recvFd"
        // Вызовы методов: io.netty.channel.unix.Socket.recvFd, io.netty.channel.unix.Errors.newIOException
        // Доступ к полям: io.netty.channel.unix.Socket.fd, io.netty.channel.unix.Errors.ERRNO_EAGAIN_NEGATIVE, io.netty.channel.unix.Errors.ERRNO_EWOULDBLOCK_NEGATIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int sendFd(int arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Строковые константы: "sendFd"
        // Вызовы методов: io.netty.channel.unix.Socket.sendFd, io.netty.channel.unix.Errors.newIOException
        // Доступ к полям: io.netty.channel.unix.Socket.fd, io.netty.channel.unix.Errors.ERRNO_EAGAIN_NEGATIVE, io.netty.channel.unix.Errors.ERRNO_EWOULDBLOCK_NEGATIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean connect(java.net.SocketAddress arg0) throws java.io.IOException {
        // Байткод инструкций: 66
        // Строковые константы: "Unexpected SocketAddress imple...", "connect"
        // Вызовы методов: java.net.InetSocketAddress.getAddress, io.netty.channel.unix.NativeInetAddress.newInstance, java.net.InetSocketAddress.getPort, io.netty.channel.unix.Socket.connect, io.netty.channel.unix.DomainSocketAddress.path и другие...
        // Доступ к полям: io.netty.channel.unix.Socket.fd, io.netty.channel.unix.NativeInetAddress.address, io.netty.channel.unix.NativeInetAddress.scopeId, io.netty.util.CharsetUtil.UTF_8, io.netty.channel.unix.Errors.ERRNO_EINPROGRESS_NEGATIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean finishConnect() throws java.io.IOException {
        // Байткод инструкций: 19
        // Строковые константы: "finishConnect"
        // Вызовы методов: io.netty.channel.unix.Socket.finishConnect, io.netty.channel.unix.Errors.throwConnectException
        // Доступ к полям: io.netty.channel.unix.Socket.fd, io.netty.channel.unix.Errors.ERRNO_EINPROGRESS_NEGATIVE, io.netty.channel.unix.Socket.FINISH_CONNECT_REFUSED_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void disconnect() throws java.io.IOException {
        // Байткод инструкций: 12
        // Строковые константы: "disconnect"
        // Вызовы методов: io.netty.channel.unix.Socket.disconnect, io.netty.channel.unix.Errors.throwConnectException
        // Доступ к полям: io.netty.channel.unix.Socket.fd, io.netty.channel.unix.Socket.FINISH_CONNECT_REFUSED_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void bind(java.net.SocketAddress arg0) throws java.io.IOException {
        // Байткод инструкций: 66
        // Строковые константы: "bind", "bind", "Unexpected SocketAddress imple..."
        // Вызовы методов: java.net.InetSocketAddress.getAddress, io.netty.channel.unix.NativeInetAddress.newInstance, java.net.InetSocketAddress.getPort, io.netty.channel.unix.Socket.bind, io.netty.channel.unix.Errors.newIOException и другие...
        // Доступ к полям: io.netty.channel.unix.Socket.fd, io.netty.channel.unix.NativeInetAddress.address, io.netty.channel.unix.NativeInetAddress.scopeId, io.netty.util.CharsetUtil.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void listen(int arg0) throws java.io.IOException {
        // Байткод инструкций: 13
        // Строковые константы: "listen"
        // Вызовы методов: io.netty.channel.unix.Socket.listen, io.netty.channel.unix.Errors.newIOException
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int accept(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Строковые константы: "accept"
        // Вызовы методов: io.netty.channel.unix.Socket.accept, io.netty.channel.unix.Errors.newIOException
        // Доступ к полям: io.netty.channel.unix.Socket.fd, io.netty.channel.unix.Errors.ERRNO_EAGAIN_NEGATIVE, io.netty.channel.unix.Errors.ERRNO_EWOULDBLOCK_NEGATIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.net.InetSocketAddress remoteAddress() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.unix.Socket.remoteAddress, io.netty.channel.unix.NativeInetAddress.address
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.net.InetSocketAddress localAddress() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.unix.Socket.localAddress, io.netty.channel.unix.NativeInetAddress.address
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getReceiveBufferSize() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.unix.Socket.getReceiveBufferSize
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getSendBufferSize() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.unix.Socket.getSendBufferSize
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean isKeepAlive() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.unix.Socket.isKeepAlive
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isTcpNoDelay() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.unix.Socket.isTcpNoDelay
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isReuseAddress() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.unix.Socket.isReuseAddress
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isReusePort() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.unix.Socket.isReusePort
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isBroadcast() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.unix.Socket.isBroadcast
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int getSoLinger() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.unix.Socket.getSoLinger
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getSoError() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.unix.Socket.getSoError
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getTrafficClass() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.unix.Socket.getTrafficClass
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void setKeepAlive(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.unix.Socket.setKeepAlive
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setReceiveBufferSize(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.unix.Socket.setReceiveBufferSize
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setSendBufferSize(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.unix.Socket.setSendBufferSize
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setTcpNoDelay(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.unix.Socket.setTcpNoDelay
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setSoLinger(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.unix.Socket.setSoLinger
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setReuseAddress(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.unix.Socket.setReuseAddress
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setReusePort(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.unix.Socket.setReusePort
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setBroadcast(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.unix.Socket.setBroadcast
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setTrafficClass(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.unix.Socket.setTrafficClass
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "Socket{fd="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.channel.unix.Socket.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.unix.Socket newSocketStream() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.unix.Socket.newSocketStream0, io.netty.channel.unix.Socket.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.unix.Socket newSocketDgram() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.unix.Socket.newSocketDgram0, io.netty.channel.unix.Socket.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.unix.Socket newSocketDomain() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.unix.Socket.newSocketDomain0, io.netty.channel.unix.Socket.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void initialize() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.compareAndSet, io.netty.util.NetUtil.isIpV4StackPreferred, io.netty.channel.unix.Socket.initialize
        // Доступ к полям: io.netty.channel.unix.Socket.INITIALIZED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static int newSocketStream0() {
        // Байткод инструкций: 14
        // Строковые константы: "newSocketStream"
        // Вызовы методов: io.netty.channel.unix.Socket.newSocketStreamFd, io.netty.channel.unix.Errors.newIOException, io.netty.channel.ChannelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected static int newSocketDgram0() {
        // Байткод инструкций: 14
        // Строковые константы: "newSocketDgram"
        // Вызовы методов: io.netty.channel.unix.Socket.newSocketDgramFd, io.netty.channel.unix.Errors.newIOException, io.netty.channel.ChannelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected static int newSocketDomain0() {
        // Байткод инструкций: 14
        // Строковые константы: "newSocketDomain"
        // Вызовы методов: io.netty.channel.unix.Socket.newSocketDomainFd, io.netty.channel.unix.Errors.newIOException, io.netty.channel.ChannelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static native int shutdown(int arg0, boolean arg1, boolean arg2);

    private static native int connect(int arg0, byte[] arg1, int arg2, int arg3);

    private static native int connectDomainSocket(int arg0, byte[] arg1);

    private static native int finishConnect(int arg0);

    private static native int disconnect(int arg0);

    private static native int bind(int arg0, byte[] arg1, int arg2, int arg3);

    private static native int bindDomainSocket(int arg0, byte[] arg1);

    private static native int listen(int arg0, int arg1);

    private static native int accept(int arg0, byte[] arg1);

    private static native byte[] remoteAddress(int arg0);

    private static native byte[] localAddress(int arg0);

    private static native int sendTo(int arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, byte[] arg4, int arg5, int arg6);

    private static native int sendToAddress(int arg0, long arg1, int arg2, int arg3, byte[] arg4, int arg5, int arg6);

    private static native int sendToAddresses(int arg0, long arg1, int arg2, byte[] arg3, int arg4, int arg5);

    private static native io.netty.channel.unix.DatagramSocketAddress recvFrom(int arg0, java.nio.ByteBuffer arg1, int arg2, int arg3) throws java.io.IOException;

    private static native io.netty.channel.unix.DatagramSocketAddress recvFromAddress(int arg0, long arg1, int arg2, int arg3) throws java.io.IOException;

    private static native int recvFd(int arg0);

    private static native int sendFd(int arg0, int arg1);

    private static native int newSocketStreamFd();

    private static native int newSocketDgramFd();

    private static native int newSocketDomainFd();

    private static native int isReuseAddress(int arg0) throws java.io.IOException;

    private static native int isReusePort(int arg0) throws java.io.IOException;

    private static native int getReceiveBufferSize(int arg0) throws java.io.IOException;

    private static native int getSendBufferSize(int arg0) throws java.io.IOException;

    private static native int isKeepAlive(int arg0) throws java.io.IOException;

    private static native int isTcpNoDelay(int arg0) throws java.io.IOException;

    private static native int isBroadcast(int arg0) throws java.io.IOException;

    private static native int getSoLinger(int arg0) throws java.io.IOException;

    private static native int getSoError(int arg0) throws java.io.IOException;

    private static native int getTrafficClass(int arg0) throws java.io.IOException;

    private static native void setReuseAddress(int arg0, int arg1) throws java.io.IOException;

    private static native void setReusePort(int arg0, int arg1) throws java.io.IOException;

    private static native void setKeepAlive(int arg0, int arg1) throws java.io.IOException;

    private static native void setReceiveBufferSize(int arg0, int arg1) throws java.io.IOException;

    private static native void setSendBufferSize(int arg0, int arg1) throws java.io.IOException;

    private static native void setTcpNoDelay(int arg0, int arg1) throws java.io.IOException;

    private static native void setSoLinger(int arg0, int arg1) throws java.io.IOException;

    private static native void setBroadcast(int arg0, int arg1) throws java.io.IOException;

    private static native void setTrafficClass(int arg0, int arg1) throws java.io.IOException;

    private static native void initialize(boolean arg0);

}
