package com.sun.prism.ps;

// Декомпилировано с демаппингом из: com/sun/prism/ps/ShaderGraphics.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface ShaderGraphics implements com.sun.prism.Graphics {

    // ========== МЕТОДЫ ==========

    public abstract void getPaintShaderTransform(com.sun.javafx.geom.transform.Affine3D arg0);

    public abstract void setExternalShader(com.sun.prism.ps.Shader arg0);

    public abstract void drawTextureRaw2(com.sun.prism.Texture arg0, com.sun.prism.Texture arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13);

    public abstract void drawMappedTextureRaw2(com.sun.prism.Texture arg0, com.sun.prism.Texture arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float arg16, float arg17, float arg18, float arg19, float arg20, float arg21);

}
