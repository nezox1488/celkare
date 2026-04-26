package com.sun.jna;

// Декомпилировано с демаппингом из: com/sun/jna/NativeLibrary.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class NativeLibrary {

    // ========== ПОЛЯ ==========
    private long handle;
    private final java.lang.String libraryName;
    private final java.lang.String libraryPath;
    private final java.util.Map functions;
    final int callFlags;
    private java.lang.String encoding;
    final java.util.Map options;
    private static final java.util.Map libraries;
    private static final java.util.Map searchPaths;
    private static final java.util.List librarySearchPath;
    private static final int DEFAULT_OPEN_OPTIONS = -1;

    // ========== МЕТОДЫ ==========

    private static java.lang.String functionKey(java.lang.String arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 15
        // Строковые константы: "|", "|"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private NativeLibrary(java.lang.String arg0, java.lang.String arg1, long arg2, java.util.Map arg3) {
        // Байткод инструкций: 100
        // Строковые константы: "calling-convention", "string-encoding", "kernel32" и еще 2
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, com.sun.jna.NativeLibrary.getLibraryName, java.util.Map.get, java.lang.Number.intValue и другие...
        // Доступ к полям: com.sun.jna.NativeLibrary.functions, com.sun.jna.NativeLibrary.libraryName, com.sun.jna.NativeLibrary.libraryPath, com.sun.jna.NativeLibrary.handle, com.sun.jna.NativeLibrary.callFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int openFlags(java.util.Map arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "open-flags"
        // Вызовы методов: java.util.Map.get, java.lang.Number.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static com.sun.jna.NativeLibrary loadLibrary(java.lang.String arg0, java.util.Map arg1) {
        // Байткод инструкций: 453
        // Строковые константы: "Looking for library '", "'", "Adding web start path " и еще 22
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.PrintStream.println, java.io.File.<init> и другие...
        // Доступ к полям: com.sun.jna.Native.DEBUG_LOAD, java.lang.System.out, com.sun.jna.NativeLibrary.searchPaths, com.sun.jna.NativeLibrary.librarySearchPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String matchFramework(java.lang.String arg0) {
        // Байткод инструкций: 117
        // Строковые константы: ".framework", ".framework", "user.home" и еще 5
        // Вызовы методов: java.io.File.<init>, java.io.File.isAbsolute, java.lang.String.indexOf, java.io.File.exists, java.io.File.getAbsolutePath и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getLibraryName(java.lang.String arg0) {
        // Байткод инструкций: 47
        // Строковые константы: "---", "---", "---" и еще 1
        // Вызовы методов: com.sun.jna.NativeLibrary.mapSharedLibraryName, java.lang.String.indexOf, java.lang.String.substring, java.lang.String.startsWith, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.sun.jna.NativeLibrary getInstance(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.emptyMap, com.sun.jna.NativeLibrary.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.sun.jna.NativeLibrary getInstance(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 6
        // Строковые константы: "classloader"
        // Вызовы методов: java.util.Collections.singletonMap, com.sun.jna.NativeLibrary.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.sun.jna.NativeLibrary getInstance(java.lang.String arg0, java.util.Map arg1) {
        // Байткод инструкций: 141
        // Строковые константы: "calling-convention", "calling-convention", "<process>"
        // Вызовы методов: java.util.HashMap.<init>, java.util.Map.get, java.lang.Integer.valueOf, java.util.Map.put, com.sun.jna.Platform.isLinux и другие...
        // Доступ к полям: com.sun.jna.Platform.C_LIBRARY_NAME, com.sun.jna.NativeLibrary.libraries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final synchronized com.sun.jna.NativeLibrary getProcess() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.NativeLibrary.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final synchronized com.sun.jna.NativeLibrary getProcess(java.util.Map arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.NativeLibrary.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final void addSearchPath(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.Map.get, java.util.ArrayList.<init>, java.util.Collections.synchronizedList, java.util.Map.put, java.util.List.add
        // Доступ к полям: com.sun.jna.NativeLibrary.searchPaths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.jna.Function getFunction(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.NativeLibrary.getFunction
        // Доступ к полям: com.sun.jna.NativeLibrary.callFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.jna.Function getFunction(java.lang.String arg0, java.lang.reflect.Method arg1) {
        // Байткод инструкций: 60
        // Строковые константы: "function-mapper", "jna.profiler.prefix", "$$YJP$$"
        // Вызовы методов: java.util.Map.get, com.sun.jna.FunctionMapper.getFunctionName, java.lang.System.getProperty, java.lang.String.startsWith, java.lang.String.length и другие...
        // Доступ к полям: com.sun.jna.NativeLibrary.options, com.sun.jna.NativeLibrary.callFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.jna.Function getFunction(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.NativeLibrary.getFunction
        // Доступ к полям: com.sun.jna.NativeLibrary.encoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.jna.Function getFunction(java.lang.String arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 54
        // Строковые константы: "Function name may not be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, com.sun.jna.NativeLibrary.functionKey, java.util.Map.get, com.sun.jna.Function.<init>, java.util.Map.put и другие...
        // Доступ к полям: com.sun.jna.NativeLibrary.functions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getOptions() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.NativeLibrary.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.jna.Pointer getGlobalVariableAddress(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "Error looking up '", "': "
        // Вызовы методов: com.sun.jna.NativeLibrary.getSymbolAddress, com.sun.jna.Pointer.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.UnsatisfiedLinkError.getMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    long getSymbolAddress(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Library has been unloaded"
        // Вызовы методов: java.lang.UnsatisfiedLinkError.<init>, com.sun.jna.Native.findSymbol
        // Доступ к полям: com.sun.jna.NativeLibrary.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "Native Library <", "@", ">"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.sun.jna.NativeLibrary.libraryPath, com.sun.jna.NativeLibrary.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.NativeLibrary.libraryName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File getFile() {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.File.<init>
        // Доступ к полям: com.sun.jna.NativeLibrary.libraryPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void finalize() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.NativeLibrary.dispose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void disposeAll() {
        // Байткод инструкций: 46
        // Вызовы методов: java.util.Map.values, java.util.LinkedHashSet.<init>, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.sun.jna.NativeLibrary.libraries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 96
        // Вызовы методов: java.util.HashSet.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.sun.jna.NativeLibrary.libraries, com.sun.jna.NativeLibrary.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.List initPaths(java.lang.String arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "", "", ""
        // Вызовы методов: java.lang.System.getProperty, java.lang.String.equals, java.util.Collections.emptyList, java.util.StringTokenizer.<init>, java.util.ArrayList.<init>
        // Доступ к полям: java.io.File.pathSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String findLibraryPath(java.lang.String arg0, java.util.List arg1) {
        // Байткод инструкций: 71
        // Строковые константы: ".dylib", ".dylib", ".jnilib"
        // Вызовы методов: java.io.File.<init>, java.io.File.isAbsolute, com.sun.jna.NativeLibrary.mapSharedLibraryName, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String mapSharedLibraryName(java.lang.String arg0) {
        // Байткод инструкций: 85
        // Строковые константы: "lib", ".dylib", ".jnilib" и еще 7
        // Вызовы методов: com.sun.jna.Platform.isMac, java.lang.String.startsWith, java.lang.String.endsWith, java.lang.System.mapLibraryName, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isVersionedName(java.lang.String arg0) {
        // Байткод инструкций: 47
        // Строковые константы: "lib", ".so."
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.lastIndexOf, java.lang.String.length, java.lang.String.charAt, java.lang.Character.isDigit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.String matchLibrary(java.lang.String arg0, java.util.List arg1) {
        // Байткод инструкций: 100
        // Строковые константы: ".so."
        // Числовые константы: -1.0
        // Вызовы методов: java.io.File.<init>, java.io.File.isAbsolute, java.io.File.getParent, java.util.Arrays.asList, com.sun.jna.NativeLibrary$2.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static double parseVersion(java.lang.String arg0) {
        // Байткод инструкций: 59
        // Строковые константы: ".", "."
        // Числовые константы: 100.0
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.substring, java.lang.Integer.parseInt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static java.lang.String getMultiArchPath() {
        // Байткод инструкций: 59
        // Строковые константы: "-kfreebsd", "", "-linux" и еще 7
        // Вызовы методов: com.sun.jna.Platform.iskFreeBSD, com.sun.jna.Platform.isGNU, com.sun.jna.Platform.isIntel, com.sun.jna.Platform.is64Bit, com.sun.jna.Platform.isPPC и другие...
        // Доступ к полям: com.sun.jna.Platform.ARCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.ArrayList getLinuxLdPaths() {
        // Байткод инструкций: 70
        // Строковые константы: "/sbin/ldconfig -p", "", " => "
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.Runtime.getRuntime, java.lang.Runtime.exec, java.lang.Process.getInputStream, java.io.InputStreamReader.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$000(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.NativeLibrary.isVersionedName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
