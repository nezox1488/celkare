package io.netty.handler.codec.serialization;

// Декомпилировано с демаппингом из: io/netty/handler/codec/serialization/ClassResolvers.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ClassResolvers {

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.serialization.ClassResolver cacheDisabled(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.serialization.ClassResolvers.defaultClassLoader, io.netty.handler.codec.serialization.ClassLoaderClassResolver.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.serialization.ClassResolver weakCachingResolver(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.serialization.ClassResolvers.defaultClassLoader, io.netty.handler.codec.serialization.ClassLoaderClassResolver.<init>, java.util.HashMap.<init>, io.netty.handler.codec.serialization.WeakReferenceMap.<init>, io.netty.handler.codec.serialization.CachingClassResolver.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.serialization.ClassResolver softCachingResolver(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.serialization.ClassResolvers.defaultClassLoader, io.netty.handler.codec.serialization.ClassLoaderClassResolver.<init>, java.util.HashMap.<init>, io.netty.handler.codec.serialization.SoftReferenceMap.<init>, io.netty.handler.codec.serialization.CachingClassResolver.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.serialization.ClassResolver weakCachingConcurrentResolver(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.serialization.ClassResolvers.defaultClassLoader, io.netty.handler.codec.serialization.ClassLoaderClassResolver.<init>, io.netty.util.internal.PlatformDependent.newConcurrentHashMap, io.netty.handler.codec.serialization.WeakReferenceMap.<init>, io.netty.handler.codec.serialization.CachingClassResolver.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.serialization.ClassResolver softCachingConcurrentResolver(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.serialization.ClassResolvers.defaultClassLoader, io.netty.handler.codec.serialization.ClassLoaderClassResolver.<init>, io.netty.util.internal.PlatformDependent.newConcurrentHashMap, io.netty.handler.codec.serialization.SoftReferenceMap.<init>, io.netty.handler.codec.serialization.CachingClassResolver.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.ClassLoader defaultClassLoader(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getContextClassLoader, io.netty.util.internal.PlatformDependent.getClassLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ClassResolvers() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
