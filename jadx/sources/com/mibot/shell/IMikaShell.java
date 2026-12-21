package com.mibot.shell;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.RemoteException;
import android.view.Surface;

/* JADX INFO: loaded from: classes26.dex */
public interface IMikaShell extends IInterface {
    public static final String DESCRIPTOR = "com.mibot.shell.IMikaShell";

    Bundle appCopyUsers() throws RemoteException;

    int createDisplay(Surface surface, int width, int height, int dpi) throws RemoteException;

    void destroy() throws RemoteException;

    boolean dismissDeviceKeyguard() throws RemoteException;

    int displayOfPackage(String packageName) throws RemoteException;

    int displayOfPackageInUser(String packageName, int userId) throws RemoteException;

    int displayOfTask(int taskId) throws RemoteException;

    boolean enterDeviceCredential(int kind, byte[] credential) throws RemoteException;

    Bundle finishDisplay(int displayId, String[] keep, String[] close) throws RemoteException;

    String getAudioMode(String packageName) throws RemoteException;

    String getAudioModeInUser(String packageName, int userId) throws RemoteException;

    int[] identity() throws RemoteException;

    int injectAsciiText(int displayId, int taskId, String packageName, String text) throws RemoteException;

    int injectCtrlKey(int displayId, int keyCode) throws RemoteException;

    boolean injectKey(int displayId, int keyCode) throws RemoteException;

    boolean injectStroke(int displayId, int[] xs, int[] ys, long[] times) throws RemoteException;

    boolean injectTap(int displayId, int x, int y) throws RemoteException;

    boolean isSystemPackage(String packageName) throws RemoteException;

    String listPackages(int userId) throws RemoteException;

    String listUsers() throws RemoteException;

    Bundle mainArrivals(long sinceUptimeMs) throws RemoteException;

    boolean moveTask(int taskId, int displayId) throws RemoteException;

    ParcelFileDescriptor openDevtoolsSocket(String name) throws RemoteException;

    String packageOfTask(int taskId) throws RemoteException;

    void releaseAll() throws RemoteException;

    void releaseDisplay(int displayId) throws RemoteException;

    int restartApp(int displayId, String packageName) throws RemoteException;

    boolean restoreClip() throws RemoteException;

    boolean restoreClipText(String original, String ours) throws RemoteException;

    boolean revealDeviceCredential() throws RemoteException;

    Bundle runCommand(String command) throws RemoteException;

    Bundle runSystemCommand(int displayId, String command) throws RemoteException;

    String savedClipText() throws RemoteException;

    boolean setAudioMode(String packageName, String mode) throws RemoteException;

    boolean setAudioModeInUser(String packageName, int userId, String mode) throws RemoteException;

    boolean setAudioMuted(String packageName, boolean muted) throws RemoteException;

    boolean setAudioMutedInUser(String packageName, int userId, boolean muted) throws RemoteException;

    int setClipText(String text) throws RemoteException;

    void setRestoreWish(int flags) throws RemoteException;

    int startApp(int displayId, String packageName) throws RemoteException;

    int startAppInUser(int displayId, String packageName, int userId, boolean cold) throws RemoteException;

    int startShare(int displayId, String packageName, String text) throws RemoteException;

    int startSystemAction(int displayId, Intent intent, PendingIntent asMika) throws RemoteException;

    int startView(int displayId, String action, String uri, String packageName) throws RemoteException;

    String topActivity(int displayId) throws RemoteException;

    int topTaskId(int displayId) throws RemoteException;

    int userOfTask(int taskId) throws RemoteException;

    boolean visibleOnMainScreen(String packageName, int userId) throws RemoteException;

    boolean wakeDevice() throws RemoteException;

    int watchMainScreen(int windowMs) throws RemoteException;

    public static class Default implements IMikaShell {
        @Override // com.mibot.shell.IMikaShell
        public int createDisplay(Surface surface, int width, int height, int dpi) throws RemoteException {
            return 0;
        }

