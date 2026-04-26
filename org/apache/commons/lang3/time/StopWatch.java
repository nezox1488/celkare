package org.apache.commons.lang3.time;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/time/StopWatch.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class StopWatch {

    // ========== ПОЛЯ ==========
    private static final long NANO_2_MILLIS = 1000000;
    private org.apache.commons.lang3.time.StopWatch$State runningState;
    private org.apache.commons.lang3.time.StopWatch$SplitState splitState;
    private long startTime;
    private long startTimeMillis;
    private long stopTime;

    // ========== МЕТОДЫ ==========

    public static org.apache.commons.lang3.time.StopWatch createStarted() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.time.StopWatch.<init>, org.apache.commons.lang3.time.StopWatch.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public StopWatch() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.lang3.time.StopWatch$State.UNSTARTED, org.apache.commons.lang3.time.StopWatch.runningState, org.apache.commons.lang3.time.StopWatch$SplitState.UNSPLIT, org.apache.commons.lang3.time.StopWatch.splitState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start() {
        // Байткод инструкций: 30
        // Строковые константы: "Stopwatch must be reset before...", "Stopwatch already started. "
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.lang.System.nanoTime, java.lang.System.currentTimeMillis
        // Доступ к полям: org.apache.commons.lang3.time.StopWatch.runningState, org.apache.commons.lang3.time.StopWatch$State.STOPPED, org.apache.commons.lang3.time.StopWatch$State.UNSTARTED, org.apache.commons.lang3.time.StopWatch.startTime, org.apache.commons.lang3.time.StopWatch.startTimeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stop() {
        // Байткод инструкций: 26
        // Строковые константы: "Stopwatch is not running. "
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.lang.System.nanoTime
        // Доступ к полям: org.apache.commons.lang3.time.StopWatch.runningState, org.apache.commons.lang3.time.StopWatch$State.RUNNING, org.apache.commons.lang3.time.StopWatch$State.SUSPENDED, org.apache.commons.lang3.time.StopWatch.stopTime, org.apache.commons.lang3.time.StopWatch$State.STOPPED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 7
        // Доступ к полям: org.apache.commons.lang3.time.StopWatch$State.UNSTARTED, org.apache.commons.lang3.time.StopWatch.runningState, org.apache.commons.lang3.time.StopWatch$SplitState.UNSPLIT, org.apache.commons.lang3.time.StopWatch.splitState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void split() {
        // Байткод инструкций: 17
        // Строковые константы: "Stopwatch is not running. "
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.lang.System.nanoTime
        // Доступ к полям: org.apache.commons.lang3.time.StopWatch.runningState, org.apache.commons.lang3.time.StopWatch$State.RUNNING, org.apache.commons.lang3.time.StopWatch.stopTime, org.apache.commons.lang3.time.StopWatch$SplitState.SPLIT, org.apache.commons.lang3.time.StopWatch.splitState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unsplit() {
        // Байткод инструкций: 14
        // Строковые константы: "Stopwatch has not been split. "
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: org.apache.commons.lang3.time.StopWatch.splitState, org.apache.commons.lang3.time.StopWatch$SplitState.SPLIT, org.apache.commons.lang3.time.StopWatch$SplitState.UNSPLIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void suspend() {
        // Байткод инструкций: 17
        // Строковые константы: "Stopwatch must be running to s..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.lang.System.nanoTime
        // Доступ к полям: org.apache.commons.lang3.time.StopWatch.runningState, org.apache.commons.lang3.time.StopWatch$State.RUNNING, org.apache.commons.lang3.time.StopWatch.stopTime, org.apache.commons.lang3.time.StopWatch$State.SUSPENDED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void resume() {
        // Байткод инструкций: 23
        // Строковые константы: "Stopwatch must be suspended to..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.lang.System.nanoTime
        // Доступ к полям: org.apache.commons.lang3.time.StopWatch.runningState, org.apache.commons.lang3.time.StopWatch$State.SUSPENDED, org.apache.commons.lang3.time.StopWatch.startTime, org.apache.commons.lang3.time.StopWatch.stopTime, org.apache.commons.lang3.time.StopWatch$State.RUNNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getTime() {
        // Байткод инструкций: 5
        // Числовые константы: 1000000
        // Вызовы методов: org.apache.commons.lang3.time.StopWatch.getNanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getTime(java.util.concurrent.TimeUnit arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.time.StopWatch.getNanoTime, java.util.concurrent.TimeUnit.convert
        // Доступ к полям: java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getNanoTime() {
        // Байткод инструкций: 38
        // Строковые константы: "Illegal running state has occu..."
        // Вызовы методов: java.lang.System.nanoTime, java.lang.RuntimeException.<init>
        // Доступ к полям: org.apache.commons.lang3.time.StopWatch.runningState, org.apache.commons.lang3.time.StopWatch$State.STOPPED, org.apache.commons.lang3.time.StopWatch$State.SUSPENDED, org.apache.commons.lang3.time.StopWatch.stopTime, org.apache.commons.lang3.time.StopWatch.startTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getSplitTime() {
        // Байткод инструкций: 5
        // Числовые константы: 1000000
        // Вызовы методов: org.apache.commons.lang3.time.StopWatch.getSplitNanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getSplitNanoTime() {
        // Байткод инструкций: 16
        // Строковые константы: "Stopwatch must be split to get..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: org.apache.commons.lang3.time.StopWatch.splitState, org.apache.commons.lang3.time.StopWatch$SplitState.SPLIT, org.apache.commons.lang3.time.StopWatch.stopTime, org.apache.commons.lang3.time.StopWatch.startTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getStartTime() {
        // Байткод инструкций: 13
        // Строковые константы: "Stopwatch has not been started"
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: org.apache.commons.lang3.time.StopWatch.runningState, org.apache.commons.lang3.time.StopWatch$State.UNSTARTED, org.apache.commons.lang3.time.StopWatch.startTimeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.time.StopWatch.getTime, org.apache.commons.lang3.time.DurationFormatUtils.formatDurationHMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toSplitString() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.time.StopWatch.getSplitTime, org.apache.commons.lang3.time.DurationFormatUtils.formatDurationHMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isStarted() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.time.StopWatch$State.isStarted
        // Доступ к полям: org.apache.commons.lang3.time.StopWatch.runningState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSuspended() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.time.StopWatch$State.isSuspended
        // Доступ к полям: org.apache.commons.lang3.time.StopWatch.runningState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isStopped() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.time.StopWatch$State.isStopped
        // Доступ к полям: org.apache.commons.lang3.time.StopWatch.runningState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
