/*
 * Decompiled with CFR 0.152.
 */
package me.minebuilders.xcordapi;

import java.util.ArrayList;
import java.util.List;
import me.minebuilders.xcordapi.Adapter;
import me.minebuilders.xcordapi.BypassFilter;

public class XCordAPI {
    public static void addBypassFilter(BypassFilter bypassFilter) {
        g.a().a(bypassFilter);
    }

    public static void registerBlacklistAdapter(final Adapter<List<String>> adapter) {
        n n2 = new n(200, null, null){

            @Override
            public void flush() {
                int n2 = this.queueCounter.getAndSet(0);
                if (n2 > 0) {
                    ArrayList<String> arrayList = new ArrayList<String>(n2 + 20);
                    while (!this.ipQueue.isEmpty()) {
                        arrayList.add((String)this.ipQueue.poll());
                    }
                    adapter.adapt(arrayList);
                }
            }
        };
        g.a().a(new WrappedBlacklist(n2, g.a().a()));
    }

    private static class WrappedBlacklist
    implements M {
        private final n appender;
        private final M wrappedBlacklist;

        public WrappedBlacklist(n n2, M m2) {
            this.appender = n2;
            this.wrappedBlacklist = m2;
        }

        @Override
        public boolean blacklist(String string) {
            if (this.wrappedBlacklist.blacklist(string)) {
                this.appender.submitIP(string);
                return true;
            }
            return false;
        }

        @Override
        public boolean isBlacklisted(String string) {
            return this.wrappedBlacklist.isBlacklisted(string);
        }

        @Override
        public int clear() {
            return this.wrappedBlacklist.clear();
        }

        @Override
        public boolean isEmpty() {
            return this.wrappedBlacklist.isEmpty();
        }

        @Override
        public int getEstimatedSize() {
            return this.wrappedBlacklist.getEstimatedSize();
        }
    }
}

