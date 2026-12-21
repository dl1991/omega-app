package com.openminis.app.mibot.module;

import kotlin.Metadata;

/* JADX INFO: compiled from: Module.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/openminis/app/mibot/module/ModuleCapability;", "", "<init>", "()V", "PHONE_CONTROL", "", "SANDBOX", "BROWSER", "GATEWAY", "MAIL", "VAULT", "REGISTER", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModuleCapability {
    public static final int $stable = 0;
    public static final String BROWSER = "browser";
    public static final String GATEWAY = "gateway";
    public static final ModuleCapability INSTANCE = new ModuleCapability();
    public static final String MAIL = "mail";
    public static final String PHONE_CONTROL = "phone_control";
    public static final String REGISTER = "register";
    public static final String SANDBOX = "sandbox";
    public static final String VAULT = "vault";

    private ModuleCapability() {
    }
}
