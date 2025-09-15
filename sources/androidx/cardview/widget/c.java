package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* loaded from: classes.dex */
public class c implements f {
    @Override // androidx.cardview.widget.f
    public void a(e eVar, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        eVar.b(new h(colorStateList, f));
        View viewF = eVar.f();
        viewF.setClipToOutline(true);
        viewF.setElevation(f2);
        o(eVar, f3);
    }

    @Override // androidx.cardview.widget.f
    public void b(e eVar, float f) {
        p(eVar).h(f);
    }

    @Override // androidx.cardview.widget.f
    public float c(e eVar) {
        return eVar.f().getElevation();
    }

    @Override // androidx.cardview.widget.f
    public float d(e eVar) {
        return p(eVar).d();
    }

    @Override // androidx.cardview.widget.f
    public void e(e eVar) {
        o(eVar, g(eVar));
    }

    @Override // androidx.cardview.widget.f
    public void f(e eVar, float f) {
        eVar.f().setElevation(f);
    }

    @Override // androidx.cardview.widget.f
    public float g(e eVar) {
        return p(eVar).c();
    }

    @Override // androidx.cardview.widget.f
    public ColorStateList h(e eVar) {
        return p(eVar).b();
    }

    @Override // androidx.cardview.widget.f
    public void i(e eVar) {
        if (!eVar.d()) {
            eVar.setShadowPadding(0, 0, 0, 0);
            return;
        }
        float fG = g(eVar);
        float fD = d(eVar);
        int iCeil = (int) Math.ceil(i.c(fG, fD, eVar.c()));
        int iCeil2 = (int) Math.ceil(i.d(fG, fD, eVar.c()));
        eVar.setShadowPadding(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // androidx.cardview.widget.f
    public void j() {
    }

    @Override // androidx.cardview.widget.f
    public float k(e eVar) {
        return d(eVar) * 2.0f;
    }

    @Override // androidx.cardview.widget.f
    public float l(e eVar) {
        return d(eVar) * 2.0f;
    }

    @Override // androidx.cardview.widget.f
    public void m(e eVar) {
        o(eVar, g(eVar));
    }

    @Override // androidx.cardview.widget.f
    public void n(e eVar, ColorStateList colorStateList) {
        p(eVar).f(colorStateList);
    }

    @Override // androidx.cardview.widget.f
    public void o(e eVar, float f) {
        p(eVar).g(f, eVar.d(), eVar.c());
        i(eVar);
    }

    public final h p(e eVar) {
        return (h) eVar.e();
    }
}
