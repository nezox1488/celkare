package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/Futures$MappingCheckedFuture.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Futures$MappingCheckedFuture extends com.google.common.util.concurrent.AbstractCheckedFuture {

    // ========== ПОЛЯ ==========
    final com.google.common.base.Function mapper;

    // ========== МЕТОДЫ ==========

    Futures$MappingCheckedFuture(com.google.common.util.concurrent.ListenableFuture arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.util.concurrent.AbstractCheckedFuture.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.Futures$MappingCheckedFuture.mapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Exception mapException(java.lang.Exception arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Function.apply
        // Доступ к полям: com.google.common.util.concurrent.Futures$MappingCheckedFuture.mapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
