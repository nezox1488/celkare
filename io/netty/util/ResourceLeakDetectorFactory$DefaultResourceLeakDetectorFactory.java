package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/ResourceLeakDetectorFactory$DefaultResourceLeakDetectorFactory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ResourceLeakDetectorFactory$DefaultResourceLeakDetectorFactory extends io.netty.util.ResourceLeakDetectorFactory {

    // ========== ПОЛЯ ==========
    private final java.lang.reflect.Constructor obsoleteCustomClassConstructor;
    private final java.lang.reflect.Constructor customClassConstructor;

    // ========== МЕТОДЫ ==========

    ResourceLeakDetectorFactory$DefaultResourceLeakDetectorFactory() {
        // Байткод инструкций: 41
        // Строковые константы: "Could not access System proper..."
        // Вызовы методов: io.netty.util.ResourceLeakDetectorFactory.<init>, io.netty.util.ResourceLeakDetectorFactory$DefaultResourceLeakDetectorFactory$1.<init>, java.security.AccessController.doPrivileged, io.netty.util.ResourceLeakDetectorFactory.access$000, io.netty.util.internal.logging.InternalLogger.error
        // Доступ к полям: io.netty.util.ResourceLeakDetectorFactory$DefaultResourceLeakDetectorFactory.customClassConstructor, io.netty.util.ResourceLeakDetectorFactory$DefaultResourceLeakDetectorFactory.obsoleteCustomClassConstructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.reflect.Constructor obsoleteCustomClassConstructor(java.lang.String arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "Class {} does not inherit from...", "Could not load custom resource..."
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getSystemClassLoader, java.lang.Class.forName, java.lang.Class.isAssignableFrom, java.lang.Class.getConstructor, io.netty.util.ResourceLeakDetectorFactory.access$000
        // Доступ к полям: java.lang.Integer.TYPE, java.lang.Long.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.reflect.Constructor customClassConstructor(java.lang.String arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "Class {} does not inherit from...", "Could not load custom resource..."
        // Вызовы методов: io.netty.util.internal.PlatformDependent.getSystemClassLoader, java.lang.Class.forName, java.lang.Class.isAssignableFrom, java.lang.Class.getConstructor, io.netty.util.ResourceLeakDetectorFactory.access$000
        // Доступ к полям: java.lang.Integer.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ResourceLeakDetector newResourceLeakDetector(java.lang.Class arg0, int arg1, long arg2) {
        // Байткод инструкций: 71
        // Строковые константы: "Loaded custom ResourceLeakDete...", "Could not load custom resource...", "Loaded default ResourceLeakDet..."
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.Long.valueOf, java.lang.reflect.Constructor.newInstance, io.netty.util.ResourceLeakDetectorFactory.access$000, java.lang.reflect.Constructor.getDeclaringClass и другие...
        // Доступ к полям: io.netty.util.ResourceLeakDetectorFactory$DefaultResourceLeakDetectorFactory.obsoleteCustomClassConstructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ResourceLeakDetector newResourceLeakDetector(java.lang.Class arg0, int arg1) {
        // Байткод инструкций: 65
        // Строковые константы: "Loaded custom ResourceLeakDete...", "Could not load custom resource...", "Loaded default ResourceLeakDet..."
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.reflect.Constructor.newInstance, io.netty.util.ResourceLeakDetectorFactory.access$000, java.lang.reflect.Constructor.getDeclaringClass, java.lang.Class.getName и другие...
        // Доступ к полям: io.netty.util.ResourceLeakDetectorFactory$DefaultResourceLeakDetectorFactory.customClassConstructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
