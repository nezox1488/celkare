package org.lwjgl.stb;

// Декомпилировано с демаппингом из: org/lwjgl/stb/STBVorbis.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class STBVorbis {

    // ========== ПОЛЯ ==========
    public static final int VORBIS__no_error = 0;
    public static final int VORBIS_need_more_data = 1;
    public static final int VORBIS_invalid_api_mixing = 2;
    public static final int VORBIS_outofmem = 3;
    public static final int VORBIS_feature_not_supported = 4;
    public static final int VORBIS_too_many_channels = 5;
    public static final int VORBIS_file_open_failure = 6;
    public static final int VORBIS_seek_without_length = 7;
    public static final int VORBIS_unexpected_eof = 10;
    public static final int VORBIS_seek_invalid = 11;
    public static final int VORBIS_invalid_setup = 20;
    public static final int VORBIS_invalid_stream = 21;
    public static final int VORBIS_missing_capture_pattern = 30;
    public static final int VORBIS_invalid_stream_structure_version = 31;
    public static final int VORBIS_continued_packet_flag_invalid = 32;
    public static final int VORBIS_incorrect_stream_serial_number = 33;
    public static final int VORBIS_invalid_first_page = 34;
    public static final int VORBIS_bad_packet_type = 35;
    public static final int VORBIS_cant_find_last_page = 36;
    public static final int VORBIS_seek_failed = 37;
    public static final int VORBIS_ogg_skeleton_not_supported = 38;

    // ========== МЕТОДЫ ==========

    protected STBVorbis() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstb_vorbis_get_info(long arg0, long arg1);

    public static org.lwjgl.stb.STBVorbisInfo stb_vorbis_get_info(long arg0, org.lwjgl.stb.STBVorbisInfo arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbisInfo.address, org.lwjgl.stb.STBVorbis.nstb_vorbis_get_info
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native int nstb_vorbis_get_error(long arg0);

    public static int stb_vorbis_get_error(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbis.nstb_vorbis_get_error
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nstb_vorbis_close(long arg0);

    public static void stb_vorbis_close(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbis.nstb_vorbis_close
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nstb_vorbis_get_sample_offset(long arg0);

    public static int stb_vorbis_get_sample_offset(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbis.nstb_vorbis_get_sample_offset
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int nstb_vorbis_get_file_offset(long arg0);

    public static int stb_vorbis_get_file_offset(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbis.nstb_vorbis_get_file_offset
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native long nstb_vorbis_open_pushdata(long arg0, int arg1, long arg2, long arg3, long arg4);

    public static long stb_vorbis_open_pushdata(java.nio.ByteBuffer arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, org.lwjgl.stb.STBVorbisAlloc arg3) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbisAlloc.address, org.lwjgl.stb.STBVorbisAlloc.validate, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native int nstb_vorbis_decode_frame_pushdata(long arg0, long arg1, int arg2, long arg3, long arg4, long arg5);

    public static int stb_vorbis_decode_frame_pushdata(long arg0, java.nio.ByteBuffer arg1, java.nio.IntBuffer arg2, org.lwjgl.PointerBuffer arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 28
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddressSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nstb_vorbis_flush_pushdata(long arg0);

    public static void stb_vorbis_flush_pushdata(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbis.nstb_vorbis_flush_pushdata
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nstb_vorbis_decode_filename(long arg0, long arg1, long arg2, long arg3);

    public static int stb_vorbis_decode_filename(java.nio.ByteBuffer arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, org.lwjgl.PointerBuffer arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBVorbis.nstb_vorbis_decode_filename
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int stb_vorbis_decode_filename(java.lang.CharSequence arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, org.lwjgl.PointerBuffer arg3) {
        // Байткод инструкций: 49
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.nio.ShortBuffer stb_vorbis_decode_filename(java.lang.CharSequence arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 60
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native int nstb_vorbis_decode_memory(long arg0, int arg1, long arg2, long arg3, long arg4);

    public static int stb_vorbis_decode_memory(java.nio.ByteBuffer arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, org.lwjgl.PointerBuffer arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.stb.STBVorbis.nstb_vorbis_decode_memory
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.nio.ShortBuffer stb_vorbis_decode_memory(java.nio.ByteBuffer arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 55
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.pointers, org.lwjgl.system.MemoryUtil.memAddress и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstb_vorbis_open_memory(long arg0, int arg1, long arg2, long arg3);

    public static long stb_vorbis_open_memory(java.nio.ByteBuffer arg0, java.nio.IntBuffer arg1, org.lwjgl.stb.STBVorbisAlloc arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbisAlloc.address, org.lwjgl.stb.STBVorbisAlloc.validate, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nstb_vorbis_open_filename(long arg0, long arg1, long arg2);

    public static long stb_vorbis_open_filename(java.nio.ByteBuffer arg0, java.nio.IntBuffer arg1, org.lwjgl.stb.STBVorbisAlloc arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbisAlloc.address, org.lwjgl.stb.STBVorbisAlloc.validate, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long stb_vorbis_open_filename(java.lang.CharSequence arg0, java.nio.IntBuffer arg1, org.lwjgl.stb.STBVorbisAlloc arg2) {
        // Байткод инструкций: 46
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbisAlloc.address, org.lwjgl.stb.STBVorbisAlloc.validate, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native int nstb_vorbis_seek_frame(long arg0, int arg1);

    public static boolean stb_vorbis_seek_frame(long arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbis.nstb_vorbis_seek_frame
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstb_vorbis_seek(long arg0, int arg1);

    public static boolean stb_vorbis_seek(long arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbis.nstb_vorbis_seek
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstb_vorbis_seek_start(long arg0);

    public static boolean stb_vorbis_seek_start(long arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbis.nstb_vorbis_seek_start
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstb_vorbis_stream_length_in_samples(long arg0);

    public static int stb_vorbis_stream_length_in_samples(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbis.nstb_vorbis_stream_length_in_samples
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native float nstb_vorbis_stream_length_in_seconds(long arg0);

    public static float stb_vorbis_stream_length_in_seconds(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbis.nstb_vorbis_stream_length_in_seconds
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native int nstb_vorbis_get_frame_float(long arg0, long arg1, long arg2);

    public static int stb_vorbis_get_frame_float(long arg0, java.nio.IntBuffer arg1, org.lwjgl.PointerBuffer arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBVorbis.nstb_vorbis_get_frame_float
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int nstb_vorbis_get_frame_short(long arg0, int arg1, long arg2, int arg3);

    public static int stb_vorbis_get_frame_short(long arg0, org.lwjgl.PointerBuffer arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.PointerBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBVorbis.nstb_vorbis_get_frame_short
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int nstb_vorbis_get_frame_short_interleaved(long arg0, int arg1, long arg2, int arg3);

    public static int stb_vorbis_get_frame_short_interleaved(long arg0, int arg1, java.nio.ShortBuffer arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ShortBuffer.remaining, org.lwjgl.stb.STBVorbis.nstb_vorbis_get_frame_short_interleaved
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int nstb_vorbis_get_samples_float(long arg0, int arg1, long arg2, int arg3);

    public static int stb_vorbis_get_samples_float(long arg0, org.lwjgl.PointerBuffer arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.PointerBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBVorbis.nstb_vorbis_get_samples_float
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int nstb_vorbis_get_samples_float_interleaved(long arg0, int arg1, long arg2, int arg3);

    public static int stb_vorbis_get_samples_float_interleaved(long arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.nio.FloatBuffer.remaining, org.lwjgl.stb.STBVorbis.nstb_vorbis_get_samples_float_interleaved
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int nstb_vorbis_get_samples_short(long arg0, int arg1, long arg2, int arg3);

    public static int stb_vorbis_get_samples_short(long arg0, org.lwjgl.PointerBuffer arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.PointerBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBVorbis.nstb_vorbis_get_samples_short
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int nstb_vorbis_get_samples_short_interleaved(long arg0, int arg1, long arg2, int arg3);

    public static int stb_vorbis_get_samples_short_interleaved(long arg0, int arg1, java.nio.ShortBuffer arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ShortBuffer.remaining, org.lwjgl.stb.STBVorbis.nstb_vorbis_get_samples_short_interleaved
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native long nstb_vorbis_open_pushdata(long arg0, int arg1, int[] arg2, int[] arg3, long arg4);

    public static long stb_vorbis_open_pushdata(java.nio.ByteBuffer arg0, int[] arg1, int[] arg2, org.lwjgl.stb.STBVorbisAlloc arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbisAlloc.address, org.lwjgl.stb.STBVorbisAlloc.validate, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native int nstb_vorbis_decode_frame_pushdata(long arg0, long arg1, int arg2, int[] arg3, long arg4, int[] arg5);

    public static int stb_vorbis_decode_frame_pushdata(long arg0, java.nio.ByteBuffer arg1, int[] arg2, org.lwjgl.PointerBuffer arg3, int[] arg4) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.stb.STBVorbis.nstb_vorbis_decode_frame_pushdata
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int nstb_vorbis_decode_filename(long arg0, int[] arg1, int[] arg2, long arg3);

    public static int stb_vorbis_decode_filename(java.nio.ByteBuffer arg0, int[] arg1, int[] arg2, org.lwjgl.PointerBuffer arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBVorbis.nstb_vorbis_decode_filename
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int stb_vorbis_decode_filename(java.lang.CharSequence arg0, int[] arg1, int[] arg2, org.lwjgl.PointerBuffer arg3) {
        // Байткод инструкций: 47
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int nstb_vorbis_decode_memory(long arg0, int arg1, int[] arg2, int[] arg3, long arg4);

    public static int stb_vorbis_decode_memory(java.nio.ByteBuffer arg0, int[] arg1, int[] arg2, org.lwjgl.PointerBuffer arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.stb.STBVorbis.nstb_vorbis_decode_memory
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native long nstb_vorbis_open_memory(long arg0, int arg1, int[] arg2, long arg3);

    public static long stb_vorbis_open_memory(java.nio.ByteBuffer arg0, int[] arg1, org.lwjgl.stb.STBVorbisAlloc arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbisAlloc.address, org.lwjgl.stb.STBVorbisAlloc.validate, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nstb_vorbis_open_filename(long arg0, int[] arg1, long arg2);

    public static long stb_vorbis_open_filename(java.nio.ByteBuffer arg0, int[] arg1, org.lwjgl.stb.STBVorbisAlloc arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbisAlloc.address, org.lwjgl.stb.STBVorbisAlloc.validate, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long stb_vorbis_open_filename(java.lang.CharSequence arg0, int[] arg1, org.lwjgl.stb.STBVorbisAlloc arg2) {
        // Байткод инструкций: 45
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbisAlloc.address, org.lwjgl.stb.STBVorbisAlloc.validate, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native int nstb_vorbis_get_frame_float(long arg0, int[] arg1, long arg2);

    public static int stb_vorbis_get_frame_float(long arg0, int[] arg1, org.lwjgl.PointerBuffer arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBVorbis.nstb_vorbis_get_frame_float
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int nstb_vorbis_get_frame_short_interleaved(long arg0, int arg1, short[] arg2, int arg3);

    public static int stb_vorbis_get_frame_short_interleaved(long arg0, int arg1, short[] arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbis.nstb_vorbis_get_frame_short_interleaved
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int nstb_vorbis_get_samples_float_interleaved(long arg0, int arg1, float[] arg2, int arg3);

    public static int stb_vorbis_get_samples_float_interleaved(long arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbis.nstb_vorbis_get_samples_float_interleaved
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int nstb_vorbis_get_samples_short_interleaved(long arg0, int arg1, short[] arg2, int arg3);

    public static int stb_vorbis_get_samples_short_interleaved(long arg0, int arg1, short[] arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBVorbis.nstb_vorbis_get_samples_short_interleaved
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
