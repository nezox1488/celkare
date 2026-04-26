package org.lwjgl.stb;

// Декомпилировано с демаппингом из: org/lwjgl/stb/STBImageWrite.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class STBImageWrite {

    // ========== ПОЛЯ ==========
    public static final java.nio.IntBuffer stbi_write_png_compression_level;
    public static final java.nio.IntBuffer stbi_write_force_png_filter;
    public static final org.lwjgl.PointerBuffer stbi_zlib_compress;
    public static final java.nio.IntBuffer stbi_write_tga_with_rle;

    // ========== МЕТОДЫ ==========

    protected STBImageWrite() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nstbi_write_png(long arg0, int arg1, int arg2, int arg3, long arg4, int arg5);

    public static boolean stbi_write_png(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4, int arg5) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageWrite.nstbi_write_png
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbi_write_png(java.lang.CharSequence arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4, int arg5) {
        // Байткод инструкций: 59
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static native long nstbi_write_png_compression_level();

    private static java.nio.IntBuffer stbi_write_png_compression_level() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.stb.STBImageWrite.nstbi_write_png_compression_level, org.lwjgl.system.MemoryUtil.memIntBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native long nstbi_write_force_png_filter();

    private static java.nio.IntBuffer stbi_write_force_png_filter() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.stb.STBImageWrite.nstbi_write_force_png_filter, org.lwjgl.system.MemoryUtil.memIntBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native long nstbi_zlib_compress();

    private static org.lwjgl.PointerBuffer stbi_zlib_compress() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.stb.STBImageWrite.nstbi_zlib_compress, org.lwjgl.system.MemoryUtil.memPointerBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native int nstbi_write_bmp(long arg0, int arg1, int arg2, int arg3, long arg4);

    public static boolean stbi_write_bmp(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 27
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageWrite.nstbi_write_bmp
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbi_write_bmp(java.lang.CharSequence arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 52
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbi_write_tga(long arg0, int arg1, int arg2, int arg3, long arg4);

    public static boolean stbi_write_tga(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 27
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageWrite.nstbi_write_tga
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbi_write_tga(java.lang.CharSequence arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 52
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static native long nstbi_write_tga_with_rle();

    private static java.nio.IntBuffer stbi_write_tga_with_rle() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.stb.STBImageWrite.nstbi_write_tga_with_rle, org.lwjgl.system.MemoryUtil.memIntBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native int nstbi_write_hdr(long arg0, int arg1, int arg2, int arg3, long arg4);

    public static boolean stbi_write_hdr(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, java.nio.FloatBuffer arg4) {
        // Байткод инструкций: 27
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageWrite.nstbi_write_hdr
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbi_write_hdr(java.lang.CharSequence arg0, int arg1, int arg2, int arg3, java.nio.FloatBuffer arg4) {
        // Байткод инструкций: 52
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbi_write_jpg(long arg0, int arg1, int arg2, int arg3, long arg4, int arg5);

    public static boolean stbi_write_jpg(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4, int arg5) {
        // Байткод инструкций: 28
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageWrite.nstbi_write_jpg
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbi_write_jpg(java.lang.CharSequence arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4, int arg5) {
        // Байткод инструкций: 53
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbi_write_png_to_func(long arg0, long arg1, int arg2, int arg3, int arg4, long arg5, int arg6);

    public static boolean stbi_write_png_to_func(org.lwjgl.stb.STBIWriteCallbackI arg0, long arg1, int arg2, int arg3, int arg4, java.nio.ByteBuffer arg5, int arg6) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBIWriteCallbackI.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageWrite.nstbi_write_png_to_func
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbi_write_bmp_to_func(long arg0, long arg1, int arg2, int arg3, int arg4, long arg5);

    public static boolean stbi_write_bmp_to_func(org.lwjgl.stb.STBIWriteCallbackI arg0, long arg1, int arg2, int arg3, int arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBIWriteCallbackI.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageWrite.nstbi_write_bmp_to_func
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbi_write_tga_to_func(long arg0, long arg1, int arg2, int arg3, int arg4, long arg5);

    public static boolean stbi_write_tga_to_func(org.lwjgl.stb.STBIWriteCallbackI arg0, long arg1, int arg2, int arg3, int arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBIWriteCallbackI.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageWrite.nstbi_write_tga_to_func
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbi_write_hdr_to_func(long arg0, long arg1, int arg2, int arg3, int arg4, long arg5);

    public static boolean stbi_write_hdr_to_func(org.lwjgl.stb.STBIWriteCallbackI arg0, long arg1, int arg2, int arg3, int arg4, java.nio.FloatBuffer arg5) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBIWriteCallbackI.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageWrite.nstbi_write_hdr_to_func
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbi_write_jpg_to_func(long arg0, long arg1, int arg2, int arg3, int arg4, long arg5, int arg6);

    public static int stbi_write_jpg_to_func(org.lwjgl.stb.STBIWriteCallbackI arg0, long arg1, int arg2, int arg3, int arg4, java.nio.ByteBuffer arg5, int arg6) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBIWriteCallbackI.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageWrite.nstbi_write_jpg_to_func
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nstbi_flip_vertically_on_write(int arg0);

    public static void stbi_flip_vertically_on_write(boolean arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.stb.STBImageWrite.nstbi_flip_vertically_on_write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nstbi_write_hdr(long arg0, int arg1, int arg2, int arg3, float[] arg4);

    public static boolean stbi_write_hdr(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, float[] arg4) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageWrite.nstbi_write_hdr
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbi_write_hdr(java.lang.CharSequence arg0, int arg1, int arg2, int arg3, float[] arg4) {
        // Байткод инструкций: 51
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbi_write_hdr_to_func(long arg0, long arg1, int arg2, int arg3, int arg4, float[] arg5);

    public static boolean stbi_write_hdr_to_func(org.lwjgl.stb.STBIWriteCallbackI arg0, long arg1, int arg2, int arg3, int arg4, float[] arg5) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBIWriteCallbackI.address, org.lwjgl.stb.STBImageWrite.nstbi_write_hdr_to_func
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
