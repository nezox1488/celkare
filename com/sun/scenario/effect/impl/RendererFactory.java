package com.sun.scenario.effect.impl;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/RendererFactory.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class RendererFactory {

    // ========== ПОЛЯ ==========
    private static java.lang.String rootPkg;
    private static boolean tryRSL;
    private static boolean trySIMD;
    private static boolean tryJOGL;
    private static boolean tryPrism;

    // ========== МЕТОДЫ ==========

    RendererFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isRSLFriendly(java.lang.Class arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "sun.java2d.pipe.hw.AccelGraphi..."
        // Вызовы методов: java.lang.Class.getName, java.lang.String.equals, java.lang.Class.getInterfaces, com.sun.scenario.effect.impl.RendererFactory.isRSLFriendly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isRSLAvailable(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.FilterContext.getReferent, java.lang.Object.getClass, com.sun.scenario.effect.impl.RendererFactory.isRSLFriendly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static com.sun.scenario.effect.impl.Renderer createRSLRenderer(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "createRenderer"
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getMethod, java.lang.reflect.Method.invoke
        // Доступ к полям: com.sun.scenario.effect.impl.RendererFactory.rootPkg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.scenario.effect.impl.Renderer createJOGLRenderer(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "createRenderer"
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getMethod, java.lang.reflect.Method.invoke
        // Доступ к полям: com.sun.scenario.effect.impl.RendererFactory.tryJOGL, com.sun.scenario.effect.impl.RendererFactory.rootPkg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.scenario.effect.impl.Renderer createPrismRenderer(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "createRenderer"
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getMethod, java.lang.reflect.Method.invoke, java.lang.Throwable.printStackTrace
        // Доступ к полям: com.sun.scenario.effect.impl.RendererFactory.tryPrism, com.sun.scenario.effect.impl.RendererFactory.rootPkg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.scenario.effect.impl.Renderer getSSERenderer() {
        // Байткод инструкций: 37
        // Строковые константы: "getSSEInstance"
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getMethod, java.lang.reflect.Method.invoke, java.lang.Throwable.printStackTrace
        // Доступ к полям: com.sun.scenario.effect.impl.RendererFactory.trySIMD, com.sun.scenario.effect.impl.RendererFactory.rootPkg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.scenario.effect.impl.Renderer getJavaRenderer() {
        // Байткод инструкций: 43
        // Строковые константы: "com.sun.glass.ui.Screen", "createJSWInstance"
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getMethod, java.lang.reflect.Method.invoke, java.lang.Throwable.printStackTrace
        // Доступ к полям: com.sun.scenario.effect.impl.RendererFactory.rootPkg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.scenario.effect.impl.Renderer getJavaRenderer(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "createJSWInstance"
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getMethod, java.lang.reflect.Method.invoke
        // Доступ к полям: com.sun.scenario.effect.impl.RendererFactory.rootPkg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.scenario.effect.impl.Renderer getSoftwareRenderer() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.impl.RendererFactory.getSSERenderer, com.sun.scenario.effect.impl.RendererFactory.getJavaRenderer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.scenario.effect.impl.Renderer createRenderer(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.scenario.effect.impl.Renderer lambda$createRenderer$0(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 58
        // Строковые константы: ".", "PrFilterContext"
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getName, java.lang.String.lastIndexOf, java.lang.String.substring, java.lang.String.equals и другие...
        // Доступ к полям: com.sun.scenario.effect.impl.RendererFactory.tryPrism, com.sun.scenario.effect.impl.RendererFactory.tryRSL, com.sun.scenario.effect.impl.RendererFactory.tryJOGL, com.sun.scenario.effect.impl.RendererFactory.trySIMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
