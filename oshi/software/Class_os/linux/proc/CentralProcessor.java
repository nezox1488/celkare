package oshi.software.os.linux.proc;

// Декомпилировано с демаппингом из: oshi/software/os/linux/proc/CentralProcessor.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class CentralProcessor implements oshi.hardware.Processor {

    // ========== ПОЛЯ ==========
    private java.lang.String _vendor;
    private java.lang.String _name;
    private java.lang.String _identifier;
    private java.lang.String _stepping;
    private java.lang.String _model;
    private java.lang.String _family;
    private boolean _cpu64;

    // ========== МЕТОДЫ ==========

    public CentralProcessor() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: oshi.software.os.linux.proc.CentralProcessor._identifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getVendor() {
        // Байткод инструкций: 3
        // Доступ к полям: oshi.software.os.linux.proc.CentralProcessor._vendor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setVendor(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: oshi.software.os.linux.proc.CentralProcessor._vendor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: oshi.software.os.linux.proc.CentralProcessor._name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: oshi.software.os.linux.proc.CentralProcessor._name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getIdentifier() {
        // Байткод инструкций: 66
        // Строковые константы: "GenuineIntel", "Intel64", "x86" и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, oshi.software.os.linux.proc.CentralProcessor.getVendor, java.lang.String.contentEquals, oshi.software.os.linux.proc.CentralProcessor.isCpu64bit, java.lang.StringBuilder.append и другие...
        // Доступ к полям: oshi.software.os.linux.proc.CentralProcessor._identifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setIdentifier(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: oshi.software.os.linux.proc.CentralProcessor._identifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isCpu64bit() {
        // Байткод инструкций: 3
        // Доступ к полям: oshi.software.os.linux.proc.CentralProcessor._cpu64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setCpu64(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: oshi.software.os.linux.proc.CentralProcessor._cpu64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getStepping() {
        // Байткод инструкций: 3
        // Доступ к полям: oshi.software.os.linux.proc.CentralProcessor._stepping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setStepping(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: oshi.software.os.linux.proc.CentralProcessor._stepping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getModel() {
        // Байткод инструкций: 3
        // Доступ к полям: oshi.software.os.linux.proc.CentralProcessor._model
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setModel(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: oshi.software.os.linux.proc.CentralProcessor._model
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFamily() {
        // Байткод инструкций: 3
        // Доступ к полям: oshi.software.os.linux.proc.CentralProcessor._family
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setFamily(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: oshi.software.os.linux.proc.CentralProcessor._family
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getLoad() {
        // Байткод инструкций: 102
        // Строковые константы: "/proc/stat", "Problem with: /proc/stat", "\n" и еще 2
        // Числовые константы: -1.0, 100.0
        // Вызовы методов: java.io.FileReader.<init>, java.util.Scanner.<init>, java.io.PrintStream.println, java.io.FileNotFoundException.getMessage, java.util.Scanner.useDelimiter и другие...
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: oshi.software.os.linux.proc.CentralProcessor.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
