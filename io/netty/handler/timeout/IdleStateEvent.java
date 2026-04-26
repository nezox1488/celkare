package io.netty.handler.timeout;

// Декомпилировано с демаппингом из: io/netty/handler/timeout/IdleStateEvent.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class IdleStateEvent {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.timeout.IdleStateEvent FIRST_READER_IDLE_STATE_EVENT;
    public static final io.netty.handler.timeout.IdleStateEvent READER_IDLE_STATE_EVENT;
    public static final io.netty.handler.timeout.IdleStateEvent FIRST_WRITER_IDLE_STATE_EVENT;
    public static final io.netty.handler.timeout.IdleStateEvent WRITER_IDLE_STATE_EVENT;
    public static final io.netty.handler.timeout.IdleStateEvent FIRST_ALL_IDLE_STATE_EVENT;
    public static final io.netty.handler.timeout.IdleStateEvent ALL_IDLE_STATE_EVENT;
    private final io.netty.handler.timeout.IdleState state;
    private final boolean first;

    // ========== МЕТОДЫ ==========

    protected IdleStateEvent(io.netty.handler.timeout.IdleState arg0, boolean arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "state"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.timeout.IdleStateEvent.state, io.netty.handler.timeout.IdleStateEvent.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.timeout.IdleState state() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.timeout.IdleStateEvent.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isFirst() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.timeout.IdleStateEvent.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
