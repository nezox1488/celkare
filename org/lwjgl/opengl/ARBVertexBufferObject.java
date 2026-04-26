package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBVertexBufferObject.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBVertexBufferObject {

    // ========== ПОЛЯ ==========
    public static final int GL_ARRAY_BUFFER_ARB = 34962;
    public static final int GL_ELEMENT_ARRAY_BUFFER_ARB = 34963;
    public static final int GL_ARRAY_BUFFER_BINDING_ARB = 34964;
    public static final int GL_ELEMENT_ARRAY_BUFFER_BINDING_ARB = 34965;
    public static final int GL_VERTEX_ARRAY_BUFFER_BINDING_ARB = 34966;
    public static final int GL_NORMAL_ARRAY_BUFFER_BINDING_ARB = 34967;
    public static final int GL_COLOR_ARRAY_BUFFER_BINDING_ARB = 34968;
    public static final int GL_INDEX_ARRAY_BUFFER_BINDING_ARB = 34969;
    public static final int GL_TEXTURE_COORD_ARRAY_BUFFER_BINDING_ARB = 34970;
    public static final int GL_EDGE_FLAG_ARRAY_BUFFER_BINDING_ARB = 34971;
    public static final int GL_SECONDARY_COLOR_ARRAY_BUFFER_BINDING_ARB = 34972;
    public static final int GL_FOG_COORDINATE_ARRAY_BUFFER_BINDING_ARB = 34973;
    public static final int GL_WEIGHT_ARRAY_BUFFER_BINDING_ARB = 34974;
    public static final int GL_VERTEX_ATTRIB_ARRAY_BUFFER_BINDING_ARB = 34975;
    public static final int GL_STREAM_DRAW_ARB = 35040;
    public static final int GL_STREAM_READ_ARB = 35041;
    public static final int GL_STREAM_COPY_ARB = 35042;
    public static final int GL_STATIC_DRAW_ARB = 35044;
    public static final int GL_STATIC_READ_ARB = 35045;
    public static final int GL_STATIC_COPY_ARB = 35046;
    public static final int GL_DYNAMIC_DRAW_ARB = 35048;
    public static final int GL_DYNAMIC_READ_ARB = 35049;
    public static final int GL_DYNAMIC_COPY_ARB = 35050;
    public static final int GL_READ_ONLY_ARB = 35000;
    public static final int GL_WRITE_ONLY_ARB = 35001;
    public static final int GL_READ_WRITE_ARB = 35002;
    public static final int GL_BUFFER_SIZE_ARB = 34660;
    public static final int GL_BUFFER_USAGE_ARB = 34661;
    public static final int GL_BUFFER_ACCESS_ARB = 35003;
    public static final int GL_BUFFER_MAPPED_ARB = 35004;
    public static final int GL_BUFFER_MAP_POINTER_ARB = 35005;

    // ========== МЕТОДЫ ==========

    protected ARBVertexBufferObject() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions и другие...
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBindBufferARB, org.lwjgl.opengl.GLCapabilities.glDeleteBuffersARB, org.lwjgl.opengl.GLCapabilities.glGenBuffersARB, org.lwjgl.opengl.GLCapabilities.glIsBufferARB, org.lwjgl.opengl.GLCapabilities.glBufferDataARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glBindBufferARB(int arg0, int arg1);

    public static native void nglDeleteBuffersARB(int arg0, long arg1);

    public static void glDeleteBuffersARB(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglDeleteBuffersARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDeleteBuffersARB(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglDeleteBuffersARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGenBuffersARB(int arg0, long arg1);

    public static void glGenBuffersARB(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglGenBuffersARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGenBuffersARB() {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglGenBuffersARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native boolean glIsBufferARB(int arg0);

    public static native void nglBufferDataARB(int arg0, long arg1, long arg2, int arg3);

    public static void glBufferDataARB(int arg0, long arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.ARBVertexBufferObject.nglBufferDataARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferDataARB(int arg0, java.nio.ByteBuffer arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglBufferDataARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferDataARB(int arg0, java.nio.ShortBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ShortBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglBufferDataARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferDataARB(int arg0, java.nio.IntBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.IntBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglBufferDataARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferDataARB(int arg0, java.nio.FloatBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglBufferDataARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferDataARB(int arg0, java.nio.DoubleBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglBufferDataARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglBufferSubDataARB(int arg0, long arg1, long arg2, long arg3);

    public static void glBufferSubDataARB(int arg0, long arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglBufferSubDataARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferSubDataARB(int arg0, long arg1, java.nio.ShortBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ShortBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglBufferSubDataARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferSubDataARB(int arg0, long arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.IntBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglBufferSubDataARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferSubDataARB(int arg0, long arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglBufferSubDataARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferSubDataARB(int arg0, long arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglBufferSubDataARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetBufferSubDataARB(int arg0, long arg1, long arg2, long arg3);

    public static void glGetBufferSubDataARB(int arg0, long arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglGetBufferSubDataARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetBufferSubDataARB(int arg0, long arg1, java.nio.ShortBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ShortBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglGetBufferSubDataARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetBufferSubDataARB(int arg0, long arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.IntBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglGetBufferSubDataARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetBufferSubDataARB(int arg0, long arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglGetBufferSubDataARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetBufferSubDataARB(int arg0, long arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglGetBufferSubDataARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nglMapBufferARB(int arg0, int arg1);

    public static java.nio.ByteBuffer glMapBufferARB(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Числовые константы: 34660
        // Вызовы методов: org.lwjgl.opengl.ARBVertexBufferObject.nglMapBufferARB, org.lwjgl.opengl.ARBVertexBufferObject.glGetBufferParameteriARB, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer glMapBufferARB(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 13
        // Числовые константы: 34660
        // Вызовы методов: org.lwjgl.opengl.ARBVertexBufferObject.nglMapBufferARB, org.lwjgl.opengl.ARBVertexBufferObject.glGetBufferParameteriARB, org.lwjgl.system.APIUtil.apiGetMappedBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer glMapBufferARB(int arg0, int arg1, long arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.opengl.ARBVertexBufferObject.nglMapBufferARB, org.lwjgl.system.APIUtil.apiGetMappedBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native boolean glUnmapBufferARB(int arg0);

    public static native void nglGetBufferParameterivARB(int arg0, int arg1, long arg2);

    public static void glGetBufferParameterivARB(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglGetBufferParameterivARB
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetBufferParameteriARB(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglGetBufferParameterivARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetBufferPointervARB(int arg0, int arg1, long arg2);

    public static void glGetBufferPointervARB(int arg0, int arg1, org.lwjgl.PointerBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglGetBufferPointervARB
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glGetBufferPointerARB(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocPointer, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBVertexBufferObject.nglGetBufferPointervARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void glDeleteBuffersARB(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glDeleteBuffersARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGenBuffersARB(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGenBuffersARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferDataARB(int arg0, short[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBufferDataARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferDataARB(int arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBufferDataARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferDataARB(int arg0, float[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBufferDataARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferDataARB(int arg0, double[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBufferDataARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferSubDataARB(int arg0, long arg1, short[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBufferSubDataARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferSubDataARB(int arg0, long arg1, int[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBufferSubDataARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferSubDataARB(int arg0, long arg1, float[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBufferSubDataARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferSubDataARB(int arg0, long arg1, double[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBufferSubDataARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetBufferSubDataARB(int arg0, long arg1, short[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetBufferSubDataARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetBufferSubDataARB(int arg0, long arg1, int[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetBufferSubDataARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetBufferSubDataARB(int arg0, long arg1, float[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetBufferSubDataARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetBufferSubDataARB(int arg0, long arg1, double[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetBufferSubDataARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetBufferParameterivARB(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetBufferParameterivARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
