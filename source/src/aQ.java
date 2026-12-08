/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class aQ
extends Enum<aQ> {
    public static final /* enum */ aQ a = new aQ(new aN().a("https://pomf2.lain.la/upload.php").a());
    public static final /* enum */ aQ b = new aQ(new aN().a("https://catbox.moe/user/api.php").a((multipartEntityBuilder, file) -> multipartEntityBuilder.addTextBody("reqtype", "fileupload").addBinaryBody("fileToUpload", file)).a(string -> string).a());
    private final aM a;
    private static final /* synthetic */ aQ[] a;

    public static aQ[] values() {
        return (aQ[])a.clone();
    }

    public static aQ valueOf(String string) {
        return Enum.valueOf(aQ.class, string);
    }

    private aQ(aM aM2) {
        this.a = aM2;
    }

    public aM a() {
        return this.a;
    }

    private static /* synthetic */ aQ[] a() {
        return new aQ[]{a, b};
    }

    static {
        a = aQ.a();
    }
}

