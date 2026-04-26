package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBProgramInterfaceQuery.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBProgramInterfaceQuery {

    // ========== ПОЛЯ ==========
    public static final int GL_UNIFORM = 37601;
    public static final int GL_UNIFORM_BLOCK = 37602;
    public static final int GL_PROGRAM_INPUT = 37603;
    public static final int GL_PROGRAM_OUTPUT = 37604;
    public static final int GL_BUFFER_VARIABLE = 37605;
    public static final int GL_SHADER_STORAGE_BLOCK = 37606;
    public static final int GL_VERTEX_SUBROUTINE = 37608;
    public static final int GL_TESS_CONTROL_SUBROUTINE = 37609;
    public static final int GL_TESS_EVALUATION_SUBROUTINE = 37610;
    public static final int GL_GEOMETRY_SUBROUTINE = 37611;
    public static final int GL_FRAGMENT_SUBROUTINE = 37612;
    public static final int GL_COMPUTE_SUBROUTINE = 37613;
    public static final int GL_VERTEX_SUBROUTINE_UNIFORM = 37614;
    public static final int GL_TESS_CONTROL_SUBROUTINE_UNIFORM = 37615;
    public static final int GL_TESS_EVALUATION_SUBROUTINE_UNIFORM = 37616;
    public static final int GL_GEOMETRY_SUBROUTINE_UNIFORM = 37617;
    public static final int GL_FRAGMENT_SUBROUTINE_UNIFORM = 37618;
    public static final int GL_COMPUTE_SUBROUTINE_UNIFORM = 37619;
    public static final int GL_TRANSFORM_FEEDBACK_VARYING = 37620;
    public static final int GL_ACTIVE_RESOURCES = 37621;
    public static final int GL_MAX_NAME_LENGTH = 37622;
    public static final int GL_MAX_NUM_ACTIVE_VARIABLES = 37623;
    public static final int GL_MAX_NUM_COMPATIBLE_SUBROUTINES = 37624;
    public static final int GL_NAME_LENGTH = 37625;
    public static final int GL_TYPE = 37626;
    public static final int GL_ARRAY_SIZE = 37627;
    public static final int GL_OFFSET = 37628;
    public static final int GL_BLOCK_INDEX = 37629;
    public static final int GL_ARRAY_STRIDE = 37630;
    public static final int GL_MATRIX_STRIDE = 37631;
    public static final int GL_IS_ROW_MAJOR = 37632;
    public static final int GL_ATOMIC_COUNTER_BUFFER_INDEX = 37633;
    public static final int GL_BUFFER_BINDING = 37634;
    public static final int GL_BUFFER_DATA_SIZE = 37635;
    public static final int GL_NUM_ACTIVE_VARIABLES = 37636;
    public static final int GL_ACTIVE_VARIABLES = 37637;
    public static final int GL_REFERENCED_BY_VERTEX_SHADER = 37638;
    public static final int GL_REFERENCED_BY_TESS_CONTROL_SHADER = 37639;
    public static final int GL_REFERENCED_BY_TESS_EVALUATION_SHADER = 37640;
    public static final int GL_REFERENCED_BY_GEOMETRY_SHADER = 37641;
    public static final int GL_REFERENCED_BY_FRAGMENT_SHADER = 37642;
    public static final int GL_REFERENCED_BY_COMPUTE_SHADER = 37643;
    public static final int GL_TOP_LEVEL_ARRAY_SIZE = 37644;
    public static final int GL_TOP_LEVEL_ARRAY_STRIDE = 37645;
    public static final int GL_LOCATION = 37646;
    public static final int GL_LOCATION_INDEX = 37647;
    public static final int GL_IS_PER_PATCH = 37607;

    // ========== МЕТОДЫ ==========

    protected ARBProgramInterfaceQuery() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetProgramInterfaceiv, org.lwjgl.opengl.GLCapabilities.glGetProgramResourceIndex, org.lwjgl.opengl.GLCapabilities.glGetProgramResourceName, org.lwjgl.opengl.GLCapabilities.glGetProgramResourceiv, org.lwjgl.opengl.GLCapabilities.glGetProgramResourceLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void nglGetProgramInterfaceiv(int arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL43C.nglGetProgramInterfaceiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetProgramInterfaceiv(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL43C.glGetProgramInterfaceiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetProgramInterfacei(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL43C.glGetProgramInterfacei
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nglGetProgramResourceIndex(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL43C.nglGetProgramResourceIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glGetProgramResourceIndex(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL43C.glGetProgramResourceIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glGetProgramResourceIndex(int arg0, int arg1, java.lang.CharSequence arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL43C.glGetProgramResourceIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nglGetProgramResourceName(int arg0, int arg1, int arg2, int arg3, long arg4, long arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GL43C.nglGetProgramResourceName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetProgramResourceName(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL43C.glGetProgramResourceName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String glGetProgramResourceName(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL43C.glGetProgramResourceName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String glGetProgramResourceName(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Числовые константы: 37622
        // Вызовы методов: org.lwjgl.opengl.ARBProgramInterfaceQuery.glGetProgramInterfacei, org.lwjgl.opengl.ARBProgramInterfaceQuery.glGetProgramResourceName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void nglGetProgramResourceiv(int arg0, int arg1, int arg2, int arg3, long arg4, int arg5, long arg6, long arg7) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.opengl.GL43C.nglGetProgramResourceiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetProgramResourceiv(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4, java.nio.IntBuffer arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GL43C.glGetProgramResourceiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int nglGetProgramResourceLocation(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL43C.nglGetProgramResourceLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glGetProgramResourceLocation(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL43C.glGetProgramResourceLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glGetProgramResourceLocation(int arg0, int arg1, java.lang.CharSequence arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL43C.glGetProgramResourceLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nglGetProgramResourceLocationIndex(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL43C.nglGetProgramResourceLocationIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glGetProgramResourceLocationIndex(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL43C.glGetProgramResourceLocationIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glGetProgramResourceLocationIndex(int arg0, int arg1, java.lang.CharSequence arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL43C.glGetProgramResourceLocationIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void glGetProgramInterfaceiv(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL43C.glGetProgramInterfaceiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetProgramResourceName(int arg0, int arg1, int arg2, int[] arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL43C.glGetProgramResourceName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetProgramResourceiv(int arg0, int arg1, int arg2, int[] arg3, int[] arg4, int[] arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GL43C.glGetProgramResourceiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
