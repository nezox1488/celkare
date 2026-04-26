package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/APIUtil.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class APIUtil {

    // ========== ПОЛЯ ==========
    public static final java.io.PrintStream DEBUG_STREAM;

    // ========== МЕТОДЫ ==========

    private static java.io.PrintStream getDebugStream() {
        // Байткод инструкций: 51
        // Вызовы методов: org.lwjgl.system.Configuration.get, java.lang.Class.forName, java.lang.Class.getConstructor, java.lang.reflect.Constructor.newInstance, java.util.function.Supplier.get и другие...
        // Доступ к полям: java.lang.System.err, org.lwjgl.system.Configuration.DEBUG_STREAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private APIUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void apiLog(java.lang.CharSequence arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "[LWJGL] "
        // Вызовы методов: java.io.PrintStream.print, java.io.PrintStream.println
        // Доступ к полям: org.lwjgl.system.Checks.DEBUG, org.lwjgl.system.APIUtil.DEBUG_STREAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Optional apiGetManifestValue(java.lang.String arg0) {
        // Байткод инструкций: 83
        // Строковые константы: "org/lwjgl/system/APIUtil.class", "jar:", "META-INF/MANIFEST.MF"
        // Вызовы методов: java.lang.Class.getClassLoader, java.lang.ClassLoader.getResource, java.net.URL.toString, java.lang.String.startsWith, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.lwjgl.system.APIUtil.DEBUG_STREAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String apiFindLibrary(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 58
        // Числовые константы: 2147483647
        // Вызовы методов: org.lwjgl.system.Platform.get, org.lwjgl.system.Platform.mapLibraryName, java.nio.file.Paths.get, java.nio.file.Path.toAbsolutePath, java.nio.file.Files.find и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.SharedLibrary apiCreateLibrary(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Platform.get, org.lwjgl.system.Platform.ordinal, org.lwjgl.system.windows.WindowsLibrary.<init>, org.lwjgl.system.linux.LinuxLibrary.<init>, org.lwjgl.system.macosx.MacOSXLibrary.create
        // Доступ к полям: org.lwjgl.system.APIUtil$1.$SwitchMap$org$lwjgl$system$Platform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long apiGetFunctionAddress(org.lwjgl.system.FunctionProvider arg0, java.lang.String arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.FunctionProvider.getFunctionAddress, org.lwjgl.system.APIUtil.requiredFunctionMissing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void requiredFunctionMissing(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "A required function is missing..."
        // Вызовы методов: java.lang.Boolean.valueOf, org.lwjgl.system.Configuration.get, java.lang.Boolean.booleanValue, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: org.lwjgl.system.Configuration.DISABLE_FUNCTION_CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.nio.ByteBuffer apiGetMappedBuffer(java.nio.ByteBuffer arg0, long arg1, int arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.capacity, org.lwjgl.system.MemoryUtil.wrap, java.nio.ByteBuffer.order
        // Доступ к полям: org.lwjgl.system.MemoryUtil.BUFFER_BYTE, org.lwjgl.system.MemoryUtil.NATIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long apiGetBytes(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Числовые константы: 4294967295
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long apiCheckAllocation(int arg0, long arg1, long arg2) {
        // Байткод инструкций: 26
        // Строковые константы: "Invalid number of elements", "The request allocation is too ..."
        // Числовые константы: -9223372036854775808, -9223372036854775808
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.lwjgl.system.Checks.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.system.APIUtil$APIVersion apiParseVersion(org.lwjgl.system.Configuration arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Configuration.get, org.lwjgl.system.APIUtil.apiParseVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.APIUtil$APIVersion apiParseVersion(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.APIUtil.apiParseVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.APIUtil$APIVersion apiParseVersion(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 57
        // Строковые константы: "([0-9]+)[.]([0-9]+)([.]\S+)?\s...", "(?:", "\s+)?" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.regex.Pattern.compile, java.util.regex.Pattern.matcher и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String apiUnknownToken(int arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "Unknown"
        // Вызовы методов: org.lwjgl.system.APIUtil.apiUnknownToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String apiUnknownToken(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "%s [0x%X]"
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.String.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map apiClassTokens(java.util.function.BiPredicate arg0, java.util.Map arg1, java.lang.Class[] arg2) {
        // Байткод инструкций: 111
        // Строковые константы: "|"
        // Вызовы методов: java.util.HashMap.<init>, java.lang.Class.getDeclaredFields, java.lang.reflect.Field.getModifiers, java.lang.reflect.Field.getType, java.lang.reflect.Field.getInt и другие...
        // Доступ к полям: java.lang.Integer.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long apiArray(org.lwjgl.system.MemoryStack arg0, long[] arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: org.lwjgl.system.MemoryStack.nmalloc, org.lwjgl.system.MemoryUtil.memPointerBuffer, org.lwjgl.PointerBuffer.put
        // Доступ к полям: org.lwjgl.system.Pointer.POINTER_SIZE, org.lwjgl.system.Pointer.POINTER_SHIFT, org.lwjgl.PointerBuffer.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long apiArray(org.lwjgl.system.MemoryStack arg0, java.nio.ByteBuffer[] arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: org.lwjgl.system.MemoryStack.nmalloc, org.lwjgl.system.MemoryUtil.memPointerBuffer, org.lwjgl.PointerBuffer.put
        // Доступ к полям: org.lwjgl.system.Pointer.POINTER_SIZE, org.lwjgl.system.Pointer.POINTER_SHIFT, org.lwjgl.PointerBuffer.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long apiArrayp(org.lwjgl.system.MemoryStack arg0, java.nio.ByteBuffer[] arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: org.lwjgl.system.APIUtil.apiArray, org.lwjgl.system.MemoryStack.mallocPointer, java.nio.ByteBuffer.remaining, org.lwjgl.PointerBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long apiArray(org.lwjgl.system.MemoryStack arg0, org.lwjgl.system.APIUtil$Encoder arg1, java.lang.CharSequence[] arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.mallocPointer, org.lwjgl.system.APIUtil$Encoder.encode, org.lwjgl.PointerBuffer.put
        // Доступ к полям: org.lwjgl.PointerBuffer.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long apiArrayi(org.lwjgl.system.MemoryStack arg0, org.lwjgl.system.APIUtil$Encoder arg1, java.lang.CharSequence[] arg2) {
        // Байткод инструкций: 45
        // Вызовы методов: org.lwjgl.system.MemoryStack.mallocPointer, org.lwjgl.system.MemoryStack.mallocInt, org.lwjgl.system.APIUtil$Encoder.encode, org.lwjgl.PointerBuffer.put, java.nio.ByteBuffer.capacity
        // Доступ к полям: org.lwjgl.PointerBuffer.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long apiArrayp(org.lwjgl.system.MemoryStack arg0, org.lwjgl.system.APIUtil$Encoder arg1, java.lang.CharSequence[] arg2) {
        // Байткод инструкций: 46
        // Вызовы методов: org.lwjgl.system.MemoryStack.mallocPointer, org.lwjgl.system.APIUtil$Encoder.encode, org.lwjgl.PointerBuffer.put, java.nio.ByteBuffer.capacity
        // Доступ к полям: org.lwjgl.PointerBuffer.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void apiArrayFree(long arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memGetAddress, org.lwjgl.system.MemoryUtil.nmemFree
        // Доступ к полям: org.lwjgl.system.Pointer.POINTER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean lambda$apiFindLibrary$0(java.lang.String arg0, java.nio.file.Path arg1, java.nio.file.attribute.BasicFileAttributes arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.file.attribute.BasicFileAttributes.isRegularFile, java.nio.file.Path.getFileName, java.nio.file.Path.toString, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void $closeResource(java.lang.Throwable arg0, java.lang.AutoCloseable arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.AutoCloseable.close, java.lang.Throwable.addSuppressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
