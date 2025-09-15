package androidx.appcompat.app;

import android.app.Dialog;

/* loaded from: classes.dex */
public abstract class k extends androidx.fragment.app.c {
    @Override // androidx.fragment.app.c
    public void setupDialog(Dialog dialog, int i) {
        if (!(dialog instanceof j)) {
            super.setupDialog(dialog, i);
            return;
        }
        j jVar = (j) dialog;
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        jVar.supportRequestWindowFeature(1);
    }
}
