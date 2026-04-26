package org.lwjgl.stb;

// Декомпилировано с демаппингом из: org/lwjgl/stb/STBImage.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class STBImage {

    // ========== ПОЛЯ ==========
    public static final int STBI_default = 0;
    public static final int STBI_grey = 1;
    public static final int STBI_grey_alpha = 2;
    public static final int STBI_rgb = 3;
    public static final int STBI_rgb_alpha = 4;

    // ========== МЕТОДЫ ==========

    protected STBImage() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nstbi_load(long arg0, long arg1, long arg2, long arg3, int arg4);

    public static java.nio.ByteBuffer stbi_load(java.nio.ByteBuffer arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, int arg4) {
        // Байткод инструкций: 48
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImage.nstbi_load, java.nio.IntBuffer.position
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer stbi_load(java.lang.CharSequence arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, int arg4) {
        // Байткод инструкций: 73
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_load_from_memory(long arg0, int arg1, long arg2, long arg3, long arg4, int arg5);

    public static java.nio.ByteBuffer stbi_load_from_memory(java.nio.ByteBuffer arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, int arg4) {
        // Байткод инструкций: 48
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.stb.STBImage.nstbi_load_from_memory, java.nio.IntBuffer.position
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_load_from_callbacks(long arg0, long arg1, long arg2, long arg3, long arg4, int arg5);

    public static java.nio.ByteBuffer stbi_load_from_callbacks(org.lwjgl.stb.STBIIOCallbacks arg0, long arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4, int arg5) {
        // Байткод инструкций: 50
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBIIOCallbacks.address, org.lwjgl.stb.STBIIOCallbacks.validate, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImage.nstbi_load_from_callbacks
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_load_gif_from_memory(long arg0, int arg1, long arg2, long arg3, long arg4, long arg5, long arg6, int arg7);

    public static java.nio.ByteBuffer stbi_load_gif_from_memory(java.nio.ByteBuffer arg0, org.lwjgl.PointerBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4, java.nio.IntBuffer arg5, int arg6) {
        // Байткод инструкций: 63
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.stb.STBImage.nstbi_load_gif_from_memory, java.nio.IntBuffer.position и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_load_16(long arg0, long arg1, long arg2, long arg3, int arg4);

    public static java.nio.ShortBuffer stbi_load_16(java.nio.ByteBuffer arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, int arg4) {
        // Байткод инструкций: 48
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImage.nstbi_load_16, java.nio.IntBuffer.position
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ShortBuffer stbi_load_16(java.lang.CharSequence arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, int arg4) {
        // Байткод инструкций: 73
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_load_16_from_memory(long arg0, int arg1, long arg2, long arg3, long arg4, int arg5);

    public static java.nio.ShortBuffer stbi_load_16_from_memory(java.nio.ByteBuffer arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, int arg4) {
        // Байткод инструкций: 48
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.stb.STBImage.nstbi_load_16_from_memory, java.nio.IntBuffer.position
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_load_16_from_callbacks(long arg0, long arg1, long arg2, long arg3, long arg4, int arg5);

    public static java.nio.ShortBuffer stbi_load_16_from_callbacks(org.lwjgl.stb.STBIIOCallbacks arg0, long arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4, int arg5) {
        // Байткод инструкций: 50
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBIIOCallbacks.address, org.lwjgl.stb.STBIIOCallbacks.validate, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImage.nstbi_load_16_from_callbacks
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_loadf(long arg0, long arg1, long arg2, long arg3, int arg4);

    public static java.nio.FloatBuffer stbi_loadf(java.nio.ByteBuffer arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, int arg4) {
        // Байткод инструкций: 48
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImage.nstbi_loadf, java.nio.IntBuffer.position
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.FloatBuffer stbi_loadf(java.lang.CharSequence arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, int arg4) {
        // Байткод инструкций: 73
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_loadf_from_memory(long arg0, int arg1, long arg2, long arg3, long arg4, int arg5);

    public static java.nio.FloatBuffer stbi_loadf_from_memory(java.nio.ByteBuffer arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, int arg4) {
        // Байткод инструкций: 48
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.stb.STBImage.nstbi_loadf_from_memory, java.nio.IntBuffer.position
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_loadf_from_callbacks(long arg0, long arg1, long arg2, long arg3, long arg4, int arg5);

    public static java.nio.FloatBuffer stbi_loadf_from_callbacks(org.lwjgl.stb.STBIIOCallbacks arg0, long arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4, int arg5) {
        // Байткод инструкций: 50
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBIIOCallbacks.address, org.lwjgl.stb.STBIIOCallbacks.validate, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImage.nstbi_loadf_from_callbacks
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void stbi_hdr_to_ldr_gamma(float arg0);

    public static native void stbi_hdr_to_ldr_scale(float arg0);

    public static native void stbi_ldr_to_hdr_gamma(float arg0);

    public static native void stbi_ldr_to_hdr_scale(float arg0);

    public static native int nstbi_is_hdr(long arg0);

    public static boolean stbi_is_hdr(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImage.nstbi_is_hdr
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbi_is_hdr(java.lang.CharSequence arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.stb.STBImage.nstbi_is_hdr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbi_is_hdr_from_memory(long arg0, int arg1);

    public static boolean stbi_is_hdr_from_memory(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.stb.STBImage.nstbi_is_hdr_from_memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbi_is_hdr_from_callbacks(long arg0, long arg1);

    public static boolean stbi_is_hdr_from_callbacks(org.lwjgl.stb.STBIIOCallbacks arg0, long arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.stb.STBIIOCallbacks.address, org.lwjgl.stb.STBIIOCallbacks.validate, org.lwjgl.stb.STBImage.nstbi_is_hdr_from_callbacks
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native long nstbi_failure_reason();

    public static java.lang.String stbi_failure_reason() {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.stb.STBImage.nstbi_failure_reason, org.lwjgl.system.MemoryUtil.memASCIISafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void nstbi_image_free(long arg0);

    public static void stbi_image_free(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImage.nstbi_image_free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stbi_image_free(java.nio.ShortBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImage.nstbi_image_free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stbi_image_free(java.nio.FloatBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImage.nstbi_image_free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nstbi_info(long arg0, long arg1, long arg2, long arg3);

    public static boolean stbi_info(java.nio.ByteBuffer arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImage.nstbi_info
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbi_info(java.lang.CharSequence arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 55
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbi_info_from_memory(long arg0, int arg1, long arg2, long arg3, long arg4);

    public static boolean stbi_info_from_memory(java.nio.ByteBuffer arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.stb.STBImage.nstbi_info_from_memory
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbi_info_from_callbacks(long arg0, long arg1, long arg2, long arg3, long arg4);

    public static boolean stbi_info_from_callbacks(org.lwjgl.stb.STBIIOCallbacks arg0, long arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBIIOCallbacks.address, org.lwjgl.stb.STBIIOCallbacks.validate, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImage.nstbi_info_from_callbacks
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbi_is_16_bit(long arg0);

    public static boolean stbi_is_16_bit(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImage.nstbi_is_16_bit
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbi_is_16_bit(java.lang.CharSequence arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.stb.STBImage.nstbi_is_16_bit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbi_is_16_bit_from_memory(long arg0, int arg1);

    public static boolean stbi_is_16_bit_from_memory(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.stb.STBImage.nstbi_is_16_bit_from_memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbi_is_16_bit_from_callbacks(long arg0, long arg1);

    public static boolean stbi_is_16_bit_from_callbacks(org.lwjgl.stb.STBIIOCallbacks arg0, long arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.stb.STBIIOCallbacks.address, org.lwjgl.stb.STBIIOCallbacks.validate, org.lwjgl.stb.STBImage.nstbi_is_16_bit_from_callbacks
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nstbi_set_unpremultiply_on_load(int arg0);

    public static void stbi_set_unpremultiply_on_load(boolean arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.stb.STBImage.nstbi_set_unpremultiply_on_load
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbi_convert_iphone_png_to_rgb(int arg0);

    public static void stbi_convert_iphone_png_to_rgb(boolean arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.stb.STBImage.nstbi_convert_iphone_png_to_rgb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbi_set_flip_vertically_on_load(int arg0);

    public static void stbi_set_flip_vertically_on_load(boolean arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.stb.STBImage.nstbi_set_flip_vertically_on_load
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nstbi_zlib_decode_malloc_guesssize(long arg0, int arg1, int arg2, long arg3);

    public static java.nio.ByteBuffer stbi_zlib_decode_malloc_guesssize(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_zlib_decode_malloc_guesssize_headerflag(long arg0, int arg1, int arg2, long arg3, int arg4);

    public static java.nio.ByteBuffer stbi_zlib_decode_malloc_guesssize_headerflag(java.nio.ByteBuffer arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 46
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_zlib_decode_malloc(long arg0, int arg1, long arg2);

    public static java.nio.ByteBuffer stbi_zlib_decode_malloc(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native int nstbi_zlib_decode_buffer(long arg0, int arg1, long arg2, int arg3);

    public static int stbi_zlib_decode_buffer(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.stb.STBImage.nstbi_zlib_decode_buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native long nstbi_zlib_decode_noheader_malloc(long arg0, int arg1, long arg2);

    public static java.nio.ByteBuffer stbi_zlib_decode_noheader_malloc(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native int nstbi_zlib_decode_noheader_buffer(long arg0, int arg1, long arg2, int arg3);

    public static int stbi_zlib_decode_noheader_buffer(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.stb.STBImage.nstbi_zlib_decode_noheader_buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native long nstbi_load(long arg0, int[] arg1, int[] arg2, int[] arg3, int arg4);

    public static java.nio.ByteBuffer stbi_load(java.nio.ByteBuffer arg0, int[] arg1, int[] arg2, int[] arg3, int arg4) {
        // Байткод инструкций: 42
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImage.nstbi_load, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer stbi_load(java.lang.CharSequence arg0, int[] arg1, int[] arg2, int[] arg3, int arg4) {
        // Байткод инструкций: 67
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_load_from_memory(long arg0, int arg1, int[] arg2, int[] arg3, int[] arg4, int arg5);

    public static java.nio.ByteBuffer stbi_load_from_memory(java.nio.ByteBuffer arg0, int[] arg1, int[] arg2, int[] arg3, int arg4) {
        // Байткод инструкций: 42
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.stb.STBImage.nstbi_load_from_memory, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_load_from_callbacks(long arg0, long arg1, int[] arg2, int[] arg3, int[] arg4, int arg5);

    public static java.nio.ByteBuffer stbi_load_from_callbacks(org.lwjgl.stb.STBIIOCallbacks arg0, long arg1, int[] arg2, int[] arg3, int[] arg4, int arg5) {
        // Байткод инструкций: 44
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBIIOCallbacks.address, org.lwjgl.stb.STBIIOCallbacks.validate, org.lwjgl.stb.STBImage.nstbi_load_from_callbacks, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_load_gif_from_memory(long arg0, int arg1, long arg2, int[] arg3, int[] arg4, int[] arg5, int[] arg6, int arg7);

    public static java.nio.ByteBuffer stbi_load_gif_from_memory(java.nio.ByteBuffer arg0, org.lwjgl.PointerBuffer arg1, int[] arg2, int[] arg3, int[] arg4, int[] arg5, int arg6) {
        // Байткод инструкций: 55
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.stb.STBImage.nstbi_load_gif_from_memory, org.lwjgl.system.MemoryUtil.memByteBufferSafe и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_load_16(long arg0, int[] arg1, int[] arg2, int[] arg3, int arg4);

    public static java.nio.ShortBuffer stbi_load_16(java.nio.ByteBuffer arg0, int[] arg1, int[] arg2, int[] arg3, int arg4) {
        // Байткод инструкций: 42
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImage.nstbi_load_16, org.lwjgl.system.MemoryUtil.memShortBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ShortBuffer stbi_load_16(java.lang.CharSequence arg0, int[] arg1, int[] arg2, int[] arg3, int arg4) {
        // Байткод инструкций: 67
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_load_16_from_memory(long arg0, int arg1, int[] arg2, int[] arg3, int[] arg4, int arg5);

    public static java.nio.ShortBuffer stbi_load_16_from_memory(java.nio.ByteBuffer arg0, int[] arg1, int[] arg2, int[] arg3, int arg4) {
        // Байткод инструкций: 42
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.stb.STBImage.nstbi_load_16_from_memory, org.lwjgl.system.MemoryUtil.memShortBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_load_16_from_callbacks(long arg0, long arg1, int[] arg2, int[] arg3, int[] arg4, int arg5);

    public static java.nio.ShortBuffer stbi_load_16_from_callbacks(org.lwjgl.stb.STBIIOCallbacks arg0, long arg1, int[] arg2, int[] arg3, int[] arg4, int arg5) {
        // Байткод инструкций: 44
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBIIOCallbacks.address, org.lwjgl.stb.STBIIOCallbacks.validate, org.lwjgl.stb.STBImage.nstbi_load_16_from_callbacks, org.lwjgl.system.MemoryUtil.memShortBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_loadf(long arg0, int[] arg1, int[] arg2, int[] arg3, int arg4);

    public static java.nio.FloatBuffer stbi_loadf(java.nio.ByteBuffer arg0, int[] arg1, int[] arg2, int[] arg3, int arg4) {
        // Байткод инструкций: 42
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImage.nstbi_loadf, org.lwjgl.system.MemoryUtil.memFloatBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.FloatBuffer stbi_loadf(java.lang.CharSequence arg0, int[] arg1, int[] arg2, int[] arg3, int arg4) {
        // Байткод инструкций: 67
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_loadf_from_memory(long arg0, int arg1, int[] arg2, int[] arg3, int[] arg4, int arg5);

    public static java.nio.FloatBuffer stbi_loadf_from_memory(java.nio.ByteBuffer arg0, int[] arg1, int[] arg2, int[] arg3, int arg4) {
        // Байткод инструкций: 42
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.stb.STBImage.nstbi_loadf_from_memory, org.lwjgl.system.MemoryUtil.memFloatBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbi_loadf_from_callbacks(long arg0, long arg1, int[] arg2, int[] arg3, int[] arg4, int arg5);

    public static java.nio.FloatBuffer stbi_loadf_from_callbacks(org.lwjgl.stb.STBIIOCallbacks arg0, long arg1, int[] arg2, int[] arg3, int[] arg4, int arg5) {
        // Байткод инструкций: 44
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBIIOCallbacks.address, org.lwjgl.stb.STBIIOCallbacks.validate, org.lwjgl.stb.STBImage.nstbi_loadf_from_callbacks, org.lwjgl.system.MemoryUtil.memFloatBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native int nstbi_info(long arg0, int[] arg1, int[] arg2, int[] arg3);

    public static boolean stbi_info(java.nio.ByteBuffer arg0, int[] arg1, int[] arg2, int[] arg3) {
        // Байткод инструкций: 27
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImage.nstbi_info
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbi_info(java.lang.CharSequence arg0, int[] arg1, int[] arg2, int[] arg3) {
        // Байткод инструкций: 52
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbi_info_from_memory(long arg0, int arg1, int[] arg2, int[] arg3, int[] arg4);

    public static boolean stbi_info_from_memory(java.nio.ByteBuffer arg0, int[] arg1, int[] arg2, int[] arg3) {
        // Байткод инструкций: 27
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.stb.STBImage.nstbi_info_from_memory
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbi_info_from_callbacks(long arg0, long arg1, int[] arg2, int[] arg3, int[] arg4);

    public static boolean stbi_info_from_callbacks(org.lwjgl.stb.STBIIOCallbacks arg0, long arg1, int[] arg2, int[] arg3, int[] arg4) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBIIOCallbacks.address, org.lwjgl.stb.STBIIOCallbacks.validate, org.lwjgl.stb.STBImage.nstbi_info_from_callbacks
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
