package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBSparseBuffer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBSparseBuffer {

    // ========== ПОЛЯ ==========
    public static final int GL_SPARSE_STORAGE_BIT_ARB = 1024;
    public static final int GL_SPARSE_BUFFER_PAGE_SIZE_ARB = 33528;

    // ========== МЕТОДЫ ==========

    protected ARBSparseBuffer() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0, java.util.Set arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBufferPageCommitmentARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glBufferPageCommitmentARB(int arg0, long arg1, long arg2, boolean arg3);

    public static native void glNamedBufferPageCommitmentEXT(int arg0, long arg1, long arg2, boolean arg3);

    public static native void glNamedBufferPageCommitmentARB(int arg0, long arg1, long arg2, boolean arg3);

}
