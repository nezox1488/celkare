package lombok.launch;

// Декомпилировано с демаппингом из: lombok/launch/ShadowClassLoader.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class ShadowClassLoader extends java.lang.ClassLoader {

    // ========== ПОЛЯ ==========
    private static final java.lang.String SELF_NAME = "lombok/launch/ShadowClassLoader.class";
    private static final java.util.concurrent.ConcurrentMap highlanderMap;
    private final java.lang.String SELF_BASE;
    private final java.io.File SELF_BASE_FILE;
    private final int SELF_BASE_LENGTH;
    private final java.util.List override;
    private final java.lang.String sclSuffix;
    private final java.util.List parentExclusion;
    private final java.util.List highlanders;
    private final java.util.Set prependedParentLoaders;
    private final java.util.Map mapJarPathToTracker;
    private static final java.util.Map mapTrackerToJarPath;
    private static final java.util.Map mapTrackerToJarContents;
    private java.util.Map fileRootCache;
    private java.util.Map jarLocCache;

    // ========== МЕТОДЫ ==========

    public void prependParent(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: lombok.launch.ShadowClassLoader.getParent, java.util.Set.add
        // Доступ к полям: lombok.launch.ShadowClassLoader.prependedParentLoaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ShadowClassLoader(java.lang.ClassLoader arg0, java.lang.String arg1, java.lang.String arg2, java.util.List arg3, java.util.List arg4) {
        // Байткод инструкций: 307
        // Строковые константы: ".", "/", "/" и еще 16
        // Вызовы методов: java.lang.ClassLoader.<init>, java.util.ArrayList.<init>, java.util.IdentityHashMap.<init>, java.util.Collections.newSetFromMap, java.util.HashMap.<init> и другие...
        // Доступ к полям: lombok.launch.ShadowClassLoader.override, lombok.launch.ShadowClassLoader.parentExclusion, lombok.launch.ShadowClassLoader.highlanders, lombok.launch.ShadowClassLoader.prependedParentLoaders, lombok.launch.ShadowClassLoader.mapJarPathToTracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.Set getOrMakeJarListing(java.lang.String arg0) {
        // Байткод инструкций: 92
        // Вызовы методов: java.util.Map.get, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.next, java.util.Map$Entry.getValue и другие...
        // Доступ к полям: lombok.launch.ShadowClassLoader.mapTrackerToJarPath, lombok.launch.ShadowClassLoader.mapJarPathToTracker, lombok.launch.ShadowClassLoader.mapTrackerToJarContents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Set getJarMemberSet(java.lang.String arg0) {
        // Байткод инструкций: 86
        // Вызовы методов: java.util.jar.JarFile.<init>, java.util.jar.JarFile.size, java.lang.Integer.highestOneBit, java.util.HashSet.<init>, java.util.jar.JarFile.entries и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.net.URL getResourceFromLocation(java.lang.String arg0, java.lang.String arg1, java.io.File arg2) {
        // Байткод инструкций: 130
        // Строковые константы: "jar:", "!/", "jar:" и еще 1
        // Вызовы методов: java.io.File.isDirectory, java.io.File.<init>, java.io.File.isFile, java.io.File.canRead, java.io.File.toURI и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean partOfShadow(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "java/", "sun/"
        // Вызовы методов: java.lang.String.startsWith, lombok.launch.ShadowClassLoader.inOwnBase, lombok.launch.ShadowClassLoader.isPartOfShadowSuffix
        // Доступ к полям: lombok.launch.ShadowClassLoader.sclSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean inOwnBase(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.String.length, java.lang.String.regionMatches
        // Доступ к полям: lombok.launch.ShadowClassLoader.SELF_BASE_LENGTH, lombok.launch.ShadowClassLoader.SELF_BASE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean sclFileContainsSuffix(java.io.InputStream arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 42
        // Строковые константы: "UTF-8"
        // Вызовы методов: java.io.InputStreamReader.<init>, java.io.BufferedReader.<init>, java.io.BufferedReader.readLine, java.lang.String.trim, java.lang.String.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.String urlDecode(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "\+", "%2B", "UTF-8" и еще 1
        // Вызовы методов: java.lang.String.replaceAll, java.net.URLDecoder.decode, java.lang.InternalError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isPartOfShadowSuffixFileBased(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 89
        // Строковые константы: "::", "/META-INF/ShadowClassLoader"
        // Вызовы методов: java.lang.String.valueOf, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.Map.get и другие...
        // Доступ к полям: lombok.launch.ShadowClassLoader.fileRootCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isPartOfShadowSuffixJarBased(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 130
        // Строковые константы: "::", "file:/", "META-INF/ShadowClassLoader"
        // Вызовы методов: java.lang.String.valueOf, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.Map.get и другие...
        // Доступ к полям: lombok.launch.ShadowClassLoader.jarLocCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isPartOfShadowSuffix(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 82
        // Строковые константы: "file:/", "jar:"
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.substring, lombok.launch.ShadowClassLoader.urlDecode, java.lang.String.length, java.lang.String.endsWith и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Enumeration getResources(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 131
        // Строковые константы: ".class", ".SCL."
        // Вызовы методов: java.lang.String.endsWith, java.lang.String.length, java.lang.String.substring, java.lang.String.valueOf, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: lombok.launch.ShadowClassLoader.sclSuffix, lombok.launch.ShadowClassLoader.override, lombok.launch.ShadowClassLoader.SELF_BASE_FILE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.URL getResource(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: lombok.launch.ShadowClassLoader.getResource_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.net.URL getResource_(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 135
        // Строковые константы: ".class", ".SCL."
        // Вызовы методов: java.lang.String.endsWith, java.lang.String.length, java.lang.String.substring, java.lang.String.valueOf, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: lombok.launch.ShadowClassLoader.sclSuffix, lombok.launch.ShadowClassLoader.override, lombok.launch.ShadowClassLoader.SELF_BASE_FILE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean exclusionListMatch(java.lang.String arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.next, java.lang.String.startsWith, java.util.Iterator.hasNext
        // Доступ к полям: lombok.launch.ShadowClassLoader.parentExclusion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.net.URL getResourceSkippingSelf(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.ClassLoader.getResource, java.net.URL.toString, lombok.launch.ShadowClassLoader.partOfShadow, java.lang.ClassLoader.getResources, java.util.Enumeration.nextElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Class loadClass(java.lang.String arg0, boolean arg1) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 125
        // Строковые константы: ".", "/", ".class" и еще 5
        // Вызовы методов: lombok.launch.ShadowClassLoader.findLoadedClass, java.util.List.contains, java.util.concurrent.ConcurrentMap.get, java.lang.String.replace, java.lang.String.valueOf и другие...
        // Доступ к полям: lombok.launch.ShadowClassLoader.highlanders, lombok.launch.ShadowClassLoader.highlanderMap, lombok.launch.ShadowClassLoader.prependedParentLoaders, lombok.launch.ShadowClassLoader.sclSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Class urlToDefineClass(java.lang.String arg0, java.net.URL arg1, boolean arg2) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 140
        // Строковые константы: "I/O exception reading class "
        // Числовые константы: 65536
        // Вызовы методов: java.net.URL.openStream, java.io.InputStream.read, java.lang.System.arraycopy, java.io.InputStream.close, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: lombok.launch.ShadowClassLoader.highlanders, lombok.launch.ShadowClassLoader.highlanderMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addOverrideJarDir(java.lang.String arg0) {
        // Байткод инструкций: 43
        // Строковые константы: ".jar"
        // Вызовы методов: java.io.File.<init>, java.io.File.listFiles, java.io.File.getName, java.lang.String.toLowerCase, java.lang.String.endsWith
        // Доступ к полям: lombok.launch.ShadowClassLoader.override
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addOverrideClasspathEntry(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.File.<init>, java.util.List.add
        // Доступ к полям: lombok.launch.ShadowClassLoader.override
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
