package org.apache.commons.logging;

// Декомпилировано с демаппингом из: org/apache/commons/logging/LogFactory.class
// Версия Java: 196653
// Обфусцированные имена заменены на читаемые

public abstract class LogFactory {

    // ========== ПОЛЯ ==========
    public static final java.lang.String PRIORITY_KEY = "priority";
    public static final java.lang.String TCCL_KEY = "use_tccl";
    public static final java.lang.String FACTORY_PROPERTY = "org.apache.commons.logging.LogFactory";
    public static final java.lang.String FACTORY_DEFAULT = "org.apache.commons.logging.impl.LogFactoryImpl";
    public static final java.lang.String FACTORY_PROPERTIES = "commons-logging.properties";
    protected static final java.lang.String SERVICE_ID = "META-INF/services/org.apache.commons.logging.LogFactory";
    public static final java.lang.String DIAGNOSTICS_DEST_PROPERTY = "org.apache.commons.logging.diagnostics.dest";
    private static java.io.PrintStream diagnosticsStream;
    private static final java.lang.String diagnosticPrefix;
    public static final java.lang.String HASHTABLE_IMPLEMENTATION_PROPERTY = "org.apache.commons.logging.LogFactory.HashtableImpl";
    private static final java.lang.String WEAK_HASHTABLE_CLASSNAME = "org.apache.commons.logging.impl.WeakHashtable";
    private static final java.lang.ClassLoader thisClassLoader;
    protected static java.util.Hashtable factories;
    protected static volatile org.apache.commons.logging.LogFactory nullClassLoaderFactory;
    static java.lang.Class class$java$lang$Thread;
    static java.lang.Class class$org$apache$commons$logging$LogFactory;

    // ========== МЕТОДЫ ==========

    protected LogFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.Object getAttribute(java.lang.String arg0);

    public abstract java.lang.String[] getAttributeNames();

    public abstract org.apache.commons.logging.Log getInstance(java.lang.Class arg0) throws org.apache.commons.logging.LogConfigurationException;

    public abstract org.apache.commons.logging.Log getInstance(java.lang.String arg0) throws org.apache.commons.logging.LogConfigurationException;

    public abstract void release();

    public abstract void removeAttribute(java.lang.String arg0);

    public abstract void setAttribute(java.lang.String arg0, java.lang.Object arg1);

