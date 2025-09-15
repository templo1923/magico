package androidx.appcompat.widget;

import android.R;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.ScaleDrawable;
import android.os.Build;

/* loaded from: classes.dex */
public abstract class o1 {
    public static final int[] a = {R.attr.state_checked};
    public static final int[] b = new int[0];
    public static final Rect c = new Rect();
    public static Class d;

    static {
        try {
            d = Class.forName("android.graphics.Insets");
        } catch (ClassNotFoundException unused) {
        }
    }

    public static boolean a(Drawable drawable) {
        if (!(drawable instanceof DrawableContainer)) {
            if (drawable instanceof m.x) {
                return a(((m.x) drawable).b());
            }
            if (drawable instanceof c.m) {
                return a(((c.m) drawable).getWrappedDrawable());
            }
            if (drawable instanceof ScaleDrawable) {
                return a(((ScaleDrawable) drawable).getDrawable());
            }
            return true;
        }
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (!(constantState instanceof DrawableContainer.DrawableContainerState)) {
            return true;
        }
        for (Drawable drawable2 : ((DrawableContainer.DrawableContainerState) constantState).getChildren()) {
            if (!a(drawable2)) {
                return false;
            }
        }
        return true;
    }

    public static void b(Drawable drawable) {
        if (Build.VERSION.SDK_INT == 21 && "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName())) {
            c(drawable);
        }
    }

    public static void c(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(a);
        } else {
            drawable.setState(b);
        }
        drawable.setState(state);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Rect d(android.graphics.drawable.Drawable r11) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L28
            android.graphics.Insets r11 = androidx.appcompat.widget.j1.a(r11)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            int r1 = androidx.appcompat.widget.k1.a(r11)
            r0.left = r1
            int r1 = androidx.appcompat.widget.l1.a(r11)
            r0.right = r1
            int r1 = androidx.appcompat.widget.m1.a(r11)
            r0.top = r1
            int r11 = androidx.appcompat.widget.n1.a(r11)
            r0.bottom = r11
            return r0
        L28:
            java.lang.Class r0 = androidx.appcompat.widget.o1.d
            if (r0 == 0) goto Lbd
            android.graphics.drawable.Drawable r11 = m.h.q(r11)     // Catch: java.lang.Exception -> Lb6
            java.lang.Class r0 = r11.getClass()     // Catch: java.lang.Exception -> Lb6
            java.lang.String r1 = "getOpticalInsets"
            r2 = 0
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> Lb6
            java.lang.reflect.Method r0 = r0.getMethod(r1, r3)     // Catch: java.lang.Exception -> Lb6
            java.lang.Object[] r1 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> Lb6
            java.lang.Object r11 = r0.invoke(r11, r1)     // Catch: java.lang.Exception -> Lb6
            if (r11 == 0) goto Lbd
            android.graphics.Rect r0 = new android.graphics.Rect     // Catch: java.lang.Exception -> Lb6
            r0.<init>()     // Catch: java.lang.Exception -> Lb6
            java.lang.Class r1 = androidx.appcompat.widget.o1.d     // Catch: java.lang.Exception -> Lb6
            java.lang.reflect.Field[] r1 = r1.getFields()     // Catch: java.lang.Exception -> Lb6
            int r3 = r1.length     // Catch: java.lang.Exception -> Lb6
            r4 = 0
        L52:
            if (r4 >= r3) goto Lb5
            r5 = r1[r4]     // Catch: java.lang.Exception -> Lb6
            java.lang.String r6 = r5.getName()     // Catch: java.lang.Exception -> Lb6
            int r7 = r6.hashCode()     // Catch: java.lang.Exception -> Lb6
            r8 = 3
            r9 = 2
            r10 = 1
            switch(r7) {
                case -1383228885: goto L83;
                case 115029: goto L79;
                case 3317767: goto L6f;
                case 108511772: goto L65;
                default: goto L64;
            }     // Catch: java.lang.Exception -> Lb6
        L64:
            goto L8d
        L65:
            java.lang.String r7 = "right"
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Exception -> Lb6
            if (r6 == 0) goto L8d
            r6 = 2
            goto L8e
        L6f:
            java.lang.String r7 = "left"
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Exception -> Lb6
            if (r6 == 0) goto L8d
            r6 = 0
            goto L8e
        L79:
            java.lang.String r7 = "top"
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Exception -> Lb6
            if (r6 == 0) goto L8d
            r6 = 1
            goto L8e
        L83:
            java.lang.String r7 = "bottom"
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Exception -> Lb6
            if (r6 == 0) goto L8d
            r6 = 3
            goto L8e
        L8d:
            r6 = -1
        L8e:
            if (r6 == 0) goto Lac
            if (r6 == r10) goto La5
            if (r6 == r9) goto L9e
            if (r6 == r8) goto L97
            goto Lb2
        L97:
            int r5 = r5.getInt(r11)     // Catch: java.lang.Exception -> Lb6
            r0.bottom = r5     // Catch: java.lang.Exception -> Lb6
            goto Lb2
        L9e:
            int r5 = r5.getInt(r11)     // Catch: java.lang.Exception -> Lb6
            r0.right = r5     // Catch: java.lang.Exception -> Lb6
            goto Lb2
        La5:
            int r5 = r5.getInt(r11)     // Catch: java.lang.Exception -> Lb6
            r0.top = r5     // Catch: java.lang.Exception -> Lb6
            goto Lb2
        Lac:
            int r5 = r5.getInt(r11)     // Catch: java.lang.Exception -> Lb6
            r0.left = r5     // Catch: java.lang.Exception -> Lb6
        Lb2:
            int r4 = r4 + 1
            goto L52
        Lb5:
            return r0
        Lb6:
            java.lang.String r11 = "DrawableUtils"
            java.lang.String r0 = "Couldn't obtain the optical insets. Ignoring."
            android.util.Log.e(r11, r0)
        Lbd:
            android.graphics.Rect r11 = androidx.appcompat.widget.o1.c
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.o1.d(android.graphics.drawable.Drawable):android.graphics.Rect");
    }

    public static PorterDuff.Mode e(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
