package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/NettyRuntime$AvailableProcessorsHolder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class NettyRuntime$AvailableProcessorsHolder {

    // ========== ПОЛЯ ==========
    private int availableProcessors;

    // ========== МЕТОДЫ ==========

    NettyRuntime$AvailableProcessorsHolder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    synchronized void setAvailableProcessors(int arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "availableProcessors", "availableProcessors is already..."
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkPositive, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.util.NettyRuntime$AvailableProcessorsHolder.availableProcessors, java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    synchronized int availableProcessors() {
        // Байткод инструкций: 15
        // Строковые константы: "io.netty.availableProcessors"
        // Вызовы методов: java.lang.Runtime.getRuntime, java.lang.Runtime.availableProcessors, io.netty.util.internal.SystemPropertyUtil.getInt, io.netty.util.NettyRuntime$AvailableProcessorsHolder.setAvailableProcessors
        // Доступ к полям: io.netty.util.NettyRuntime$AvailableProcessorsHolder.availableProcessors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
