package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBTransformFeedback3.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBTransformFeedback3 {

    // ========== ПОЛЯ ==========
    public static final int GL_MAX_TRANSFORM_FEEDBACK_BUFFERS = 36464;
    public static final int GL_MAX_VERTEX_STREAMS = 36465;

    // ========== МЕТОДЫ ==========

    protected ARBTransformFeedback3() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glDrawTransformFeedbackStream, org.lwjgl.opengl.GLCapabilities.glBeginQueryIndexed, org.lwjgl.opengl.GLCapabilities.glEndQueryIndexed, org.lwjgl.opengl.GLCapabilities.glGetQueryIndexediv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void glDrawTransformFeedbackStream(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL40C.glDrawTransformFeedbackStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBeginQueryIndexed(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL40C.glBeginQueryIndexed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glEndQueryIndexed(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL40C.glEndQueryIndexed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglGetQueryIndexediv(int arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL40C.nglGetQueryIndexediv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetQueryIndexediv(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL40C.glGetQueryIndexediv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetQueryIndexedi(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL40C.glGetQueryIndexedi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void glGetQueryIndexediv(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL40C.glGetQueryIndexediv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
