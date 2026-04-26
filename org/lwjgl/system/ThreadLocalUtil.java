package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/ThreadLocalUtil.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ThreadLocalUtil {

    // ========== ПОЛЯ ==========
    private static final long JNI_NATIVE_INTERFACE;
    private static final long FUNCTION_MISSING_ABORT;
    private static final long SIZE_OF_JNI_NATIVE_INTERFACE;

    // ========== МЕТОДЫ ==========

    private ThreadLocalUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static native long getThreadJNIEnv();

    private static native void setThreadJNIEnv(long arg0);

    private static native long getFunctionMissingAbort();

    public static void setEnv(long arg0, int arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.IndexOutOfBoundsException.<init>, org.lwjgl.system.ThreadLocalUtil.getThreadJNIEnv, org.lwjgl.system.ThreadLocalUtil.setThreadJNIEnv, org.lwjgl.system.MemoryUtil.nmemFree, org.lwjgl.system.MemoryUtil.nmemAllocChecked и другие...
        // Доступ к полям: org.lwjgl.system.ThreadLocalUtil.JNI_NATIVE_INTERFACE, org.lwjgl.system.ThreadLocalUtil.SIZE_OF_JNI_NATIVE_INTERFACE, org.lwjgl.system.Pointer.POINTER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.List getFieldsFromCapabilities(java.lang.Class arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.Class.getFields, java.lang.reflect.Field.getType, java.util.List.add
        // Доступ к полям: java.lang.Long.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setFunctionMissingAddresses(java.lang.Class arg0, int arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memGetAddress, org.lwjgl.system.MemoryUtil.getAllocator, org.lwjgl.system.MemoryUtil$MemoryAllocator.free, org.lwjgl.system.MemoryUtil.memPutAddress и другие...
        // Доступ к полям: org.lwjgl.system.ThreadLocalUtil.JNI_NATIVE_INTERFACE, org.lwjgl.system.Pointer.POINTER_SIZE, org.lwjgl.system.ThreadLocalUtil.FUNCTION_MISSING_ABORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.lwjgl.PointerBuffer getAddressesFromCapabilities(java.lang.Object arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.Object.getClass, org.lwjgl.system.ThreadLocalUtil.getFieldsFromCapabilities, java.util.List.size, org.lwjgl.BufferUtils.createPointerBuffer, java.util.List.get
        // Доступ к полям: org.lwjgl.system.ThreadLocalUtil.FUNCTION_MISSING_ABORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean areCapabilitiesDifferent(org.lwjgl.PointerBuffer arg0, org.lwjgl.PointerBuffer arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.PointerBuffer.remaining, org.lwjgl.PointerBuffer.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
