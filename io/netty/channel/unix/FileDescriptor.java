package io.netty.channel.unix;

// Декомпилировано с демаппингом из: io/netty/channel/unix/FileDescriptor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FileDescriptor {

    // ========== ПОЛЯ ==========
    private static final java.nio.channels.ClosedChannelException WRITE_CLOSED_CHANNEL_EXCEPTION;
    private static final java.nio.channels.ClosedChannelException WRITE_ADDRESS_CLOSED_CHANNEL_EXCEPTION;
    private static final java.nio.channels.ClosedChannelException WRITEV_CLOSED_CHANNEL_EXCEPTION;
    private static final java.nio.channels.ClosedChannelException WRITEV_ADDRESSES_CLOSED_CHANNEL_EXCEPTION;
    private static final java.nio.channels.ClosedChannelException READ_CLOSED_CHANNEL_EXCEPTION;
    private static final java.nio.channels.ClosedChannelException READ_ADDRESS_CLOSED_CHANNEL_EXCEPTION;
    private static final io.netty.channel.unix.Errors$NativeIoException WRITE_CONNECTION_RESET_EXCEPTION;
    private static final io.netty.channel.unix.Errors$NativeIoException WRITE_ADDRESS_CONNECTION_RESET_EXCEPTION;
    private static final io.netty.channel.unix.Errors$NativeIoException WRITEV_CONNECTION_RESET_EXCEPTION;
    private static final io.netty.channel.unix.Errors$NativeIoException WRITEV_ADDRESSES_CONNECTION_RESET_EXCEPTION;
    private static final io.netty.channel.unix.Errors$NativeIoException READ_CONNECTION_RESET_EXCEPTION;
    private static final io.netty.channel.unix.Errors$NativeIoException READ_ADDRESS_CONNECTION_RESET_EXCEPTION;
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater stateUpdater;
    private static final int STATE_CLOSED_MASK = 1;
    private static final int STATE_INPUT_SHUTDOWN_MASK = 2;
    private static final int STATE_OUTPUT_SHUTDOWN_MASK = 4;
    private static final int STATE_ALL_MASK = 7;
    volatile int state;
    final int field193;

    // ========== МЕТОДЫ ==========

    public FileDescriptor(int arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "fd must be >= 0"
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.unix.FileDescriptor.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int intValue() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.unix.FileDescriptor.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 32
        // Строковые константы: "close"
        // Вызовы методов: io.netty.channel.unix.FileDescriptor.isClosed, io.netty.channel.unix.FileDescriptor.casState, io.netty.channel.unix.FileDescriptor.close, io.netty.channel.unix.Errors.newIOException
        // Доступ к полям: io.netty.channel.unix.FileDescriptor.state, io.netty.channel.unix.FileDescriptor.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOpen() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.unix.FileDescriptor.isClosed
        // Доступ к полям: io.netty.channel.unix.FileDescriptor.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int write(java.nio.ByteBuffer arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 18
        // Строковые константы: "write"
        // Вызовы методов: io.netty.channel.unix.FileDescriptor.write, io.netty.channel.unix.Errors.ioResult
        // Доступ к полям: io.netty.channel.unix.FileDescriptor.fd, io.netty.channel.unix.FileDescriptor.WRITE_CONNECTION_RESET_EXCEPTION, io.netty.channel.unix.FileDescriptor.WRITE_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int writeAddress(long arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 18
        // Строковые константы: "writeAddress"
        // Вызовы методов: io.netty.channel.unix.FileDescriptor.writeAddress, io.netty.channel.unix.Errors.ioResult
        // Доступ к полям: io.netty.channel.unix.FileDescriptor.fd, io.netty.channel.unix.FileDescriptor.WRITE_ADDRESS_CONNECTION_RESET_EXCEPTION, io.netty.channel.unix.FileDescriptor.WRITE_ADDRESS_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final long writev(java.nio.ByteBuffer[] arg0, int arg1, int arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 25
        // Строковые константы: "writev"
        // Вызовы методов: java.lang.Math.min, io.netty.channel.unix.FileDescriptor.writev, io.netty.channel.unix.Errors.ioResult
        // Доступ к полям: io.netty.channel.unix.FileDescriptor.fd, io.netty.channel.unix.Limits.IOV_MAX, io.netty.channel.unix.FileDescriptor.WRITEV_CONNECTION_RESET_EXCEPTION, io.netty.channel.unix.FileDescriptor.WRITEV_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final long writevAddresses(long arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 21
        // Строковые константы: "writevAddresses"
        // Вызовы методов: io.netty.channel.unix.FileDescriptor.writevAddresses, io.netty.channel.unix.Errors.ioResult
        // Доступ к полям: io.netty.channel.unix.FileDescriptor.fd, io.netty.channel.unix.FileDescriptor.WRITEV_ADDRESSES_CONNECTION_RESET_EXCEPTION, io.netty.channel.unix.FileDescriptor.WRITEV_ADDRESSES_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final int read(java.nio.ByteBuffer arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 23
        // Строковые константы: "read"
        // Вызовы методов: io.netty.channel.unix.FileDescriptor.read, io.netty.channel.unix.Errors.ioResult
        // Доступ к полям: io.netty.channel.unix.FileDescriptor.fd, io.netty.channel.unix.FileDescriptor.READ_CONNECTION_RESET_EXCEPTION, io.netty.channel.unix.FileDescriptor.READ_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int readAddress(long arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 23
        // Строковые константы: "readAddress"
        // Вызовы методов: io.netty.channel.unix.FileDescriptor.readAddress, io.netty.channel.unix.Errors.ioResult
        // Доступ к полям: io.netty.channel.unix.FileDescriptor.fd, io.netty.channel.unix.FileDescriptor.READ_ADDRESS_CONNECTION_RESET_EXCEPTION, io.netty.channel.unix.FileDescriptor.READ_ADDRESS_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "FileDescriptor{fd="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.channel.unix.FileDescriptor.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Доступ к полям: io.netty.channel.unix.FileDescriptor.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.unix.FileDescriptor.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static io.netty.channel.unix.FileDescriptor from(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Строковые константы: "path", "open"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.channel.unix.FileDescriptor.open, io.netty.channel.unix.Errors.newIOException, io.netty.channel.unix.FileDescriptor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.unix.FileDescriptor from(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Строковые константы: "file"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.io.File.getPath, io.netty.channel.unix.FileDescriptor.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.unix.FileDescriptor[] pipe() throws java.io.IOException {
        // Байткод инструкций: 33
        // Строковые константы: "newPipe"
        // Вызовы методов: io.netty.channel.unix.FileDescriptor.newPipe, io.netty.channel.unix.Errors.newIOException, io.netty.channel.unix.FileDescriptor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final boolean casState(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.atomic.AtomicIntegerFieldUpdater.compareAndSet
        // Доступ к полям: io.netty.channel.unix.FileDescriptor.stateUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isClosed(int arg0) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isInputShutdown(int arg0) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isOutputShutdown(int arg0) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int inputShutdown(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int outputShutdown(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static native int open(java.lang.String arg0);

    private static native int close(int arg0);

    private static native int write(int arg0, java.nio.ByteBuffer arg1, int arg2, int arg3);

    private static native int writeAddress(int arg0, long arg1, int arg2, int arg3);

    private static native long writev(int arg0, java.nio.ByteBuffer[] arg1, int arg2, int arg3, long arg4);

    private static native long writevAddresses(int arg0, long arg1, int arg2);

    private static native int read(int arg0, java.nio.ByteBuffer arg1, int arg2, int arg3);

    private static native int readAddress(int arg0, long arg1, int arg2, int arg3);

    private static native long newPipe();

}
