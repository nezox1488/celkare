package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/NVPathRendering.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NVPathRendering {

    // ========== ПОЛЯ ==========
    public static final byte GL_CLOSE_PATH_NV = 0;
    public static final byte GL_MOVE_TO_NV = 2;
    public static final byte GL_RELATIVE_MOVE_TO_NV = 3;
    public static final byte GL_LINE_TO_NV = 4;
    public static final byte GL_RELATIVE_LINE_TO_NV = 5;
    public static final byte GL_HORIZONTAL_LINE_TO_NV = 6;
    public static final byte GL_RELATIVE_HORIZONTAL_LINE_TO_NV = 7;
    public static final byte GL_VERTICAL_LINE_TO_NV = 8;
    public static final byte GL_RELATIVE_VERTICAL_LINE_TO_NV = 9;
    public static final byte GL_QUADRATIC_CURVE_TO_NV = 10;
    public static final byte GL_RELATIVE_QUADRATIC_CURVE_TO_NV = 11;
    public static final byte GL_CUBIC_CURVE_TO_NV = 12;
    public static final byte GL_RELATIVE_CUBIC_CURVE_TO_NV = 13;
    public static final byte GL_SMOOTH_QUADRATIC_CURVE_TO_NV = 14;
    public static final byte GL_RELATIVE_SMOOTH_QUADRATIC_CURVE_TO_NV = 15;
    public static final byte GL_SMOOTH_CUBIC_CURVE_TO_NV = 16;
    public static final byte GL_RELATIVE_SMOOTH_CUBIC_CURVE_TO_NV = 17;
    public static final byte GL_SMALL_CCW_ARC_TO_NV = 18;
    public static final byte GL_RELATIVE_SMALL_CCW_ARC_TO_NV = 19;
    public static final byte GL_SMALL_CW_ARC_TO_NV = 20;
    public static final byte GL_RELATIVE_SMALL_CW_ARC_TO_NV = 21;
    public static final byte GL_LARGE_CCW_ARC_TO_NV = 22;
    public static final byte GL_RELATIVE_LARGE_CCW_ARC_TO_NV = 23;
    public static final byte GL_LARGE_CW_ARC_TO_NV = 24;
    public static final byte GL_RELATIVE_LARGE_CW_ARC_TO_NV = 25;
    public static final byte GL_CONIC_CURVE_TO_NV = 26;
    public static final byte GL_RELATIVE_CONIC_CURVE_TO_NV = 27;
    public static final byte GL_ROUNDED_RECT_NV = -24;
    public static final byte GL_RELATIVE_ROUNDED_RECT_NV = -23;
    public static final byte GL_ROUNDED_RECT2_NV = -22;
    public static final byte GL_RELATIVE_ROUNDED_RECT2_NV = -21;
    public static final byte GL_ROUNDED_RECT4_NV = -20;
    public static final byte GL_RELATIVE_ROUNDED_RECT4_NV = -19;
    public static final byte GL_ROUNDED_RECT8_NV = -18;
    public static final byte GL_RELATIVE_ROUNDED_RECT8_NV = -17;
    public static final byte GL_RESTART_PATH_NV = -16;
    public static final byte GL_DUP_FIRST_CUBIC_CURVE_TO_NV = -14;
    public static final byte GL_DUP_LAST_CUBIC_CURVE_TO_NV = -12;
    public static final byte GL_RECT_NV = -10;
    public static final byte GL_RELATIVE_RECT_NV = -9;
    public static final byte GL_CIRCULAR_CCW_ARC_TO_NV = -8;
    public static final byte GL_CIRCULAR_CW_ARC_TO_NV = -6;
    public static final byte GL_CIRCULAR_TANGENT_ARC_TO_NV = -4;
    public static final byte GL_ARC_TO_NV = -2;
    public static final byte GL_RELATIVE_ARC_TO_NV = -1;
    public static final int GL_PATH_FORMAT_SVG_NV = 36976;
    public static final int GL_PATH_FORMAT_PS_NV = 36977;
    public static final int GL_STANDARD_FONT_NAME_NV = 36978;
    public static final int GL_SYSTEM_FONT_NAME_NV = 36979;
    public static final int GL_FILE_NAME_NV = 36980;
    public static final int GL_STANDARD_FONT_FORMAT_NV = 37740;
    public static final int GL_SKIP_MISSING_GLYPH_NV = 37033;
    public static final int GL_USE_MISSING_GLYPH_NV = 37034;
    public static final int GL_FONT_GLYPHS_AVAILABLE_NV = 37736;
    public static final int GL_FONT_TARGET_UNAVAILABLE_NV = 37737;
    public static final int GL_FONT_UNAVAILABLE_NV = 37738;
    public static final int GL_FONT_UNINTELLIGIBLE_NV = 37739;
    public static final int GL_PATH_STROKE_WIDTH_NV = 36981;
    public static final int GL_PATH_INITIAL_END_CAP_NV = 36983;
    public static final int GL_PATH_TERMINAL_END_CAP_NV = 36984;
    public static final int GL_PATH_JOIN_STYLE_NV = 36985;
    public static final int GL_PATH_MITER_LIMIT_NV = 36986;
    public static final int GL_PATH_INITIAL_DASH_CAP_NV = 36988;
    public static final int GL_PATH_TERMINAL_DASH_CAP_NV = 36989;
    public static final int GL_PATH_DASH_OFFSET_NV = 36990;
    public static final int GL_PATH_CLIENT_LENGTH_NV = 36991;
    public static final int GL_PATH_DASH_OFFSET_RESET_NV = 37044;
    public static final int GL_PATH_FILL_MODE_NV = 36992;
    public static final int GL_PATH_FILL_MASK_NV = 36993;
    public static final int GL_PATH_FILL_COVER_MODE_NV = 36994;
    public static final int GL_PATH_STROKE_COVER_MODE_NV = 36995;
    public static final int GL_PATH_STROKE_MASK_NV = 36996;
    public static final int GL_PATH_STROKE_BOUND_NV = 36998;
    public static final int GL_PATH_END_CAPS_NV = 36982;
    public static final int GL_PATH_DASH_CAPS_NV = 36987;
    public static final int GL_COUNT_UP_NV = 37000;
    public static final int GL_COUNT_DOWN_NV = 37001;
    public static final int GL_PRIMARY_COLOR_NV = 34092;
    public static final int GL_SECONDARY_COLOR_NV = 34093;
    public static final int GL_PATH_OBJECT_BOUNDING_BOX_NV = 37002;
    public static final int GL_CONVEX_HULL_NV = 37003;
    public static final int GL_BOUNDING_BOX_NV = 37005;
    public static final int GL_TRANSLATE_X_NV = 37006;
    public static final int GL_TRANSLATE_Y_NV = 37007;
    public static final int GL_TRANSLATE_2D_NV = 37008;
    public static final int GL_TRANSLATE_3D_NV = 37009;
    public static final int GL_AFFINE_2D_NV = 37010;
    public static final int GL_AFFINE_3D_NV = 37012;
    public static final int GL_TRANSPOSE_AFFINE_2D_NV = 37014;
    public static final int GL_TRANSPOSE_AFFINE_3D_NV = 37016;
    public static final int GL_UTF8_NV = 37018;
    public static final int GL_UTF16_NV = 37019;
    public static final int GL_BOUNDING_BOX_OF_BOUNDING_BOXES_NV = 37020;
    public static final int GL_PATH_COMMAND_COUNT_NV = 37021;
    public static final int GL_PATH_COORD_COUNT_NV = 37022;
    public static final int GL_PATH_DASH_ARRAY_COUNT_NV = 37023;
    public static final int GL_PATH_COMPUTED_LENGTH_NV = 37024;
    public static final int GL_PATH_FILL_BOUNDING_BOX_NV = 37025;
    public static final int GL_PATH_STROKE_BOUNDING_BOX_NV = 37026;
    public static final int GL_SQUARE_NV = 37027;
    public static final int GL_ROUND_NV = 37028;
    public static final int GL_TRIANGULAR_NV = 37029;
    public static final int GL_BEVEL_NV = 37030;
    public static final int GL_MITER_REVERT_NV = 37031;
    public static final int GL_MITER_TRUNCATE_NV = 37032;
    public static final int GL_MOVE_TO_RESETS_NV = 37045;
    public static final int GL_MOVE_TO_CONTINUES_NV = 37046;
    public static final int GL_BOLD_BIT_NV = 1;
    public static final int GL_ITALIC_BIT_NV = 2;
    public static final int GL_PATH_ERROR_POSITION_NV = 37035;
    public static final int GL_PATH_FOG_GEN_MODE_NV = 37036;
    public static final int GL_PATH_STENCIL_FUNC_NV = 37047;
    public static final int GL_PATH_STENCIL_REF_NV = 37048;
    public static final int GL_PATH_STENCIL_VALUE_MASK_NV = 37049;
    public static final int GL_PATH_STENCIL_DEPTH_OFFSET_FACTOR_NV = 37053;
    public static final int GL_PATH_STENCIL_DEPTH_OFFSET_UNITS_NV = 37054;
    public static final int GL_PATH_COVER_DEPTH_FUNC_NV = 37055;
    public static final int GL_GLYPH_WIDTH_BIT_NV = 1;
    public static final int GL_GLYPH_HEIGHT_BIT_NV = 2;
    public static final int GL_GLYPH_HORIZONTAL_BEARING_X_BIT_NV = 4;
    public static final int GL_GLYPH_HORIZONTAL_BEARING_Y_BIT_NV = 8;
    public static final int GL_GLYPH_HORIZONTAL_BEARING_ADVANCE_BIT_NV = 16;
    public static final int GL_GLYPH_VERTICAL_BEARING_X_BIT_NV = 32;
    public static final int GL_GLYPH_VERTICAL_BEARING_Y_BIT_NV = 64;
    public static final int GL_GLYPH_VERTICAL_BEARING_ADVANCE_BIT_NV = 128;
    public static final int GL_GLYPH_HAS_KERNING_BIT_NV = 256;
    public static final int GL_FONT_X_MIN_BOUNDS_BIT_NV = 65536;
    public static final int GL_FONT_Y_MIN_BOUNDS_BIT_NV = 131072;
    public static final int GL_FONT_X_MAX_BOUNDS_BIT_NV = 262144;
    public static final int GL_FONT_Y_MAX_BOUNDS_BIT_NV = 524288;
    public static final int GL_FONT_UNITS_PER_EM_BIT_NV = 1048576;
    public static final int GL_FONT_ASCENDER_BIT_NV = 2097152;
    public static final int GL_FONT_DESCENDER_BIT_NV = 4194304;
    public static final int GL_FONT_HEIGHT_BIT_NV = 8388608;
    public static final int GL_FONT_MAX_ADVANCE_WIDTH_BIT_NV = 16777216;
    public static final int GL_FONT_MAX_ADVANCE_HEIGHT_BIT_NV = 33554432;
    public static final int GL_FONT_UNDERLINE_POSITION_BIT_NV = 67108864;
    public static final int GL_FONT_UNDERLINE_THICKNESS_BIT_NV = 134217728;
    public static final int GL_FONT_HAS_KERNING_BIT_NV = 268435456;
    public static final int GL_FONT_NUM_GLYPH_INDICES_BIT_NV = 536870912;
    public static final int GL_ACCUM_ADJACENT_PAIRS_NV = 37037;
    public static final int GL_ADJACENT_PAIRS_NV = 37038;
    public static final int GL_FIRST_TO_REST_NV = 37039;
    public static final int GL_PATH_GEN_MODE_NV = 37040;
    public static final int GL_PATH_GEN_COEFF_NV = 37041;
    public static final int GL_PATH_GEN_COLOR_FORMAT_NV = 37042;
    public static final int GL_PATH_GEN_COMPONENTS_NV = 37043;
    public static final int GL_FRAGMENT_INPUT_NV = 37741;
    public static final int GL_PATH_PROJECTION_NV = 5889;
    public static final int GL_PATH_MODELVIEW_NV = 5888;
    public static final int GL_PATH_MODELVIEW_STACK_DEPTH_NV = 2979;
    public static final int GL_PATH_MODELVIEW_MATRIX_NV = 2982;
    public static final int GL_PATH_MAX_MODELVIEW_STACK_DEPTH_NV = 3382;
    public static final int GL_PATH_TRANSPOSE_MODELVIEW_MATRIX_NV = 34019;
    public static final int GL_PATH_PROJECTION_STACK_DEPTH_NV = 2980;
    public static final int GL_PATH_PROJECTION_MATRIX_NV = 2983;
    public static final int GL_PATH_MAX_PROJECTION_STACK_DEPTH_NV = 3384;
    public static final int GL_PATH_TRANSPOSE_PROJECTION_MATRIX_NV = 34020;
    public static final int GL_2_BYTES_NV = 5127;
    public static final int GL_3_BYTES_NV = 5128;
    public static final int GL_4_BYTES_NV = 5129;
    public static final int GL_EYE_LINEAR_NV = 9216;
    public static final int GL_OBJECT_LINEAR_NV = 9217;
    public static final int GL_CONSTANT_NV = 34166;

    // ========== МЕТОДЫ ==========

    protected NVPathRendering() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 209
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions и другие...
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glPathCommandsNV, org.lwjgl.opengl.GLCapabilities.glPathCoordsNV, org.lwjgl.opengl.GLCapabilities.glPathSubCommandsNV, org.lwjgl.opengl.GLCapabilities.glPathSubCoordsNV, org.lwjgl.opengl.GLCapabilities.glPathStringNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglPathCommandsNV(int arg0, int arg1, long arg2, int arg3, int arg4, long arg5);

    public static void glPathCommandsNV(int arg0, java.nio.ByteBuffer arg1, int arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GLChecks.typeToByteShift, org.lwjgl.opengl.NVPathRendering.nglPathCommandsNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathCommandsNV(int arg0, java.nio.ByteBuffer arg1, int arg2, java.nio.ShortBuffer arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ShortBuffer.remaining, org.lwjgl.opengl.GLChecks.typeToByteShift, org.lwjgl.opengl.NVPathRendering.nglPathCommandsNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathCommandsNV(int arg0, java.nio.ByteBuffer arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, java.nio.FloatBuffer.remaining, org.lwjgl.opengl.GLChecks.typeToByteShift, org.lwjgl.opengl.NVPathRendering.nglPathCommandsNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglPathCoordsNV(int arg0, int arg1, int arg2, long arg3);

    public static void glPathCoordsNV(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.opengl.GLChecks.typeToByteShift, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglPathCoordsNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathCoordsNV(int arg0, int arg1, java.nio.ShortBuffer arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.ShortBuffer.remaining, org.lwjgl.opengl.GLChecks.typeToByteShift, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglPathCoordsNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathCoordsNV(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.opengl.GLChecks.typeToByteShift, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglPathCoordsNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglPathSubCommandsNV(int arg0, int arg1, int arg2, int arg3, long arg4, int arg5, int arg6, long arg7);

    public static void glPathSubCommandsNV(int arg0, int arg1, int arg2, java.nio.ByteBuffer arg3, int arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GLChecks.typeToByteShift, org.lwjgl.opengl.NVPathRendering.nglPathSubCommandsNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathSubCommandsNV(int arg0, int arg1, int arg2, java.nio.ByteBuffer arg3, int arg4, java.nio.ShortBuffer arg5) {
        // Байткод инструкций: 21
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ShortBuffer.remaining, org.lwjgl.opengl.GLChecks.typeToByteShift, org.lwjgl.opengl.NVPathRendering.nglPathSubCommandsNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathSubCommandsNV(int arg0, int arg1, int arg2, java.nio.ByteBuffer arg3, int arg4, java.nio.FloatBuffer arg5) {
        // Байткод инструкций: 21
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, java.nio.FloatBuffer.remaining, org.lwjgl.opengl.GLChecks.typeToByteShift, org.lwjgl.opengl.NVPathRendering.nglPathSubCommandsNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglPathSubCoordsNV(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glPathSubCoordsNV(int arg0, int arg1, int arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.opengl.GLChecks.typeToByteShift, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglPathSubCoordsNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathSubCoordsNV(int arg0, int arg1, int arg2, java.nio.ShortBuffer arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: java.nio.ShortBuffer.remaining, org.lwjgl.opengl.GLChecks.typeToByteShift, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglPathSubCoordsNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathSubCoordsNV(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.opengl.GLChecks.typeToByteShift, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglPathSubCoordsNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglPathStringNV(int arg0, int arg1, int arg2, long arg3);

    public static void glPathStringNV(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglPathStringNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglPathGlyphsNV(int arg0, int arg1, long arg2, int arg3, int arg4, int arg5, long arg6, int arg7, int arg8, float arg9);

    public static void glPathGlyphsNV(int arg0, int arg1, java.nio.ByteBuffer arg2, int arg3, int arg4, java.nio.ByteBuffer arg5, int arg6, int arg7, float arg8) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.opengl.NVPathRendering.charcodeTypeToBytes, org.lwjgl.opengl.NVPathRendering.nglPathGlyphsNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglPathGlyphRangeNV(int arg0, int arg1, long arg2, int arg3, int arg4, int arg5, int arg6, int arg7, float arg8);

    public static void glPathGlyphRangeNV(int arg0, int arg1, java.nio.ByteBuffer arg2, int arg3, int arg4, int arg5, int arg6, int arg7, float arg8) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglPathGlyphRangeNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nglPathGlyphIndexArrayNV(int arg0, int arg1, long arg2, int arg3, int arg4, int arg5, int arg6, float arg7);

    public static int glPathGlyphIndexArrayNV(int arg0, int arg1, java.nio.ByteBuffer arg2, int arg3, int arg4, int arg5, int arg6, float arg7) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglPathGlyphIndexArrayNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int nglPathMemoryGlyphIndexArrayNV(int arg0, int arg1, long arg2, long arg3, int arg4, int arg5, int arg6, int arg7, float arg8);

    public static int glPathMemoryGlyphIndexArrayNV(int arg0, int arg1, java.nio.ByteBuffer arg2, int arg3, int arg4, int arg5, int arg6, float arg7) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglPathMemoryGlyphIndexArrayNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glCopyPathNV(int arg0, int arg1);

    public static native void nglWeightPathsNV(int arg0, int arg1, long arg2, long arg3);

    public static void glWeightPathsNV(int arg0, java.nio.IntBuffer arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglWeightPathsNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glInterpolatePathsNV(int arg0, int arg1, int arg2, float arg3);

    public static native void nglTransformPathNV(int arg0, int arg1, int arg2, long arg3);

    public static void glTransformPathNV(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.opengl.NVPathRendering.transformTypeToElements, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglTransformPathNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglPathParameterivNV(int arg0, int arg1, long arg2);

    public static void glPathParameterivNV(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglPathParameterivNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glPathParameteriNV(int arg0, int arg1, int arg2);

    public static native void nglPathParameterfvNV(int arg0, int arg1, long arg2);

    public static void glPathParameterfvNV(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglPathParameterfvNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glPathParameterfNV(int arg0, int arg1, float arg2);

    public static native void nglPathDashArrayNV(int arg0, int arg1, long arg2);

    public static void glPathDashArrayNV(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglPathDashArrayNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int glGenPathsNV(int arg0);

    public static native void glDeletePathsNV(int arg0, int arg1);

    public static native boolean glIsPathNV(int arg0);

    public static native void glPathStencilFuncNV(int arg0, int arg1, int arg2);

    public static native void glPathStencilDepthOffsetNV(float arg0, float arg1);

    public static native void glStencilFillPathNV(int arg0, int arg1, int arg2);

    public static native void glStencilStrokePathNV(int arg0, int arg1, int arg2);

    public static native void nglStencilFillPathInstancedNV(int arg0, int arg1, long arg2, int arg3, int arg4, int arg5, int arg6, long arg7);

    public static void glStencilFillPathInstancedNV(int arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, int arg5, java.nio.FloatBuffer arg6) {
        // Байткод инструкций: 27
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.opengl.NVPathRendering.pathNameTypeToBytes, org.lwjgl.opengl.NVPathRendering.transformTypeToElements, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglStencilStrokePathInstancedNV(int arg0, int arg1, long arg2, int arg3, int arg4, int arg5, int arg6, long arg7);

    public static void glStencilStrokePathInstancedNV(int arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, int arg5, java.nio.FloatBuffer arg6) {
        // Байткод инструкций: 27
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.opengl.NVPathRendering.pathNameTypeToBytes, org.lwjgl.opengl.NVPathRendering.transformTypeToElements, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glPathCoverDepthFuncNV(int arg0);

    public static native void nglPathColorGenNV(int arg0, int arg1, int arg2, long arg3);

    public static void glPathColorGenNV(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.NVPathRendering.genModeToElements, org.lwjgl.opengl.NVPathRendering.colorFormatToComponents, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglPathColorGenNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglPathTexGenNV(int arg0, int arg1, int arg2, long arg3);

    public static void glPathTexGenNV(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.NVPathRendering.genModeToElements, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglPathTexGenNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glPathFogGenNV(int arg0);

    public static native void glCoverFillPathNV(int arg0, int arg1);

    public static native void glCoverStrokePathNV(int arg0, int arg1);

    public static native void nglCoverFillPathInstancedNV(int arg0, int arg1, long arg2, int arg3, int arg4, int arg5, long arg6);

    public static void glCoverFillPathInstancedNV(int arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, java.nio.FloatBuffer arg5) {
        // Байткод инструкций: 26
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.opengl.NVPathRendering.pathNameTypeToBytes, org.lwjgl.opengl.NVPathRendering.transformTypeToElements, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCoverStrokePathInstancedNV(int arg0, int arg1, long arg2, int arg3, int arg4, int arg5, long arg6);

    public static void glCoverStrokePathInstancedNV(int arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, java.nio.FloatBuffer arg5) {
        // Байткод инструкций: 26
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.opengl.NVPathRendering.pathNameTypeToBytes, org.lwjgl.opengl.NVPathRendering.transformTypeToElements, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glStencilThenCoverFillPathNV(int arg0, int arg1, int arg2, int arg3);

    public static native void glStencilThenCoverStrokePathNV(int arg0, int arg1, int arg2, int arg3);

    public static native void nglStencilThenCoverFillPathInstancedNV(int arg0, int arg1, long arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8);

    public static void glStencilThenCoverFillPathInstancedNV(int arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, int arg5, int arg6, java.nio.FloatBuffer arg7) {
        // Байткод инструкций: 28
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.opengl.NVPathRendering.pathNameTypeToBytes, org.lwjgl.opengl.NVPathRendering.transformTypeToElements, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglStencilThenCoverStrokePathInstancedNV(int arg0, int arg1, long arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8);

    public static void glStencilThenCoverStrokePathInstancedNV(int arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, int arg5, int arg6, java.nio.FloatBuffer arg7) {
        // Байткод инструкций: 28
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.opengl.NVPathRendering.pathNameTypeToBytes, org.lwjgl.opengl.NVPathRendering.transformTypeToElements, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nglPathGlyphIndexRangeNV(int arg0, long arg1, int arg2, int arg3, float arg4, int arg5);

    public static int glPathGlyphIndexRangeNV(int arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, float arg4, int arg5) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglPathGlyphIndexRangeNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglProgramPathFragmentInputGenNV(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glProgramPathFragmentInputGenNV(int arg0, int arg1, int arg2, int arg3, java.nio.FloatBuffer arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.NVPathRendering.genModeToElements, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglProgramPathFragmentInputGenNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetPathParameterivNV(int arg0, int arg1, long arg2);

    public static void glGetPathParameterivNV(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglGetPathParameterivNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetPathParameteriNV(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglGetPathParameterivNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetPathParameterfvNV(int arg0, int arg1, long arg2);

    public static void glGetPathParameterfvNV(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglGetPathParameterfvNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetPathParameterfNV(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglGetPathParameterfvNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native void nglGetPathCommandsNV(int arg0, long arg1);

    public static void glGetPathCommandsNV(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 15
        // Числовые константы: 37021
        // Вызовы методов: org.lwjgl.opengl.NVPathRendering.glGetPathParameteriNV, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglGetPathCommandsNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.Checks.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetPathCoordsNV(int arg0, long arg1);

    public static void glGetPathCoordsNV(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 15
        // Числовые константы: 37022
        // Вызовы методов: org.lwjgl.opengl.NVPathRendering.glGetPathParameteriNV, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglGetPathCoordsNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.Checks.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetPathDashArrayNV(int arg0, long arg1);

    public static void glGetPathDashArrayNV(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 15
        // Числовые константы: 37023
        // Вызовы методов: org.lwjgl.opengl.NVPathRendering.glGetPathParameteriNV, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglGetPathDashArrayNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.Checks.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetPathMetricsNV(int arg0, int arg1, int arg2, long arg3, int arg4, int arg5, long arg6);

    public static void glGetPathMetricsNV(int arg0, int arg1, java.nio.ByteBuffer arg2, int arg3, int arg4, java.nio.FloatBuffer arg5) {
        // Байткод инструкций: 34
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.opengl.NVPathRendering.pathNameTypeToBytes, java.lang.Integer.bitCount, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetPathMetricRangeNV(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glGetPathMetricRangeNV(int arg0, int arg1, int arg2, int arg3, java.nio.FloatBuffer arg4) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Integer.bitCount, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglGetPathMetricRangeNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetPathSpacingNV(int arg0, int arg1, int arg2, long arg3, int arg4, float arg5, float arg6, int arg7, long arg8);

    public static void glGetPathSpacingNV(int arg0, int arg1, java.nio.ByteBuffer arg2, int arg3, float arg4, float arg5, int arg6, java.nio.FloatBuffer arg7) {
        // Байткод инструкций: 36
        // Числовые константы: 37006
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.opengl.NVPathRendering.pathNameTypeToBytes, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglGetPathSpacingNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetPathColorGenivNV(int arg0, int arg1, long arg2);

    public static void glGetPathColorGenivNV(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglGetPathColorGenivNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetPathColorGeniNV(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglGetPathColorGenivNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetPathColorGenfvNV(int arg0, int arg1, long arg2);

    public static void glGetPathColorGenfvNV(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglGetPathColorGenfvNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetPathColorGenfNV(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglGetPathColorGenfvNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native void nglGetPathTexGenivNV(int arg0, int arg1, long arg2);

    public static void glGetPathTexGenivNV(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglGetPathTexGenivNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetPathTexGeniNV(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglGetPathTexGenivNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetPathTexGenfvNV(int arg0, int arg1, long arg2);

    public static void glGetPathTexGenfvNV(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglGetPathTexGenfvNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetPathTexGenfNV(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglGetPathTexGenfvNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native boolean glIsPointInFillPathNV(int arg0, int arg1, float arg2, float arg3);

    public static native boolean glIsPointInStrokePathNV(int arg0, float arg1, float arg2);

    public static native float glGetPathLengthNV(int arg0, int arg1, int arg2);

    public static native boolean nglPointAlongPathNV(int arg0, int arg1, int arg2, float arg3, long arg4, long arg5, long arg6, long arg7);

    public static boolean glPointAlongPathNV(int arg0, int arg1, int arg2, float arg3, java.nio.FloatBuffer arg4, java.nio.FloatBuffer arg5, java.nio.FloatBuffer arg6, java.nio.FloatBuffer arg7) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.NVPathRendering.nglPointAlongPathNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglMatrixLoad3x2fNV(int arg0, long arg1);

    public static void glMatrixLoad3x2fNV(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglMatrixLoad3x2fNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMatrixLoad3x3fNV(int arg0, long arg1);

    public static void glMatrixLoad3x3fNV(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglMatrixLoad3x3fNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMatrixLoadTranspose3x3fNV(int arg0, long arg1);

    public static void glMatrixLoadTranspose3x3fNV(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglMatrixLoadTranspose3x3fNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMatrixMult3x2fNV(int arg0, long arg1);

    public static void glMatrixMult3x2fNV(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglMatrixMult3x2fNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMatrixMult3x3fNV(int arg0, long arg1);

    public static void glMatrixMult3x3fNV(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglMatrixMult3x3fNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMatrixMultTranspose3x3fNV(int arg0, long arg1);

    public static void glMatrixMultTranspose3x3fNV(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVPathRendering.nglMatrixMultTranspose3x3fNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetProgramResourcefvNV(int arg0, int arg1, int arg2, int arg3, long arg4, int arg5, long arg6, long arg7);

    public static void glGetProgramResourcefvNV(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4, java.nio.FloatBuffer arg5) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddressSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathCommandsNV(int arg0, java.nio.ByteBuffer arg1, int arg2, short[] arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glPathCommandsNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathCommandsNV(int arg0, java.nio.ByteBuffer arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glPathCommandsNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathCoordsNV(int arg0, int arg1, short[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glPathCoordsNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathCoordsNV(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glPathCoordsNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathSubCommandsNV(int arg0, int arg1, int arg2, java.nio.ByteBuffer arg3, int arg4, short[] arg5) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glPathSubCommandsNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathSubCommandsNV(int arg0, int arg1, int arg2, java.nio.ByteBuffer arg3, int arg4, float[] arg5) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glPathSubCommandsNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathSubCoordsNV(int arg0, int arg1, int arg2, short[] arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glPathSubCoordsNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathSubCoordsNV(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glPathSubCoordsNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glWeightPathsNV(int arg0, int[] arg1, float[] arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glWeightPathsNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTransformPathNV(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.opengl.NVPathRendering.transformTypeToElements, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTransformPathNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathParameterivNV(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glPathParameterivNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathParameterfvNV(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glPathParameterfvNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathDashArrayNV(int arg0, float[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glPathDashArrayNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glStencilFillPathInstancedNV(int arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, int arg5, float[] arg6) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, java.nio.ByteBuffer.remaining, org.lwjgl.opengl.NVPathRendering.pathNameTypeToBytes, org.lwjgl.system.Checks.check, org.lwjgl.opengl.NVPathRendering.transformTypeToElements
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glStencilFillPathInstancedNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glStencilStrokePathInstancedNV(int arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, int arg5, float[] arg6) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, java.nio.ByteBuffer.remaining, org.lwjgl.opengl.NVPathRendering.pathNameTypeToBytes, org.lwjgl.system.Checks.check, org.lwjgl.opengl.NVPathRendering.transformTypeToElements
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glStencilStrokePathInstancedNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathColorGenNV(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.opengl.NVPathRendering.genModeToElements, org.lwjgl.opengl.NVPathRendering.colorFormatToComponents, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glPathColorGenNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPathTexGenNV(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.opengl.NVPathRendering.genModeToElements, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glPathTexGenNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCoverFillPathInstancedNV(int arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, float[] arg5) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, java.nio.ByteBuffer.remaining, org.lwjgl.opengl.NVPathRendering.pathNameTypeToBytes, org.lwjgl.system.Checks.check, org.lwjgl.opengl.NVPathRendering.transformTypeToElements
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glCoverFillPathInstancedNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCoverStrokePathInstancedNV(int arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, float[] arg5) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, java.nio.ByteBuffer.remaining, org.lwjgl.opengl.NVPathRendering.pathNameTypeToBytes, org.lwjgl.system.Checks.check, org.lwjgl.opengl.NVPathRendering.transformTypeToElements
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glCoverStrokePathInstancedNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glStencilThenCoverFillPathInstancedNV(int arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, int arg5, int arg6, float[] arg7) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, java.nio.ByteBuffer.remaining, org.lwjgl.opengl.NVPathRendering.pathNameTypeToBytes, org.lwjgl.system.Checks.check, org.lwjgl.opengl.NVPathRendering.transformTypeToElements
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glStencilThenCoverFillPathInstancedNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glStencilThenCoverStrokePathInstancedNV(int arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, int arg5, int arg6, float[] arg7) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, java.nio.ByteBuffer.remaining, org.lwjgl.opengl.NVPathRendering.pathNameTypeToBytes, org.lwjgl.system.Checks.check, org.lwjgl.opengl.NVPathRendering.transformTypeToElements
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glStencilThenCoverStrokePathInstancedNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramPathFragmentInputGenNV(int arg0, int arg1, int arg2, int arg3, float[] arg4) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.opengl.NVPathRendering.genModeToElements, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramPathFragmentInputGenNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPathParameterivNV(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetPathParameterivNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPathParameterfvNV(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetPathParameterfvNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPathCoordsNV(int arg0, float[] arg1) {
        // Байткод инструкций: 21
        // Числовые константы: 37022
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.opengl.NVPathRendering.glGetPathParameteriNV, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetPathCoordsNV, org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.Checks.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPathDashArrayNV(int arg0, float[] arg1) {
        // Байткод инструкций: 21
        // Числовые константы: 37023
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.opengl.NVPathRendering.glGetPathParameteriNV, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetPathDashArrayNV, org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.Checks.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPathMetricsNV(int arg0, int arg1, java.nio.ByteBuffer arg2, int arg3, int arg4, float[] arg5) {
        // Байткод инструкций: 40
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, java.nio.ByteBuffer.remaining, org.lwjgl.opengl.NVPathRendering.pathNameTypeToBytes, org.lwjgl.system.Checks.check, java.lang.Integer.bitCount
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetPathMetricsNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPathMetricRangeNV(int arg0, int arg1, int arg2, int arg3, float[] arg4) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.bitCount, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetPathMetricRangeNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPathSpacingNV(int arg0, int arg1, java.nio.ByteBuffer arg2, int arg3, float arg4, float arg5, int arg6, float[] arg7) {
        // Байткод инструкций: 42
        // Числовые константы: 37006
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, java.nio.ByteBuffer.remaining, org.lwjgl.opengl.NVPathRendering.pathNameTypeToBytes, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetPathSpacingNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPathColorGenivNV(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetPathColorGenivNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPathColorGenfvNV(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetPathColorGenfvNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPathTexGenivNV(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetPathTexGenivNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPathTexGenfvNV(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetPathTexGenfvNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean glPointAlongPathNV(int arg0, int arg1, int arg2, float arg3, float[] arg4, float[] arg5, float[] arg6, float[] arg7) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.JNI.callPPPPZ
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glPointAlongPathNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void glMatrixLoad3x2fNV(int arg0, float[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMatrixLoad3x2fNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMatrixLoad3x3fNV(int arg0, float[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMatrixLoad3x3fNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMatrixLoadTranspose3x3fNV(int arg0, float[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMatrixLoadTranspose3x3fNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMatrixMult3x2fNV(int arg0, float[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMatrixMult3x2fNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMatrixMult3x3fNV(int arg0, float[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMatrixMult3x3fNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMatrixMultTranspose3x3fNV(int arg0, float[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMatrixMultTranspose3x3fNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetProgramResourcefvNV(int arg0, int arg1, int arg2, int[] arg3, int[] arg4, float[] arg5) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetProgramResourcefvNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int charcodeTypeToBytes(int arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "Unsupported charcode type: 0x%..."
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int pathNameTypeToBytes(int arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "Unsupported path name type: 0x..."
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int transformTypeToElements(int arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "Unsupported transform type: 0x..."
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int colorFormatToComponents(int arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "Unsupported colorFormat specif..."
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int genModeToElements(int arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "Unsupported genMode specified:..."
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
