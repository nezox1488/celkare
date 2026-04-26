package com.sun.prism.d3d;

// Декомпилировано с демаппингом из: com/sun/prism/d3d/D3DShader.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class D3DShader extends com.sun.prism.d3d.D3DResource implements com.sun.prism.ps.Shader {

    // ========== ПОЛЯ ==========
    private static java.nio.IntBuffer itmp;
    private static java.nio.FloatBuffer ftmp;
    private final java.util.Map registers;
    private boolean valid;

    // ========== МЕТОДЫ ==========

    D3DShader(com.sun.prism.d3d.D3DContext arg0, long arg1, java.util.Map arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.prism.d3d.D3DResource$D3DRecord.<init>, com.sun.prism.d3d.D3DResource.<init>
        // Доступ к полям: com.sun.prism.d3d.D3DShader.valid, com.sun.prism.d3d.D3DShader.registers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static native long init(long arg0, java.nio.ByteBuffer arg1, int arg2, boolean arg3, boolean arg4);

    private static native int enable(long arg0, long arg1);

    private static native int disable(long arg0, long arg1);

    private static native int setConstantsF(long arg0, long arg1, int arg2, java.nio.FloatBuffer arg3, int arg4, int arg5);

    private static native int setConstantsI(long arg0, long arg1, int arg2, java.nio.IntBuffer arg3, int arg4, int arg5);

    private static native int nGetRegister(long arg0, long arg1, java.lang.String arg2);

    public void enable() {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.prism.d3d.D3DResource$D3DRecord.getContext, com.sun.prism.d3d.D3DContext.getContextHandle, com.sun.prism.d3d.D3DResource$D3DRecord.getResource, com.sun.prism.d3d.D3DShader.enable, com.sun.prism.d3d.D3DContext.validate
        // Доступ к полям: com.sun.prism.d3d.D3DShader.d3dResRecord, com.sun.prism.d3d.D3DShader.valid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void disable() {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.prism.d3d.D3DResource$D3DRecord.getContext, com.sun.prism.d3d.D3DContext.getContextHandle, com.sun.prism.d3d.D3DResource$D3DRecord.getResource, com.sun.prism.d3d.D3DShader.disable, com.sun.prism.d3d.D3DContext.validate
        // Доступ к полям: com.sun.prism.d3d.D3DShader.d3dResRecord, com.sun.prism.d3d.D3DShader.valid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void checkTmpIntBuf() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.impl.BufferUtil.newIntBuffer, java.nio.IntBuffer.clear
        // Доступ к полям: com.sun.prism.d3d.D3DShader.itmp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setConstant(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.d3d.D3DShader.setConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setConstant(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.d3d.D3DShader.setConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setConstant(java.lang.String arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.d3d.D3DShader.setConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setConstant(java.lang.String arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.d3d.D3DShader.setConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setConstants(java.lang.String arg0, java.nio.IntBuffer arg1, int arg2, int arg3) {
        // Байткод инструкций: 5
        // Строковые константы: "Not yet implemented"
        // Вызовы методов: java.lang.InternalError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void checkTmpFloatBuf() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.impl.BufferUtil.newFloatBuffer, java.nio.FloatBuffer.clear
        // Доступ к полям: com.sun.prism.d3d.D3DShader.ftmp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setConstant(java.lang.String arg0, float arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.d3d.D3DShader.checkTmpFloatBuf, java.nio.FloatBuffer.put, com.sun.prism.d3d.D3DShader.setConstants
        // Доступ к полям: com.sun.prism.d3d.D3DShader.ftmp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setConstant(java.lang.String arg0, float arg1, float arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.prism.d3d.D3DShader.checkTmpFloatBuf, java.nio.FloatBuffer.put, com.sun.prism.d3d.D3DShader.setConstants
        // Доступ к полям: com.sun.prism.d3d.D3DShader.ftmp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setConstant(java.lang.String arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.prism.d3d.D3DShader.checkTmpFloatBuf, java.nio.FloatBuffer.put, com.sun.prism.d3d.D3DShader.setConstants
        // Доступ к полям: com.sun.prism.d3d.D3DShader.ftmp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setConstant(java.lang.String arg0, float arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.prism.d3d.D3DShader.checkTmpFloatBuf, java.nio.FloatBuffer.put, com.sun.prism.d3d.D3DShader.setConstants
        // Доступ к полям: com.sun.prism.d3d.D3DShader.ftmp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setConstants(java.lang.String arg0, java.nio.FloatBuffer arg1, int arg2, int arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.prism.d3d.D3DResource$D3DRecord.getContext, com.sun.prism.d3d.D3DContext.getContextHandle, com.sun.prism.d3d.D3DResource$D3DRecord.getResource, com.sun.prism.d3d.D3DShader.getRegister, com.sun.prism.d3d.D3DShader.setConstantsF
        // Доступ к полям: com.sun.prism.d3d.D3DShader.d3dResRecord, com.sun.prism.d3d.D3DShader.valid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getRegister(java.lang.String arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.Map.get, com.sun.prism.d3d.D3DResource$D3DRecord.getContext, com.sun.prism.d3d.D3DContext.getContextHandle, com.sun.prism.d3d.D3DResource$D3DRecord.getResource, com.sun.prism.d3d.D3DShader.nGetRegister
        // Доступ к полям: com.sun.prism.d3d.D3DShader.registers, com.sun.prism.d3d.D3DShader.d3dResRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isValid() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.d3d.D3DShader.valid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void dispose() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.d3d.D3DResource.dispose
        // Доступ к полям: com.sun.prism.d3d.D3DShader.valid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
