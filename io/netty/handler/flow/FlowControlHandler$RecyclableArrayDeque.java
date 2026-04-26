package io.netty.handler.flow;

// Декомпилировано с демаппингом из: io/netty/handler/flow/FlowControlHandler$RecyclableArrayDeque.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class FlowControlHandler$RecyclableArrayDeque extends java.util.ArrayDeque {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final int DEFAULT_NUM_ELEMENTS = 2;
    private static final io.netty.util.Recycler RECYCLER;
    private final io.netty.util.Recycler$Handle handle;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.flow.FlowControlHandler$RecyclableArrayDeque newInstance() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.Recycler.get
        // Доступ к полям: io.netty.handler.flow.FlowControlHandler$RecyclableArrayDeque.RECYCLER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private FlowControlHandler$RecyclableArrayDeque(int arg0, io.netty.util.Recycler$Handle arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.ArrayDeque.<init>
        // Доступ к полям: io.netty.handler.flow.FlowControlHandler$RecyclableArrayDeque.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void recycle() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.flow.FlowControlHandler$RecyclableArrayDeque.clear, io.netty.util.Recycler$Handle.recycle
        // Доступ к полям: io.netty.handler.flow.FlowControlHandler$RecyclableArrayDeque.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    FlowControlHandler$RecyclableArrayDeque(int arg0, io.netty.util.Recycler$Handle arg1, io.netty.handler.flow.FlowControlHandler$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.flow.FlowControlHandler$RecyclableArrayDeque.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
