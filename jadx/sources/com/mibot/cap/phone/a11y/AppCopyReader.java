package com.mibot.cap.phone.a11y;

import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import com.mibot.cap.phone.shell.ShellService;
import com.mibot.core.uistate.AppCopies;
import com.mibot.core.uistate.AppCopy;
import com.mibot.core.uistate.AppProfiles;
import com.mibot.core.uistate.UserProfile;
import com.mibot.shell.IMikaShell;
import com.openminis.app.network.ShellTransparentNet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AppCopyReader.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\f2\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e0\tR\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/mibot/cap/phone/a11y/AppCopyReader;", "", "<init>", "()V", "myUser", "", "getMyUser", "()I", "read", "", "Lcom/mibot/core/uistate/AppCopy;", ShellTransparentNet.SHELL_TAG, "Lcom/mibot/shell/IMikaShell;", "apps", "Lkotlin/Pair;", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppCopyReader {
    public static final int $stable = 0;
    public static final AppCopyReader INSTANCE = new AppCopyReader();

    private AppCopyReader() {
    }

    public final int getMyUser() {
        return Process.myUid() / 100000;
    }

    public final List<AppCopy> read(IMikaShell shell, List<Pair<String, String>> apps) throws RemoteException {
        int[] ids;
        Intrinsics.checkNotNullParameter(shell, "shell");
        Intrinsics.checkNotNullParameter(apps, "apps");
        Bundle bundleAppCopyUsers = shell.appCopyUsers();
        if (bundleAppCopyUsers == null || (ids = bundleAppCopyUsers.getIntArray(ShellService.KEY_COPY_USERS)) == null) {
            return null;
        }
        if (ids.length == 0) {
            return CollectionsKt.emptyList();
        }
        AppProfiles appProfiles = AppProfiles.INSTANCE;
        String strListUsers = shell.listUsers();
        if (strListUsers == null) {
            strListUsers = "";
        }
        Iterable $this$associate$iv = appProfiles.parseUsers(strListUsers);
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associate$iv) {
            UserProfile it = (UserProfile) element$iv$iv;
            Pair pair = TuplesKt.to(Integer.valueOf(it.getId()), it.getName());
            destination$iv$iv.put(pair.getFirst(), pair.getSecond());
        }
        Map names = destination$iv$iv;
        Map linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(ids.length), 16));
        for (int it2 : ids) {
            Map map = linkedHashMap;
            Integer numValueOf = Integer.valueOf(it2);
            AppProfiles appProfiles2 = AppProfiles.INSTANCE;
            String strListPackages = shell.listPackages(it2);
            if (strListPackages == null) {
                return null;
            }
            map.put(numValueOf, appProfiles2.parsePackages(strListPackages));
        }
        Map packages = linkedHashMap;
        AppCopies appCopies = AppCopies.INSTANCE;
        Collection destination$iv$iv2 = new ArrayList(ids.length);
        int length = ids.length;
        int i = 0;
        while (i < length) {
            int item$iv$iv = ids[i];
            int[] ids2 = ids;
            String str = (String) names.get(Integer.valueOf(item$iv$iv));
            if (str == null) {
                str = "";
            }
            destination$iv$iv2.add(new UserProfile(item$iv$iv, str, true));
            i++;
            ids = ids2;
            names = names;
        }
        return appCopies.copies(apps, (List) destination$iv$iv2, packages);
    }
}
