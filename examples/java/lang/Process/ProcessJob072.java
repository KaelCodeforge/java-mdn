import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.concurrent.TimeUnit;

/** Process 的类概述与分配到的成员：构造器、destroy、destroyForcibly、exitValue、三个流、isAlive、waitFor */
public class ProcessJob072 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static String readAllLines(Process process) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream(), "UTF-8"));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            if (sb.length() > 0) {
                sb.append(" | ");
            }
            sb.append(line);
        }
        reader.close();
        return sb.toString();
    }

    public static void main(String[] args) throws Exception {
        section("class-overview");
        Process overview = new ProcessBuilder("/bin/sh", "-c", "echo hello-from-child").start();
        System.out.println("start() 返回的是 Process 的子类实例: " + (overview instanceof Process));
        System.out.println("echo 子进程的输出: " + readAllLines(overview));
        int overviewExit = overview.waitFor();
        System.out.println("退出值 0 表示正常结束: " + (overviewExit == 0));

        section("constructors");
        System.out.println("Process 是抽象类: " + Modifier.isAbstract(Process.class.getModifiers()));
        Process constructed = new ProcessBuilder("/bin/echo", "hi").start();
        System.out.println("实例由 ProcessBuilder.start() 创建: " + (constructed != null));
        constructed.waitFor();

        section("destroy");
        Process toDestroy = new ProcessBuilder("/bin/sleep", "30").start();
        System.out.println("destroy 前 isAlive: " + toDestroy.isAlive());
        toDestroy.destroy();
        int destroyExit = toDestroy.waitFor();
        System.out.println("destroy 后已结束: " + (!toDestroy.isAlive()));
        System.out.println("被终止的进程退出值非 0: " + (destroyExit != 0));

        section("destroyForcibly");
        Process toKill = new ProcessBuilder("/bin/sleep", "30").start();
        Process returned = toKill.destroyForcibly();
        System.out.println("destroyForcibly 返回自身: " + (returned == toKill));
        int killExit = toKill.waitFor();
        System.out.println("强杀后 isAlive: " + toKill.isAlive());
        System.out.println("强杀退出值非 0: " + (killExit != 0));

        section("exitValue");
        Process finished = new ProcessBuilder("/bin/sh", "-c", "exit 7").start();
        int code = finished.waitFor();
        System.out.println("exit 7 的进程 exitValue=" + code);
        Process running = new ProcessBuilder("/bin/sleep", "30").start();
        try {
            running.exitValue();
        } catch (IllegalThreadStateException ex) {
            System.out.println("进程还在运行就调 exitValue -> " + ex.getClass().getSimpleName());
        } finally {
            running.destroyForcibly();
            running.waitFor();
        }

        section("getErrorStream");
        Process withError = new ProcessBuilder("/bin/sh", "-c", "echo oops-from-stderr >&2; exit 1").start();
        BufferedReader errReader = new BufferedReader(new InputStreamReader(withError.getErrorStream(), "UTF-8"));
        System.out.println("错误流读到: " + errReader.readLine());
        errReader.close();
        System.out.println("标准输出为空: [" + readAllLines(withError) + "]");
        System.out.println("exitValue=" + withError.waitFor());

        section("getInputStream");
        Process echoing = new ProcessBuilder("/bin/sh", "-c", "echo first; echo second").start();
        System.out.println("子进程标准输出: " + readAllLines(echoing));
        System.out.println("exitValue=" + echoing.waitFor());

        section("getOutputStream");
        Process cat = new ProcessBuilder("/bin/sh", "-c", "cat").start();
        OutputStream stdin = cat.getOutputStream();
        PrintWriter writer = new PrintWriter(new OutputStreamWriter(stdin, "UTF-8"), true);
        writer.println("ping-1");
        writer.println("ping-2");
        writer.close();
        System.out.println("写入子进程标准输入后读回: " + readAllLines(cat));
        System.out.println("exitValue=" + cat.waitFor());

        section("isAlive");
        Process alive = new ProcessBuilder("/bin/sleep", "30").start();
        System.out.println("运行中 isAlive: " + alive.isAlive());
        alive.destroyForcibly();
        alive.waitFor();
        System.out.println("结束后 isAlive: " + alive.isAlive());
        Process quick = new ProcessBuilder("/bin/echo", "done").start();
        quick.waitFor();
        System.out.println("已结束的 echo 进程 isAlive: " + quick.isAlive());

        section("waitFor");
        Process exitCode = new ProcessBuilder("/bin/sh", "-c", "exit 3").start();
        int waited = exitCode.waitFor();
        System.out.println("waitFor() 返回子进程退出值: " + waited);
        Process already = new ProcessBuilder("/bin/echo", "x").start();
        already.waitFor();
        System.out.println("已结束的进程再调 waitFor() 立即返回: " + already.waitFor());

        section("waitFor-timeout");
        Process slow = new ProcessBuilder("/bin/sleep", "30").start();
        long begin = System.nanoTime();
        boolean exitedInTime = slow.waitFor(200, TimeUnit.MILLISECONDS);
        long elapsedMillis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - begin);
        System.out.println("超时前没结束返回: " + exitedInTime);
        System.out.println("大约等满了 200 毫秒: " + (elapsedMillis >= 180));
        slow.destroyForcibly();
        boolean exitedAfterKill = slow.waitFor(5, TimeUnit.SECONDS);
        System.out.println("强杀后在超时内结束返回: " + exitedAfterKill);
        Process timeoutZero = new ProcessBuilder("/bin/sleep", "30").start();
        try {
            System.out.println("未结束且超时 <= 0 立即返回: " + timeoutZero.waitFor(0, TimeUnit.MILLISECONDS));
        } finally {
            timeoutZero.destroyForcibly();
            timeoutZero.waitFor();
        }
        Process done = new ProcessBuilder("/bin/echo", "x").start();
        done.waitFor();
        System.out.println("已结束的进程立即返回 true: " + done.waitFor(1, TimeUnit.SECONDS));
        Process nullUnit = new ProcessBuilder("/bin/sleep", "30").start();
        try {
            nullUnit.waitFor(1, null);
        } catch (NullPointerException ex) {
            System.out.println("未结束的进程传入 unit 为 null -> " + ex.getClass().getSimpleName());
        } finally {
            nullUnit.destroyForcibly();
            nullUnit.waitFor();
        }
        Process interrupted = new ProcessBuilder("/bin/sleep", "30").start();
        try {
            Thread.currentThread().interrupt();
            interrupted.waitFor(5, TimeUnit.SECONDS);
        } catch (InterruptedException ex) {
            System.out.println("等待时被中断 -> " + ex.getClass().getSimpleName());
        } finally {
            interrupted.destroyForcibly();
            interrupted.waitFor();
        }
    }
}
