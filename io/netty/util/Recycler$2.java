package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/Recycler$2.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class Recycler$2 extends io.netty.util.concurrent.FastThreadLocal {

    // ========== ПОЛЯ ==========
    final io.netty.util.Recycler this$0;

    // ========== МЕТОДЫ ==========

    Recycler$2(io.netty.util.Recycler arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocal.<init>
        // Доступ к полям: io.netty.util.Recycler$2.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.util.Recycler$Stack initialValue() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Thread.currentThread, io.netty.util.Recycler.access$000, io.netty.util.Recycler.access$100, io.netty.util.Recycler.access$200, io.netty.util.Recycler.access$300
        // Доступ к полям: io.netty.util.Recycler$2.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void onRemoval(io.netty.util.Recycler$Stack arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.ref.WeakReference.get, java.lang.Thread.currentThread, io.netty.util.Recycler.access$400, io.netty.util.concurrent.FastThreadLocal.isSet, io.netty.util.concurrent.FastThreadLocal.get
        // Доступ к полям: io.netty.util.Recycler$Stack.threadRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onRemoval(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.Recycler$2.onRemoval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object initialValue() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.Recycler$2.initialValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
