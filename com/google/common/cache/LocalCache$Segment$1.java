package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$Segment$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LocalCache$Segment$1 implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    final java.lang.Object val$key;
    final int val$hash;
    final com.google.common.cache.LocalCache$LoadingValueReference val$loadingValueReference;
    final com.google.common.util.concurrent.ListenableFuture val$loadingFuture;
    final com.google.common.cache.LocalCache$Segment this$0;

    // ========== МЕТОДЫ ==========

    LocalCache$Segment$1(com.google.common.cache.LocalCache$Segment arg0, java.lang.Object arg1, int arg2, com.google.common.cache.LocalCache$LoadingValueReference arg3, com.google.common.util.concurrent.ListenableFuture arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.cache.LocalCache$Segment$1.this$0, com.google.common.cache.LocalCache$Segment$1.val$key, com.google.common.cache.LocalCache$Segment$1.val$hash, com.google.common.cache.LocalCache$Segment$1.val$loadingValueReference, com.google.common.cache.LocalCache$Segment$1.val$loadingFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 29
        // Строковые константы: "Exception thrown during refres..."
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.getAndRecordStats, java.util.logging.Logger.log, com.google.common.cache.LocalCache$LoadingValueReference.setException
        // Доступ к полям: com.google.common.cache.LocalCache$Segment$1.this$0, com.google.common.cache.LocalCache$Segment$1.val$key, com.google.common.cache.LocalCache$Segment$1.val$hash, com.google.common.cache.LocalCache$Segment$1.val$loadingValueReference, com.google.common.cache.LocalCache$Segment$1.val$loadingFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
