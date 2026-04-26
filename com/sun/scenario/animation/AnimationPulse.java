package com.sun.scenario.animation;

// Декомпилировано с демаппингом из: com/sun/scenario/animation/AnimationPulse.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class AnimationPulse implements com.sun.scenario.animation.AnimationPulseMBean {

    // ========== ПОЛЯ ==========
    private final java.util.Queue pulseDataQueue;
    private com.sun.scenario.animation.AnimationPulse$PulseData pulseData;
    private volatile boolean isEnabled;
    private final java.util.concurrent.atomic.AtomicLong pulseCounter;
    private final java.util.concurrent.atomic.AtomicLong startMax;
    private final java.util.concurrent.atomic.AtomicLong startSum;
    private final java.util.concurrent.atomic.AtomicLong startAv;
    private final java.util.concurrent.atomic.AtomicLong endMax;
    private final java.util.concurrent.atomic.AtomicLong endSum;
    private final java.util.concurrent.atomic.AtomicLong endAv;
    private final java.util.concurrent.atomic.AtomicLong animationDurationMax;
    private final java.util.concurrent.atomic.AtomicLong animationDurationSum;
    private final java.util.concurrent.atomic.AtomicLong animationDurationAv;
    private final java.util.concurrent.atomic.AtomicLong paintingDurationMax;
    private final java.util.concurrent.atomic.AtomicLong paintingDurationSum;
    private final java.util.concurrent.atomic.AtomicLong paintingDurationAv;
    private final java.util.concurrent.atomic.AtomicLong pulseDurationMax;
    private final java.util.concurrent.atomic.AtomicLong pulseDurationSum;
    private final java.util.concurrent.atomic.AtomicLong pulseDurationAv;
    private final java.util.concurrent.atomic.AtomicLong[] maxAndAv;
    private final com.sun.scenario.animation.AnimationPulse$PulseData$Accessor[] maxAndAvAccessors;
    private final java.util.concurrent.atomic.AtomicLong skippedPulses;
    private int skipPulses;

    // ========== МЕТОДЫ ==========

    public AnimationPulse() {
        // Байткод инструкций: 205
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentLinkedQueue.<init>, java.util.concurrent.atomic.AtomicLong.<init> и другие...
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.pulseDataQueue, com.sun.scenario.animation.AnimationPulse.pulseData, com.sun.scenario.animation.AnimationPulse.isEnabled, com.sun.scenario.animation.AnimationPulse.pulseCounter, com.sun.scenario.animation.AnimationPulse.startMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.scenario.animation.AnimationPulse getDefaultBean() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$AnimationPulseHolder.holder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getEnabled() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setEnabled(boolean arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getPULSE_DURATION() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPrimaryTimer, com.sun.scenario.animation.AbstractPrimaryTimer.getPulseDuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getSkippedPulses() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.skippedPulses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getSkippedPulsesIn1Sec() {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Queue.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.scenario.animation.AnimationPulse$PulseData.getPulseStartFromNow, com.sun.scenario.animation.AnimationPulse$PulseData.getSkippedPulses
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.pulseDataQueue, java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void recordStart(long arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getEnabled, java.util.concurrent.TimeUnit.toNanos, com.sun.scenario.animation.AnimationPulse$PulseData.<init>
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS, com.sun.scenario.animation.AnimationPulse.pulseData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void purgeOldPulseData() {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Queue.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.scenario.animation.AnimationPulse$PulseData.getPulseStartFromNow, java.util.Iterator.remove
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.pulseDataQueue, java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateMaxAndAv() {
        // Байткод инструкций: 66
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.incrementAndGet, com.sun.scenario.animation.AnimationPulse$PulseData$Accessor.get, java.util.concurrent.atomic.AtomicLong.get, java.lang.Math.max, java.util.concurrent.atomic.AtomicLong.set и другие...
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.pulseCounter, com.sun.scenario.animation.AnimationPulse.maxAndAvAccessors, com.sun.scenario.animation.AnimationPulse.pulseData, java.util.concurrent.TimeUnit.MILLISECONDS, com.sun.scenario.animation.AnimationPulse.maxAndAv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void recordEnd() {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getEnabled, com.sun.scenario.animation.AnimationPulse$PulseData.recordEnd, com.sun.scenario.animation.AnimationPulse.purgeOldPulseData, com.sun.scenario.animation.AnimationPulse.updateMaxAndAv, com.sun.scenario.animation.AnimationPulse$PulseData.getSkippedPulses
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.skipPulses, com.sun.scenario.animation.AnimationPulse.pulseData, com.sun.scenario.animation.AnimationPulse.skippedPulses, com.sun.scenario.animation.AnimationPulse.pulseDataQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long getAv(com.sun.scenario.animation.AnimationPulse$PulseData$Accessor arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 54
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getEnabled, java.util.Queue.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.scenario.animation.AnimationPulse$PulseData.getPulseStartFromNow и другие...
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.pulseDataQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long getMax(com.sun.scenario.animation.AnimationPulse$PulseData$Accessor arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getEnabled, java.util.Queue.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.scenario.animation.AnimationPulse$PulseData.getPulseStartFromNow
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.pulseDataQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getStartMax() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.startMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getStartAv() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.startAv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getStartMaxIn1Sec() {
        // Байткод инструкций: 6
        // Числовые константы: 1000
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getMax
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.PulseStartAccessor, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getStartAvIn100Millis() {
        // Байткод инструкций: 6
        // Числовые константы: 100
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getAv
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.PulseStartAccessor, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getEndMax() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.endMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getEndMaxIn1Sec() {
        // Байткод инструкций: 6
        // Числовые константы: 1000
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getMax
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.PulseEndAccessor, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getEndAv() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.endAv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getEndAvIn100Millis() {
        // Байткод инструкций: 6
        // Числовые константы: 100
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getAv
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.PulseEndAccessor, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void recordAnimationEnd() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getEnabled, com.sun.scenario.animation.AnimationPulse$PulseData.recordAnimationEnd
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.pulseData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getAnimationDurationMax() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.animationDurationMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getAnimationMaxIn1Sec() {
        // Байткод инструкций: 6
        // Числовые константы: 1000
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getMax
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.AnimationDurationAccessor, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getAnimationDurationAv() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.animationDurationAv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getAnimationDurationAvIn100Millis() {
        // Байткод инструкций: 6
        // Числовые константы: 100
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getAv
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.AnimationDurationAccessor, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getPaintingDurationMax() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.paintingDurationMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getPaintingDurationMaxIn1Sec() {
        // Байткод инструкций: 6
        // Числовые константы: 1000
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getMax
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.PaintingDurationAccessor, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getPaintingDurationAv() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.paintingDurationAv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getPaintingDurationAvIn100Millis() {
        // Байткод инструкций: 6
        // Числовые константы: 100
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getAv
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.PaintingDurationAccessor, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getScenePaintingDurationMaxIn1Sec() {
        // Байткод инструкций: 6
        // Числовые константы: 1000
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getMax
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.ScenePaintingDurationAccessor, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getPulseDurationMax() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.pulseDurationMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getPulseDurationMaxIn1Sec() {
        // Байткод инструкций: 6
        // Числовые константы: 1000
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getMax
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.PulseDurationAccessor, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getPulseDurationAv() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse.pulseDurationAv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getPulseDurationAvIn100Millis() {
        // Байткод инструкций: 6
        // Числовые константы: 100
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getAv
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.PulseDurationAccessor, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getPaintingPreparationDurationMaxIn1Sec() {
        // Байткод инструкций: 6
        // Числовые константы: 1000
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getMax
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.PaintingPreparationDuration, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getPaintingFinalizationDurationMaxIn1Sec() {
        // Байткод инструкций: 6
        // Числовые константы: 1000
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getMax
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.PaintingFinalizationDuration, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
