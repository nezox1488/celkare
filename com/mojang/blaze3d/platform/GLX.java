package com.mojang.blaze3d.platform;

// Декомпилировано с демаппингом из: com/mojang/blaze3d/platform/GLX.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class GLX {

    // ========== ПОЛЯ ==========
    private static java.lang.String capsString;
    private static final java.util.Map LOOKUP_MAP;
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static java.lang.String cpuInfo;

    // ========== МЕТОДЫ ==========

    public static java.lang.String getOpenGLVersionString() {
        // Байткод инструкций: 18
        // Строковые константы: "NO CONTEXT"
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, org.lwjgl.glfw.GLFW.glfwGetCurrentContext, switch.catch.while
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static long lambda$_initGlfw$3() {
        // Байткод инструкций: 5
        // Числовые константы: 1.0E9
        // Вызовы методов: org.lwjgl.glfw.GLFW.glfwGetTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String _getLWJGLVersion() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, org.lwjgl.Version.getVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int _getRefreshRate(switch.nP arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.nP.continue, org.lwjgl.glfw.GLFW.glfwGetWindowMonitor, org.lwjgl.glfw.GLFW.glfwGetPrimaryMonitor, org.lwjgl.glfw.GLFW.glfwGetVideoMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean _shouldClose(switch.nP arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: switch.nP.continue, org.lwjgl.glfw.GLFW.glfwWindowShouldClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.Object make(java.lang.Object arg0, java.util.function.Consumer arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getErrorString(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get
        // Доступ к полям: com.mojang.blaze3d.platform.GLX.LOOKUP_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void _setGlfwErrorCallback(org.lwjgl.glfw.GLFWErrorCallbackI arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, org.lwjgl.glfw.GLFW.glfwSetErrorCallback, org.lwjgl.glfw.GLFWErrorCallback.free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.function.LongSupplier _initGlfw() {
        // Байткод инструкций: 45
        // Строковые константы: ",", "GLFW error collected during in..."
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.nP.class, com.google.common.collect.Lists.newArrayList, org.lwjgl.glfw.GLFW.glfwSetErrorCallback, org.lwjgl.glfw.GLFW.glfwInit
        // Доступ к полям: com.mojang.blaze3d.platform.GLX.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isUsingFBOs() {
        // Байткод инструкций: 8
        // Вызовы методов: switch.apZ.Xv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void lambda$_initGlfw$2(java.util.List arg0, int arg1, long arg2) {
        // Байткод инструкций: 18
        // Строковые константы: "GLFW error during init: [0x%X]..."
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.Long.valueOf, java.lang.String.format, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object make(java.util.function.Supplier arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.function.Supplier.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void _setupNvFogDistance() {
        // Байткод инструкций: 18
        // Числовые константы: 34138, 34139, 34138, 34140
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, org.lwjgl.opengl.GL.getCapabilities, switch.apZ.uN, switch.catch.boolean, switch.apZ.ZH
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.GL_NV_fog_distance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String _getCapsString() {
        // Байткод инструкций: 2
        // Доступ к полям: com.mojang.blaze3d.platform.GLX.capsString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$_initGlfw$1(java.lang.Integer arg0, java.lang.String arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "GLFW error before init: [0x%X]..."
        // Вызовы методов: java.lang.String.format, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean useVbo() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void lambda$static$0(java.util.HashMap arg0) {
        // Байткод инструкций: 55
        // Строковые константы: "No error", "Enum parameter is invalid for ...", "Parameter is invalid for this ..." и еще 6
        // Вызовы методов: java.lang.Integer.valueOf, java.util.HashMap.put и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GLX() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void _renderCrosshair(int arg0, boolean arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 188
        // Числовые константы: 4.0
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.goto, switch.catch.float, com.mojang.blaze3d.systems.RenderSystem.renderThreadTesselator, switch.rM.float и другие...
        // Доступ к полям: switch.oI.double
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void _init(int arg0, boolean arg1) {
        // Байткод инструкций: 44
        // Строковые константы: "%dx %s", "\s+", " "
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, org.lwjgl.opengl.GL.getCapabilities, switch.catch.class, oshi.SystemInfo.<init>, oshi.SystemInfo.getHardware
        // Доступ к полям: com.mojang.blaze3d.platform.GLX.capsString, com.mojang.blaze3d.platform.GLX.cpuInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String _getCpuInfo() {
        // Байткод инструкций: 8
        // Строковые константы: "<unknown>"
        // Доступ к полям: com.mojang.blaze3d.platform.GLX.cpuInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
