package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import java.lang.ref.WeakReference;
import k.h;

/* loaded from: classes.dex */
public class p0 {
    public final TextView a;
    public p2 b;
    public p2 c;
    public p2 d;
    public p2 e;
    public p2 f;
    public p2 g;
    public p2 h;
    public final e1 i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    public static class a extends h.c {
        public final WeakReference a;
        public final int b;
        public final int c;

        /* renamed from: androidx.appcompat.widget.p0$a$a, reason: collision with other inner class name */
        public class RunnableC0010a implements Runnable {
            public final WeakReference a;
            public final Typeface b;

            public RunnableC0010a(WeakReference weakReference, Typeface typeface) {
                this.a = weakReference;
                this.b = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                p0 p0Var = (p0) this.a.get();
                if (p0Var == null) {
                    return;
                }
                p0Var.B(this.b);
            }
        }

        public a(p0 p0Var, int i, int i2) {
            this.a = new WeakReference(p0Var);
            this.b = i;
            this.c = i2;
        }

        public void onFontRetrievalFailed(int i) {
        }

        public void onFontRetrieved(Typeface typeface) {
            int i;
            p0 p0Var = (p0) this.a.get();
            if (p0Var == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 28 && (i = this.b) != -1) {
                typeface = Typeface.create(typeface, i, (this.c & 2) != 0);
            }
            p0Var.q(new RunnableC0010a(this.a, typeface));
        }
    }

    public p0(TextView textView) {
        this.a = textView;
        this.i = new e1(textView);
    }

    public static p2 d(Context context, k kVar, int i) {
        ColorStateList colorStateListF = kVar.f(context, i);
        if (colorStateListF == null) {
            return null;
        }
        p2 p2Var = new p2();
        p2Var.d = true;
        p2Var.a = colorStateListF;
        return p2Var;
    }

    public final void A(int i, float f) {
        this.i.v(i, f);
    }

    public void B(Typeface typeface) {
        if (this.m) {
            this.a.setTypeface(typeface);
            this.l = typeface;
        }
    }

