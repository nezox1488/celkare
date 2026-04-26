package io.netty.handler.codec.serialization;

// Декомпилировано с демаппингом из: io/netty/handler/codec/serialization/ClassLoaderClassResolver.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class ClassLoaderClassResolver implements io.netty.handler.codec.serialization.ClassResolver {

    // ========== ПОЛЯ ==========
    private final java.lang.ClassLoader classLoader;

    // ========== МЕТОДЫ ==========

    ClassLoaderClassResolver(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.serialization.ClassLoaderClassResolver.classLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Class resolve(java.lang.String arg0) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.ClassLoader.loadClass, java.lang.Class.forName
        // Доступ к полям: io.netty.handler.codec.serialization.ClassLoaderClassResolver.classLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
