package org.lwjgl.glfw;

// Декомпилировано с демаппингом из: org/lwjgl/glfw/EventLoop.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class EventLoop {

    // ========== МЕТОДЫ ==========

    private EventLoop() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isMainThread() {
        // Байткод инструкций: 29
        // Строковые константы: "objc_msgSend", "NSThread", "currentThread" и еще 1
        // Вызовы методов: java.lang.Boolean.valueOf, org.lwjgl.system.Configuration.get, java.lang.Boolean.booleanValue, org.lwjgl.system.macosx.ObjCRuntime.getLibrary, org.lwjgl.system.SharedLibrary.getFunctionAddress
        // Доступ к полям: org.lwjgl.system.Configuration.GLFW_CHECK_THREAD0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isJavaStartedOnFirstThread() {
        // Байткод инструкций: 13
        // Строковые константы: "1", "JAVA_STARTED_ON_FIRST_THREAD_"
        // Вызовы методов: java.lang.System.getenv, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.lwjgl.system.macosx.LibC.getpid, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$000() {
        // Байткод инструкций: 2
        // Вызовы методов: org.lwjgl.glfw.EventLoop.isMainThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$100() {
        // Байткод инструкций: 2
        // Вызовы методов: org.lwjgl.glfw.EventLoop.isJavaStartedOnFirstThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
