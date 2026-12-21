package com.mibot.i18n;

import android.content.res.Resources;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UiText.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\u000b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\r0\fH\u0016¢\u0006\u0002\u0010\u000eJ/\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0010\u0010\u000b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\r0\fH\u0016¢\u0006\u0002\u0010\u0011R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mibot/i18n/ResourceTexts;", "Lcom/mibot/i18n/UiTexts;", "resources", "Lkotlin/Function0;", "Landroid/content/res/Resources;", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "string", "", "id", "", "args", "", "", "(I[Ljava/lang/Object;)Ljava/lang/String;", "plural", "count", "(II[Ljava/lang/Object;)Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResourceTexts implements UiTexts {
    public static final int $stable = 0;
    private final Function0<Resources> resources;

    /* JADX WARN: Multi-variable type inference failed */
    public ResourceTexts(Function0<? extends Resources> resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.resources = resources;
    }

    @Override // com.mibot.i18n.UiTexts
    public String string(int id, Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        String string = args.length == 0 ? this.resources.invoke().getString(id) : this.resources.invoke().getString(id, Arrays.copyOf(args, args.length));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.mibot.i18n.UiTexts
    public String plural(int id, int count, Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Resources resourcesInvoke = this.resources.invoke();
        Object[] objArr = args.length == 0 ? new Integer[]{Integer.valueOf(count)} : args;
        String quantityString = resourcesInvoke.getQuantityString(id, count, Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }
}
