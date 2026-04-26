package io.netty.handler.codec.serialization;

// Декомпилировано с демаппингом из: io/netty/handler/codec/serialization/CachingClassResolver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class CachingClassResolver implements io.netty.handler.codec.serialization.ClassResolver {

    // ========== ПОЛЯ ==========
    private final java.util.Map classCache;
    private final io.netty.handler.codec.serialization.ClassResolver delegate;

    // ========== МЕТОДЫ ==========

    CachingClassResolver(io.netty.handler.codec.serialization.ClassResolver arg0, java.util.Map arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.serialization.CachingClassResolver.delegate, io.netty.handler.codec.serialization.CachingClassResolver.classCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Class resolve(java.lang.String arg0) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Map.get, io.netty.handler.codec.serialization.ClassResolver.resolve, java.util.Map.put
        // Доступ к полям: io.netty.handler.codec.serialization.CachingClassResolver.classCache, io.netty.handler.codec.serialization.CachingClassResolver.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
