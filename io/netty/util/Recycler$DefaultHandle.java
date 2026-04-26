package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/Recycler$DefaultHandle.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Recycler$DefaultHandle implements io.netty.util.Recycler$Handle {

    // ========== ПОЛЯ ==========
    private int lastRecycledId;
    private int recycleId;
    boolean hasBeenRecycled;
    private io.netty.util.Recycler$Stack stack;
    private java.lang.Object value;

    // ========== МЕТОДЫ ==========

    Recycler$DefaultHandle(io.netty.util.Recycler$Stack arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.util.Recycler$DefaultHandle.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void recycle(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "object does not belong to hand..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.util.Recycler$Stack.push
        // Доступ к полям: io.netty.util.Recycler$DefaultHandle.value, io.netty.util.Recycler$DefaultHandle.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.Object access$502(io.netty.util.Recycler$DefaultHandle arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.util.Recycler$DefaultHandle.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$500(io.netty.util.Recycler$DefaultHandle arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.Recycler$DefaultHandle.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.Recycler$Stack access$600(io.netty.util.Recycler$DefaultHandle arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.Recycler$DefaultHandle.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$1102(io.netty.util.Recycler$DefaultHandle arg0, int arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.util.Recycler$DefaultHandle.lastRecycledId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static io.netty.util.Recycler$Stack access$602(io.netty.util.Recycler$DefaultHandle arg0, io.netty.util.Recycler$Stack arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.util.Recycler$DefaultHandle.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$1400(io.netty.util.Recycler$DefaultHandle arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.Recycler$DefaultHandle.recycleId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$1402(io.netty.util.Recycler$DefaultHandle arg0, int arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.util.Recycler$DefaultHandle.recycleId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$1100(io.netty.util.Recycler$DefaultHandle arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.Recycler$DefaultHandle.lastRecycledId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
