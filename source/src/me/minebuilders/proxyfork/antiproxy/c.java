/*
 * Decompiled with CFR 0.152.
 */
package me.minebuilders.proxyfork.antiproxy;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import me.minebuilders.proxyfork.antiproxy.b;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class c
implements Externalizable {
    private b a;
    private String a;
    private String b = null;
    private long a = null;

    public long a() {
        return this.a;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public b a() {
        return this.a;
    }

    public void a(b b2) {
        this.a = b2;
    }

    public void a(String string) {
        this.a = w.a(string);
    }

    public void b(String string) {
        this.b = w.a(string);
    }

    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeByte(this.a.ordinal());
        objectOutput.writeUTF(this.a);
        objectOutput.writeUTF(this.b);
        objectOutput.writeLong(this.a);
    }

    @Override
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        this.a = me.minebuilders.proxyfork.antiproxy.b.values()[objectInput.readByte()];
        this.a = w.a(objectInput.readUTF());
        this.b = w.a(objectInput.readUTF());
        this.a = objectInput.readLong();
    }
}

