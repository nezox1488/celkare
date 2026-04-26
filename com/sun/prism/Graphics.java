package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/Graphics.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface Graphics {

    // ========== МЕТОДЫ ==========

    public abstract com.sun.javafx.geom.transform.BaseTransform getTransformNoClone();

    public abstract void setTransform(com.sun.javafx.geom.transform.BaseTransform arg0);

    public abstract void setTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5);

    public abstract void setTransform3D(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11);

    public abstract void transform(com.sun.javafx.geom.transform.BaseTransform arg0);

    public abstract void translate(float arg0, float arg1);

    public abstract void translate(float arg0, float arg1, float arg2);

    public abstract void scale(float arg0, float arg1);

    public abstract void scale(float arg0, float arg1, float arg2);

    public abstract void setPerspectiveTransform(com.sun.javafx.geom.transform.GeneralTransform3D arg0);

    public abstract void setCamera(com.sun.javafx.sg.prism.NGCamera arg0);

    public abstract com.sun.javafx.sg.prism.NGCamera getCameraNoClone();

    public abstract void setDepthTest(boolean arg0);

    public abstract boolean isDepthTest();

    public abstract void setDepthBuffer(boolean arg0);

    public abstract boolean isDepthBuffer();

    public abstract boolean isAlphaTestShader();

    public abstract void setAntialiasedShape(boolean arg0);

    public abstract boolean isAntialiasedShape();

    public abstract com.sun.javafx.geom.RectBounds getFinalClipNoClone();

    public abstract com.sun.javafx.geom.Rectangle getClipRect();

    public abstract com.sun.javafx.geom.Rectangle getClipRectNoClone();

    public abstract void setHasPreCullingBits(boolean arg0);

    public abstract boolean hasPreCullingBits();

    public abstract void setClipRect(com.sun.javafx.geom.Rectangle arg0);

    public abstract void setClipRectIndex(int arg0);

    public abstract int getClipRectIndex();

    public abstract float getExtraAlpha();

    public abstract void setExtraAlpha(float arg0);

    public abstract void setLights(com.sun.javafx.sg.prism.NGLightBase[] arg0);

    public abstract com.sun.javafx.sg.prism.NGLightBase[] getLights();

    public abstract com.sun.prism.paint.Paint getPaint();

    public abstract void setPaint(com.sun.prism.paint.Paint arg0);

    public abstract com.sun.prism.BasicStroke getStroke();

    public abstract void setStroke(com.sun.prism.BasicStroke arg0);

    public abstract void setCompositeMode(com.sun.prism.CompositeMode arg0);

    public abstract com.sun.prism.CompositeMode getCompositeMode();

    public abstract void clear();

    public abstract void clear(com.sun.prism.paint.Color arg0);

    public abstract void clearQuad(float arg0, float arg1, float arg2, float arg3);

    public abstract void fill(com.sun.javafx.geom.Shape arg0);

    public abstract void fillQuad(float arg0, float arg1, float arg2, float arg3);

    public abstract void fillRect(float arg0, float arg1, float arg2, float arg3);

    public abstract void fillRoundRect(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5);

    public abstract void fillEllipse(float arg0, float arg1, float arg2, float arg3);

    public abstract void draw(com.sun.javafx.geom.Shape arg0);

    public abstract void drawLine(float arg0, float arg1, float arg2, float arg3);

    public abstract void drawRect(float arg0, float arg1, float arg2, float arg3);

    public abstract void drawRoundRect(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5);

    public abstract void drawEllipse(float arg0, float arg1, float arg2, float arg3);

    public abstract void setNodeBounds(com.sun.javafx.geom.RectBounds arg0);

    public abstract void drawString(com.sun.javafx.scene.text.GlyphList arg0, com.sun.javafx.font.FontStrike arg1, float arg2, float arg3, com.sun.prism.paint.Color arg4, int arg5, int arg6);

    public abstract void blit(com.sun.prism.RTTexture arg0, com.sun.prism.RTTexture arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9);

    public abstract void drawTexture(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4);

    public abstract void drawTexture(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8);

    public abstract void drawTexture3SliceH(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12);

    public abstract void drawTexture3SliceV(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12);

    public abstract void drawTexture9Slice(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float arg16);

    public abstract void drawTextureVO(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10);

    public abstract void drawTextureRaw(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8);

    public abstract void drawMappedTextureRaw(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12);

    public abstract void sync();

    public abstract com.sun.glass.ui.Screen getAssociatedScreen();

    public abstract com.sun.prism.ResourceFactory getResourceFactory();

    public abstract com.sun.prism.RenderTarget getRenderTarget();

    public abstract void setRenderRoot(com.sun.javafx.sg.prism.NodePath arg0);

    public abstract com.sun.javafx.sg.prism.NodePath getRenderRoot();

    public abstract void setState3D(boolean arg0);

    public abstract boolean isState3D();

    public abstract void setup3DRendering();

    public abstract void setPixelScaleFactors(float arg0, float arg1);

    public abstract float getPixelScaleFactorX();

    public abstract float getPixelScaleFactorY();

}