        @Override // com.mibot.shell.IMikaShell
        public void releaseDisplay(int displayId) throws RemoteException {
        }

        @Override // com.mibot.shell.IMikaShell
        public int startApp(int displayId, String packageName) throws RemoteException {
            return 0;
        }

        @Override // com.mibot.shell.IMikaShell
        public int topTaskId(int displayId) throws RemoteException {
            return 0;
        }

        @Override // com.mibot.shell.IMikaShell
        public boolean moveTask(int taskId, int displayId) throws RemoteException {
            return false;
        }

        @Override // com.mibot.shell.IMikaShell
        public boolean injectKey(int displayId, int keyCode) throws RemoteException {
            return false;
        }

        @Override // com.mibot.shell.IMikaShell
        public boolean injectTap(int displayId, int x, int y) throws RemoteException {
            return false;
        }

        @Override // com.mibot.shell.IMikaShell
        public boolean setAudioMuted(String packageName, boolean muted) throws RemoteException {
            return false;
        }

        @Override // com.mibot.shell.IMikaShell
        public int restartApp(int displayId, String packageName) throws RemoteException {
            return 0;
        }

        @Override // com.mibot.shell.IMikaShell
        public String getAudioMode(String packageName) throws RemoteException {
            return null;
        }

        @Override // com.mibot.shell.IMikaShell
        public boolean setAudioMode(String packageName, String mode) throws RemoteException {
            return false;
        }

        @Override // com.mibot.shell.IMikaShell
        public int displayOfTask(int taskId) throws RemoteException {
            return 0;
        }

        @Override // com.mibot.shell.IMikaShell
        public String packageOfTask(int taskId) throws RemoteException {
            return null;
        }

        @Override // com.mibot.shell.IMikaShell
        public int setClipText(String text) throws RemoteException {
            return 0;
        }

        @Override // com.mibot.shell.IMikaShell
        public boolean restoreClip() throws RemoteException {
            return false;
        }

        @Override // com.mibot.shell.IMikaShell
        public int startView(int displayId, String action, String uri, String packageName) throws RemoteException {
            return 0;
        }

        @Override // com.mibot.shell.IMikaShell
        public int displayOfPackage(String packageName) throws RemoteException {
            return 0;
        }

        @Override // com.mibot.shell.IMikaShell
        public String savedClipText() throws RemoteException {
            return null;
        }

        @Override // com.mibot.shell.IMikaShell
        public boolean restoreClipText(String original, String ours) throws RemoteException {
            return false;
        }

        @Override // com.mibot.shell.IMikaShell
        public int[] identity() throws RemoteException {
            return null;
        }

        @Override // com.mibot.shell.IMikaShell
        public void releaseAll() throws RemoteException {
        }

        @Override // com.mibot.shell.IMikaShell
        public ParcelFileDescriptor openDevtoolsSocket(String name) throws RemoteException {
            return null;
        }

        @Override // com.mibot.shell.IMikaShell
        public Bundle runSystemCommand(int displayId, String command) throws RemoteException {
            return null;
        }

        @Override // com.mibot.shell.IMikaShell
        public String topActivity(int displayId) throws RemoteException {
            return null;
        }

        @Override // com.mibot.shell.IMikaShell
        public int injectCtrlKey(int displayId, int keyCode) throws RemoteException {
            return 0;
        }

        @Override // com.mibot.shell.IMikaShell
        public String listUsers() throws RemoteException {
            return null;
        }

        @Override // com.mibot.shell.IMikaShell
        public String listPackages(int userId) throws RemoteException {
            return null;
        }

        @Override // com.mibot.shell.IMikaShell
        public boolean isSystemPackage(String packageName) throws RemoteException {
            return false;
        }

        @Override // com.mibot.shell.IMikaShell
        public int startShare(int displayId, String packageName, String text) throws RemoteException {
            return 0;
        }

