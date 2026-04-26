package io.netty.channel.kqueue;

// Декомпилировано с демаппингом из: io/netty/channel/kqueue/KQueueStaticallyReferencedJniMethods.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class KQueueStaticallyReferencedJniMethods {

    // ========== МЕТОДЫ ==========

    private KQueueStaticallyReferencedJniMethods() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static native short evAdd();

    static native short evEnable();

    static native short evDisable();

    static native short evDelete();

    static native short evClear();

    static native short evEOF();

    static native short evError();

    static native short noteReadClosed();

    static native short noteConnReset();

    static native short noteDisconnected();

    static native short evfiltRead();

    static native short evfiltWrite();

    static native short evfiltUser();

    static native short evfiltSock();

}
