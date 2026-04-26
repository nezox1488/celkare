package com.google.common.eventbus;

// Декомпилировано с демаппингом из: com/google/common/eventbus/SubscriberRegistry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class SubscriberRegistry {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.ConcurrentMap subscribers;
    private final com.google.common.eventbus.EventBus bus;
    private static final com.google.common.cache.LoadingCache subscriberMethodsCache;
    private static final com.google.common.cache.LoadingCache flattenHierarchyCache;

    // ========== МЕТОДЫ ==========

    SubscriberRegistry(com.google.common.eventbus.EventBus arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.Maps.newConcurrentMap, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.eventbus.SubscriberRegistry.subscribers, com.google.common.eventbus.SubscriberRegistry.bus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void register(java.lang.Object arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: com.google.common.eventbus.SubscriberRegistry.findAllSubscribers, com.google.common.collect.Multimap.asMap, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.google.common.eventbus.SubscriberRegistry.subscribers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void unregister(java.lang.Object arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "missing event subscriber for a...", " registered?"
        // Вызовы методов: com.google.common.eventbus.SubscriberRegistry.findAllSubscribers, com.google.common.collect.Multimap.asMap, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.google.common.eventbus.SubscriberRegistry.subscribers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Set getSubscribersForTesting(java.lang.Class arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get, com.google.common.collect.ImmutableSet.of, com.google.common.base.MoreObjects.firstNonNull
        // Доступ к полям: com.google.common.eventbus.SubscriberRegistry.subscribers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator getSubscribers(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.Object.getClass, com.google.common.eventbus.SubscriberRegistry.flattenHierarchy, com.google.common.collect.ImmutableSet.size, com.google.common.collect.Lists.newArrayListWithCapacity, com.google.common.collect.ImmutableSet.iterator
        // Доступ к полям: com.google.common.eventbus.SubscriberRegistry.subscribers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.Multimap findAllSubscribers(java.lang.Object arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.google.common.collect.HashMultimap.create, java.lang.Object.getClass, com.google.common.eventbus.SubscriberRegistry.getAnnotatedMethods, com.google.common.collect.ImmutableList.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.google.common.eventbus.SubscriberRegistry.bus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableList getAnnotatedMethods(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.LoadingCache.getUnchecked
        // Доступ к полям: com.google.common.eventbus.SubscriberRegistry.subscriberMethodsCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableList getAnnotatedMethodsNotCached(java.lang.Class arg0) {
        // Байткод инструкций: 82
        // Строковые константы: "Method %s has @Subscribe annot..."
        // Вызовы методов: com.google.common.reflect.TypeToken.of, com.google.common.reflect.TypeToken.getTypes, com.google.common.reflect.TypeToken$TypeSet.rawTypes, com.google.common.collect.Maps.newHashMap, java.util.Set.iterator и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableSet flattenHierarchy(java.lang.Class arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.cache.LoadingCache.getUnchecked, com.google.common.util.concurrent.UncheckedExecutionException.getCause, com.google.common.base.Throwables.propagate
        // Доступ к полям: com.google.common.eventbus.SubscriberRegistry.flattenHierarchyCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableList access$000(java.lang.Class arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.eventbus.SubscriberRegistry.getAnnotatedMethodsNotCached
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