        @Override // com.mibot.shell.IMikaShell
        public int watchMainScreen(int windowMs) throws RemoteException {
            return 0;
        }

        @Override // com.mibot.shell.IMikaShell
        public Bundle mainArrivals(long sinceUptimeMs) throws RemoteException {
            return null;
        }

        @Override // com.mibot.shell.IMikaShell
        public int userOfTask(int taskId) throws RemoteException {
            return 0;
        }

        @Override // com.mibot.shell.IMikaShell
        public boolean injectStroke(int displayId, int[] xs, int[] ys, long[] times) throws RemoteException {
            return false;
        }

        @Override // com.mibot.shell.IMikaShell
        public int startSystemAction(int displayId, Intent intent, PendingIntent asMika) throws RemoteException {
            return 0;
        }

        @Override // com.mibot.shell.IMikaShell
        public Bundle runCommand(String command) throws RemoteException {
            return null;
        }

        @Override // com.mibot.shell.IMikaShell
        public void setRestoreWish(int flags) throws RemoteException {
        }

        @Override // com.mibot.shell.IMikaShell
        public Bundle appCopyUsers() throws RemoteException {
            return null;
        }

        @Override // com.mibot.shell.IMikaShell
        public int startAppInUser(int displayId, String packageName, int userId, boolean cold) throws RemoteException {
            return 0;
        }

        @Override // com.mibot.shell.IMikaShell
        public int displayOfPackageInUser(String packageName, int userId) throws RemoteException {
            return 0;
        }

        @Override // com.mibot.shell.IMikaShell
        public boolean wakeDevice() throws RemoteException {
            return false;
        }

        @Override // com.mibot.shell.IMikaShell
        public boolean dismissDeviceKeyguard() throws RemoteException {
            return false;
        }

        @Override // com.mibot.shell.IMikaShell
        public boolean enterDeviceCredential(int kind, byte[] credential) throws RemoteException {
            return false;
        }

        @Override // com.mibot.shell.IMikaShell
        public String getAudioModeInUser(String packageName, int userId) throws RemoteException {
            return null;
        }

        @Override // com.mibot.shell.IMikaShell
        public boolean setAudioMutedInUser(String packageName, int userId, boolean muted) throws RemoteException {
            return false;
        }

        @Override // com.mibot.shell.IMikaShell
        public boolean setAudioModeInUser(String packageName, int userId, String mode) throws RemoteException {
            return false;
        }

        @Override // com.mibot.shell.IMikaShell
        public boolean visibleOnMainScreen(String packageName, int userId) throws RemoteException {
            return false;
        }

        @Override // com.mibot.shell.IMikaShell
        public Bundle finishDisplay(int displayId, String[] keep, String[] close) throws RemoteException {
            return null;
        }

        @Override // com.mibot.shell.IMikaShell
        public boolean revealDeviceCredential() throws RemoteException {
            return false;
        }

        @Override // com.mibot.shell.IMikaShell
        public int injectAsciiText(int displayId, int taskId, String packageName, String text) throws RemoteException {
            return 0;
        }

