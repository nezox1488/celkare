package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/CGL.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CGL {

    // ========== ПОЛЯ ==========
    public static final int kCGLPFAAllRenderers = 1;
    public static final int kCGLPFATripleBuffer = 3;
    public static final int kCGLPFADoubleBuffer = 5;
    public static final int kCGLPFAStereo = 6;
    public static final int kCGLPFAColorSize = 8;
    public static final int kCGLPFAAlphaSize = 11;
    public static final int kCGLPFADepthSize = 12;
    public static final int kCGLPFAStencilSize = 13;
    public static final int kCGLPFAMinimumPolicy = 51;
    public static final int kCGLPFAMaximumPolicy = 52;
    public static final int kCGLPFASampleBuffers = 55;
    public static final int kCGLPFASamples = 56;
    public static final int kCGLPFAColorFloat = 58;
    public static final int kCGLPFAMultisample = 59;
    public static final int kCGLPFASupersample = 60;
    public static final int kCGLPFASampleAlpha = 61;
    public static final int kCGLPFARendererID = 70;
    public static final int kCGLPFASingleRenderer = 71;
    public static final int kCGLPFANoRecovery = 72;
    public static final int kCGLPFAAccelerated = 73;
    public static final int kCGLPFAClosestPolicy = 74;
    public static final int kCGLPFABackingStore = 76;
    public static final int kCGLPFABackingVolatile = 77;
    public static final int kCGLPFADisplayMask = 84;
    public static final int kCGLPFAAllowOfflineRenderers = 96;
    public static final int kCGLPFAAcceleratedCompute = 97;
    public static final int kCGLPFAOpenGLProfile = 99;
    public static final int kCGLPFASupportsAutomaticGraphicsSwitching = 101;
    public static final int kCGLPFAVirtualScreenCount = 128;
    public static final int kCGLPFAAuxBuffers = 7;
    public static final int kCGLPFAAccumSize = 14;
    public static final int kCGLPFAOffScreen = 53;
    public static final int kCGLPFAAuxDepthStencil = 57;
    public static final int kCGLPFAWindow = 80;
    public static final int kCGLPFACompliant = 83;
    public static final int kCGLPFAPBuffer = 90;
    public static final int kCGLPFARemotePBuffer = 91;
    public static final int kCGLPFARobust = 75;
    public static final int kCGLPFAMPSafe = 78;
    public static final int kCGLPFAMultiScreen = 81;
    public static final int kCGLPFAFullScreen = 54;
    public static final int kCGLRPOffScreen = 53;
    public static final int kCGLRPRendererID = 70;
    public static final int kCGLRPAccelerated = 73;
    public static final int kCGLRPBackingStore = 76;
    public static final int kCGLRPWindow = 80;
    public static final int kCGLRPCompliant = 83;
    public static final int kCGLRPDisplayMask = 84;
    public static final int kCGLRPBufferModes = 100;
    public static final int kCGLRPColorModes = 103;
    public static final int kCGLRPAccumModes = 104;
    public static final int kCGLRPDepthModes = 105;
    public static final int kCGLRPStencilModes = 106;
    public static final int kCGLRPMaxAuxBuffers = 107;
    public static final int kCGLRPMaxSampleBuffers = 108;
    public static final int kCGLRPMaxSamples = 109;
    public static final int kCGLRPSampleModes = 110;
    public static final int kCGLRPSampleAlpha = 111;
    public static final int kCGLRPVideoMemory = 120;
    public static final int kCGLRPTextureMemory = 121;
    public static final int kCGLRPGPUVertProcCapable = 122;
    public static final int kCGLRPGPUFragProcCapable = 123;
    public static final int kCGLRPRendererCount = 128;
    public static final int kCGLRPOnline = 129;
    public static final int kCGLRPAcceleratedCompute = 130;
    public static final int kCGLRPVideoMemoryMegabytes = 131;
    public static final int kCGLRPTextureMemoryMegabytes = 132;
    public static final int kCGLRPRobust = 75;
    public static final int kCGLRPMPSafe = 78;
    public static final int kCGLRPMultiScreen = 81;
    public static final int kCGLRPFullScreen = 54;
    public static final int kCGLCESwapRectangle = 201;
    public static final int kCGLCESwapLimit = 203;
    public static final int kCGLCERasterization = 221;
    public static final int kCGLCEStateValidation = 301;
    public static final int kCGLCESurfaceBackingSize = 305;
    public static final int kCGLCEDisplayListOptimization = 307;
    public static final int kCGLCEMPEngine = 313;
    public static final int kCGLCPSwapRectangle = 200;
    public static final int kCGLCPSwapInterval = 222;
    public static final int kCGLCPDispatchTableSize = 224;
    public static final int kCGLCPClientStorage = 226;
    public static final int kCGLCPSurfaceTexture = 228;
    public static final int kCGLCPSurfaceOrder = 235;
    public static final int kCGLCPSurfaceOpacity = 236;
    public static final int kCGLCPSurfaceBackingSize = 304;
    public static final int kCGLCPSurfaceSurfaceVolatile = 306;
    public static final int kCGLCPReclaimResources = 308;
    public static final int kCGLCPCurrentRendererID = 309;
    public static final int kCGLCPGPUVertexProcessing = 310;
    public static final int kCGLCPGPUFragmentProcessing = 311;
    public static final int kCGLCPHasDrawable = 314;
    public static final int kCGLCPMPSwapsInFlight = 315;
    public static final int kCGLGOFormatCacheSize = 501;
    public static final int kCGLGOClearFormatCache = 502;
    public static final int kCGLGORetainRenderers = 503;
    public static final int kCGLGOResetLibrary = 504;
    public static final int kCGLGOUseErrorHandler = 505;
    public static final int kCGLGOUseBuildCache = 506;
    public static final int kCGLOGLPVersion_Legacy = 4096;
    public static final int kCGLOGLPVersion_3_2_Core = 12800;
    public static final int kCGLNoError = 0;
    public static final int kCGLBadAttribute = 10000;
    public static final int kCGLBadProperty = 10001;
    public static final int kCGLBadPixelFormat = 10002;
    public static final int kCGLBadRendererInfo = 10003;
    public static final int kCGLBadContext = 10004;
    public static final int kCGLBadDrawable = 10005;
    public static final int kCGLBadDisplay = 10006;
    public static final int kCGLBadState = 10007;
    public static final int kCGLBadValue = 10008;
    public static final int kCGLBadMatch = 10009;
    public static final int kCGLBadEnumeration = 10010;
    public static final int kCGLBadOffScreen = 10011;
    public static final int kCGLBadFullScreen = 10012;
    public static final int kCGLBadWindow = 10013;
    public static final int kCGLBadAddress = 10014;
    public static final int kCGLBadCodeModule = 10015;
    public static final int kCGLBadAlloc = 10016;
    public static final int kCGLBadConnection = 10017;
    public static final int kCGLMonoscopicBit = 1;
    public static final int kCGLStereoscopicBit = 2;
    public static final int kCGLSingleBufferBit = 4;
    public static final int kCGLDoubleBufferBit = 8;
    public static final int kCGLTripleBufferBit = 16;
    public static final int kCGL0Bit = 1;
    public static final int kCGL1Bit = 2;
    public static final int kCGL2Bit = 4;
    public static final int kCGL3Bit = 8;
    public static final int kCGL4Bit = 16;
    public static final int kCGL5Bit = 32;
    public static final int kCGL6Bit = 64;
    public static final int kCGL8Bit = 128;
    public static final int kCGL10Bit = 256;
    public static final int kCGL12Bit = 512;
    public static final int kCGL16Bit = 1024;
    public static final int kCGL24Bit = 2048;
    public static final int kCGL32Bit = 4096;
    public static final int kCGL48Bit = 8192;
    public static final int kCGL64Bit = 16384;
    public static final int kCGL96Bit = 32768;
    public static final int kCGL128Bit = 65536;
    public static final int kCGLRGB444Bit = 64;
    public static final int kCGLARGB4444Bit = 128;
    public static final int kCGLRGB444A8Bit = 256;
    public static final int kCGLRGB555Bit = 512;
    public static final int kCGLARGB1555Bit = 1024;
    public static final int kCGLRGB555A8Bit = 2048;
    public static final int kCGLRGB565Bit = 4096;
    public static final int kCGLRGB565A8Bit = 8192;
    public static final int kCGLRGB888Bit = 16384;
    public static final int kCGLARGB8888Bit = 32768;
    public static final int kCGLRGB888A8Bit = 65536;
    public static final int kCGLRGB101010Bit = 131072;
    public static final int kCGLARGB2101010Bit = 262144;
    public static final int kCGLRGB101010_A8Bit = 524288;
    public static final int kCGLRGB121212Bit = 1048576;
    public static final int kCGLARGB12121212Bit = 2097152;
    public static final int kCGLRGB161616Bit = 4194304;
    public static final int kCGLRGBA16161616Bit = 8388608;
    public static final int kCGLRGBFloat64Bit = 16777216;
    public static final int kCGLRGBAFloat64Bit = 33554432;
    public static final int kCGLRGBFloat128Bit = 67108864;
    public static final int kCGLRGBAFloat128Bit = 134217728;
    public static final int kCGLRGBFloat256Bit = 268435456;
    public static final int kCGLRGBAFloat256Bit = 536870912;
    public static final int kCGLSupersampleBit = 1;
    public static final int kCGLMultisampleBit = 2;

    // ========== МЕТОДЫ ==========

    protected CGL() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long CGLGetCurrentContext() {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.JNI.callP
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.GetCurrentContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int CGLSetCurrentContext(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.SetCurrentContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long CGLGetShareGroup(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPP
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.GetShareGroup, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int nCGLChoosePixelFormat(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.JNI.callPPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.ChoosePixelFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLChoosePixelFormat(java.nio.IntBuffer arg0, org.lwjgl.PointerBuffer arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.Checks.checkNT, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.CGL.nCGLChoosePixelFormat
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLDestroyPixelFormat(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.DestroyPixelFormat, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nCGLDescribePixelFormat(long arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.DescribePixelFormat, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLDescribePixelFormat(long arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.CGL.nCGLDescribePixelFormat
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void CGLReleasePixelFormat(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.ReleasePixelFormat, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long CGLRetainPixelFormat(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPP
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.RetainPixelFormat, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int CGLGetPixelFormatRetainCount(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.GetPixelFormatRetainCount, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nCGLQueryRendererInfo(int arg0, long arg1, long arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.QueryRendererInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLQueryRendererInfo(int arg0, org.lwjgl.PointerBuffer arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.CGL.nCGLQueryRendererInfo
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLDestroyRendererInfo(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.DestroyRendererInfo, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nCGLDescribeRenderer(long arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.DescribeRenderer, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLDescribeRenderer(long arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.CGL.nCGLDescribeRenderer
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nCGLCreateContext(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.CreateContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLCreateContext(long arg0, long arg1, org.lwjgl.PointerBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.CGL.nCGLCreateContext
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLDestroyContext(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.DestroyContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLCopyContext(long arg0, long arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.CopyContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long CGLRetainContext(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPP
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.RetainContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void CGLReleaseContext(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.ReleaseContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int CGLGetContextRetainCount(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.GetContextRetainCount, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long CGLGetPixelFormat(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPP
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.GetPixelFormat, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int nCGLCreatePBuffer(int arg0, int arg1, int arg2, int arg3, int arg4, long arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.CreatePBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLCreatePBuffer(int arg0, int arg1, int arg2, int arg3, int arg4, org.lwjgl.PointerBuffer arg5) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.CGL.nCGLCreatePBuffer
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLDestroyPBuffer(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.DestroyPBuffer, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nCGLDescribePBuffer(long arg0, long arg1, long arg2, long arg3, long arg4, long arg5) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPPPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.DescribePBuffer, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLDescribePBuffer(long arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4, java.nio.IntBuffer arg5) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.CGL.nCGLDescribePBuffer
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLTexImagePBuffer(long arg0, long arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.TexImagePBuffer, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long CGLRetainPBuffer(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPP
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.RetainPBuffer, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void CGLReleasePBuffer(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.ReleasePBuffer, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int CGLGetPBufferRetainCount(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.GetPBufferRetainCount, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nCGLSetOffScreen(long arg0, int arg1, int arg2, int arg3, long arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.SetOffScreen, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLSetOffScreen(long arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.CGL.nCGLSetOffScreen
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nCGLGetOffScreen(long arg0, long arg1, long arg2, long arg3, long arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.GetOffScreen, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLGetOffScreen(long arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, org.lwjgl.PointerBuffer arg4) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.CGL.nCGLGetOffScreen
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLSetFullScreen(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.SetFullScreen, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLSetFullScreenOnDisplay(long arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.SetFullScreenOnDisplay, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLSetPBuffer(long arg0, long arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.SetPBuffer, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nCGLGetPBuffer(long arg0, long arg1, long arg2, long arg3, long arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.GetPBuffer, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLGetPBuffer(long arg0, org.lwjgl.PointerBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.CGL.nCGLGetPBuffer
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLClearDrawable(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.ClearDrawable, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLFlushDrawable(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.FlushDrawable, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLEnable(long arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.Enable, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLDisable(long arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.Disable, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nCGLIsEnabled(long arg0, int arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.IsEnabled, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLIsEnabled(long arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.CGL.nCGLIsEnabled
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nCGLSetParameter(long arg0, int arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.SetParameter, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLSetParameter(long arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.CGL.nCGLSetParameter
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLSetParameter(long arg0, int arg1, int arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.CGL.nCGLSetParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nCGLGetParameter(long arg0, int arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.GetParameter, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLGetParameter(long arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.CGL.nCGLGetParameter
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLSetVirtualScreen(long arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.SetVirtualScreen, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nCGLGetVirtualScreen(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.GetVirtualScreen, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLGetVirtualScreen(long arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.CGL.nCGLGetVirtualScreen
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLUpdateContext(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.UpdateContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nCGLSetGlobalOption(int arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.SetGlobalOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLSetGlobalOption(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.CGL.nCGLSetGlobalOption
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLSetGlobalOption(int arg0, int arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.CGL.nCGLSetGlobalOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nCGLGetGlobalOption(int arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.GetGlobalOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLGetGlobalOption(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.CGL.nCGLGetGlobalOption
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLLockContext(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.LockContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLUnlockContext(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.UnlockContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nCGLGetVersion(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.GetVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void CGLGetVersion(java.nio.IntBuffer arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.CGL.nCGLGetVersion
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long nCGLErrorString(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.callP
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.ErrorString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String CGLErrorString(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.CGL.nCGLErrorString, org.lwjgl.system.MemoryUtil.memASCIISafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int CGLChoosePixelFormat(int[] arg0, org.lwjgl.PointerBuffer arg1, int[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.system.Checks.checkNT, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.JNI.callPPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.ChoosePixelFormat, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLDescribePixelFormat(long arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.DescribePixelFormat, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLQueryRendererInfo(int arg0, org.lwjgl.PointerBuffer arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.QueryRendererInfo, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLDescribeRenderer(long arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.DescribeRenderer, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLDescribePBuffer(long arg0, int[] arg1, int[] arg2, int[] arg3, int[] arg4, int[] arg5) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPPPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.DescribePBuffer, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLGetOffScreen(long arg0, int[] arg1, int[] arg2, int[] arg3, org.lwjgl.PointerBuffer arg4) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.JNI.callPPPPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.GetOffScreen, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLGetPBuffer(long arg0, org.lwjgl.PointerBuffer arg1, int[] arg2, int[] arg3, int[] arg4) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.JNI.callPPPPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.GetPBuffer, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLIsEnabled(long arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.IsEnabled, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLSetParameter(long arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.SetParameter, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLGetParameter(long arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.GetParameter, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLGetVirtualScreen(long arg0, int[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.GetVirtualScreen, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLSetGlobalOption(int arg0, int[] arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.SetGlobalOption, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int CGLGetGlobalOption(int arg0, int[] arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.GetGlobalOption, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void CGLGetVersion(int[] arg0, int[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.CGL$Functions.GetVersion, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
