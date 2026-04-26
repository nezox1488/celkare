package com.sun.prism.ps;

// Декомпилировано с демаппингом из: com/sun/prism/ps/ShaderFactory.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface ShaderFactory implements com.sun.prism.ResourceFactory {

    // ========== МЕТОДЫ ==========

    public abstract com.sun.prism.ps.Shader createShader(java.io.InputStream arg0, java.util.Map arg1, java.util.Map arg2, int arg3, boolean arg4, boolean arg5);

    public abstract com.sun.prism.ps.Shader createStockShader(java.lang.String arg0);

}
