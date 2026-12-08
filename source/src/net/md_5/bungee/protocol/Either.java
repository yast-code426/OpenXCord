/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee.protocol;

import java.util.function.Function;

public final class Either<L, R> {
    private final L left;
    private final R right;

    public boolean isLeft() {
        return this.left != null;
    }

    public boolean isRight() {
        return this.right != null;
    }

    public static <L, R> Either<L, R> left(L l2) {
        return new Either<L, Object>(l2, null);
    }

    public static <L, R> Either<L, R> right(R r2) {
        return new Either<Object, R>(null, r2);
    }

    public L getLeftOrCompute(Function<R, L> function) {
        if (this.isLeft()) {
            return this.left;
        }
        return function.apply(this.right);
    }

    public R getRightOrCompute(Function<L, R> function) {
        if (this.isRight()) {
            return this.right;
        }
        return function.apply(this.left);
    }

    public L getLeft() {
        return this.left;
    }

    public R getRight() {
        return this.right;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Either)) {
            return false;
        }
        Either either = (Either)object;
        L l2 = this.getLeft();
        L l3 = either.getLeft();
        if (l2 == null ? l3 != null : !l2.equals(l3)) {
            return false;
        }
        R r2 = this.getRight();
        R r3 = either.getRight();
        return !(r2 == null ? r3 != null : !r2.equals(r3));
    }

    public int hashCode() {
        int n2 = 59;
        int n3 = 1;
        L l2 = this.getLeft();
        n3 = n3 * 59 + (l2 == null ? 43 : l2.hashCode());
        R r2 = this.getRight();
        n3 = n3 * 59 + (r2 == null ? 43 : r2.hashCode());
        return n3;
    }

    public String toString() {
        return "Either(left=" + this.getLeft() + ", right=" + this.getRight() + ")";
    }

    private Either(L l2, R r2) {
        this.left = l2;
        this.right = r2;
    }
}

