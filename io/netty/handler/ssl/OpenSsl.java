package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/OpenSsl.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class OpenSsl {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.lang.Throwable UNAVAILABILITY_CAUSE;
    static final java.util.List DEFAULT_CIPHERS;
    static final java.util.Set AVAILABLE_CIPHER_SUITES;
    private static final java.util.Set AVAILABLE_OPENSSL_CIPHER_SUITES;
    private static final java.util.Set AVAILABLE_JAVA_CIPHER_SUITES;
    private static final boolean SUPPORTS_KEYMANAGER_FACTORY;
    private static final boolean SUPPORTS_HOSTNAME_VALIDATION;
    private static final boolean USE_KEYMANAGER_FACTORY;
    private static final boolean SUPPORTS_OCSP;
    static final java.util.Set SUPPORTED_PROTOCOLS_SET;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private static boolean doesSupportOcsp() {
        // Байткод инструкций: 54
        // Числовые константы: 268443648, -1, -1, -1, -1
        // Вызовы методов: io.netty.handler.ssl.OpenSsl.version, io.netty.internal.tcnative.SSLContext.make, io.netty.internal.tcnative.SSLContext.enableOcsp, io.netty.internal.tcnative.SSLContext.free и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean doesSupportProtocol(int arg0) {
        // Байткод инструкций: 48
        // Числовые константы: -1, -1, -1, -1
        // Вызовы методов: io.netty.internal.tcnative.SSLContext.make, io.netty.internal.tcnative.SSLContext.free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isAvailable() {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.handler.ssl.OpenSsl.UNAVAILABILITY_CAUSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isAlpnSupported() {
        // Байткод инструкций: 11
        // Числовые константы: 268443648
        // Вызовы методов: io.netty.handler.ssl.OpenSsl.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isOcspSupported() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.OpenSsl.SUPPORTS_OCSP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int version() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.OpenSsl.isAvailable, io.netty.internal.tcnative.SSL.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String versionString() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.OpenSsl.isAvailable, io.netty.internal.tcnative.SSL.versionString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void ensureAvailability() {
        // Байткод инструкций: 12
        // Строковые константы: "failed to load the required na..."
        // Вызовы методов: java.lang.UnsatisfiedLinkError.<init>, java.lang.UnsatisfiedLinkError.initCause
        // Доступ к полям: io.netty.handler.ssl.OpenSsl.UNAVAILABILITY_CAUSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Throwable unavailabilityCause() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.OpenSsl.UNAVAILABILITY_CAUSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set availableCipherSuites() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.ssl.OpenSsl.availableOpenSslCipherSuites
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set availableOpenSslCipherSuites() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.OpenSsl.AVAILABLE_OPENSSL_CIPHER_SUITES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set availableJavaCipherSuites() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.OpenSsl.AVAILABLE_JAVA_CIPHER_SUITES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isCipherSuiteAvailable(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.ssl.CipherSuiteConverter.toOpenSsl, java.util.Set.contains
        // Доступ к полям: io.netty.handler.ssl.OpenSsl.AVAILABLE_OPENSSL_CIPHER_SUITES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean supportsKeyManagerFactory() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.OpenSsl.SUPPORTS_KEYMANAGER_FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean supportsHostnameValidation() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.OpenSsl.SUPPORTS_HOSTNAME_VALIDATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean useKeyManagerFactory() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.OpenSsl.USE_KEYMANAGER_FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static long memoryAddress(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.buffer.ByteBuf.isDirect, java.lang.AssertionError.<init>, io.netty.buffer.ByteBuf.hasMemoryAddress, io.netty.buffer.ByteBuf.memoryAddress, io.netty.buffer.ByteBuf.nioBuffer
        // Доступ к полям: io.netty.handler.ssl.OpenSsl.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private OpenSsl() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void loadTcNative() throws java.lang.Exception {
        // Байткод инструкций: 79
        // Строковые константы: "netty_tcnative", "_", "linux" и еще 3
        // Вызовы методов: io.netty.util.internal.PlatformDependent.normalizedOs, io.netty.util.internal.PlatformDependent.normalizedArch, java.util.LinkedHashSet.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean initializeTcNative() throws java.lang.Exception {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.internal.tcnative.Library.initialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void releaseIfNeeded(io.netty.util.ReferenceCounted arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.ReferenceCounted.refCnt, io.netty.util.ReferenceCountUtil.safeRelease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
