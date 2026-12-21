package com.openminis.app.ui.settings;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.widget.Toast;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.openminis.app.R;
import com.openminis.app.data.repository.SkillRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SkillSourceUrl.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/settings/SkillSourceUrl;", "", "<init>", "()V", "copyable", "", KnowledgeIndex.SKILL, "Lcom/openminis/app/data/repository/SkillRepository$Skill;", "copy", "", "context", "Landroid/content/Context;", ImagesContract.URL, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkillSourceUrl {
    public static final int $stable = 0;
    public static final SkillSourceUrl INSTANCE = new SkillSourceUrl();

    private SkillSourceUrl() {
    }

    public final String copyable(SkillRepository.Skill skill) {
        String sourceURL;
        String it;
        Intrinsics.checkNotNullParameter(skill, "skill");
        if (skill.getImportSource() != SkillRepository.ImportSource.URL || (sourceURL = skill.getSourceURL()) == null || (it = StringsKt.trim((CharSequence) sourceURL).toString()) == null) {
            return null;
        }
        if (it.length() > 0) {
            return it;
        }
        return null;
    }

    public final void copy(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboard = (ClipboardManager) systemService;
        clipboard.setPrimaryClip(ClipData.newPlainText(ImagesContract.URL, url));
        Toast.makeText(context, context.getString(R.string.skill_source_url_copied), 0).show();
    }
}