        @Override // com.mibot.shell.IMikaShell
        public void destroy() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IMikaShell {
        static final int TRANSACTION_appCopyUsers = 39;
        static final int TRANSACTION_createDisplay = 2;
        static final int TRANSACTION_destroy = 16777115;
        static final int TRANSACTION_dismissDeviceKeyguard = 43;
        static final int TRANSACTION_displayOfPackage = 19;
        static final int TRANSACTION_displayOfPackageInUser = 41;
        static final int TRANSACTION_displayOfTask = 13;
        static final int TRANSACTION_enterDeviceCredential = 44;
        static final int TRANSACTION_finishDisplay = 49;
        static final int TRANSACTION_getAudioMode = 11;
        static final int TRANSACTION_getAudioModeInUser = 45;
        static final int TRANSACTION_identity = 22;
        static final int TRANSACTION_injectAsciiText = 51;
        static final int TRANSACTION_injectCtrlKey = 27;
        static final int TRANSACTION_injectKey = 7;
        static final int TRANSACTION_injectStroke = 35;
        static final int TRANSACTION_injectTap = 8;
        static final int TRANSACTION_isSystemPackage = 30;
        static final int TRANSACTION_listPackages = 29;
        static final int TRANSACTION_listUsers = 28;
        static final int TRANSACTION_mainArrivals = 33;
        static final int TRANSACTION_moveTask = 6;
        static final int TRANSACTION_openDevtoolsSocket = 24;
        static final int TRANSACTION_packageOfTask = 14;
        static final int TRANSACTION_releaseAll = 23;
        static final int TRANSACTION_releaseDisplay = 3;
        static final int TRANSACTION_restartApp = 10;
        static final int TRANSACTION_restoreClip = 16;
        static final int TRANSACTION_restoreClipText = 21;
        static final int TRANSACTION_revealDeviceCredential = 50;
        static final int TRANSACTION_runCommand = 37;
        static final int TRANSACTION_runSystemCommand = 25;
        static final int TRANSACTION_savedClipText = 20;
        static final int TRANSACTION_setAudioMode = 12;
        static final int TRANSACTION_setAudioModeInUser = 47;
        static final int TRANSACTION_setAudioMuted = 9;
        static final int TRANSACTION_setAudioMutedInUser = 46;
        static final int TRANSACTION_setClipText = 15;
        static final int TRANSACTION_setRestoreWish = 38;
        static final int TRANSACTION_startApp = 4;
        static final int TRANSACTION_startAppInUser = 40;
        static final int TRANSACTION_startShare = 31;
        static final int TRANSACTION_startSystemAction = 36;
        static final int TRANSACTION_startView = 18;
        static final int TRANSACTION_topActivity = 26;
        static final int TRANSACTION_topTaskId = 5;
        static final int TRANSACTION_userOfTask = 34;
        static final int TRANSACTION_visibleOnMainScreen = 48;
        static final int TRANSACTION_wakeDevice = 42;
        static final int TRANSACTION_watchMainScreen = 32;

        public Stub() {
            attachInterface(this, IMikaShell.DESCRIPTOR);
        }

        public static IMikaShell asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IMikaShell.DESCRIPTOR);
            if (iin != null && (iin instanceof IMikaShell)) {
                return (IMikaShell) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IMikaShell.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IMikaShell.DESCRIPTOR);
                return true;
            }
            boolean z = false;
            switch (i) {
                case 2:
                    int iCreateDisplay = createDisplay((Surface) _Parcel.readTypedObject(parcel, Surface.CREATOR), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iCreateDisplay);
                    return true;
                case 3:
                    releaseDisplay(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    int iStartApp = startApp(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartApp);
                    return true;
                case 5:
                    int i3 = topTaskId(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                case 6:
                    boolean zMoveTask = moveTask(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMoveTask ? 1 : 0);
                    return true;
                case 7:
                    boolean zInjectKey = injectKey(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zInjectKey ? 1 : 0);
                    return true;
                case 8:
                    boolean zInjectTap = injectTap(parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zInjectTap ? 1 : 0);
                    return true;
                case 9:
                    String string = parcel.readString();
                    if (parcel.readInt() != 0) {
                        z = true;
                    }
                    boolean audioMuted = setAudioMuted(string, z);
                    parcel2.writeNoException();
                    parcel2.writeInt(audioMuted ? 1 : 0);
                    return true;
                case 10:
                    int iRestartApp = restartApp(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iRestartApp);
                    return true;
                case 11:
                    String audioMode = getAudioMode(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(audioMode);
                    return true;
                case 12:
                    boolean audioMode2 = setAudioMode(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(audioMode2 ? 1 : 0);
                    return true;
                case 13:
                    int iDisplayOfTask = displayOfTask(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iDisplayOfTask);
                    return true;
                case 14:
                    String strPackageOfTask = packageOfTask(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(strPackageOfTask);
                    return true;
                case 15:
                    int clipText = setClipText(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(clipText);
                    return true;
                case 16:
                    boolean zRestoreClip = restoreClip();
                    parcel2.writeNoException();
                    parcel2.writeInt(zRestoreClip ? 1 : 0);
                    return true;
                case 18:
                    int iStartView = startView(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartView);
                    return true;
                case 19:
                    int iDisplayOfPackage = displayOfPackage(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iDisplayOfPackage);
                    return true;
                case 20:
                    String strSavedClipText = savedClipText();
                    parcel2.writeNoException();
                    parcel2.writeString(strSavedClipText);
                    return true;
                case 21:
                    boolean zRestoreClipText = restoreClipText(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zRestoreClipText ? 1 : 0);
                    return true;
                case 22:
                    int[] iArrIdentity = identity();
                    parcel2.writeNoException();
                    parcel2.writeIntArray(iArrIdentity);
                    return true;
                case 23:
                    releaseAll();
                    parcel2.writeNoException();
                    return true;
                case 24:
                    ParcelFileDescriptor parcelFileDescriptorOpenDevtoolsSocket = openDevtoolsSocket(parcel.readString());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, parcelFileDescriptorOpenDevtoolsSocket, 1);
                    return true;
                case 25:
                    Bundle bundleRunSystemCommand = runSystemCommand(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, bundleRunSystemCommand, 1);
                    return true;
                case 26:
                    String str = topActivity(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(str);
                    return true;
                case 27:
                    int iInjectCtrlKey = injectCtrlKey(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iInjectCtrlKey);
                    return true;
                case 28:
                    String strListUsers = listUsers();
                    parcel2.writeNoException();
                    parcel2.writeString(strListUsers);
                    return true;
                case TRANSACTION_listPackages /* 29 */:
                    String strListPackages = listPackages(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(strListPackages);
                    return true;
                case 30:
                    boolean zIsSystemPackage = isSystemPackage(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsSystemPackage ? 1 : 0);
                    return true;
                case 31:
                    int iStartShare = startShare(parcel.readInt(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartShare);
                    return true;
                case 32:
                    int iWatchMainScreen = watchMainScreen(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iWatchMainScreen);
                    return true;
                case 33:
                    Bundle bundleMainArrivals = mainArrivals(parcel.readLong());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, bundleMainArrivals, 1);
                    return true;
                case 34:
                    int iUserOfTask = userOfTask(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iUserOfTask);
                    return true;
                case 35:
                    boolean zInjectStroke = injectStroke(parcel.readInt(), parcel.createIntArray(), parcel.createIntArray(), parcel.createLongArray());
                    parcel2.writeNoException();
                    parcel2.writeInt(zInjectStroke ? 1 : 0);
                    return true;
                case 36:
                    int iStartSystemAction = startSystemAction(parcel.readInt(), (Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), (PendingIntent) _Parcel.readTypedObject(parcel, PendingIntent.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartSystemAction);
                    return true;
                case 37:
                    Bundle bundleRunCommand = runCommand(parcel.readString());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, bundleRunCommand, 1);
                    return true;
                case 38:
                    setRestoreWish(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 39:
                    Bundle bundleAppCopyUsers = appCopyUsers();
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, bundleAppCopyUsers, 1);
                    return true;
                case 40:
                    int i4 = parcel.readInt();
                    String string2 = parcel.readString();
                    int i5 = parcel.readInt();
                    if (parcel.readInt() != 0) {
                        z = true;
                    }
                    int iStartAppInUser = startAppInUser(i4, string2, i5, z);
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartAppInUser);
                    return true;
                case 41:
                    int iDisplayOfPackageInUser = displayOfPackageInUser(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iDisplayOfPackageInUser);
                    return true;
                case 42:
                    boolean zWakeDevice = wakeDevice();
                    parcel2.writeNoException();
                    parcel2.writeInt(zWakeDevice ? 1 : 0);
                    return true;
                case 43:
                    boolean zDismissDeviceKeyguard = dismissDeviceKeyguard();
                    parcel2.writeNoException();
                    parcel2.writeInt(zDismissDeviceKeyguard ? 1 : 0);
                    return true;
                case 44:
                    boolean zEnterDeviceCredential = enterDeviceCredential(parcel.readInt(), parcel.createByteArray());
                    parcel2.writeNoException();
                    parcel2.writeInt(zEnterDeviceCredential ? 1 : 0);
                    return true;
                case 45:
                    String audioModeInUser = getAudioModeInUser(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(audioModeInUser);
                    return true;
                case 46:
                    String string3 = parcel.readString();
                    int i6 = parcel.readInt();
                    if (parcel.readInt() != 0) {
                        z = true;
                    }
                    boolean audioMutedInUser = setAudioMutedInUser(string3, i6, z);
                    parcel2.writeNoException();
                    parcel2.writeInt(audioMutedInUser ? 1 : 0);
                    return true;
                case 47:
                    boolean audioModeInUser2 = setAudioModeInUser(parcel.readString(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(audioModeInUser2 ? 1 : 0);
                    return true;
                case 48:
                    boolean zVisibleOnMainScreen = visibleOnMainScreen(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zVisibleOnMainScreen ? 1 : 0);
                    return true;
                case TRANSACTION_finishDisplay /* 49 */:
                    Bundle bundleFinishDisplay = finishDisplay(parcel.readInt(), parcel.createStringArray(), parcel.createStringArray());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, bundleFinishDisplay, 1);
                    return true;
                case 50:
                    boolean zRevealDeviceCredential = revealDeviceCredential();
                    parcel2.writeNoException();
                    parcel2.writeInt(zRevealDeviceCredential ? 1 : 0);
                    return true;
                case TRANSACTION_injectAsciiText /* 51 */:
                    int iInjectAsciiText = injectAsciiText(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iInjectAsciiText);
                    return true;
                case 16777115:
                    destroy();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements IMikaShell {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMikaShell.DESCRIPTOR;
            }

            @Override // com.mibot.shell.IMikaShell
            public int createDisplay(Surface surface, int width, int height, int dpi) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _Parcel.writeTypedObject(_data, surface, 0);
                    _data.writeInt(width);
                    _data.writeInt(height);
                    _data.writeInt(dpi);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public void releaseDisplay(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public int startApp(int displayId, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeString(packageName);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public int topTaskId(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public boolean moveTask(int taskId, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeInt(displayId);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    boolean _status = _reply.readInt() != 0;
                    return _status;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public boolean injectKey(int displayId, int keyCode) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(keyCode);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    boolean _status = _reply.readInt() != 0;
                    return _status;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public boolean injectTap(int displayId, int x, int y) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(x);
                    _data.writeInt(y);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    boolean _status = _reply.readInt() != 0;
                    return _status;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public boolean setAudioMuted(String packageName, boolean muted) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(muted ? 1 : 0);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readInt() != 0;
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public int restartApp(int displayId, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeString(packageName);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public String getAudioMode(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public boolean setAudioMode(String packageName, String mode) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(mode);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    boolean _status = _reply.readInt() != 0;
                    return _status;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public int displayOfTask(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public String packageOfTask(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public int setClipText(String text) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeString(text);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public boolean restoreClip() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    boolean _status = _reply.readInt() != 0;
                    return _status;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public int startView(int displayId, String action, String uri, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeString(action);
                    _data.writeString(uri);
                    _data.writeString(packageName);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public int displayOfPackage(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public String savedClipText() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public boolean restoreClipText(String original, String ours) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeString(original);
                    _data.writeString(ours);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    boolean _status = _reply.readInt() != 0;
                    return _status;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public int[] identity() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public void releaseAll() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public ParcelFileDescriptor openDevtoolsSocket(String name) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeString(name);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    ParcelFileDescriptor _result = (ParcelFileDescriptor) _Parcel.readTypedObject(_reply, ParcelFileDescriptor.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public Bundle runSystemCommand(int displayId, String command) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeString(command);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _Parcel.readTypedObject(_reply, Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public String topActivity(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public int injectCtrlKey(int displayId, int keyCode) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(keyCode);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public String listUsers() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public String listPackages(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(Stub.TRANSACTION_listPackages, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public boolean isSystemPackage(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    boolean _status = _reply.readInt() != 0;
                    return _status;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public int startShare(int displayId, String packageName, String text) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeString(packageName);
                    _data.writeString(text);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public int watchMainScreen(int windowMs) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(windowMs);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public Bundle mainArrivals(long sinceUptimeMs) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeLong(sinceUptimeMs);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _Parcel.readTypedObject(_reply, Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public int userOfTask(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public boolean injectStroke(int displayId, int[] xs, int[] ys, long[] times) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeIntArray(xs);
                    _data.writeIntArray(ys);
                    _data.writeLongArray(times);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    boolean _status = _reply.readInt() != 0;
                    return _status;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public int startSystemAction(int displayId, Intent intent, PendingIntent asMika) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _Parcel.writeTypedObject(_data, intent, 0);
                    _Parcel.writeTypedObject(_data, asMika, 0);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public Bundle runCommand(String command) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeString(command);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _Parcel.readTypedObject(_reply, Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public void setRestoreWish(int flags) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(flags);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public Bundle appCopyUsers() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _Parcel.readTypedObject(_reply, Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public int startAppInUser(int displayId, String packageName, int userId, boolean cold) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    _data.writeInt(cold ? 1 : 0);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public int displayOfPackageInUser(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public boolean wakeDevice() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                    boolean _status = _reply.readInt() != 0;
                    return _status;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public boolean dismissDeviceKeyguard() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                    boolean _status = _reply.readInt() != 0;
                    return _status;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public boolean enterDeviceCredential(int kind, byte[] credential) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(kind);
                    _data.writeByteArray(credential);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    boolean _status = _reply.readInt() != 0;
                    return _status;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public String getAudioModeInUser(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public boolean setAudioMutedInUser(String packageName, int userId, boolean muted) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    _data.writeInt(muted ? 1 : 0);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readInt() != 0;
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public boolean setAudioModeInUser(String packageName, int userId, String mode) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    _data.writeString(mode);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                    boolean _status = _reply.readInt() != 0;
                    return _status;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public boolean visibleOnMainScreen(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                    boolean _status = _reply.readInt() != 0;
                    return _status;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public Bundle finishDisplay(int displayId, String[] keep, String[] close) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeStringArray(keep);
                    _data.writeStringArray(close);
                    this.mRemote.transact(Stub.TRANSACTION_finishDisplay, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _Parcel.readTypedObject(_reply, Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public boolean revealDeviceCredential() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                    boolean _status = _reply.readInt() != 0;
                    return _status;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public int injectAsciiText(int displayId, int taskId, String packageName, String text) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(taskId);
                    _data.writeString(packageName);
                    _data.writeString(text);
                    this.mRemote.transact(Stub.TRANSACTION_injectAsciiText, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mibot.shell.IMikaShell
            public void destroy() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMikaShell.DESCRIPTOR);
                    this.mRemote.transact(16777115, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }
    }

    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> c) {
            if (parcel.readInt() != 0) {
                return c.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T value, int parcelableFlags) {
            if (value != null) {
                parcel.writeInt(1);
                value.writeToParcel(parcel, parcelableFlags);
            } else {
                parcel.writeInt(0);
            }
        }
    }
}
