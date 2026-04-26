package lombok.delombok.ant;

// Декомпилировано с демаппингом из: lombok/delombok/ant/Tasks$Delombok.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Tasks$Delombok extends org.apache.tools.ant.Task {

    // ========== ПОЛЯ ==========
    private java.io.File fromDir;
    private java.io.File toDir;
    private org.apache.tools.ant.types.Path classpath;
    private org.apache.tools.ant.types.Path sourcepath;
    private org.apache.tools.ant.types.Path modulepath;
    private boolean verbose;
    private java.lang.String encoding;
    private org.apache.tools.ant.types.Path path;
    private java.util.List formatOptions;
    private static java.lang.ClassLoader shadowLoader;

    // ========== МЕТОДЫ ==========

    public Tasks$Delombok() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.tools.ant.Task.<init>, java.util.ArrayList.<init>
        // Доступ к полям: lombok.delombok.ant.Tasks$Delombok.formatOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setClasspath(org.apache.tools.ant.types.Path arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.tools.ant.types.Path.append
        // Доступ к полям: lombok.delombok.ant.Tasks$Delombok.classpath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.tools.ant.types.Path createClasspath() {
        // Байткод инструкций: 15
        // Вызовы методов: lombok.delombok.ant.Tasks$Delombok.getProject, org.apache.tools.ant.types.Path.<init>, org.apache.tools.ant.types.Path.createPath
        // Доступ к полям: lombok.delombok.ant.Tasks$Delombok.classpath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setClasspathRef(org.apache.tools.ant.types.Reference arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: lombok.delombok.ant.Tasks$Delombok.createClasspath, org.apache.tools.ant.types.Path.setRefid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSourcepath(org.apache.tools.ant.types.Path arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.tools.ant.types.Path.append
        // Доступ к полям: lombok.delombok.ant.Tasks$Delombok.sourcepath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.tools.ant.types.Path createSourcepath() {
        // Байткод инструкций: 15
        // Вызовы методов: lombok.delombok.ant.Tasks$Delombok.getProject, org.apache.tools.ant.types.Path.<init>, org.apache.tools.ant.types.Path.createPath
        // Доступ к полям: lombok.delombok.ant.Tasks$Delombok.sourcepath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setSourcepathRef(org.apache.tools.ant.types.Reference arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: lombok.delombok.ant.Tasks$Delombok.createSourcepath, org.apache.tools.ant.types.Path.setRefid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setModulepath(org.apache.tools.ant.types.Path arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.tools.ant.types.Path.append
        // Доступ к полям: lombok.delombok.ant.Tasks$Delombok.modulepath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.tools.ant.types.Path createModulepath() {
        // Байткод инструкций: 15
        // Вызовы методов: lombok.delombok.ant.Tasks$Delombok.getProject, org.apache.tools.ant.types.Path.<init>, org.apache.tools.ant.types.Path.createPath
        // Доступ к полям: lombok.delombok.ant.Tasks$Delombok.modulepath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setModulepathRef(org.apache.tools.ant.types.Reference arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: lombok.delombok.ant.Tasks$Delombok.createModulepath, org.apache.tools.ant.types.Path.setRefid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFrom(java.io.File arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: lombok.delombok.ant.Tasks$Delombok.fromDir
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTo(java.io.File arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: lombok.delombok.ant.Tasks$Delombok.toDir
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setVerbose(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: lombok.delombok.ant.Tasks$Delombok.verbose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setEncoding(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: lombok.delombok.ant.Tasks$Delombok.encoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addFileset(org.apache.tools.ant.types.FileSet arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: lombok.delombok.ant.Tasks$Delombok.getProject, org.apache.tools.ant.types.Path.<init>, org.apache.tools.ant.types.Path.add
        // Доступ к полям: lombok.delombok.ant.Tasks$Delombok.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addFormat(lombok.delombok.ant.Tasks$Format arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.add
        // Доступ к полям: lombok.delombok.ant.Tasks$Delombok.formatOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Class shadowLoadClass(java.lang.String arg0) {
        // Байткод инструкций: 68
        // Строковые константы: "lombok.core.LombokNode", "lombok.launch.Main", "getShadowClassLoader"
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getClassLoader, java.lang.Class.getDeclaredMethod, java.lang.reflect.Method.setAccessible, java.lang.reflect.Method.invoke и другие...
        // Доступ к полям: lombok.delombok.ant.Tasks$Delombok.shadowLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute() throws org.apache.tools.ant.BuildException {
        // Байткод инструкций: 154
        // Строковые константы: "lombok.delombok.ant.DelombokTa...", "formatOptions", "'value' property required for ..." и еще 1
        // Вызовы методов: lombok.delombok.ant.Tasks$Delombok.getLocation, lombok.delombok.ant.Tasks$Delombok.shadowLoadClass, java.lang.Class.getConstructor, java.lang.reflect.Constructor.newInstance, java.lang.Object.getClass и другие...
        // Доступ к полям: lombok.delombok.ant.Tasks$Delombok.formatOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
