package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/QueuedPixelSource.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class QueuedPixelSource implements com.sun.prism.PixelSource {

    // ========== ПОЛЯ ==========
    private volatile com.sun.glass.ui.Pixels beingConsumed;
    private volatile com.sun.glass.ui.Pixels enqueued;
    private final java.util.List saved;
    private final boolean useDirectBuffers;

    // ========== МЕТОДЫ ==========

    public QueuedPixelSource(boolean arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.sun.prism.impl.QueuedPixelSource.saved, com.sun.prism.impl.QueuedPixelSource.useDirectBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized com.sun.glass.ui.Pixels getLatestPixels() {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.prism.impl.QueuedPixelSource.beingConsumed, com.sun.prism.impl.QueuedPixelSource.enqueued
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void doneWithPixels(com.sun.glass.ui.Pixels arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.prism.impl.QueuedPixelSource.beingConsumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void skipLatestPixels() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.prism.impl.QueuedPixelSource.beingConsumed, com.sun.prism.impl.QueuedPixelSource.enqueued
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean usesSameBuffer(com.sun.glass.ui.Pixels arg0, com.sun.glass.ui.Pixels arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.glass.ui.Pixels.getBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized com.sun.glass.ui.Pixels getUnusedPixels(int arg0, int arg1, float arg2, float arg3) {
        // Байткод инструкций: 123
        // Вызовы методов: java.util.List.size, java.util.List.get, java.lang.ref.WeakReference.get, java.util.List.remove, com.sun.prism.impl.QueuedPixelSource.usesSameBuffer и другие...
        // Доступ к полям: com.sun.prism.impl.QueuedPixelSource.saved, com.sun.prism.impl.QueuedPixelSource.beingConsumed, com.sun.prism.impl.QueuedPixelSource.enqueued, com.sun.prism.impl.QueuedPixelSource.useDirectBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void enqueuePixels(com.sun.glass.ui.Pixels arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.impl.QueuedPixelSource.enqueued
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
