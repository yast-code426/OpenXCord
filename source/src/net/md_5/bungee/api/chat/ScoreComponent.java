/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.api.chat;

import net.md_5.bungee.api.chat.BaseComponent;

public final class ScoreComponent
extends BaseComponent {
    private String name;
    private String objective;
    private String value = "";

    public ScoreComponent(String string, String string2) {
        this.setName(string);
        this.setObjective(string2);
    }

    public ScoreComponent(ScoreComponent scoreComponent) {
        super(scoreComponent);
        this.setName(scoreComponent.getName());
        this.setObjective(scoreComponent.getObjective());
        this.setValue(scoreComponent.getValue());
    }

    @Override
    public ScoreComponent duplicate() {
        return new ScoreComponent(this);
    }

    @Override
    protected void toPlainText(StringBuilder stringBuilder) {
        stringBuilder.append(this.value);
        super.toPlainText(stringBuilder);
    }

    @Override
    protected void toLegacyText(StringBuilder stringBuilder) {
        this.addFormat(stringBuilder);
        stringBuilder.append(this.value);
        super.toLegacyText(stringBuilder);
    }

    public String getName() {
        return this.name;
    }

    public String getObjective() {
        return this.objective;
    }

    public String getValue() {
        return this.value;
    }

    public void setName(String string) {
        this.name = string;
    }

    public void setObjective(String string) {
        this.objective = string;
    }

    public void setValue(String string) {
        this.value = string;
    }

    @Override
    public String toString() {
        return "ScoreComponent(name=" + this.getName() + ", objective=" + this.getObjective() + ", value=" + this.getValue() + ")";
    }

    public ScoreComponent(String string, String string2, String string3) {
        this.name = string;
        this.objective = string2;
        this.value = string3;
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ScoreComponent)) {
            return false;
        }
        ScoreComponent scoreComponent = (ScoreComponent)object;
        if (!scoreComponent.canEqual(this)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        String string = this.getName();
        String string2 = scoreComponent.getName();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getObjective();
        String string4 = scoreComponent.getObjective();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        String string5 = this.getValue();
        String string6 = scoreComponent.getValue();
        return !(string5 == null ? string6 != null : !string5.equals(string6));
    }

    @Override
    protected boolean canEqual(Object object) {
        return object instanceof ScoreComponent;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = super.hashCode();
        String string = this.getName();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getObjective();
        n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
        String string3 = this.getValue();
        n3 = n3 * 59 + (string3 == null ? 43 : string3.hashCode());
        return n3;
    }
}

