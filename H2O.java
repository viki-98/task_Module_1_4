import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Semaphore;

public class H2O {
    private final Semaphore semH = new Semaphore(2);
    private final Semaphore semO = new Semaphore(1);
    private final CyclicBarrier barrier = new CyclicBarrier(3, () -> {
                                                                    semH.release(2);
                                                                    semO.release(1);
                                                            });

    public void hydrogen(Runnable releaseHydrogen) throws InterruptedException {
        semH.acquire();
        try {
            releaseHydrogen.run();
            barrier.await();
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }

    public void oxygen(Runnable releaseOxygen) throws InterruptedException {
        semO.acquire();
        try {
            releaseOxygen.run();
            barrier.await();
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }




}

