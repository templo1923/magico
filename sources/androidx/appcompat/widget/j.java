package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.R$styleable;

/* loaded from: classes.dex */
public class j {
    public final CompoundButton a;
    public ColorStateList b = null;
    public PorterDuff.Mode c = null;
    public boolean d = false;
    public boolean e = false;
    public boolean f;

    public j(CompoundButton compoundButton) {
        this.a = compoundButton;
    }

    public void a() throws NoSuchFieldException, SecurityException {
        Drawable drawableA = androidx.core.widget.g.a(this.a);
        if (drawableA != null) {
            if (this.d || this.e) {
                Drawable drawableMutate = m.h.r(drawableA).mutate();
                if (this.d) {
                    m.h.o(drawableMutate, this.b);
                }
                if (this.e) {
                    m.h.p(drawableMutate, this.c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.a.getDrawableState());
                }
                this.a.setButtonDrawable(drawableMutate);
            }
        }
    }

    public int b(int i) {
        return i;
    }

    public ColorStateList c() {
        return this.b;
    }

    public PorterDuff.Mode d() {
        return this.c;
    }

    public void e(AttributeSet attributeSet, int i) {
        boolean z;
        int resourceId;
        int resourceId2;
        TypedArray typedArrayObtainStyledAttributes = this.a.getContext().obtainStyledAttributes(attributeSet, R$styleable.r, i, 0);
        try {
            int i2 = R$styleable.CompoundButton_buttonCompat;
            if (!typedArrayObtainStyledAttributes.hasValue(i2) || (resourceId2 = typedArrayObtainStyledAttributes.getResourceId(i2, 0)) == 0) {
                z = false;
            } else {
                try {
                    CompoundButton compoundButton = this.a;
                    compoundButton.setButtonDrawable(b.b.d(compoundButton.getContext(), resourceId2));
                    z = true;
                } catch (Resources.NotFoundException unused) {
                }
            }
            if (!z) {
                int i3 = R$styleable.CompoundButton_android_button;
                if (typedArrayObtainStyledAttributes.hasValue(i3) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(i3, 0)) != 0) {
                    CompoundButton compoundButton2 = this.a;
                    compoundButton2.setButtonDrawable(b.b.d(compoundButton2.getContext(), resourceId));
                }
            }
            int i4 = R$styleable.CompoundButton_buttonTint;
            if (typedArrayObtainStyledAttributes.hasValue(i4)) {
                androidx.core.widget.g.c(this.a, typedArrayObtainStyledAttributes.getColorStateList(i4));
            }
            int i5 = R$styleable.CompoundButton_buttonTintMode;
            if (typedArrayObtainStyledAttributes.hasValue(i5)) {
                androidx.core.widget.g.d(this.a, o1.e(typedArrayObtainStyledAttributes.getInt(i5, -1), null));
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void f() throws NoSuchFieldException, SecurityException {
        if (this.f) {
            this.f = false;
        } else {
            this.f = true;
            a();
        }
    }

    public void g(ColorStateList colorStateList) throws NoSuchFieldException, SecurityException {
        this.b = colorStateList;
        this.d = true;
        a();
    }

    public void h(PorterDuff.Mode mode) throws NoSuchFieldException, SecurityException {
        this.c = mode;
        this.e = true;
        a();
    }
}
