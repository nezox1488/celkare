package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ServiceManager$ServiceManagerState.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ServiceManager$ServiceManagerState {

    // ========== ПОЛЯ ==========
    final com.google.common.util.concurrent.Monitor monitor;
    final com.google.common.collect.SetMultimap servicesByState;
    final com.google.common.collect.Multiset states;
    final java.util.Map startupTimers;
    boolean ready;
    boolean transitioned;
    final int numberOfServices;
    final com.google.common.util.concurrent.Monitor$Guard awaitHealthGuard;
    final com.google.common.util.concurrent.Monitor$Guard stoppedGuard;
    final java.util.List listeners;

    // ========== МЕТОДЫ ==========

    ServiceManager$ServiceManagerState(com.google.common.collect.ImmutableCollection arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.Object.<init>, com.google.common.util.concurrent.Monitor.<init>, com.google.common.collect.MultimapBuilder.enumKeys, com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys.linkedHashSetValues, com.google.common.collect.MultimapBuilder$SetMultimapBuilder.build
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.monitor, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.servicesByState, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.states, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.startupTimers, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.awaitHealthGuard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void tryStartTiming(com.google.common.util.concurrent.Service arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.google.common.util.concurrent.Monitor.enter, java.util.Map.get, com.google.common.base.Stopwatch.createStarted, java.util.Map.put, com.google.common.util.concurrent.Monitor.leave
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.monitor, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.startupTimers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void markReady() {
        // Байткод инструкций: 65
        // Строковые константы: "Services started transitioning..."
        // Вызовы методов: com.google.common.util.concurrent.Monitor.enter, com.google.common.collect.Lists.newArrayList, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.servicesByState, com.google.common.collect.ImmutableMultimap.values, com.google.common.collect.ImmutableCollection.iterator и другие...
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.monitor, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.transitioned, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.ready, com.google.common.util.concurrent.Service$State.NEW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void addListener(com.google.common.util.concurrent.ServiceManager$Listener arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "listener", "executor"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.Monitor.enter, com.google.common.util.concurrent.Monitor$Guard.isSatisfied, com.google.common.util.concurrent.ListenerCallQueue.<init>, java.util.List.add
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.monitor, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.stoppedGuard, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void awaitHealthy() {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.util.concurrent.Monitor.enterWhenUninterruptibly, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.checkHealthy, com.google.common.util.concurrent.Monitor.leave
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.monitor, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.awaitHealthGuard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void awaitHealthy(long arg0, java.util.concurrent.TimeUnit arg1) throws java.util.concurrent.TimeoutException {
        // Байткод инструкций: 48
        // Строковые константы: "Timeout waiting for the servic..."
        // Вызовы методов: com.google.common.util.concurrent.Monitor.enter, com.google.common.util.concurrent.Monitor.waitForUninterruptibly, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.common.collect.ImmutableSet.of
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.monitor, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.awaitHealthGuard, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.servicesByState, com.google.common.util.concurrent.Service$State.NEW, com.google.common.util.concurrent.Service$State.STARTING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void awaitStopped() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.util.concurrent.Monitor.enterWhenUninterruptibly, com.google.common.util.concurrent.Monitor.leave
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.monitor, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.stoppedGuard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void awaitStopped(long arg0, java.util.concurrent.TimeUnit arg1) throws java.util.concurrent.TimeoutException {
        // Байткод инструкций: 46
        // Строковые константы: "Timeout waiting for the servic..."
        // Вызовы методов: com.google.common.util.concurrent.Monitor.enter, com.google.common.util.concurrent.Monitor.waitForUninterruptibly, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.EnumSet.of
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.monitor, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.stoppedGuard, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.servicesByState, com.google.common.util.concurrent.Service$State.TERMINATED, com.google.common.util.concurrent.Service$State.FAILED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.ImmutableMultimap servicesByState() {
        // Байткод инструкций: 46
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap.builder, com.google.common.util.concurrent.Monitor.enter, com.google.common.collect.SetMultimap.entries, java.util.Set.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.monitor, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.servicesByState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableMap startupTimes() {
        // Байткод инструкций: 72
        // Вызовы методов: com.google.common.util.concurrent.Monitor.enter, java.util.Map.size, com.google.common.collect.Lists.newArrayListWithCapacity, java.util.Map.entrySet, java.util.Set.iterator и другие...
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.monitor, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.startupTimers, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void transitionService(com.google.common.util.concurrent.Service arg0, com.google.common.util.concurrent.Service$State arg1, com.google.common.util.concurrent.Service$State arg2) {
        // Байткод инструкций: 144
        // Строковые константы: "Service %s not at the expected...", "Service %s in the state map un...", "Started {0} in {1}."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, com.google.common.util.concurrent.Monitor.enter, com.google.common.util.concurrent.Monitor.leave, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.executeListeners и другие...
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.monitor, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.transitioned, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.ready, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.servicesByState, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.startupTimers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void fireStoppedListeners() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.ServiceManager.access$300, com.google.common.util.concurrent.ListenerCallQueue$Callback.enqueueOn
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void fireHealthyListeners() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.ServiceManager.access$400, com.google.common.util.concurrent.ListenerCallQueue$Callback.enqueueOn
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void fireFailedListeners(com.google.common.util.concurrent.Service arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "failed({service=", "})"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.google.common.util.concurrent.ServiceManager$ServiceManagerState$2.<init>, com.google.common.util.concurrent.ServiceManager$ServiceManagerState$2.enqueueOn
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void executeListeners() {
        // Байткод инструкций: 29
        // Строковые константы: "It is incorrect to execute lis..."
        // Вызовы методов: com.google.common.util.concurrent.Monitor.isOccupiedByCurrentThread, com.google.common.base.Preconditions.checkState, java.util.List.size, java.util.List.get, com.google.common.util.concurrent.ListenerCallQueue.execute
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.monitor, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void checkHealthy() {
        // Байткод инструкций: 28
        // Строковые константы: "Expected to be healthy after s..."
        // Вызовы методов: com.google.common.collect.Multiset.count, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.common.base.Predicates.equalTo, com.google.common.base.Predicates.not
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.states, com.google.common.util.concurrent.Service$State.RUNNING, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.numberOfServices, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.servicesByState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
