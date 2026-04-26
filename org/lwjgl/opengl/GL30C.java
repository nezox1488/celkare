package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GL30C.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GL30C extends org.lwjgl.opengl.GL21C {

    // ========== ПОЛЯ ==========
    public static final int GL_MAJOR_VERSION = 33307;
    public static final int GL_MINOR_VERSION = 33308;
    public static final int GL_NUM_EXTENSIONS = 33309;
    public static final int GL_CONTEXT_FLAGS = 33310;
    public static final int GL_CONTEXT_FLAG_FORWARD_COMPATIBLE_BIT = 1;
    public static final int GL_COMPARE_REF_TO_TEXTURE = 34894;
    public static final int GL_CLIP_DISTANCE0 = 12288;
    public static final int GL_CLIP_DISTANCE1 = 12289;
    public static final int GL_CLIP_DISTANCE2 = 12290;
    public static final int GL_CLIP_DISTANCE3 = 12291;
    public static final int GL_CLIP_DISTANCE4 = 12292;
    public static final int GL_CLIP_DISTANCE5 = 12293;
    public static final int GL_CLIP_DISTANCE6 = 12294;
    public static final int GL_CLIP_DISTANCE7 = 12295;
    public static final int GL_MAX_CLIP_DISTANCES = 3378;
    public static final int GL_MAX_VARYING_COMPONENTS = 35659;
    public static final int GL_VERTEX_ATTRIB_ARRAY_INTEGER = 35069;
    public static final int GL_SAMPLER_1D_ARRAY = 36288;
    public static final int GL_SAMPLER_2D_ARRAY = 36289;
    public static final int GL_SAMPLER_1D_ARRAY_SHADOW = 36291;
    public static final int GL_SAMPLER_2D_ARRAY_SHADOW = 36292;
    public static final int GL_SAMPLER_CUBE_SHADOW = 36293;
    public static final int GL_UNSIGNED_INT_VEC2 = 36294;
    public static final int GL_UNSIGNED_INT_VEC3 = 36295;
    public static final int GL_UNSIGNED_INT_VEC4 = 36296;
    public static final int GL_INT_SAMPLER_1D = 36297;
    public static final int GL_INT_SAMPLER_2D = 36298;
    public static final int GL_INT_SAMPLER_3D = 36299;
    public static final int GL_INT_SAMPLER_CUBE = 36300;
    public static final int GL_INT_SAMPLER_1D_ARRAY = 36302;
    public static final int GL_INT_SAMPLER_2D_ARRAY = 36303;
    public static final int GL_UNSIGNED_INT_SAMPLER_1D = 36305;
    public static final int GL_UNSIGNED_INT_SAMPLER_2D = 36306;
    public static final int GL_UNSIGNED_INT_SAMPLER_3D = 36307;
    public static final int GL_UNSIGNED_INT_SAMPLER_CUBE = 36308;
    public static final int GL_UNSIGNED_INT_SAMPLER_1D_ARRAY = 36310;
    public static final int GL_UNSIGNED_INT_SAMPLER_2D_ARRAY = 36311;
    public static final int GL_MIN_PROGRAM_TEXEL_OFFSET = 35076;
    public static final int GL_MAX_PROGRAM_TEXEL_OFFSET = 35077;
    public static final int GL_QUERY_WAIT = 36371;
    public static final int GL_QUERY_NO_WAIT = 36372;
    public static final int GL_QUERY_BY_REGION_WAIT = 36373;
    public static final int GL_QUERY_BY_REGION_NO_WAIT = 36374;
    public static final int GL_MAP_READ_BIT = 1;
    public static final int GL_MAP_WRITE_BIT = 2;
    public static final int GL_MAP_INVALIDATE_RANGE_BIT = 4;
    public static final int GL_MAP_INVALIDATE_BUFFER_BIT = 8;
    public static final int GL_MAP_FLUSH_EXPLICIT_BIT = 16;
    public static final int GL_MAP_UNSYNCHRONIZED_BIT = 32;
    public static final int GL_BUFFER_ACCESS_FLAGS = 37151;
    public static final int GL_BUFFER_MAP_LENGTH = 37152;
    public static final int GL_BUFFER_MAP_OFFSET = 37153;
    public static final int GL_CLAMP_READ_COLOR = 35100;
    public static final int GL_FIXED_ONLY = 35101;
    public static final int GL_DEPTH_COMPONENT32F = 36012;
    public static final int GL_DEPTH32F_STENCIL8 = 36013;
    public static final int GL_FLOAT_32_UNSIGNED_INT_24_8_REV = 36269;
    public static final int GL_TEXTURE_RED_TYPE = 35856;
    public static final int GL_TEXTURE_GREEN_TYPE = 35857;
    public static final int GL_TEXTURE_BLUE_TYPE = 35858;
    public static final int GL_TEXTURE_ALPHA_TYPE = 35859;
    public static final int GL_TEXTURE_DEPTH_TYPE = 35862;
    public static final int GL_UNSIGNED_NORMALIZED = 35863;
    public static final int GL_RGBA32F = 34836;
    public static final int GL_RGB32F = 34837;
    public static final int GL_RGBA16F = 34842;
    public static final int GL_RGB16F = 34843;
    public static final int GL_R11F_G11F_B10F = 35898;
    public static final int GL_UNSIGNED_INT_10F_11F_11F_REV = 35899;
    public static final int GL_RGB9_E5 = 35901;
    public static final int GL_UNSIGNED_INT_5_9_9_9_REV = 35902;
    public static final int GL_TEXTURE_SHARED_SIZE = 35903;
    public static final int GL_FRAMEBUFFER = 36160;
    public static final int GL_READ_FRAMEBUFFER = 36008;
    public static final int GL_DRAW_FRAMEBUFFER = 36009;
    public static final int GL_RENDERBUFFER = 36161;
    public static final int GL_STENCIL_INDEX1 = 36166;
    public static final int GL_STENCIL_INDEX4 = 36167;
    public static final int GL_STENCIL_INDEX8 = 36168;
    public static final int GL_STENCIL_INDEX16 = 36169;
    public static final int GL_RENDERBUFFER_WIDTH = 36162;
    public static final int GL_RENDERBUFFER_HEIGHT = 36163;
    public static final int GL_RENDERBUFFER_INTERNAL_FORMAT = 36164;
    public static final int GL_RENDERBUFFER_RED_SIZE = 36176;
    public static final int GL_RENDERBUFFER_GREEN_SIZE = 36177;
    public static final int GL_RENDERBUFFER_BLUE_SIZE = 36178;
    public static final int GL_RENDERBUFFER_ALPHA_SIZE = 36179;
    public static final int GL_RENDERBUFFER_DEPTH_SIZE = 36180;
    public static final int GL_RENDERBUFFER_STENCIL_SIZE = 36181;
    public static final int GL_RENDERBUFFER_SAMPLES = 36011;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_OBJECT_TYPE = 36048;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_OBJECT_NAME = 36049;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_TEXTURE_LEVEL = 36050;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_TEXTURE_CUBE_MAP_FACE = 36051;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_TEXTURE_LAYER = 36052;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_COLOR_ENCODING = 33296;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_COMPONENT_TYPE = 33297;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_RED_SIZE = 33298;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_GREEN_SIZE = 33299;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_BLUE_SIZE = 33300;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_ALPHA_SIZE = 33301;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_DEPTH_SIZE = 33302;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_STENCIL_SIZE = 33303;
    public static final int GL_FRAMEBUFFER_DEFAULT = 33304;
    public static final int GL_COLOR_ATTACHMENT0 = 36064;
    public static final int GL_COLOR_ATTACHMENT1 = 36065;
    public static final int GL_COLOR_ATTACHMENT2 = 36066;
    public static final int GL_COLOR_ATTACHMENT3 = 36067;
    public static final int GL_COLOR_ATTACHMENT4 = 36068;
    public static final int GL_COLOR_ATTACHMENT5 = 36069;
    public static final int GL_COLOR_ATTACHMENT6 = 36070;
    public static final int GL_COLOR_ATTACHMENT7 = 36071;
    public static final int GL_COLOR_ATTACHMENT8 = 36072;
    public static final int GL_COLOR_ATTACHMENT9 = 36073;
    public static final int GL_COLOR_ATTACHMENT10 = 36074;
    public static final int GL_COLOR_ATTACHMENT11 = 36075;
    public static final int GL_COLOR_ATTACHMENT12 = 36076;
    public static final int GL_COLOR_ATTACHMENT13 = 36077;
    public static final int GL_COLOR_ATTACHMENT14 = 36078;
    public static final int GL_COLOR_ATTACHMENT15 = 36079;
    public static final int GL_COLOR_ATTACHMENT16 = 36080;
    public static final int GL_COLOR_ATTACHMENT17 = 36081;
    public static final int GL_COLOR_ATTACHMENT18 = 36082;
    public static final int GL_COLOR_ATTACHMENT19 = 36083;
    public static final int GL_COLOR_ATTACHMENT20 = 36084;
    public static final int GL_COLOR_ATTACHMENT21 = 36085;
    public static final int GL_COLOR_ATTACHMENT22 = 36086;
    public static final int GL_COLOR_ATTACHMENT23 = 36087;
    public static final int GL_COLOR_ATTACHMENT24 = 36088;
    public static final int GL_COLOR_ATTACHMENT25 = 36089;
    public static final int GL_COLOR_ATTACHMENT26 = 36090;
    public static final int GL_COLOR_ATTACHMENT27 = 36091;
    public static final int GL_COLOR_ATTACHMENT28 = 36092;
    public static final int GL_COLOR_ATTACHMENT29 = 36093;
    public static final int GL_COLOR_ATTACHMENT30 = 36094;
    public static final int GL_COLOR_ATTACHMENT31 = 36095;
    public static final int GL_DEPTH_ATTACHMENT = 36096;
    public static final int GL_STENCIL_ATTACHMENT = 36128;
    public static final int GL_DEPTH_STENCIL_ATTACHMENT = 33306;
    public static final int GL_MAX_SAMPLES = 36183;
    public static final int GL_FRAMEBUFFER_COMPLETE = 36053;
    public static final int GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT = 36054;
    public static final int GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT = 36055;
    public static final int GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUFFER = 36059;
    public static final int GL_FRAMEBUFFER_INCOMPLETE_READ_BUFFER = 36060;
    public static final int GL_FRAMEBUFFER_UNSUPPORTED = 36061;
    public static final int GL_FRAMEBUFFER_INCOMPLETE_MULTISAMPLE = 36182;
    public static final int GL_FRAMEBUFFER_UNDEFINED = 33305;
    public static final int GL_FRAMEBUFFER_BINDING = 36006;
    public static final int GL_DRAW_FRAMEBUFFER_BINDING = 36006;
    public static final int GL_READ_FRAMEBUFFER_BINDING = 36010;
    public static final int GL_RENDERBUFFER_BINDING = 36007;
    public static final int GL_MAX_COLOR_ATTACHMENTS = 36063;
    public static final int GL_MAX_RENDERBUFFER_SIZE = 34024;
    public static final int GL_INVALID_FRAMEBUFFER_OPERATION = 1286;
    public static final int GL_DEPTH_STENCIL = 34041;
    public static final int GL_UNSIGNED_INT_24_8 = 34042;
    public static final int GL_DEPTH24_STENCIL8 = 35056;
    public static final int GL_TEXTURE_STENCIL_SIZE = 35057;
    public static final int GL_HALF_FLOAT = 5131;
    public static final int GL_RGBA32UI = 36208;
    public static final int GL_RGB32UI = 36209;
    public static final int GL_RGBA16UI = 36214;
    public static final int GL_RGB16UI = 36215;
    public static final int GL_RGBA8UI = 36220;
    public static final int GL_RGB8UI = 36221;
    public static final int GL_RGBA32I = 36226;
    public static final int GL_RGB32I = 36227;
    public static final int GL_RGBA16I = 36232;
    public static final int GL_RGB16I = 36233;
    public static final int GL_RGBA8I = 36238;
    public static final int GL_RGB8I = 36239;
    public static final int GL_RED_INTEGER = 36244;
    public static final int GL_GREEN_INTEGER = 36245;
    public static final int GL_BLUE_INTEGER = 36246;
    public static final int GL_RGB_INTEGER = 36248;
    public static final int GL_RGBA_INTEGER = 36249;
    public static final int GL_BGR_INTEGER = 36250;
    public static final int GL_BGRA_INTEGER = 36251;
    public static final int GL_TEXTURE_1D_ARRAY = 35864;
    public static final int GL_TEXTURE_2D_ARRAY = 35866;
    public static final int GL_PROXY_TEXTURE_2D_ARRAY = 35867;
    public static final int GL_PROXY_TEXTURE_1D_ARRAY = 35865;
    public static final int GL_TEXTURE_BINDING_1D_ARRAY = 35868;
    public static final int GL_TEXTURE_BINDING_2D_ARRAY = 35869;
    public static final int GL_MAX_ARRAY_TEXTURE_LAYERS = 35071;
    public static final int GL_COMPRESSED_RED_RGTC1 = 36283;
    public static final int GL_COMPRESSED_SIGNED_RED_RGTC1 = 36284;
    public static final int GL_COMPRESSED_RG_RGTC2 = 36285;
    public static final int GL_COMPRESSED_SIGNED_RG_RGTC2 = 36286;
    public static final int GL_R8 = 33321;
    public static final int GL_R16 = 33322;
    public static final int GL_RG8 = 33323;
    public static final int GL_RG16 = 33324;
    public static final int GL_R16F = 33325;
    public static final int GL_R32F = 33326;
    public static final int GL_RG16F = 33327;
    public static final int GL_RG32F = 33328;
    public static final int GL_R8I = 33329;
    public static final int GL_R8UI = 33330;
    public static final int GL_R16I = 33331;
    public static final int GL_R16UI = 33332;
    public static final int GL_R32I = 33333;
    public static final int GL_R32UI = 33334;
    public static final int GL_RG8I = 33335;
    public static final int GL_RG8UI = 33336;
    public static final int GL_RG16I = 33337;
    public static final int GL_RG16UI = 33338;
    public static final int GL_RG32I = 33339;
    public static final int GL_RG32UI = 33340;
    public static final int GL_RG = 33319;
    public static final int GL_COMPRESSED_RED = 33317;
    public static final int GL_COMPRESSED_RG = 33318;
    public static final int GL_RG_INTEGER = 33320;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER = 35982;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_START = 35972;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_SIZE = 35973;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_BINDING = 35983;
    public static final int GL_INTERLEAVED_ATTRIBS = 35980;
    public static final int GL_SEPARATE_ATTRIBS = 35981;
    public static final int GL_PRIMITIVES_GENERATED = 35975;
    public static final int GL_TRANSFORM_FEEDBACK_PRIMITIVES_WRITTEN = 35976;
    public static final int GL_RASTERIZER_DISCARD = 35977;
    public static final int GL_MAX_TRANSFORM_FEEDBACK_INTERLEAVED_COMPONENTS = 35978;
    public static final int GL_MAX_TRANSFORM_FEEDBACK_SEPARATE_ATTRIBS = 35979;
    public static final int GL_MAX_TRANSFORM_FEEDBACK_SEPARATE_COMPONENTS = 35968;
    public static final int GL_TRANSFORM_FEEDBACK_VARYINGS = 35971;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_MODE = 35967;
    public static final int GL_TRANSFORM_FEEDBACK_VARYING_MAX_LENGTH = 35958;
    public static final int GL_VERTEX_ARRAY_BINDING = 34229;
    public static final int GL_FRAMEBUFFER_SRGB = 36281;

    // ========== МЕТОДЫ ==========

    protected GL30C() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL21C.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nglGetStringi(int arg0, int arg1);

    public static java.lang.String glGetStringi(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL30C.nglGetStringi, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void nglClearBufferiv(int arg0, int arg1, long arg2);

    public static void glClearBufferiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglClearBufferiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglClearBufferuiv(int arg0, int arg1, long arg2);

    public static void glClearBufferuiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglClearBufferuiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglClearBufferfv(int arg0, int arg1, long arg2);

    public static void glClearBufferfv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglClearBufferfv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glClearBufferfi(int arg0, int arg1, float arg2, int arg3);

    public static native void glVertexAttribI1i(int arg0, int arg1);

    public static native void glVertexAttribI2i(int arg0, int arg1, int arg2);

    public static native void glVertexAttribI3i(int arg0, int arg1, int arg2, int arg3);

    public static native void glVertexAttribI4i(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glVertexAttribI1ui(int arg0, int arg1);

    public static native void glVertexAttribI2ui(int arg0, int arg1, int arg2);

    public static native void glVertexAttribI3ui(int arg0, int arg1, int arg2, int arg3);

    public static native void glVertexAttribI4ui(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void nglVertexAttribI1iv(int arg0, long arg1);

    public static void glVertexAttribI1iv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglVertexAttribI1iv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglVertexAttribI2iv(int arg0, long arg1);

    public static void glVertexAttribI2iv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglVertexAttribI2iv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglVertexAttribI3iv(int arg0, long arg1);

    public static void glVertexAttribI3iv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglVertexAttribI3iv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglVertexAttribI4iv(int arg0, long arg1);

    public static void glVertexAttribI4iv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglVertexAttribI4iv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglVertexAttribI1uiv(int arg0, long arg1);

    public static void glVertexAttribI1uiv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglVertexAttribI1uiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglVertexAttribI2uiv(int arg0, long arg1);

    public static void glVertexAttribI2uiv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglVertexAttribI2uiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglVertexAttribI3uiv(int arg0, long arg1);

    public static void glVertexAttribI3uiv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglVertexAttribI3uiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglVertexAttribI4uiv(int arg0, long arg1);

    public static void glVertexAttribI4uiv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglVertexAttribI4uiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglVertexAttribI4bv(int arg0, long arg1);

    public static void glVertexAttribI4bv(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglVertexAttribI4bv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglVertexAttribI4sv(int arg0, long arg1);

    public static void glVertexAttribI4sv(int arg0, java.nio.ShortBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglVertexAttribI4sv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglVertexAttribI4ubv(int arg0, long arg1);

    public static void glVertexAttribI4ubv(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglVertexAttribI4ubv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglVertexAttribI4usv(int arg0, long arg1);

    public static void glVertexAttribI4usv(int arg0, java.nio.ShortBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglVertexAttribI4usv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglVertexAttribIPointer(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glVertexAttribIPointer(int arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglVertexAttribIPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribIPointer(int arg0, int arg1, int arg2, int arg3, long arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL30C.nglVertexAttribIPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribIPointer(int arg0, int arg1, int arg2, int arg3, java.nio.ShortBuffer arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglVertexAttribIPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribIPointer(int arg0, int arg1, int arg2, int arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglVertexAttribIPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetVertexAttribIiv(int arg0, int arg1, long arg2);

    public static void glGetVertexAttribIiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGetVertexAttribIiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetVertexAttribIi(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGetVertexAttribIiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetVertexAttribIuiv(int arg0, int arg1, long arg2);

    public static void glGetVertexAttribIuiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGetVertexAttribIuiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetVertexAttribIui(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGetVertexAttribIuiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glUniform1ui(int arg0, int arg1);

    public static native void glUniform2ui(int arg0, int arg1, int arg2);

    public static native void glUniform3ui(int arg0, int arg1, int arg2, int arg3);

    public static native void glUniform4ui(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void nglUniform1uiv(int arg0, int arg1, long arg2);

    public static void glUniform1uiv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglUniform1uiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglUniform2uiv(int arg0, int arg1, long arg2);

    public static void glUniform2uiv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglUniform2uiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglUniform3uiv(int arg0, int arg1, long arg2);

    public static void glUniform3uiv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglUniform3uiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglUniform4uiv(int arg0, int arg1, long arg2);

    public static void glUniform4uiv(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglUniform4uiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetUniformuiv(int arg0, int arg1, long arg2);

    public static void glGetUniformuiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGetUniformuiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetUniformui(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGetUniformuiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglBindFragDataLocation(int arg0, int arg1, long arg2);

    public static void glBindFragDataLocation(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglBindFragDataLocation
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBindFragDataLocation(int arg0, int arg1, java.lang.CharSequence arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.opengl.GL30C.nglBindFragDataLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nglGetFragDataLocation(int arg0, long arg1);

    public static int glGetFragDataLocation(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGetFragDataLocation
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glGetFragDataLocation(int arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.opengl.GL30C.nglGetFragDataLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glBeginConditionalRender(int arg0, int arg1);

    public static native void glEndConditionalRender();

    public static native long nglMapBufferRange(int arg0, long arg1, long arg2, int arg3);

    public static java.nio.ByteBuffer glMapBufferRange(int arg0, long arg1, long arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.opengl.GL30C.nglMapBufferRange, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer glMapBufferRange(int arg0, long arg1, long arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.opengl.GL30C.nglMapBufferRange, org.lwjgl.system.APIUtil.apiGetMappedBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void glFlushMappedBufferRange(int arg0, long arg1, long arg2);

    public static native void glClampColor(int arg0, int arg1);

    public static native boolean glIsRenderbuffer(int arg0);

    public static native void glBindRenderbuffer(int arg0, int arg1);

    public static native void nglDeleteRenderbuffers(int arg0, long arg1);

    public static void glDeleteRenderbuffers(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglDeleteRenderbuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDeleteRenderbuffers(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglDeleteRenderbuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGenRenderbuffers(int arg0, long arg1);

    public static void glGenRenderbuffers(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGenRenderbuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGenRenderbuffers() {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGenRenderbuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glRenderbufferStorage(int arg0, int arg1, int arg2, int arg3);

    public static native void glRenderbufferStorageMultisample(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void nglGetRenderbufferParameteriv(int arg0, int arg1, long arg2);

    public static void glGetRenderbufferParameteriv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGetRenderbufferParameteriv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetRenderbufferParameteri(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGetRenderbufferParameteriv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native boolean glIsFramebuffer(int arg0);

    public static native void glBindFramebuffer(int arg0, int arg1);

    public static native void nglDeleteFramebuffers(int arg0, long arg1);

    public static void glDeleteFramebuffers(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglDeleteFramebuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDeleteFramebuffers(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglDeleteFramebuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGenFramebuffers(int arg0, long arg1);

    public static void glGenFramebuffers(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGenFramebuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGenFramebuffers() {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGenFramebuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int glCheckFramebufferStatus(int arg0);

    public static native void glFramebufferTexture1D(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glFramebufferTexture2D(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glFramebufferTexture3D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5);

    public static native void glFramebufferTextureLayer(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glFramebufferRenderbuffer(int arg0, int arg1, int arg2, int arg3);

    public static native void nglGetFramebufferAttachmentParameteriv(int arg0, int arg1, int arg2, long arg3);

    public static void glGetFramebufferAttachmentParameteriv(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGetFramebufferAttachmentParameteriv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetFramebufferAttachmentParameteri(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGetFramebufferAttachmentParameteriv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glBlitFramebuffer(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9);

    public static native void glGenerateMipmap(int arg0);

    public static native void nglTexParameterIiv(int arg0, int arg1, long arg2);

    public static void glTexParameterIiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglTexParameterIiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTexParameterIi(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglTexParameterIiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglTexParameterIuiv(int arg0, int arg1, long arg2);

    public static void glTexParameterIuiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglTexParameterIuiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTexParameterIui(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglTexParameterIuiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetTexParameterIiv(int arg0, int arg1, long arg2);

    public static void glGetTexParameterIiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGetTexParameterIiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetTexParameterIi(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGetTexParameterIiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetTexParameterIuiv(int arg0, int arg1, long arg2);

    public static void glGetTexParameterIuiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGetTexParameterIuiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetTexParameterIui(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGetTexParameterIuiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glColorMaski(int arg0, boolean arg1, boolean arg2, boolean arg3, boolean arg4);

    public static native void nglGetBooleani_v(int arg0, int arg1, long arg2);

    public static void glGetBooleani_v(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGetBooleani_v
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean glGetBooleani(int arg0, int arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.calloc, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGetBooleani_v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglGetIntegeri_v(int arg0, int arg1, long arg2);

    public static void glGetIntegeri_v(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGetIntegeri_v
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetIntegeri(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGetIntegeri_v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glEnablei(int arg0, int arg1);

    public static native void glDisablei(int arg0, int arg1);

    public static native boolean glIsEnabledi(int arg0, int arg1);

    public static native void glBindBufferRange(int arg0, int arg1, int arg2, long arg3, long arg4);

    public static native void glBindBufferBase(int arg0, int arg1, int arg2);

    public static native void glBeginTransformFeedback(int arg0);

    public static native void glEndTransformFeedback();

    public static native void nglTransformFeedbackVaryings(int arg0, int arg1, long arg2, int arg3);

    public static void glTransformFeedbackVaryings(int arg0, org.lwjgl.PointerBuffer arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.PointerBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglTransformFeedbackVaryings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTransformFeedbackVaryings(int arg0, java.lang.CharSequence[] arg1, int arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.APIUtil.apiArray, org.lwjgl.opengl.GL30C.nglTransformFeedbackVaryings, org.lwjgl.system.APIUtil.apiArrayFree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTransformFeedbackVaryings(int arg0, java.lang.CharSequence arg1, int arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.APIUtil.apiArray, org.lwjgl.opengl.GL30C.nglTransformFeedbackVaryings, org.lwjgl.system.APIUtil.apiArrayFree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetTransformFeedbackVarying(int arg0, int arg1, int arg2, long arg3, long arg4, long arg5, long arg6);

    public static void glGetTransformFeedbackVarying(int arg0, int arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.Checks.check, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String glGetTransformFeedbackVarying(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 55
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryStack.malloc и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String glGetTransformFeedbackVarying(int arg0, int arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 9
        // Числовые константы: 35958
        // Вызовы методов: org.lwjgl.opengl.GL20.glGetProgrami, org.lwjgl.opengl.GL30C.glGetTransformFeedbackVarying
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void glBindVertexArray(int arg0);

    public static native void nglDeleteVertexArrays(int arg0, long arg1);

    public static void glDeleteVertexArrays(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglDeleteVertexArrays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDeleteVertexArrays(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglDeleteVertexArrays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGenVertexArrays(int arg0, long arg1);

    public static void glGenVertexArrays(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGenVertexArrays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGenVertexArrays() {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL30C.nglGenVertexArrays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native boolean glIsVertexArray(int arg0);

    public static void glClearBufferiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearBufferiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearBufferuiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearBufferuiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearBufferfv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearBufferfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribI1iv(int arg0, int[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glVertexAttribI1iv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribI2iv(int arg0, int[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glVertexAttribI2iv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribI3iv(int arg0, int[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glVertexAttribI3iv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribI4iv(int arg0, int[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glVertexAttribI4iv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribI1uiv(int arg0, int[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glVertexAttribI1uiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribI2uiv(int arg0, int[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glVertexAttribI2uiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribI3uiv(int arg0, int[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glVertexAttribI3uiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribI4uiv(int arg0, int[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glVertexAttribI4uiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribI4sv(int arg0, short[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glVertexAttribI4sv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexAttribI4usv(int arg0, short[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glVertexAttribI4usv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetVertexAttribIiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetVertexAttribIiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetVertexAttribIuiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetVertexAttribIuiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform1uiv(int arg0, int[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniform1uiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform2uiv(int arg0, int[] arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniform2uiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform3uiv(int arg0, int[] arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniform3uiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniform4uiv(int arg0, int[] arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniform4uiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetUniformuiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetUniformuiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDeleteRenderbuffers(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glDeleteRenderbuffers, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGenRenderbuffers(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGenRenderbuffers, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetRenderbufferParameteriv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetRenderbufferParameteriv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDeleteFramebuffers(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glDeleteFramebuffers, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGenFramebuffers(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGenFramebuffers, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetFramebufferAttachmentParameteriv(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetFramebufferAttachmentParameteriv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTexParameterIiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTexParameterIiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTexParameterIuiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTexParameterIuiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTexParameterIiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTexParameterIiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTexParameterIuiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTexParameterIuiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetIntegeri_v(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetIntegeri_v, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTransformFeedbackVarying(int arg0, int arg1, int[] arg2, int[] arg3, int[] arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTransformFeedbackVarying, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDeleteVertexArrays(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glDeleteVertexArrays, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGenVertexArrays(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGenVertexArrays, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
