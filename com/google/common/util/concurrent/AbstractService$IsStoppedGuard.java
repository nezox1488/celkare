package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AbstractService$IsStoppedGuard.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class AbstractService$IsStoppedGuard extends com.google.common.util.concurrent.Monitor$Guard {

    // ========== ПОЛЯ ==========
    final com.google.common.util.concurrent.AbstractService this$0;

    // ========== МЕТОДЫ ==========

    AbstractService$IsStoppedGuard(com.google.common.util.concurrent.AbstractService arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.util.concurrent.AbstractService.access$000, com.google.common.util.concurrent.Monitor$Guard.<init>
        // Доступ к полям: com.google.common.util.concurrent.AbstractService$IsStoppedGuard.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSatisfied() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.AbstractService.state, com.google.common.util.concurrent.Service$State.isTerminal
        // Доступ к полям: com.google.common.util.concurrent.AbstractService$IsStoppedGuard.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
