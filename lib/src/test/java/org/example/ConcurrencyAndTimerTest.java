package org.example;

import org.junit.jupiter.api.Test;
import swingfx.awt.EventQueue;
import swingfx.swing.SwingUtilities;
import swingfx.swing.SwingWorker;
import swingfx.swing.Timer;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import static org.junit.jupiter.api.Assertions.*;

class ConcurrencyAndTimerTest {

    @Test
    void testSwingUtilitiesInvokeLater() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicBoolean ran = new AtomicBoolean(false);

        SwingUtilities.invokeLater(() -> {
            ran.set(true);
            latch.countDown();
        });

        assertTrue(latch.await(3, TimeUnit.SECONDS));
        assertTrue(ran.get());
    }

    @Test
    void testSwingWorker() throws Exception {
        CountDownLatch doneLatch = new CountDownLatch(1);
        AtomicInteger processedSum = new AtomicInteger(0);

        SwingWorker<String, Integer> worker = new SwingWorker<>() {
            @Override
            protected String doInBackground() throws Exception {
                publish(10, 20, 30);
                return "WorkerResult";
            }

            @Override
            protected void process(List<Integer> chunks) {
                for (int v : chunks) {
                    processedSum.addAndGet(v);
                }
            }

            @Override
            protected void done() {
                doneLatch.countDown();
            }
        };

        worker.execute();
        String result = worker.get(5, TimeUnit.SECONDS);
        assertEquals("WorkerResult", result);
        assertTrue(doneLatch.await(3, TimeUnit.SECONDS));
        assertTrue(worker.isDone());
    }
}
