/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Ticker;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class ConnectionThrottle {
    private final LoadingCache<String, AtomicInteger> throttle;
    private final int throttleLimit;

    public ConnectionThrottle(int n2, int n3) {
        this(Ticker.systemTicker(), n2, n3);
    }

    @VisibleForTesting
    ConnectionThrottle(Ticker ticker, int n2, int n3) {
        this.throttle = CacheBuilder.newBuilder().ticker(ticker).concurrencyLevel(Runtime.getRuntime().availableProcessors()).initialCapacity(100).expireAfterWrite(n2, TimeUnit.MILLISECONDS).build(new CacheLoader<String, AtomicInteger>(){

            @Override
            public AtomicInteger load(String string) throws Exception {
                return new AtomicInteger();
            }
        });
        this.throttleLimit = n3;
    }

    public void unthrottle(SocketAddress socketAddress) {
        if (!(socketAddress instanceof InetSocketAddress)) {
            return;
        }
        InetAddress inetAddress = ((InetSocketAddress)socketAddress).getAddress();
        this.unthrottle(inetAddress.getHostAddress());
    }

    public boolean throttle(SocketAddress socketAddress) {
        if (!(socketAddress instanceof InetSocketAddress)) {
            return false;
        }
        InetAddress inetAddress = ((InetSocketAddress)socketAddress).getAddress();
        return this.throttle(inetAddress.getHostAddress());
    }

    public void unthrottle(String string) {
        AtomicInteger atomicInteger = (AtomicInteger)this.throttle.getIfPresent(string);
        if (atomicInteger != null) {
            atomicInteger.decrementAndGet();
        }
    }

    public boolean throttle(String string) {
        int n2 = this.throttle.getUnchecked(string).incrementAndGet();
        return n2 > this.throttleLimit;
    }
}

