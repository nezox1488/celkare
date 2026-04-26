package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GLUtil.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class GLUtil {

    // ========== МЕТОДЫ ==========

    private GLUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.lwjgl.system.Callback setupDebugMessageCallback() {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GLUtil.setupDebugMessageCallback
        // Доступ к полям: org.lwjgl.system.APIUtil.DEBUG_STREAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.Callback setupDebugMessageCallback(java.io.PrintStream arg0) {
        // Байткод инструкций: 89
        // Строковые константы: "[GL] Using OpenGL 4.3 for erro...", "[GL] Warning: A non-debug cont...", "[GL] Using KHR_debug for error..." и еще 4
        // Числовые константы: 33310, 37600, 33310, 37600
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilities, org.lwjgl.system.APIUtil.apiLog, org.lwjgl.opengl.GLDebugMessageCallback.create, org.lwjgl.opengl.GL43C.glDebugMessageCallback, org.lwjgl.opengl.GL43C.glGetInteger и другие...
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.OpenGL43, org.lwjgl.opengl.GLCapabilities.GL_KHR_debug, org.lwjgl.opengl.GLCapabilities.OpenGL30, org.lwjgl.opengl.GLCapabilities.GL_ARB_debug_output, org.lwjgl.opengl.GLCapabilities.GL_AMD_debug_output
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void printDetail(java.io.PrintStream arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 15
        // Строковые константы: "	%s: %s\n"
        // Вызовы методов: java.io.PrintStream.printf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String getDebugSource(int arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "API", "WINDOW SYSTEM", "SHADER COMPILER" и еще 3
        // Вызовы методов: org.lwjgl.system.APIUtil.apiUnknownToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getDebugType(int arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "ERROR", "DEPRECATED BEHAVIOR", "UNDEFINED BEHAVIOR" и еще 4
        // Вызовы методов: org.lwjgl.system.APIUtil.apiUnknownToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getDebugSeverity(int arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "HIGH", "MEDIUM", "LOW" и еще 1
        // Вызовы методов: org.lwjgl.system.APIUtil.apiUnknownToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getSourceARB(int arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "API", "WINDOW SYSTEM", "SHADER COMPILER" и еще 3
        // Вызовы методов: org.lwjgl.system.APIUtil.apiUnknownToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getTypeARB(int arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "ERROR", "DEPRECATED BEHAVIOR", "UNDEFINED BEHAVIOR" и еще 3
        // Вызовы методов: org.lwjgl.system.APIUtil.apiUnknownToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getSeverityARB(int arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "HIGH", "MEDIUM", "LOW"
        // Вызовы методов: org.lwjgl.system.APIUtil.apiUnknownToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getCategoryAMD(int arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "API ERROR", "WINDOW SYSTEM", "DEPRECATION" и еще 5
        // Вызовы методов: org.lwjgl.system.APIUtil.apiUnknownToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getSeverityAMD(int arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "HIGH", "MEDIUM", "LOW"
        // Вызовы методов: org.lwjgl.system.APIUtil.apiUnknownToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$setupDebugMessageCallback$3(java.io.PrintStream arg0, int arg1, int arg2, int arg3, int arg4, long arg5, long arg6) {
        // Байткод инструкций: 32
        // Строковые константы: "[LWJGL] AMD_debug_output messa...", "ID", "0x%X" и еще 3
        // Вызовы методов: java.io.PrintStream.println, java.lang.Integer.valueOf, java.lang.String.format, org.lwjgl.opengl.GLUtil.printDetail, org.lwjgl.opengl.GLUtil.getCategoryAMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$setupDebugMessageCallback$2(java.io.PrintStream arg0, int arg1, int arg2, int arg3, int arg4, int arg5, long arg6, long arg7) {
        // Байткод инструкций: 37
        // Строковые константы: "[LWJGL] ARB_debug_output messa...", "ID", "0x%X" и еще 4
        // Вызовы методов: java.io.PrintStream.println, java.lang.Integer.valueOf, java.lang.String.format, org.lwjgl.opengl.GLUtil.printDetail, org.lwjgl.opengl.GLUtil.getSourceARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$setupDebugMessageCallback$1(java.io.PrintStream arg0, int arg1, int arg2, int arg3, int arg4, int arg5, long arg6, long arg7) {
        // Байткод инструкций: 37
        // Строковые константы: "[LWJGL] OpenGL debug message", "ID", "0x%X" и еще 4
        // Вызовы методов: java.io.PrintStream.println, java.lang.Integer.valueOf, java.lang.String.format, org.lwjgl.opengl.GLUtil.printDetail, org.lwjgl.opengl.GLUtil.getDebugSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$setupDebugMessageCallback$0(java.io.PrintStream arg0, int arg1, int arg2, int arg3, int arg4, int arg5, long arg6, long arg7) {
        // Байткод инструкций: 37
        // Строковые константы: "[LWJGL] OpenGL debug message", "ID", "0x%X" и еще 4
        // Вызовы методов: java.io.PrintStream.println, java.lang.Integer.valueOf, java.lang.String.format, org.lwjgl.opengl.GLUtil.printDetail, org.lwjgl.opengl.GLUtil.getDebugSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
