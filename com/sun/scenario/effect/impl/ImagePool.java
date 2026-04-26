package com.sun.scenario.effect.impl;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/ImagePool.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class ImagePool {

    // ========== ПОЛЯ ==========
    public static long numEffects;
    static long numCreated;
    static long pixelsCreated;
    static long numAccessed;
    static long pixelsAccessed;
    static final int QUANT = 32;
    private final java.util.List unlocked;
    private final java.util.List locked;
    private final boolean usePurgatory;
    private final java.util.List hardPurgatory;
    private final java.util.List softPurgatory;

    // ========== МЕТОДЫ ==========

    static void printStats() {
        // Байткод инструкций: 46
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: java.lang.System.out, com.sun.scenario.effect.impl.ImagePool.numEffects, com.sun.scenario.effect.impl.ImagePool.numCreated, com.sun.scenario.effect.impl.ImagePool.pixelsCreated, com.sun.scenario.effect.impl.ImagePool.numAccessed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ImagePool() {
        // Байткод инструкций: 27
        // Строковые константы: "decora.purgatory"
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, java.lang.Boolean.getBoolean
        // Доступ к полям: com.sun.scenario.effect.impl.ImagePool.unlocked, com.sun.scenario.effect.impl.ImagePool.locked, com.sun.scenario.effect.impl.ImagePool.usePurgatory, com.sun.scenario.effect.impl.ImagePool.hardPurgatory, com.sun.scenario.effect.impl.ImagePool.softPurgatory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized com.sun.scenario.effect.impl.PoolFilterable checkOut(com.sun.scenario.effect.impl.Renderer arg0, int arg1, int arg2) {
        // Байткод инструкций: 233
        // Числовые константы: 2147483647
        // Вызовы методов: com.sun.scenario.effect.impl.Renderer.getCompatibleWidth, com.sun.scenario.effect.impl.Renderer.getCompatibleHeight, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.sun.scenario.effect.impl.ImagePool.numAccessed, com.sun.scenario.effect.impl.ImagePool.pixelsAccessed, com.sun.scenario.effect.impl.ImagePool.unlocked, com.sun.scenario.effect.impl.ImagePool.locked, com.sun.scenario.effect.impl.ImagePool.numCreated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void checkIn(com.sun.scenario.effect.impl.PoolFilterable arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.ref.SoftReference.get, java.util.Iterator.remove и другие...
        // Доступ к полям: com.sun.scenario.effect.impl.ImagePool.locked, com.sun.scenario.effect.impl.ImagePool.usePurgatory, com.sun.scenario.effect.impl.ImagePool.hardPurgatory, com.sun.scenario.effect.impl.ImagePool.softPurgatory, com.sun.scenario.effect.impl.ImagePool.unlocked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void releasePurgatory() {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.List.isEmpty, java.util.List.addAll, java.util.List.clear
        // Доступ к полям: com.sun.scenario.effect.impl.ImagePool.usePurgatory, com.sun.scenario.effect.impl.ImagePool.softPurgatory, com.sun.scenario.effect.impl.ImagePool.unlocked, com.sun.scenario.effect.impl.ImagePool.hardPurgatory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void pruneCache() {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.ref.SoftReference.get, com.sun.scenario.effect.Filterable.flush
        // Доступ к полям: com.sun.scenario.effect.impl.ImagePool.unlocked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void dispose() {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.ref.SoftReference.get, com.sun.scenario.effect.Filterable.flush
        // Доступ к полям: com.sun.scenario.effect.impl.ImagePool.unlocked, com.sun.scenario.effect.impl.ImagePool.locked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Object lambda$static$0() {
        // Байткод инструкций: 11
        // Строковые константы: "decora.showstats"
        // Вызовы методов: java.lang.System.getProperty, java.lang.Runtime.getRuntime, com.sun.scenario.effect.impl.ImagePool$1.<init>, java.lang.Runtime.addShutdownHook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
