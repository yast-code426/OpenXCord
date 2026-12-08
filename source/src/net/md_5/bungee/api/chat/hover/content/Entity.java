/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package net.md_5.bungee.api.chat.hover.content;

import lombok.NonNull;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.hover.content.Content;

public class Entity
extends Content {
    private String type;
    @NonNull
    private String id;
    private BaseComponent name;

    @Override
    public HoverEvent.Action requiredAction() {
        return HoverEvent.Action.SHOW_ENTITY;
    }

    public String getType() {
        return this.type;
    }

    @NonNull
    public String getId() {
        return this.id;
    }

    public BaseComponent getName() {
        return this.name;
    }

    public void setType(String string) {
        this.type = string;
    }

    public void setId(@NonNull String string) {
        if (string == null) {
            throw new NullPointerException("id is marked non-null but is null");
        }
        this.id = string;
    }

    public void setName(BaseComponent baseComponent) {
        this.name = baseComponent;
    }

    public Entity(String string, @NonNull String string2, BaseComponent baseComponent) {
        if (string2 == null) {
            throw new NullPointerException("id is marked non-null but is null");
        }
        this.type = string;
        this.id = string2;
        this.name = baseComponent;
    }

    @Override
    public String toString() {
        return "Entity(type=" + this.getType() + ", id=" + this.getId() + ", name=" + this.getName() + ")";
    }

    @Override
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Entity)) {
            return false;
        }
        Entity entity = (Entity)object;
        if (!entity.canEqual(this)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        String string = this.getType();
        String string2 = entity.getType();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getId();
        String string4 = entity.getId();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        BaseComponent baseComponent = this.getName();
        BaseComponent baseComponent2 = entity.getName();
        return !(baseComponent == null ? baseComponent2 != null : !((Object)baseComponent).equals(baseComponent2));
    }

    @Override
    protected boolean canEqual(Object object) {
        return object instanceof Entity;
    }

    @Override
    public int hashCode() {
        int n2 = 59;
        int n3 = super.hashCode();
        String string = this.getType();
        n3 = n3 * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getId();
        n3 = n3 * 59 + (string2 == null ? 43 : string2.hashCode());
        BaseComponent baseComponent = this.getName();
        n3 = n3 * 59 + (baseComponent == null ? 43 : ((Object)baseComponent).hashCode());
        return n3;
    }
}

