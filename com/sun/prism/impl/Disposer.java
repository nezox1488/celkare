package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/Disposer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Disposer {

    // ========== ПОЛЯ ==========
    private static com.sun.prism.impl.Disposer disposerInstance;
    private static final int WEAK = 0;
    private static final int PHANTOM = 1;
    private static final int SOFT = 2;
    private static int refType;
    private final java.lang.ref.ReferenceQueue queue;
    private final java.util.Hashtable records;
    private final java.util.LinkedList disposalQueue;

    // ========== МЕТОДЫ ==========

    private Disposer() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, java.lang.ref.ReferenceQueue.<init>, java.util.Hashtable.<init>, java.util.LinkedList.<init>
        // Доступ к полям: com.sun.prism.impl.Disposer.queue, com.sun.prism.impl.Disposer.records, com.sun.prism.impl.Disposer.disposalQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void addRecord(java.lang.Object arg0, com.sun.prism.impl.Disposer$Record arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.impl.Disposer.add
        // Доступ к полям: com.sun.prism.impl.Disposer.disposerInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void disposeRecord(com.sun.prism.impl.Disposer$Record arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.impl.Disposer.addToDisposalQueue
        // Доступ к полям: com.sun.prism.impl.Disposer.disposerInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void cleanUp() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.impl.Disposer.disposeUnreachables, com.sun.prism.impl.Disposer.processDisposalQueue
        // Доступ к полям: com.sun.prism.impl.Disposer.disposerInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized void add(java.lang.Object arg0, com.sun.prism.impl.Disposer$Record arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: com.sun.prism.impl.Disposer$Target.getDisposerReferent, java.lang.ref.PhantomReference.<init>, java.lang.ref.SoftReference.<init>, java.lang.ref.WeakReference.<init>, java.util.Hashtable.put
        // Доступ к полям: com.sun.prism.impl.Disposer.refType, com.sun.prism.impl.Disposer.queue, com.sun.prism.impl.Disposer.records
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized void addToDisposalQueue(com.sun.prism.impl.Disposer$Record arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.LinkedList.add
        // Доступ к полям: com.sun.prism.impl.Disposer.disposalQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized void disposeUnreachables() {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.ref.ReferenceQueue.poll, java.lang.ref.Reference.clear, java.util.Hashtable.remove, com.sun.prism.impl.Disposer$Record.dispose, java.io.PrintStream.println
        // Доступ к полям: com.sun.prism.impl.Disposer.queue, com.sun.prism.impl.Disposer.records, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized void processDisposalQueue() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.LinkedList.isEmpty, java.util.LinkedList.remove, com.sun.prism.impl.Disposer$Record.dispose
        // Доступ к полям: com.sun.prism.impl.Disposer.disposalQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
