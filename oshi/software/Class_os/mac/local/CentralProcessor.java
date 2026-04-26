package oshi.software.os.mac.local;

// Декомпилировано с демаппингом из: oshi/software/os/mac/local/CentralProcessor.class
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
    private java.lang.Boolean _cpu64;

    // ========== МЕТОДЫ ==========

    public CentralProcessor() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: oshi.software.os.mac.local.CentralProcessor._identifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getVendor() {
        // Байткод инструкций: 11
        // Строковые константы: "sysctl -n machdep.cpu.vendor"
        // Вызовы методов: oshi.util.ExecutingCommand.getFirstAnswer
        // Доступ к полям: oshi.software.os.mac.local.CentralProcessor._vendor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setVendor(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: oshi.software.os.mac.local.CentralProcessor._vendor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 11
        // Строковые константы: "sysctl -n machdep.cpu.brand_st..."
        // Вызовы методов: oshi.util.ExecutingCommand.getFirstAnswer
        // Доступ к полям: oshi.software.os.mac.local.CentralProcessor._name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: oshi.software.os.mac.local.CentralProcessor._name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getIdentifier() {
        // Байткод инструкций: 66
        // Строковые константы: "GenuineIntel", "Intel64", "x86" и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, oshi.software.os.mac.local.CentralProcessor.getVendor, java.lang.String.contentEquals, oshi.software.os.mac.local.CentralProcessor.isCpu64bit, java.lang.StringBuilder.append и другие...
        // Доступ к полям: oshi.software.os.mac.local.CentralProcessor._identifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setIdentifier(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: oshi.software.os.mac.local.CentralProcessor._identifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isCpu64bit() {
        // Байткод инструкций: 21
        // Строковые константы: "sysctl -n hw.cpu64bit_capable", "1"
        // Вызовы методов: oshi.util.ExecutingCommand.getFirstAnswer, java.lang.String.equals, java.lang.Boolean.valueOf, java.lang.Boolean.booleanValue
        // Доступ к полям: oshi.software.os.mac.local.CentralProcessor._cpu64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setCpu64(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Boolean.valueOf
        // Доступ к полям: oshi.software.os.mac.local.CentralProcessor._cpu64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getStepping() {
        // Байткод инструкций: 11
        // Строковые константы: "sysctl -n machdep.cpu.stepping"
        // Вызовы методов: oshi.util.ExecutingCommand.getFirstAnswer
        // Доступ к полям: oshi.software.os.mac.local.CentralProcessor._stepping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setStepping(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: oshi.software.os.mac.local.CentralProcessor._stepping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getModel() {
        // Байткод инструкций: 11
        // Строковые константы: "sysctl -n machdep.cpu.model"
        // Вызовы методов: oshi.util.ExecutingCommand.getFirstAnswer
        // Доступ к полям: oshi.software.os.mac.local.CentralProcessor._model
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setModel(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: oshi.software.os.mac.local.CentralProcessor._model
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFamily() {
        // Байткод инструкций: 11
        // Строковые константы: "sysctl -n machdep.cpu.family"
        // Вызовы методов: oshi.util.ExecutingCommand.getFirstAnswer
        // Доступ к полям: oshi.software.os.mac.local.CentralProcessor._family
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setFamily(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: oshi.software.os.mac.local.CentralProcessor._family
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getLoad() {
        // Байткод инструкций: 21
        // Строковые константы: "top -l 1 -R -F -n1", " ", "%" и еще 1
        // Числовые константы: 100.0
        // Вызовы методов: oshi.util.ExecutingCommand.runNative, java.util.ArrayList.get, java.lang.String.split, java.lang.String.replace, java.lang.Float.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: oshi.software.os.mac.local.CentralProcessor.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
