package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/ResourceLeakDetectorFactory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class ResourceLeakDetectorFactory {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static volatile io.netty.util.ResourceLeakDetectorFactory factoryInstance;

    // ========== МЕТОДЫ ==========

    public ResourceLeakDetectorFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.util.ResourceLeakDetectorFactory instance() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.ResourceLeakDetectorFactory.factoryInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setResourceLeakDetectorFactory(io.netty.util.ResourceLeakDetectorFactory arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "factory"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.util.ResourceLeakDetectorFactory.factoryInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.util.ResourceLeakDetector newResourceLeakDetector(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.ResourceLeakDetectorFactory.newResourceLeakDetector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract io.netty.util.ResourceLeakDetector newResourceLeakDetector(java.lang.Class arg0, int arg1, long arg2);

    public io.netty.util.ResourceLeakDetector newResourceLeakDetector(java.lang.Class arg0, int arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 9223372036854775807
        // Вызовы методов: io.netty.util.ResourceLeakDetectorFactory.newResourceLeakDetector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.internal.logging.InternalLogger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.ResourceLeakDetectorFactory.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