    private static final java.util.Hashtable createFactoryStore() {
        // Байткод инструкций: 55
        // Строковые константы: "org.apache.commons.logging.Log...", "org.apache.commons.logging.imp...", "org.apache.commons.logging.imp..." и еще 2
        // Вызовы методов: org.apache.commons.logging.LogFactory.getSystemProperty, java.lang.Class.forName, java.lang.Class.newInstance, org.apache.commons.logging.LogFactory.handleThrowable, java.lang.String.equals и другие...
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String trim(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static void handleThrowable(java.lang.Throwable arg0) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.commons.logging.LogFactory getFactory() throws org.apache.commons.logging.LogConfigurationException {
        // Байткод инструкций: 322
        // Строковые константы: "Context classloader is null.", "[LOOKUP] LogFactory implementa...", "[LOOKUP] " и еще 31
        // Вызовы методов: org.apache.commons.logging.LogFactory.getContextClassLoaderInternal, org.apache.commons.logging.LogFactory.isDiagnosticsEnabled, org.apache.commons.logging.LogFactory.logDiagnostic, org.apache.commons.logging.LogFactory.getCachedFactory, java.lang.StringBuffer.<init> и другие...
        // Доступ к полям: org.apache.commons.logging.LogFactory.thisClassLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.logging.Log getLog(java.lang.Class arg0) throws org.apache.commons.logging.LogConfigurationException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.LogFactory.getFactory, org.apache.commons.logging.LogFactory.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.logging.Log getLog(java.lang.String arg0) throws org.apache.commons.logging.LogConfigurationException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.LogFactory.getFactory, org.apache.commons.logging.LogFactory.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void release(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 57
        // Строковые константы: "Releasing factory for classloa..."
        // Вызовы методов: org.apache.commons.logging.LogFactory.isDiagnosticsEnabled, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, org.apache.commons.logging.LogFactory.objectId, java.lang.StringBuffer.toString и другие...
        // Доступ к полям: org.apache.commons.logging.LogFactory.factories, org.apache.commons.logging.LogFactory.nullClassLoaderFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void releaseAll() {
        // Байткод инструкций: 49
        // Строковые константы: "Releasing factory for all clas..."
        // Вызовы методов: org.apache.commons.logging.LogFactory.isDiagnosticsEnabled, org.apache.commons.logging.LogFactory.logDiagnostic, java.util.Hashtable.elements, java.util.Enumeration.hasMoreElements, java.util.Enumeration.nextElement
        // Доступ к полям: org.apache.commons.logging.LogFactory.factories, org.apache.commons.logging.LogFactory.nullClassLoaderFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static java.lang.ClassLoader getClassLoader(java.lang.Class arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "Unable to get classloader for ...", "' due to security restrictions..."
        // Вызовы методов: java.lang.Class.getClassLoader, org.apache.commons.logging.LogFactory.isDiagnosticsEnabled, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.Throwable.getMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static java.lang.ClassLoader getContextClassLoader() throws org.apache.commons.logging.LogConfigurationException {
        // Байткод инструкций: 2
        // Вызовы методов: org.apache.commons.logging.LogFactory.directGetContextClassLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.ClassLoader getContextClassLoaderInternal() throws org.apache.commons.logging.LogConfigurationException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.logging.LogFactory$1.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static java.lang.ClassLoader directGetContextClassLoader() throws org.apache.commons.logging.LogConfigurationException {
        // Байткод инструкций: 70
        // Строковые константы: "java.lang.Thread", "getContextClassLoader", "Unexpected IllegalAccessExcept..." и еще 2
        // Вызовы методов: org.apache.commons.logging.LogFactory.class$, java.lang.Class.getMethod, java.lang.Thread.currentThread, java.lang.reflect.Method.invoke, org.apache.commons.logging.LogConfigurationException.<init> и другие...
        // Доступ к полям: org.apache.commons.logging.LogFactory.class$java$lang$Thread, org.apache.commons.logging.LogFactory.class$org$apache$commons$logging$LogFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.commons.logging.LogFactory getCachedFactory(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Hashtable.get
        // Доступ к полям: org.apache.commons.logging.LogFactory.nullClassLoaderFactory, org.apache.commons.logging.LogFactory.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void cacheFactory(java.lang.ClassLoader arg0, org.apache.commons.logging.LogFactory arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Hashtable.put
        // Доступ к полям: org.apache.commons.logging.LogFactory.nullClassLoaderFactory, org.apache.commons.logging.LogFactory.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static org.apache.commons.logging.LogFactory newFactory(java.lang.String arg0, java.lang.ClassLoader arg1, java.lang.ClassLoader arg2) throws org.apache.commons.logging.LogConfigurationException {
        // Байткод инструкций: 50
        // Строковые константы: "An error occurred while loadin...", "Created object ", " to manage classloader "
        // Вызовы методов: org.apache.commons.logging.LogFactory$2.<init>, java.security.AccessController.doPrivileged, org.apache.commons.logging.LogFactory.isDiagnosticsEnabled, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.apache.commons.logging.LogFactory newFactory(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.LogFactory.newFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static java.lang.Object createFactory(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 298
        // Строковые константы: "org.apache.commons.logging.Log...", "Loaded class ", " from classloader " и еще 31
        // Вызовы методов: java.lang.ClassLoader.loadClass, org.apache.commons.logging.LogFactory.class$, java.lang.Class.isAssignableFrom, org.apache.commons.logging.LogFactory.isDiagnosticsEnabled, java.lang.StringBuffer.<init> и другие...
        // Доступ к полям: org.apache.commons.logging.LogFactory.class$org$apache$commons$logging$LogFactory, org.apache.commons.logging.LogFactory.thisClassLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean implementsLogFactory(java.lang.Class arg0) {
        // Байткод инструкций: 89
        // Строковые константы: "[CUSTOM LOG FACTORY] was loade...", "[CUSTOM LOG FACTORY] ", "org.apache.commons.logging.Log..." и еще 7
        // Вызовы методов: java.lang.Class.getClassLoader, org.apache.commons.logging.LogFactory.logDiagnostic, org.apache.commons.logging.LogFactory.logHierarchy, java.lang.Class.forName, java.lang.Class.isAssignableFrom и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.io.InputStream getResourceAsStream(java.lang.ClassLoader arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.logging.LogFactory$3.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Enumeration getResources(java.lang.ClassLoader arg0, java.lang.String arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.logging.LogFactory$4.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Properties getProperties(java.net.URL arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.logging.LogFactory$5.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final java.util.Properties getConfigurationFile(java.lang.ClassLoader arg0, java.lang.String arg1) {
        // Байткод инструкций: 192
        // Строковые константы: "priority", "[LOOKUP] Properties file found...", "'" и еще 19
        // Вызовы методов: org.apache.commons.logging.LogFactory.getResources, java.util.Enumeration.hasMoreElements, java.util.Enumeration.nextElement, org.apache.commons.logging.LogFactory.getProperties, java.util.Properties.getProperty и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getSystemProperty(java.lang.String arg0, java.lang.String arg1) throws java.lang.SecurityException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.logging.LogFactory$6.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.io.PrintStream initDiagnostics() {
        // Байткод инструкций: 47
        // Строковые константы: "org.apache.commons.logging.dia...", "STDOUT", "STDERR"
        // Вызовы методов: org.apache.commons.logging.LogFactory.getSystemProperty, java.lang.String.equals, java.io.FileOutputStream.<init>, java.io.PrintStream.<init>
        // Доступ к полям: java.lang.System.out, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static boolean isDiagnosticsEnabled() {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.commons.logging.LogFactory.diagnosticsStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static final void logDiagnostic(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.PrintStream.print, java.io.PrintStream.println, java.io.PrintStream.flush
        // Доступ к полям: org.apache.commons.logging.LogFactory.diagnosticsStream, org.apache.commons.logging.LogFactory.diagnosticPrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static final void logRawDiagnostic(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.PrintStream.println, java.io.PrintStream.flush
        // Доступ к полям: org.apache.commons.logging.LogFactory.diagnosticsStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void logClassLoaderEnvironment(java.lang.Class arg0) {
        // Байткод инструкций: 80
        // Строковые константы: "[ENV] Extension directories (j...", "java.ext.dir", "[ENV] Application classpath (j..." и еще 7
        // Вызовы методов: org.apache.commons.logging.LogFactory.isDiagnosticsEnabled, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.System.getProperty, java.lang.StringBuffer.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void logHierarchy(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 101
        // Строковые константы: " == '", "'", "Security forbids determining t..." и еще 5
        // Вызовы методов: org.apache.commons.logging.LogFactory.isDiagnosticsEnabled, java.lang.Object.toString, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, org.apache.commons.logging.LogFactory.objectId и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String objectId(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "null", "@"
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuffer.append, java.lang.System.identityHashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Class class$(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.forName, java.lang.Throwable.getMessage, java.lang.NoClassDefFoundError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.logging.LogFactory.logDiagnostic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
