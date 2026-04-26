package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GL20.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GL20 extends org.lwjgl.opengl.GL15 {

    // ========== ПОЛЯ ==========
    public static final int GL_SHADING_LANGUAGE_VERSION = 35724;
    public static final int GL_CURRENT_PROGRAM = 35725;
    public static final int GL_SHADER_TYPE = 35663;
    public static final int GL_DELETE_STATUS = 35712;
    public static final int GL_COMPILE_STATUS = 35713;
    public static final int GL_LINK_STATUS = 35714;
    public static final int GL_VALIDATE_STATUS = 35715;
    public static final int GL_INFO_LOG_LENGTH = 35716;
    public static final int GL_ATTACHED_SHADERS = 35717;
    public static final int GL_ACTIVE_UNIFORMS = 35718;
    public static final int GL_ACTIVE_UNIFORM_MAX_LENGTH = 35719;
    public static final int GL_ACTIVE_ATTRIBUTES = 35721;
    public static final int GL_ACTIVE_ATTRIBUTE_MAX_LENGTH = 35722;
    public static final int GL_SHADER_SOURCE_LENGTH = 35720;
    public static final int GL_FLOAT_VEC2 = 35664;
    public static final int GL_FLOAT_VEC3 = 35665;
    public static final int GL_FLOAT_VEC4 = 35666;
    public static final int GL_INT_VEC2 = 35667;
    public static final int GL_INT_VEC3 = 35668;
    public static final int GL_INT_VEC4 = 35669;
    public static final int GL_BOOL = 35670;
    public static final int GL_BOOL_VEC2 = 35671;
    public static final int GL_BOOL_VEC3 = 35672;
    public static final int GL_BOOL_VEC4 = 35673;
    public static final int GL_FLOAT_MAT2 = 35674;
    public static final int GL_FLOAT_MAT3 = 35675;
    public static final int GL_FLOAT_MAT4 = 35676;
    public static final int GL_SAMPLER_1D = 35677;
    public static final int GL_SAMPLER_2D = 35678;
    public static final int GL_SAMPLER_3D = 35679;
    public static final int GL_SAMPLER_CUBE = 35680;
    public static final int GL_SAMPLER_1D_SHADOW = 35681;
    public static final int GL_SAMPLER_2D_SHADOW = 35682;
    public static final int GL_VERTEX_SHADER = 35633;
    public static final int GL_MAX_VERTEX_UNIFORM_COMPONENTS = 35658;
    public static final int GL_MAX_VARYING_FLOATS = 35659;
    public static final int GL_MAX_VERTEX_ATTRIBS = 34921;
    public static final int GL_MAX_TEXTURE_IMAGE_UNITS = 34930;
    public static final int GL_MAX_VERTEX_TEXTURE_IMAGE_UNITS = 35660;
    public static final int GL_MAX_COMBINED_TEXTURE_IMAGE_UNITS = 35661;
    public static final int GL_MAX_TEXTURE_COORDS = 34929;
    public static final int GL_VERTEX_PROGRAM_POINT_SIZE = 34370;
    public static final int GL_VERTEX_PROGRAM_TWO_SIDE = 34371;
    public static final int GL_VERTEX_ATTRIB_ARRAY_ENABLED = 34338;
    public static final int GL_VERTEX_ATTRIB_ARRAY_SIZE = 34339;
    public static final int GL_VERTEX_ATTRIB_ARRAY_STRIDE = 34340;
    public static final int GL_VERTEX_ATTRIB_ARRAY_TYPE = 34341;
    public static final int GL_VERTEX_ATTRIB_ARRAY_NORMALIZED = 34922;
    public static final int GL_CURRENT_VERTEX_ATTRIB = 34342;
    public static final int GL_VERTEX_ATTRIB_ARRAY_POINTER = 34373;
    public static final int GL_FRAGMENT_SHADER = 35632;
    public static final int GL_MAX_FRAGMENT_UNIFORM_COMPONENTS = 35657;
    public static final int GL_FRAGMENT_SHADER_DERIVATIVE_HINT = 35723;
    public static final int GL_MAX_DRAW_BUFFERS = 34852;
    public static final int GL_DRAW_BUFFER0 = 34853;
    public static final int GL_DRAW_BUFFER1 = 34854;
    public static final int GL_DRAW_BUFFER2 = 34855;
    public static final int GL_DRAW_BUFFER3 = 34856;
    public static final int GL_DRAW_BUFFER4 = 34857;
    public static final int GL_DRAW_BUFFER5 = 34858;
    public static final int GL_DRAW_BUFFER6 = 34859;
    public static final int GL_DRAW_BUFFER7 = 34860;
    public static final int GL_DRAW_BUFFER8 = 34861;
    public static final int GL_DRAW_BUFFER9 = 34862;
    public static final int GL_DRAW_BUFFER10 = 34863;
    public static final int GL_DRAW_BUFFER11 = 34864;
    public static final int GL_DRAW_BUFFER12 = 34865;
    public static final int GL_DRAW_BUFFER13 = 34866;
    public static final int GL_DRAW_BUFFER14 = 34867;
    public static final int GL_DRAW_BUFFER15 = 34868;
    public static final int GL_POINT_SPRITE = 34913;
    public static final int GL_COORD_REPLACE = 34914;
    public static final int GL_POINT_SPRITE_COORD_ORIGIN = 36000;
    public static final int GL_LOWER_LEFT = 36001;
    public static final int GL_UPPER_LEFT = 36002;
    public static final int GL_BLEND_EQUATION_RGB = 32777;
    public static final int GL_BLEND_EQUATION_ALPHA = 34877;
    public static final int GL_STENCIL_BACK_FUNC = 34816;
    public static final int GL_STENCIL_BACK_FAIL = 34817;
    public static final int GL_STENCIL_BACK_PASS_DEPTH_FAIL = 34818;
    public static final int GL_STENCIL_BACK_PASS_DEPTH_PASS = 34819;
    public static final int GL_STENCIL_BACK_REF = 36003;
    public static final int GL_STENCIL_BACK_VALUE_MASK = 36004;
    public static final int GL_STENCIL_BACK_WRITEMASK = 36005;

    // ========== МЕТОДЫ ==========

    protected GL20() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL15.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 469
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions и другие...
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glCreateProgram, org.lwjgl.opengl.GLCapabilities.glDeleteProgram, org.lwjgl.opengl.GLCapabilities.glIsProgram, org.lwjgl.opengl.GLCapabilities.glCreateShader, org.lwjgl.opengl.GLCapabilities.glDeleteShader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int glCreateProgram() {
        // Байткод инструкций: 2
        // Вызовы методов: org.lwjgl.opengl.GL20C.glCreateProgram
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void glDeleteProgram(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL20C.glDeleteProgram
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean glIsProgram(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL20C.glIsProgram
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int glCreateShader(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL20C.glCreateShader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void glDeleteShader(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL20C.glDeleteShader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean glIsShader(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL20C.glIsShader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void glAttachShader(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glAttachShader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDetachShader(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glDetachShader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglShaderSource(int arg0, int arg1, long arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglShaderSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glShaderSource(int arg0, org.lwjgl.PointerBuffer arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glShaderSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glShaderSource(int arg0, java.lang.CharSequence[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glShaderSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glShaderSource(int arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glShaderSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompileShader(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL20C.glCompileShader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glLinkProgram(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL20C.glLinkProgram
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUseProgram(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUseProgram
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glValidateProgram(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL20C.glValidateProgram
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform1f(int arg0, float arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform1f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform2f(int arg0, float arg1, float arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform2f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform3f(int arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform3f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform4f(int arg0, float arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform4f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform1i(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform1i
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform2i(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform2i
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform3i(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform3i
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform4i(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform4i
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglUniform1fv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglUniform1fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform1fv(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform1fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglUniform2fv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglUniform2fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform2fv(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform2fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglUniform3fv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglUniform3fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform3fv(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform3fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglUniform4fv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglUniform4fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform4fv(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform4fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglUniform1iv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglUniform1iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform1iv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform1iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglUniform2iv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglUniform2iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform2iv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform2iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglUniform3iv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglUniform3iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform3iv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform3iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglUniform4iv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglUniform4iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform4iv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform4iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglUniformMatrix2fv(int arg0, int arg1, boolean arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglUniformMatrix2fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniformMatrix2fv(int arg0, boolean arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniformMatrix2fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglUniformMatrix3fv(int arg0, int arg1, boolean arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglUniformMatrix3fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniformMatrix3fv(int arg0, boolean arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniformMatrix3fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglUniformMatrix4fv(int arg0, int arg1, boolean arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglUniformMatrix4fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniformMatrix4fv(int arg0, boolean arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniformMatrix4fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglGetShaderiv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglGetShaderiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetShaderiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetShaderiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetShaderi(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetShaderi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nglGetProgramiv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglGetProgramiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetProgramiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetProgramiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetProgrami(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetProgrami
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nglGetShaderInfoLog(int arg0, int arg1, long arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglGetShaderInfoLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetShaderInfoLog(int arg0, java.nio.IntBuffer arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetShaderInfoLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String glGetShaderInfoLog(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetShaderInfoLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String glGetShaderInfoLog(int arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 35716
        // Вызовы методов: org.lwjgl.opengl.GL20.glGetShaderi, org.lwjgl.opengl.GL20.glGetShaderInfoLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void nglGetProgramInfoLog(int arg0, int arg1, long arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglGetProgramInfoLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetProgramInfoLog(int arg0, java.nio.IntBuffer arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetProgramInfoLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String glGetProgramInfoLog(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetProgramInfoLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String glGetProgramInfoLog(int arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 35716
        // Вызовы методов: org.lwjgl.opengl.GL20.glGetProgrami, org.lwjgl.opengl.GL20.glGetProgramInfoLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void nglGetAttachedShaders(int arg0, int arg1, long arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglGetAttachedShaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetAttachedShaders(int arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetAttachedShaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int nglGetUniformLocation(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglGetUniformLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glGetUniformLocation(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetUniformLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glGetUniformLocation(int arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetUniformLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nglGetActiveUniform(int arg0, int arg1, int arg2, long arg3, long arg4, long arg5, long arg6) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglGetActiveUniform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetActiveUniform(int arg0, int arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetActiveUniform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String glGetActiveUniform(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetActiveUniform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String glGetActiveUniform(int arg0, int arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 9
        // Числовые константы: 35719
        // Вызовы методов: org.lwjgl.opengl.GL20.glGetProgrami, org.lwjgl.opengl.GL20.glGetActiveUniform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void nglGetUniformfv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglGetUniformfv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetUniformfv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetUniformfv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetUniformf(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetUniformf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static void nglGetUniformiv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglGetUniformiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetUniformiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetUniformiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetUniformi(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetUniformi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nglGetShaderSource(int arg0, int arg1, long arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglGetShaderSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetShaderSource(int arg0, java.nio.IntBuffer arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetShaderSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String glGetShaderSource(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetShaderSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String glGetShaderSource(int arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 35720
        // Вызовы методов: org.lwjgl.opengl.GL20.glGetShaderi, org.lwjgl.opengl.GL20.glGetShaderSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void glVertexAttrib1f(int arg0, float arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib1f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib1s(int arg0, short arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib1s
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib1d(int arg0, double arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib1d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib2f(int arg0, float arg1, float arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib2f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib2s(int arg0, short arg1, short arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib2s
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib2d(int arg0, double arg1, double arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib3f(int arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib3f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib3s(int arg0, short arg1, short arg2, short arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib3s
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib3d(int arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4f(int arg0, float arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4s(int arg0, short arg1, short arg2, short arg3, short arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4s
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4d(int arg0, double arg1, double arg2, double arg3, double arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4Nub(int arg0, byte arg1, byte arg2, byte arg3, byte arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4Nub
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib1fv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib1fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib1fv(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib1fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib1sv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib1sv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib1sv(int arg0, java.nio.ShortBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib1sv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib1dv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib1dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib1dv(int arg0, java.nio.DoubleBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib1dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib2fv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib2fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib2fv(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib2fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib2sv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib2sv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib2sv(int arg0, java.nio.ShortBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib2sv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib2dv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib2dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib2dv(int arg0, java.nio.DoubleBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib2dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib3fv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib3fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib3fv(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib3fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib3sv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib3sv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib3sv(int arg0, java.nio.ShortBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib3sv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib3dv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib3dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib3dv(int arg0, java.nio.DoubleBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib3dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib4fv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib4fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4fv(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib4sv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib4sv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4sv(int arg0, java.nio.ShortBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4sv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib4dv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib4dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4dv(int arg0, java.nio.DoubleBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib4iv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib4iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4iv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib4bv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib4bv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4bv(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4bv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib4ubv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib4ubv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4ubv(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4ubv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib4usv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib4usv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4usv(int arg0, java.nio.ShortBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4usv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib4uiv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib4uiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4uiv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4uiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib4Nbv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib4Nbv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4Nbv(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4Nbv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib4Nsv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib4Nsv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4Nsv(int arg0, java.nio.ShortBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4Nsv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib4Niv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib4Niv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4Niv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4Niv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib4Nubv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib4Nubv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4Nubv(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4Nubv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib4Nusv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib4Nusv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4Nusv(int arg0, java.nio.ShortBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4Nusv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttrib4Nuiv(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttrib4Nuiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4Nuiv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4Nuiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglVertexAttribPointer(int arg0, int arg1, int arg2, boolean arg3, int arg4, long arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglVertexAttribPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribPointer(int arg0, int arg1, int arg2, boolean arg3, int arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttribPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribPointer(int arg0, int arg1, int arg2, boolean arg3, int arg4, long arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttribPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribPointer(int arg0, int arg1, int arg2, boolean arg3, int arg4, java.nio.ShortBuffer arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttribPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribPointer(int arg0, int arg1, int arg2, boolean arg3, int arg4, java.nio.IntBuffer arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttribPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribPointer(int arg0, int arg1, int arg2, boolean arg3, int arg4, java.nio.FloatBuffer arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttribPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glEnableVertexAttribArray(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL20C.glEnableVertexAttribArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDisableVertexAttribArray(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL20C.glDisableVertexAttribArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglBindAttribLocation(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglBindAttribLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBindAttribLocation(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glBindAttribLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBindAttribLocation(int arg0, int arg1, java.lang.CharSequence arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glBindAttribLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglGetActiveAttrib(int arg0, int arg1, int arg2, long arg3, long arg4, long arg5, long arg6) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglGetActiveAttrib
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetActiveAttrib(int arg0, int arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetActiveAttrib
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String glGetActiveAttrib(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetActiveAttrib
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String glGetActiveAttrib(int arg0, int arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 9
        // Числовые константы: 35722
        // Вызовы методов: org.lwjgl.opengl.GL20.glGetProgrami, org.lwjgl.opengl.GL20.glGetActiveAttrib
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int nglGetAttribLocation(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglGetAttribLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glGetAttribLocation(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetAttribLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glGetAttribLocation(int arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetAttribLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nglGetVertexAttribiv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglGetVertexAttribiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetVertexAttribiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetVertexAttribiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetVertexAttribi(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetVertexAttribi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nglGetVertexAttribfv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglGetVertexAttribfv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetVertexAttribfv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetVertexAttribfv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglGetVertexAttribdv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglGetVertexAttribdv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetVertexAttribdv(int arg0, int arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetVertexAttribdv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglGetVertexAttribPointerv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglGetVertexAttribPointerv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetVertexAttribPointerv(int arg0, int arg1, org.lwjgl.PointerBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetVertexAttribPointerv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glGetVertexAttribPointer(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetVertexAttribPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void nglDrawBuffers(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.nglDrawBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDrawBuffers(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL20C.glDrawBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDrawBuffers(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL20C.glDrawBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBlendEquationSeparate(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glBlendEquationSeparate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glStencilOpSeparate(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL20C.glStencilOpSeparate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glStencilFuncSeparate(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL20C.glStencilFuncSeparate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glStencilMaskSeparate(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glStencilMaskSeparate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glShaderSource(int arg0, org.lwjgl.PointerBuffer arg1, int[] arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glShaderSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform1fv(int arg0, float[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform1fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform2fv(int arg0, float[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform2fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform3fv(int arg0, float[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform3fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform4fv(int arg0, float[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform4fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform1iv(int arg0, int[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform1iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform2iv(int arg0, int[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform2iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform3iv(int arg0, int[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform3iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform4iv(int arg0, int[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniform4iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniformMatrix2fv(int arg0, boolean arg1, float[] arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniformMatrix2fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniformMatrix3fv(int arg0, boolean arg1, float[] arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniformMatrix3fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniformMatrix4fv(int arg0, boolean arg1, float[] arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glUniformMatrix4fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetShaderiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetShaderiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetProgramiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetProgramiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetShaderInfoLog(int arg0, int[] arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetShaderInfoLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetProgramInfoLog(int arg0, int[] arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetProgramInfoLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetAttachedShaders(int arg0, int[] arg1, int[] arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetAttachedShaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetActiveUniform(int arg0, int arg1, int[] arg2, int[] arg3, int[] arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetActiveUniform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetUniformfv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetUniformfv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetUniformiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetUniformiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetShaderSource(int arg0, int[] arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetShaderSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib1fv(int arg0, float[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib1fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib1sv(int arg0, short[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib1sv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib1dv(int arg0, double[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib1dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib2fv(int arg0, float[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib2fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib2sv(int arg0, short[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib2sv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib2dv(int arg0, double[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib2dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib3fv(int arg0, float[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib3fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib3sv(int arg0, short[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib3sv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib3dv(int arg0, double[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib3dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4fv(int arg0, float[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4sv(int arg0, short[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4sv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4dv(int arg0, double[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4dv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4iv(int arg0, int[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4usv(int arg0, short[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4usv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4uiv(int arg0, int[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4uiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4Nsv(int arg0, short[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4Nsv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4Niv(int arg0, int[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4Niv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4Nusv(int arg0, short[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4Nusv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttrib4Nuiv(int arg0, int[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL20C.glVertexAttrib4Nuiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetActiveAttrib(int arg0, int arg1, int[] arg2, int[] arg3, int[] arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetActiveAttrib
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetVertexAttribiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetVertexAttribiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetVertexAttribfv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetVertexAttribfv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetVertexAttribdv(int arg0, int arg1, double[] arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL20C.glGetVertexAttribdv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDrawBuffers(int[] arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL20C.glDrawBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
