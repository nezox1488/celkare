package io.netty.channel.unix;

// Декомпилировано с демаппингом из: io/netty/channel/unix/PeerCredentials.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class PeerCredentials {

    // ========== ПОЛЯ ==========
    private final int pid;
    private final int uid;
    private final int[] gids;

    // ========== МЕТОДЫ ==========

    PeerCredentials(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.channel.unix.PeerCredentials.pid, io.netty.channel.unix.PeerCredentials.uid, io.netty.util.internal.EmptyArrays.EMPTY_INTS, io.netty.channel.unix.PeerCredentials.gids
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int pid() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.unix.PeerCredentials.pid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int uid() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.unix.PeerCredentials.uid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int[] gids() {
        // Байткод инструкций: 5
        // Вызовы методов: [I.clone
        // Доступ к полям: io.netty.channel.unix.PeerCredentials.gids
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 57
        // Строковые константы: "UserCredentials[pid=", "; uid=", "; gids=[" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.channel.unix.PeerCredentials.pid, io.netty.channel.unix.PeerCredentials.uid, io.netty.channel.unix.PeerCredentials.gids
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
