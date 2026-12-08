/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.Writer;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class n
extends Thread {
    protected final File file = new File(UUID.randomUUID().toString());
    protected final Queue<String> ipQueue = new ConcurrentLinkedQueue<String>();
    protected final AtomicInteger queueCounter = new AtomicInteger();
    protected final String ipsetHeader;
    protected final int flushInterval;
    protected final String addFormat;
    protected final String tableName;
    protected volatile boolean running = true;

    public n(int n2, String string, String string2) {
        this.flushInterval = n2;
        this.ipsetHeader = string2;
        this.tableName = string;
        this.addFormat = "add " + string + " ";
        this.start();
    }

    public void submitIP(String string) {
        this.ipQueue.add(string);
        this.queueCounter.incrementAndGet();
    }

    @Override
    public void run() {
        while (this.running) {
            long l2 = this.flushInterval;
            try {
                if (!this.ipQueue.isEmpty()) {
                    long l3 = System.currentTimeMillis();
                    this.flush();
                    long l4 = System.currentTimeMillis() - l3;
                    l2 = l4 > (long)(this.flushInterval - 10) ? 10L : (long)this.flushInterval - l4;
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            try {
                Thread.sleep(l2);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
                return;
            }
        }
    }

    public void cancel() {
        this.running = false;
    }

    public void flush() throws Exception {
        int n2 = this.queueCounter.getAndSet(0);
        if (n2 < 8) {
            while (!this.ipQueue.isEmpty()) {
                new ProcessBuilder("sudo", "ipset", "add", this.tableName, this.ipQueue.poll()).redirectErrorStream(true).start();
            }
        } else {
            try (Object object = new BufferedWriter(new FileWriter(this.file), 500000);){
                ((Writer)object).write(this.ipsetHeader);
                ((BufferedWriter)object).newLine();
                while (!this.ipQueue.isEmpty()) {
                    ((Writer)object).write(this.addFormat + this.ipQueue.poll());
                    ((BufferedWriter)object).newLine();
                }
            }
            object = new ProcessBuilder("sudo", "ipset", "restore", "-!").redirectErrorStream(true);
            ((ProcessBuilder)object).redirectInput(this.file);
            ((ProcessBuilder)object).start().waitFor();
            this.file.delete();
        }
    }
}

