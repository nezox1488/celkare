package com.mojang.blaze3d.systems;

// Декомпилировано с демаппингом из: com/mojang/blaze3d/systems/RenderSystem.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class RenderSystem {

    // ========== ПОЛЯ ==========
    private static java.lang.Thread gameThread;
    private static boolean isReplayingQueue;
    private static int MAX_SUPPORTED_TEXTURE_SIZE;
    public static final float DEFAULTALPHACUTOFF = 0.1;
    private static final java.util.concurrent.ConcurrentLinkedQueue recordingQueue;
    private static boolean isInInit;
    private static double lastDrawTime;
    private static final switch.rM RENDER_THREAD_TESSELATOR;
    private static java.lang.Thread renderThread;
    private static final int MINIMUM_ATLAS_TEXTURE_SIZE = 1024;
    private static final org.apache.logging.log4j.Logger LOGGER;

    // ========== МЕТОДЫ ==========

    public static void clearTexGen() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.throws
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void depthMask(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.float
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void assertThread(java.util.function.Supplier arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Rendersystem called from wrong..."
        // Вызовы методов: java.util.function.Supplier.get, java.lang.Boolean.booleanValue, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void popAttributes() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.else
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void enablePolygonOffset() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.LE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setupNvFogDistance() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, com.mojang.blaze3d.platform.GLX._setupNvFogDistance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setErrorCallback(org.lwjgl.glfw.GLFWErrorCallbackI arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, com.mojang.blaze3d.platform.GLX._setGlfwErrorCallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void rotatef(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.float
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int maxSupportedTextureSize() {
        // Байткод инструкций: 57
        // Строковые константы: "Failed to determine maximum te..."
        // Числовые константы: 32768, 32868, 32868
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.instanceof, java.lang.Math.max, switch.catch.class, switch.catch.protected и другие...
        // Доступ к полям: com.mojang.blaze3d.systems.RenderSystem.MAX_SUPPORTED_TEXTURE_SIZE, com.mojang.blaze3d.systems.RenderSystem.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void disableAlphaTest() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.byte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void deleteTexture(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.import
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform2(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void pushLightingAttributes() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.bi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void defaultBlendFunc() {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.blendFuncSeparate
        // Доступ к полям: switch.catch$default.boolean, switch.catch$import.class, switch.catch$default.protected, switch.catch$import.while
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static switch.rM renderThreadTesselator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread
        // Доступ к полям: com.mojang.blaze3d.systems.RenderSystem.RENDER_THREAD_TESSELATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void getString(int arg0, java.util.function.Consumer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.while, java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniformMatrix3(int arg0, boolean arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void clearStencil(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.static
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform4(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.protected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void disablePolygonOffset() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.final
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferData(int arg0, java.nio.ByteBuffer arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void enableDepthTest() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.instanceof
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDeleteBuffers(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.native
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void disableCull() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.break
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void enableScissor(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.default, switch.catch.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void disableTexture() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.goto
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBindBuffer(int arg0, java.util.function.Supplier arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.function.Supplier.get, java.lang.Integer.intValue, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void disableSmoothShadeModel() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.shadeModel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void matrixMode(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.float
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fogMode(switch.catch$catch arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.catch
        // Доступ к полям: switch.catch$catch.float
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void enableBlend() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.implements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void enableRescaleNormal() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.Ob
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void teardownOverlayColor() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.long
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setupGuiFlatDiffuseLighting(switch.adu arg0, switch.adu arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void translated(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void runAsFancy(java.lang.Runnable arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: switch.vm.qa, java.lang.Runnable.run, switch.vm.ES
        // Доступ к полям: switch.vm.volatile, switch.v.nR, switch.aj.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void logicOp(switch.catch$boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.volatile
        // Доступ к полям: switch.catch$boolean.default
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void enableColorMaterial() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.package
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform1i(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.static
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void disableColorLogicOp() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.int
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.function.LongSupplier initBackendSystem() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, com.mojang.blaze3d.platform.GLX._initGlfw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void glGenBuffers(java.util.function.Consumer arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.isOnRenderThread, com.mojang.blaze3d.systems.RenderSystem.recordRenderCall, switch.catch.public, java.lang.Integer.valueOf, java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void enableLineOffset() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.finally
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void finishInitialization() {
        // Байткод инструкций: 17
        // Строковые константы: "Recorded to render queue durin..."
        // Вызовы методов: java.util.concurrent.ConcurrentLinkedQueue.isEmpty, com.mojang.blaze3d.systems.RenderSystem.replayQueue, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.mojang.blaze3d.systems.RenderSystem.isInInit, com.mojang.blaze3d.systems.RenderSystem.recordingQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void blendFunc(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.while
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void shadeModel(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.protected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void blendEquation(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.else
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void enableTexture() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.return
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void enableColorLogicOp() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.short
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void disableDepthTest() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.abstract
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void drawArrays(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.instanceof
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fogDensity(float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.transient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void scaled(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform1(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void replayQueue() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.concurrent.ConcurrentLinkedQueue.isEmpty, java.util.concurrent.ConcurrentLinkedQueue.poll, switch.boolean.execute
        // Доступ к полям: com.mojang.blaze3d.systems.RenderSystem.isReplayingQueue, com.mojang.blaze3d.systems.RenderSystem.recordingQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void polygonMode(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void color3f(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void loadIdentity() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.super
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isOnRenderThread() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Thread.currentThread
        // Доступ к полям: com.mojang.blaze3d.systems.RenderSystem.renderThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void setupOverlayColor(java.util.function.IntSupplier arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, java.util.function.IntSupplier.getAsInt, switch.catch.else
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alphaFunc(int arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexCoord2f(int arg0, float arg1, float arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setupEndPortalTexGen() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.strictfp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void teardownOutline() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.tp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void clear(int arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stencilOp(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.transient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void colorMaterial(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.float
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void translatef(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform1(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.float
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isInInitPhase() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void blendFuncSeparate(switch.catch$default arg0, switch.catch$import arg1, switch.catch$default arg2, switch.catch$import arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.transient
        // Доступ к полям: switch.catch$default.catch, switch.catch$import.import
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void normal3f(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void lineWidth(float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.float
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stencilFunc(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniformMatrix4(int arg0, boolean arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform3(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.transient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void enableSmoothShadeModel() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.shadeModel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void recordRenderCall(switch.boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ConcurrentLinkedQueue.add
        // Доступ к полям: com.mojang.blaze3d.systems.RenderSystem.recordingQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fogMode(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.catch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void multMatrix(switch.adn arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fog(int arg0, float arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 23
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void readPixels(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.ByteBuffer arg6) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void pushMatrix() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.gg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void initRenderThread() {
        // Байткод инструкций: 16
        // Строковые константы: "Could not initialize render th..."
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.mojang.blaze3d.systems.RenderSystem.renderThread, com.mojang.blaze3d.systems.RenderSystem.gameThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setupOutline() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.const
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getCapsString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, com.mojang.blaze3d.platform.GLX._getCapsString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void bindTexture(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: switch.catch.transient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void disableColorMaterial() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.extends
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fogEnd(float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getBackendDescription() {
        // Байткод инструкций: 11
        // Строковые константы: "LWJGL version %s"
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, com.mojang.blaze3d.platform.GLX._getLWJGLVersion, java.lang.String.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void clearDepth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void limitDisplayFPS(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.glfw.GLFW.glfwGetTime, org.lwjgl.glfw.GLFW.glfwWaitEventsTimeout
        // Доступ к полям: com.mojang.blaze3d.systems.RenderSystem.lastDrawTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void clearCurrentColor() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.Ar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getApiDescription() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, com.mojang.blaze3d.platform.GLX.getOpenGLVersionString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void glUniform4(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void pixelTransfer(int arg0, float arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void blendColor(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setupLevelDiffuseLighting(switch.adu arg0, switch.adu arg1, switch.adn arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void mulTextureByProjModelView() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.continue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void blendFuncSeparate(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.transient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void defaultAlphaFunc() {
        // Байткод инструкций: 4
        // Числовые константы: 0.1
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.alphaFunc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fogi(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.boolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void disableLineOffset() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.interface
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void enableLighting() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.switch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void depthFunc(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.return
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void enableCull() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.import
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ortho(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void disableLighting() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.this
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void polygonOffset(float arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void scalef(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.float
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void color4f(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setupDefaultState(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 25
        // Числовые константы: 0.1
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.return, switch.catch.protected, switch.catch.class, switch.catch.instanceof
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void disableScissor() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.catch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void renderCrosshair(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, com.mojang.blaze3d.platform.GLX._renderCrosshair
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void initRenderer(int arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, com.mojang.blaze3d.platform.GLX._init
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RenderSystem() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void pushTextureAttributes() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.eR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setupGui3DDiffuseLighting(switch.adu arg0, switch.adu arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$glGenBuffers$0(java.util.function.Consumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: switch.catch.public, java.lang.Integer.valueOf, java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void disableFog() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.ih
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void beginInitialization() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.blaze3d.systems.RenderSystem.isInInit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isOnRenderThreadOrInit() {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.isOnRenderThread
        // Доступ к полям: com.mojang.blaze3d.systems.RenderSystem.isInInit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void clearColor(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.transient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform3(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void blendFunc(switch.catch$default arg0, switch.catch$import arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.while
        // Доступ к полям: switch.catch$default.catch, switch.catch$import.import
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void flipFrame(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.glfw.GLFW.glfwPollEvents, com.mojang.blaze3d.systems.RenderSystem.replayQueue, switch.rM.class, switch.rM.float, switch.qQ.else
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void texParameter(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void initGameThread(boolean arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Could not initialize tick thre..."
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.mojang.blaze3d.systems.RenderSystem.renderThread, com.mojang.blaze3d.systems.RenderSystem.gameThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isOnGameThreadOrInit() {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.isOnGameThread
        // Доступ к полям: com.mojang.blaze3d.systems.RenderSystem.isInInit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void stencilMask(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.this
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform2(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.transient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void colorMask(boolean arg0, boolean arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void disableRescaleNormal() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.synchronized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void enableFog() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.LT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void popMatrix() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.q
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void pixelStore(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.catch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniformMatrix2(int arg0, boolean arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.float
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isOnGameThread() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void translateForRender(switch.finally arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: switch.vm.ES, switch.vm.throws, switch.BV.super, switch.BV.protected, switch.BV.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void viewport(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void disableBlend() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.case
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fogStart(float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void enableAlphaTest() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void activeTexture(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.assertThread, switch.catch.boolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
