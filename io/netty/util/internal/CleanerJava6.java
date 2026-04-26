package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/CleanerJava6.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class CleanerJava6 implements io.netty.util.internal.Cleaner {

    // ========== ПОЛЯ ==========
    private static final long CLEANER_FIELD_OFFSET;
    private static final java.lang.reflect.Method CLEAN_METHOD;
    private static final io.netty.util.internal.logging.InternalLogger logger;

    // ========== МЕТОДЫ ==========

    CleanerJava6() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isSupported() {
        // Байткод инструкций: 10
        // Числовые константы: -1
        // Доступ к полям: io.netty.util.internal.CleanerJava6.CLEANER_FIELD_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void freeDirectBuffer(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.nio.ByteBuffer.isDirect, io.netty.util.internal.PlatformDependent0.getObject, java.lang.reflect.Method.invoke, io.netty.util.internal.PlatformDependent0.throwException
        // Доступ к полям: io.netty.util.internal.CleanerJava6.CLEANER_FIELD_OFFSET, io.netty.util.internal.CleanerJava6.CLEAN_METHOD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
