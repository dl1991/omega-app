package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Hant.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\f\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mibot/core/uistate/Hant;", "", "<init>", "()V", "TRADITIONAL", "", "SIMPLIFIED", "MAP", "", "", "fold", "text", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Hant {
    public static final Hant INSTANCE = new Hant();
    public static final String TRADITIONAL = "個買優餘內減刪動單歷發臺後唄塊復寶實對崗應錄總報機溝點現碼確簡紅約紋細結繳羣職聯獲計訂認記論設證評該說請賬貨購費賞車轉輸運進遞錢銀銷鍵預額馬驗帳説傳尋儲註覆佈繫";
    public static final String SIMPLIFIED = "个买优余内减删动单历发台后呗块复宝实对岗应录总报机沟点现码确简红约纹细结缴群职联获计订认记论设证评该说请账货购费赏车转输运进递钱银销键预额马验账说传寻储注复布系";
    private static final Map<Character, Character> MAP = MapsKt.toMap(StringsKt.zip(TRADITIONAL, SIMPLIFIED));

    private Hant() {
    }

    public final String fold(String text) {
        boolean z;
        Intrinsics.checkNotNullParameter(text, "text");
        String $this$none$iv = text;
        int i = 0;
        while (true) {
            if (i < $this$none$iv.length()) {
                char element$iv = $this$none$iv.charAt(i);
                if (MAP.containsKey(Character.valueOf(element$iv))) {
                    z = false;
                    break;
                }
                i++;
            } else {
                z = true;
                break;
            }
        }
        if (z) {
            return text;
        }
        int length = text.length();
        char[] cArr = new char[length];
        for (int i2 = 0; i2 < length; i2++) {
            Character ch = MAP.get(Character.valueOf(text.charAt(i2)));
            cArr[i2] = ch != null ? ch.charValue() : text.charAt(i2);
        }
        return new String(cArr);
    }
}