    public final void C(Context context, r2 r2Var) {
        String strO;
        this.j = r2Var.k(R$styleable.TextAppearance_android_textStyle, this.j);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            int iK = r2Var.k(R$styleable.TextAppearance_android_textFontWeight, -1);
            this.k = iK;
            if (iK != -1) {
                this.j = (this.j & 2) | 0;
            }
        }
        int i2 = R$styleable.TextAppearance_android_fontFamily;
        if (!r2Var.r(i2) && !r2Var.r(R$styleable.TextAppearance_fontFamily)) {
            int i3 = R$styleable.TextAppearance_android_typeface;
            if (r2Var.r(i3)) {
                this.m = false;
                int iK2 = r2Var.k(i3, 1);
                if (iK2 == 1) {
                    this.l = Typeface.SANS_SERIF;
                    return;
                } else if (iK2 == 2) {
                    this.l = Typeface.SERIF;
                    return;
                } else {
                    if (iK2 != 3) {
                        return;
                    }
                    this.l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.l = null;
        int i4 = R$styleable.TextAppearance_fontFamily;
        if (r2Var.r(i4)) {
            i2 = i4;
        }
        int i5 = this.k;
        int i6 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = r2Var.j(i2, this.j, new a(this, i5, i6));
                if (typefaceJ != null) {
                    if (i < 28 || this.k == -1) {
                        this.l = typefaceJ;
                    } else {
                        this.l = Typeface.create(Typeface.create(typefaceJ, 0), this.k, (this.j & 2) != 0);
                    }
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (strO = r2Var.o(i2)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
            this.l = Typeface.create(strO, this.j);
        } else {
            this.l = Typeface.create(Typeface.create(strO, 0), this.k, (this.j & 2) != 0);
        }
    }

    public final void a(Drawable drawable, p2 p2Var) {
        if (drawable == null || p2Var == null) {
            return;
        }
        k.i(drawable, p2Var, this.a.getDrawableState());
    }

    public void b() {
        if (this.b != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = this.a.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f);
        a(compoundDrawablesRelative[2], this.g);
    }

    public void c() {
        this.i.a();
    }

    public int e() {
        return this.i.h();
    }

    public int f() {
        return this.i.i();
    }

    public int g() {
        return this.i.j();
    }

    public int[] h() {
        return this.i.k();
    }

    public int i() {
        return this.i.l();
    }

    public ColorStateList j() {
        p2 p2Var = this.h;
        if (p2Var != null) {
            return p2Var.a;
        }
        return null;
    }

    public PorterDuff.Mode k() {
        p2 p2Var = this.h;
        if (p2Var != null) {
            return p2Var.b;
        }
        return null;
    }

    public boolean l() {
        return this.i.p();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0157 A[PHI: r11 r13
  0x0157: PHI (r11v4 android.content.res.ColorStateList) = (r11v3 android.content.res.ColorStateList), (r11v9 android.content.res.ColorStateList) binds: [B:60:0x0130, B:68:0x0150] A[DONT_GENERATE, DONT_INLINE]
  0x0157: PHI (r13v2 android.content.res.ColorStateList) = (r13v1 android.content.res.ColorStateList), (r13v4 android.content.res.ColorStateList) binds: [B:60:0x0130, B:68:0x0150] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m(android.util.AttributeSet r24, int r25) {
        /*
            Method dump skipped, instructions count: 774
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.p0.m(android.util.AttributeSet, int):void");
    }

    public void n(boolean z, int i, int i2, int i3, int i4) {
        if (androidx.core.widget.b.P) {
            return;
        }
        c();
    }

    public void o() {
        b();
    }

    public void p(Context context, int i) {
        String strO;
        ColorStateList colorStateListC;
        r2 r2VarS = r2.s(context, i, R$styleable.L);
        int i2 = R$styleable.TextAppearance_textAllCaps;
        if (r2VarS.r(i2)) {
            r(r2VarS.a(i2, false));
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 23) {
            int i4 = R$styleable.TextAppearance_android_textColor;
            if (r2VarS.r(i4) && (colorStateListC = r2VarS.c(i4)) != null) {
                this.a.setTextColor(colorStateListC);
            }
        }
        int i5 = R$styleable.TextAppearance_android_textSize;
        if (r2VarS.r(i5) && r2VarS.f(i5, -1) == 0) {
            this.a.setTextSize(0, 0.0f);
        }
        C(context, r2VarS);
        if (i3 >= 26) {
            int i6 = R$styleable.TextAppearance_fontVariationSettings;
            if (r2VarS.r(i6) && (strO = r2VarS.o(i6)) != null) {
                this.a.setFontVariationSettings(strO);
            }
        }
        r2VarS.v();
        Typeface typeface = this.l;
        if (typeface != null) {
            this.a.setTypeface(typeface, this.j);
        }
    }

    public void q(Runnable runnable) {
        this.a.post(runnable);
    }

    public void r(boolean z) {
        this.a.setAllCaps(z);
    }

    public void s(int i, int i2, int i3, int i4) {
        this.i.r(i, i2, i3, i4);
    }

    public void t(int[] iArr, int i) {
        this.i.s(iArr, i);
    }

    public void u(int i) {
        this.i.t(i);
    }

    public void v(ColorStateList colorStateList) {
        if (this.h == null) {
            this.h = new p2();
        }
        p2 p2Var = this.h;
        p2Var.a = colorStateList;
        p2Var.d = colorStateList != null;
        y();
    }

    public void w(PorterDuff.Mode mode) {
        if (this.h == null) {
            this.h = new p2();
        }
        p2 p2Var = this.h;
        p2Var.b = mode;
        p2Var.c = mode != null;
        y();
    }

    public final void x(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.a.getCompoundDrawablesRelative();
            TextView textView = this.a;
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            TextView textView2 = this.a;
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            Drawable drawable8 = compoundDrawablesRelative2[2];
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, drawable8, drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.a.getCompoundDrawables();
        TextView textView3 = this.a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    public final void y() {
        p2 p2Var = this.h;
        this.b = p2Var;
        this.c = p2Var;
        this.d = p2Var;
        this.e = p2Var;
        this.f = p2Var;
        this.g = p2Var;
    }

    public void z(int i, float f) {
        if (androidx.core.widget.b.P || l()) {
            return;
        }
        A(i, f);
    }
}
