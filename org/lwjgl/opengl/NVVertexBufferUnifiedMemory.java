package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/NVVertexBufferUnifiedMemory.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NVVertexBufferUnifiedMemory {

    // ========== ПОЛЯ ==========
    public static final int GL_VERTEX_ATTRIB_ARRAY_UNIFIED_NV = 36638;
    public static final int GL_ELEMENT_ARRAY_UNIFIED_NV = 36639;
    public static final int GL_VERTEX_ATTRIB_ARRAY_ADDRESS_NV = 36640;
    public static final int GL_TEXTURE_COORD_ARRAY_ADDRESS_NV = 36645;
    public static final int GL_VERTEX_ARRAY_ADDRESS_NV = 36641;
    public static final int GL_NORMAL_ARRAY_ADDRESS_NV = 36642;
    public static final int GL_COLOR_ARRAY_ADDRESS_NV = 36643;
    public static final int GL_INDEX_ARRAY_ADDRESS_NV = 36644;
    public static final int GL_EDGE_FLAG_ARRAY_ADDRESS_NV = 36646;
    public static final int GL_SECONDARY_COLOR_ARRAY_ADDRESS_NV = 36647;
    public static final int GL_FOG_COORD_ARRAY_ADDRESS_NV = 36648;
    public static final int GL_ELEMENT_ARRAY_ADDRESS_NV = 36649;
    public static final int GL_VERTEX_ATTRIB_ARRAY_LENGTH_NV = 36650;
    public static final int GL_TEXTURE_COORD_ARRAY_LENGTH_NV = 36655;
    public static final int GL_VERTEX_ARRAY_LENGTH_NV = 36651;
    public static final int GL_NORMAL_ARRAY_LENGTH_NV = 36652;
    public static final int GL_COLOR_ARRAY_LENGTH_NV = 36653;
    public static final int GL_INDEX_ARRAY_LENGTH_NV = 36654;
    public static final int GL_EDGE_FLAG_ARRAY_LENGTH_NV = 36656;
    public static final int GL_SECONDARY_COLOR_ARRAY_LENGTH_NV = 36657;
    public static final int GL_FOG_COORD_ARRAY_LENGTH_NV = 36658;
    public static final int GL_ELEMENT_ARRAY_LENGTH_NV = 36659;

    // ========== МЕТОДЫ ==========

    protected NVVertexBufferUnifiedMemory() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions и другие...
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBufferAddressRangeNV, org.lwjgl.opengl.GLCapabilities.glVertexFormatNV, org.lwjgl.opengl.GLCapabilities.glNormalFormatNV, org.lwjgl.opengl.GLCapabilities.glColorFormatNV, org.lwjgl.opengl.GLCapabilities.glIndexFormatNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glBufferAddressRangeNV(int arg0, int arg1, long arg2, long arg3);

    public static native void glVertexFormatNV(int arg0, int arg1, int arg2);

    public static native void glNormalFormatNV(int arg0, int arg1);

    public static native void glColorFormatNV(int arg0, int arg1, int arg2);

    public static native void glIndexFormatNV(int arg0, int arg1);

    public static native void glTexCoordFormatNV(int arg0, int arg1, int arg2);

    public static native void glEdgeFlagFormatNV(int arg0);

    public static native void glSecondaryColorFormatNV(int arg0, int arg1, int arg2);

    public static native void glFogCoordFormatNV(int arg0, int arg1);

    public static native void glVertexAttribFormatNV(int arg0, int arg1, int arg2, boolean arg3, int arg4);

    public static native void glVertexAttribIFormatNV(int arg0, int arg1, int arg2, int arg3);

    public static native void nglGetIntegerui64i_vNV(int arg0, int arg1, long arg2);

    public static void glGetIntegerui64i_vNV(int arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVVertexBufferUnifiedMemory.nglGetIntegerui64i_vNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glGetIntegerui64iNV(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVVertexBufferUnifiedMemory.nglGetIntegerui64i_vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void glGetIntegerui64i_vNV(int arg0, int arg1, long[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetIntegerui64i_vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
