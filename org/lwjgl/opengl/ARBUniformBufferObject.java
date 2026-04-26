package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBUniformBufferObject.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBUniformBufferObject {

    // ========== ПОЛЯ ==========
    public static final int GL_UNIFORM_BUFFER = 35345;
    public static final int GL_UNIFORM_BUFFER_BINDING = 35368;
    public static final int GL_UNIFORM_BUFFER_START = 35369;
    public static final int GL_UNIFORM_BUFFER_SIZE = 35370;
    public static final int GL_MAX_VERTEX_UNIFORM_BLOCKS = 35371;
    public static final int GL_MAX_GEOMETRY_UNIFORM_BLOCKS = 35372;
    public static final int GL_MAX_FRAGMENT_UNIFORM_BLOCKS = 35373;
    public static final int GL_MAX_COMBINED_UNIFORM_BLOCKS = 35374;
    public static final int GL_MAX_UNIFORM_BUFFER_BINDINGS = 35375;
    public static final int GL_MAX_UNIFORM_BLOCK_SIZE = 35376;
    public static final int GL_MAX_COMBINED_VERTEX_UNIFORM_COMPONENTS = 35377;
    public static final int GL_MAX_COMBINED_GEOMETRY_UNIFORM_COMPONENTS = 35378;
    public static final int GL_MAX_COMBINED_FRAGMENT_UNIFORM_COMPONENTS = 35379;
    public static final int GL_UNIFORM_BUFFER_OFFSET_ALIGNMENT = 35380;
    public static final int GL_ACTIVE_UNIFORM_BLOCK_MAX_NAME_LENGTH = 35381;
    public static final int GL_ACTIVE_UNIFORM_BLOCKS = 35382;
    public static final int GL_UNIFORM_TYPE = 35383;
    public static final int GL_UNIFORM_SIZE = 35384;
    public static final int GL_UNIFORM_NAME_LENGTH = 35385;
    public static final int GL_UNIFORM_BLOCK_INDEX = 35386;
    public static final int GL_UNIFORM_OFFSET = 35387;
    public static final int GL_UNIFORM_ARRAY_STRIDE = 35388;
    public static final int GL_UNIFORM_MATRIX_STRIDE = 35389;
    public static final int GL_UNIFORM_IS_ROW_MAJOR = 35390;
    public static final int GL_UNIFORM_BLOCK_BINDING = 35391;
    public static final int GL_UNIFORM_BLOCK_DATA_SIZE = 35392;
    public static final int GL_UNIFORM_BLOCK_NAME_LENGTH = 35393;
    public static final int GL_UNIFORM_BLOCK_ACTIVE_UNIFORMS = 35394;
    public static final int GL_UNIFORM_BLOCK_ACTIVE_UNIFORM_INDICES = 35395;
    public static final int GL_UNIFORM_BLOCK_REFERENCED_BY_VERTEX_SHADER = 35396;
    public static final int GL_UNIFORM_BLOCK_REFERENCED_BY_GEOMETRY_SHADER = 35397;
    public static final int GL_UNIFORM_BLOCK_REFERENCED_BY_FRAGMENT_SHADER = 35398;
    public static final int GL_INVALID_INDEX = -1;

    // ========== МЕТОДЫ ==========

    protected ARBUniformBufferObject() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions и другие...
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetUniformIndices, org.lwjgl.opengl.GLCapabilities.glGetActiveUniformsiv, org.lwjgl.opengl.GLCapabilities.glGetActiveUniformName, org.lwjgl.opengl.GLCapabilities.glGetUniformBlockIndex, org.lwjgl.opengl.GLCapabilities.glGetActiveUniformBlockiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void nglGetUniformIndices(int arg0, int arg1, long arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL31C.nglGetUniformIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetUniformIndices(int arg0, org.lwjgl.PointerBuffer arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL31C.glGetUniformIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetUniformIndices(int arg0, java.lang.CharSequence[] arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL31C.glGetUniformIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetUniformIndices(int arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL31C.glGetUniformIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nglGetActiveUniformsiv(int arg0, int arg1, long arg2, int arg3, long arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL31C.nglGetActiveUniformsiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetActiveUniformsiv(int arg0, java.nio.IntBuffer arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL31C.glGetActiveUniformsiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetActiveUniformsi(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL31C.glGetActiveUniformsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nglGetActiveUniformName(int arg0, int arg1, int arg2, long arg3, long arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL31C.nglGetActiveUniformName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetActiveUniformName(int arg0, int arg1, java.nio.IntBuffer arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL31C.glGetActiveUniformName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String glGetActiveUniformName(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL31C.glGetActiveUniformName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String glGetActiveUniformName(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Числовые константы: 35385
        // Вызовы методов: org.lwjgl.opengl.ARBUniformBufferObject.glGetActiveUniformsi, org.lwjgl.opengl.ARBUniformBufferObject.glGetActiveUniformName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int nglGetUniformBlockIndex(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL31C.nglGetUniformBlockIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glGetUniformBlockIndex(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL31C.glGetUniformBlockIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glGetUniformBlockIndex(int arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL31C.glGetUniformBlockIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nglGetActiveUniformBlockiv(int arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL31C.nglGetActiveUniformBlockiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetActiveUniformBlockiv(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL31C.glGetActiveUniformBlockiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetActiveUniformBlocki(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL31C.glGetActiveUniformBlocki
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nglGetActiveUniformBlockName(int arg0, int arg1, int arg2, long arg3, long arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL31C.nglGetActiveUniformBlockName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetActiveUniformBlockName(int arg0, int arg1, java.nio.IntBuffer arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL31C.glGetActiveUniformBlockName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String glGetActiveUniformBlockName(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL31C.glGetActiveUniformBlockName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String glGetActiveUniformBlockName(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Числовые константы: 35393
        // Вызовы методов: org.lwjgl.opengl.ARBUniformBufferObject.glGetActiveUniformBlocki, org.lwjgl.opengl.ARBUniformBufferObject.glGetActiveUniformBlockName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void glBindBufferRange(int arg0, int arg1, int arg2, long arg3, long arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL30C.glBindBufferRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBindBufferBase(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL30C.glBindBufferBase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglGetIntegeri_v(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL30C.nglGetIntegeri_v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetIntegeri_v(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL30C.glGetIntegeri_v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetIntegeri(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL30C.glGetIntegeri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void glUniformBlockBinding(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL31C.glUniformBlockBinding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetUniformIndices(int arg0, org.lwjgl.PointerBuffer arg1, int[] arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL31C.glGetUniformIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetActiveUniformsiv(int arg0, int[] arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL31C.glGetActiveUniformsiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetActiveUniformName(int arg0, int arg1, int[] arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL31C.glGetActiveUniformName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetActiveUniformBlockiv(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL31C.glGetActiveUniformBlockiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetActiveUniformBlockName(int arg0, int arg1, int[] arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL31C.glGetActiveUniformBlockName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetIntegeri_v(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL30C.glGetIntegeri_v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
