import java.util.concurrent.CountDownLatch;

public class ThreadGroupDeprecated {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    @SuppressWarnings("deprecation")
    public static void main(String[] args) throws Exception {

        section("stop-basic");
        ThreadGroup stopGroup = new ThreadGroup("stop-demo");
        CountDownLatch stopStarted = new CountDownLatch(1);
        Thread victim = new Thread(stopGroup, () -> {
            stopStarted.countDown();
            try {
                Thread.sleep(60000);
            } catch (InterruptedException e) {
                // stop 抛出的 ThreadDeath 会直接结束线程
            }
        }, "victim");
        victim.start();
        stopStarted.await();
        stopGroup.stop();
        victim.join();
        System.out.println("stop() 后线程存活 -> " + victim.isAlive());

        section("suspend-basic");
        ThreadGroup suspendGroup = new ThreadGroup("suspend-demo");
        CountDownLatch suspendGate = new CountDownLatch(1);
        Thread suspendedWorker = new Thread(suspendGroup, () -> {
            try {
                suspendGate.await();
            } catch (InterruptedException e) {
                // 结束
            }
        }, "suspend-worker");
        suspendedWorker.start();
        suspendGroup.suspend();
        suspendGroup.resume();
        suspendGate.countDown();
        suspendedWorker.join();
        System.out.println("suspend() 后再 resume()，线程正常结束 -> " + !suspendedWorker.isAlive());

        section("resume-basic");
        ThreadGroup resumeGroup = new ThreadGroup("resume-demo");
        CountDownLatch resumeGate = new CountDownLatch(1);
        Thread resumedWorker = new Thread(resumeGroup, () -> {
            try {
                resumeGate.await();
            } catch (InterruptedException e) {
                // 结束
            }
        }, "resume-worker");
        resumedWorker.start();
        resumeGroup.suspend();
        resumeGroup.resume();
        resumeGate.countDown();
        resumedWorker.join();
        System.out.println("resume() 恢复后线程继续运行并结束 -> " + !resumedWorker.isAlive());
    }
}
