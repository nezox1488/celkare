package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$LoadingSerializationProxy.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class LocalCache$LoadingSerializationProxy extends com.google.common.cache.LocalCache$ManualSerializationProxy implements com.google.common.cache.LoadingCache, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    transient com.google.common.cache.LoadingCache autoDelegate;

    // ========== МЕТОДЫ ==========

    LocalCache$LoadingSerializationProxy(com.google.common.cache.LocalCache arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LocalCache$ManualSerializationProxy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.google.common.cache.LocalCache$LoadingSerializationProxy.recreateCacheBuilder, com.google.common.cache.CacheBuilder.build
        // Доступ к полям: com.google.common.cache.LocalCache$LoadingSerializationProxy.loader, com.google.common.cache.LocalCache$LoadingSerializationProxy.autoDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(java.lang.Object arg0) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.LoadingCache.get
        // Доступ к полям: com.google.common.cache.LocalCache$LoadingSerializationProxy.autoDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getUnchecked(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.LoadingCache.getUnchecked
        // Доступ к полям: com.google.common.cache.LocalCache$LoadingSerializationProxy.autoDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMap getAll(java.lang.Iterable arg0) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.LoadingCache.getAll
        // Доступ к полям: com.google.common.cache.LocalCache$LoadingSerializationProxy.autoDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object apply(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.LoadingCache.apply
        // Доступ к полям: com.google.common.cache.LocalCache$LoadingSerializationProxy.autoDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void refresh(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.LoadingCache.refresh
        // Доступ к полям: com.google.common.cache.LocalCache$LoadingSerializationProxy.autoDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object readResolve() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$LoadingSerializationProxy.autoDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
