package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/ResourceLeakDetector.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ResourceLeakDetector {

    // ========== ПОЛЯ ==========
    private static final java.lang.String PROP_LEVEL_OLD = "io.netty.leakDetectionLevel";
    private static final java.lang.String PROP_LEVEL = "io.netty.leakDetection.level";
    private static final io.netty.util.ResourceLeakDetector$Level DEFAULT_LEVEL;
    private static final java.lang.String PROP_TARGET_RECORDS = "io.netty.leakDetection.targetRecords";
    private static final int DEFAULT_TARGET_RECORDS = 4;
    private static final int TARGET_RECORDS;
    private static io.netty.util.ResourceLeakDetector$Level level;
    private static final io.netty.util.internal.logging.InternalLogger logger;
    static final int DEFAULT_SAMPLING_INTERVAL = 128;
    private final java.util.concurrent.ConcurrentMap allLeaks;
    private final java.lang.ref.ReferenceQueue refQueue;
    private final java.util.concurrent.ConcurrentMap reportedLeaks;
    private final java.lang.String resourceType;
    private final int samplingInterval;
    private static final java.util.concurrent.atomic.AtomicReference excludedMethods;

    // ========== МЕТОДЫ ==========

    public static void setEnabled(boolean arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.ResourceLeakDetector.setLevel
        // Доступ к полям: io.netty.util.ResourceLeakDetector$Level.SIMPLE, io.netty.util.ResourceLeakDetector$Level.DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isEnabled() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.ResourceLeakDetector.getLevel, io.netty.util.ResourceLeakDetector$Level.ordinal
        // Доступ к полям: io.netty.util.ResourceLeakDetector$Level.DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void setLevel(io.netty.util.ResourceLeakDetector$Level arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "level"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.util.ResourceLeakDetector.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.util.ResourceLeakDetector$Level getLevel() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.ResourceLeakDetector.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public ResourceLeakDetector(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.StringUtil.simpleClassName, io.netty.util.ResourceLeakDetector.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ResourceLeakDetector(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 9223372036854775807
        // Вызовы методов: io.netty.util.ResourceLeakDetector.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ResourceLeakDetector(java.lang.Class arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.ResourceLeakDetector.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ResourceLeakDetector(java.lang.Class arg0, int arg1) {
        // Байткод инструкций: 7
        // Числовые константы: 9223372036854775807
        // Вызовы методов: io.netty.util.internal.StringUtil.simpleClassName, io.netty.util.ResourceLeakDetector.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ResourceLeakDetector(java.lang.String arg0, int arg1, long arg2) {
        // Байткод инструкций: 28
        // Строковые константы: "resourceType"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.PlatformDependent.newConcurrentHashMap, java.lang.ref.ReferenceQueue.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.util.ResourceLeakDetector.allLeaks, io.netty.util.ResourceLeakDetector.refQueue, io.netty.util.ResourceLeakDetector.reportedLeaks, io.netty.util.ResourceLeakDetector.resourceType, io.netty.util.ResourceLeakDetector.samplingInterval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.util.ResourceLeak open(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.ResourceLeakDetector.track0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.util.ResourceLeakTracker track(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.ResourceLeakDetector.track0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.util.ResourceLeakDetector$DefaultResourceLeak track0(java.lang.Object arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.util.ResourceLeakDetector$Level.ordinal, io.netty.util.internal.PlatformDependent.threadLocalRandom, java.util.Random.nextInt, io.netty.util.ResourceLeakDetector.reportLeak, io.netty.util.ResourceLeakDetector$DefaultResourceLeak.<init>
        // Доступ к полям: io.netty.util.ResourceLeakDetector.level, io.netty.util.ResourceLeakDetector$Level.DISABLED, io.netty.util.ResourceLeakDetector$Level.PARANOID, io.netty.util.ResourceLeakDetector.samplingInterval, io.netty.util.ResourceLeakDetector.refQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void clearRefQueue() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.ref.ReferenceQueue.poll, io.netty.util.ResourceLeakDetector$DefaultResourceLeak.dispose
        // Доступ к полям: io.netty.util.ResourceLeakDetector.refQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void reportLeak() {
        // Байткод инструкций: 48
        // Вызовы методов: io.netty.util.internal.logging.InternalLogger.isErrorEnabled, io.netty.util.ResourceLeakDetector.clearRefQueue, java.lang.ref.ReferenceQueue.poll, io.netty.util.ResourceLeakDetector$DefaultResourceLeak.dispose, io.netty.util.ResourceLeakDetector$DefaultResourceLeak.toString
        // Доступ к полям: io.netty.util.ResourceLeakDetector.logger, io.netty.util.ResourceLeakDetector.refQueue, io.netty.util.ResourceLeakDetector.reportedLeaks, java.lang.Boolean.TRUE, io.netty.util.ResourceLeakDetector.resourceType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void reportTracedLeak(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Строковые константы: "LEAK: {}.release() was not cal..."
        // Вызовы методов: io.netty.util.internal.logging.InternalLogger.error
        // Доступ к полям: io.netty.util.ResourceLeakDetector.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void reportUntracedLeak(java.lang.String arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "LEAK: {}.release() was not cal...", "io.netty.leakDetection.level"
        // Вызовы методов: io.netty.util.ResourceLeakDetector$Level.name, java.lang.String.toLowerCase, io.netty.util.internal.StringUtil.simpleClassName, io.netty.util.internal.logging.InternalLogger.error
        // Доступ к полям: io.netty.util.ResourceLeakDetector.logger, io.netty.util.ResourceLeakDetector$Level.ADVANCED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void reportInstancesLeak(java.lang.String arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void addExclusions(java.lang.Class arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 110
        // Строковые константы: "Can't find '", "' in "
        // Вызовы методов: java.util.Arrays.asList, java.util.HashSet.<init>, java.lang.Class.getDeclaredMethods, java.lang.reflect.Method.getName, java.util.Set.remove и другие...
        // Доступ к полям: io.netty.util.ResourceLeakDetector.excludedMethods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.util.ResourceLeakDetector$Level access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.ResourceLeakDetector.DEFAULT_LEVEL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.ResourceLeakDetector.TARGET_RECORDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.util.concurrent.atomic.AtomicReference access$500() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.ResourceLeakDetector.excludedMethods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
