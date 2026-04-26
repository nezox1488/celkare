package io.netty.channel.kqueue;

// Декомпилировано с демаппингом из: io/netty/channel/kqueue/Native.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Native {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    static final short EV_ADD;
    static final short EV_ENABLE;
    static final short EV_DISABLE;
    static final short EV_DELETE;
    static final short EV_CLEAR;
    static final short EV_ERROR;
    static final short EV_EOF;
    static final int NOTE_READCLOSED;
    static final int NOTE_CONNRESET;
    static final int NOTE_DISCONNECTED;
    static final int NOTE_RDHUP;
    static final short EV_ADD_CLEAR_ENABLE;
    static final short EV_DELETE_DISABLE;
    static final short EVFILT_READ;
    static final short EVFILT_WRITE;
    static final short EVFILT_USER;
    static final short EVFILT_SOCK;

    // ========== МЕТОДЫ ==========

    static io.netty.channel.unix.FileDescriptor newKQueue() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.kqueue.Native.kqueueCreate, io.netty.channel.unix.FileDescriptor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int keventWait(int arg0, io.netty.channel.kqueue.KQueueEventArray arg1, io.netty.channel.kqueue.KQueueEventArray arg2, int arg3, int arg4) throws java.io.IOException {
        // Байткод инструкций: 22
        // Строковые константы: "kevent"
        // Вызовы методов: io.netty.channel.kqueue.KQueueEventArray.memoryAddress, io.netty.channel.kqueue.KQueueEventArray.size, io.netty.channel.kqueue.KQueueEventArray.capacity, io.netty.channel.kqueue.Native.keventWait, io.netty.channel.unix.Errors.newIOException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static native int kqueueCreate();

    private static native int keventWait(int arg0, long arg1, int arg2, long arg3, int arg4, int arg5, int arg6);

    static native int keventTriggerUserEvent(int arg0, int arg1);

    static native int keventAddUserEvent(int arg0, int arg1);

    static native int sizeofKEvent();

    static native int offsetofKEventIdent();

    static native int offsetofKEventFlags();

    static native int offsetofKEventFFlags();

    static native int offsetofKEventFilter();

    static native int offsetofKeventData();

    private static void loadNativeLibrary() {
        // Байткод инструкций: 68
        // Строковые константы: "os.name", "mac", "bsd" и еще 4
        // Вызовы методов: io.netty.util.internal.SystemPropertyUtil.get, java.lang.String.toLowerCase, java.lang.String.trim, java.lang.String.startsWith, java.lang.String.contains и другие...
        // Доступ к полям: java.util.Locale.UK, io.netty.channel.kqueue.Native.logger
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
