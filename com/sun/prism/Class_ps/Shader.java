package com.sun.prism.ps;

// Декомпилировано с демаппингом из: com/sun/prism/ps/Shader.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface Shader implements com.sun.prism.GraphicsResource {

    // ========== МЕТОДЫ ==========

    public abstract void enable();

    public abstract void disable();

    public abstract boolean isValid();

    public abstract void setConstant(java.lang.String arg0, int arg1);

    public abstract void setConstant(java.lang.String arg0, int arg1, int arg2);

    public abstract void setConstant(java.lang.String arg0, int arg1, int arg2, int arg3);

    public abstract void setConstant(java.lang.String arg0, int arg1, int arg2, int arg3, int arg4);

    public abstract void setConstants(java.lang.String arg0, java.nio.IntBuffer arg1, int arg2, int arg3);

    public abstract void setConstant(java.lang.String arg0, float arg1);

    public abstract void setConstant(java.lang.String arg0, float arg1, float arg2);

    public abstract void setConstant(java.lang.String arg0, float arg1, float arg2, float arg3);

    public abstract void setConstant(java.lang.String arg0, float arg1, float arg2, float arg3, float arg4);

    public abstract void setConstants(java.lang.String arg0, java.nio.FloatBuffer arg1, int arg2, int arg3);

}
