import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class ProcessBuilderJob068 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static String readOutput(Process process) throws IOException {
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream(), "UTF-8"));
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

    static String readFile(File file) throws IOException {
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), "UTF-8"));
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

    static File tempFile(String prefix, String content) throws IOException {
        File file = File.createTempFile(prefix, ".txt");
        Writer writer = new OutputStreamWriter(new FileOutputStream(file), "UTF-8");
        writer.write(content);
        writer.close();
        return file;
    }

    public static void main(String[] args) throws Exception {
        section("ProcessBuilder-overview");
        Process overviewProcess = new ProcessBuilder("/bin/echo", "hello ProcessBuilder").start();
        System.out.println("子进程输出 -> " + readOutput(overviewProcess));
        System.out.println("退出码 -> " + overviewProcess.waitFor());

        section("constructors-list");
        List<String> commandList = new ArrayList<String>(Arrays.asList("/bin/echo", "first"));
        ProcessBuilder listBuilder = new ProcessBuilder(commandList);
        commandList.set(1, "second");
        System.out.println("List 构造器不复制列表 -> " + listBuilder.command());
        try {
            new ProcessBuilder((List<String>) null);
        } catch (NullPointerException e) {
            System.out.println("List 构造器传 null -> " + e.getClass().getSimpleName());
        }

        section("constructors-varargs");
        String[] parts = {"/bin/echo", "alpha"};
        ProcessBuilder varargsBuilder = new ProcessBuilder(parts);
        parts[1] = "beta";
        System.out.println("String... 构造器复制数组元素 -> " + varargsBuilder.command());
        try {
            new ProcessBuilder((String[]) null);
        } catch (NullPointerException e) {
            System.out.println("String... 构造器传 null 数组 -> " + e.getClass().getSimpleName());
        }

        section("Redirect-basic");
        ProcessBuilder.Redirect pipe = ProcessBuilder.Redirect.PIPE;
        System.out.println("PIPE.type() -> " + pipe.type());
        System.out.println("PIPE.file() 为 null -> " + (pipe.file() == null));
        System.out.println("INHERIT.type() -> " + ProcessBuilder.Redirect.INHERIT.type());
        File redirectFile = new File("job068-redirect-demo.txt");
        ProcessBuilder.Redirect fromFile = ProcessBuilder.Redirect.from(redirectFile);
        ProcessBuilder.Redirect toFile = ProcessBuilder.Redirect.to(redirectFile);
        ProcessBuilder.Redirect appendFile = ProcessBuilder.Redirect.appendTo(redirectFile);
        System.out.println("from(file).type() -> " + fromFile.type() + "，file() 是同一个 File -> " + (fromFile.file() == redirectFile));
        System.out.println("to(file).type() -> " + toFile.type());
        System.out.println("appendTo(file).type() -> " + appendFile.type());
        System.out.println("同类型同文件的 Redirect 相等 -> " + toFile.equals(ProcessBuilder.Redirect.to(new File("job068-redirect-demo.txt"))));
        ProcessBuilder redirectBuilder = new ProcessBuilder("/bin/echo", "hi");
        System.out.println("builder 默认输出重定向是 PIPE -> " + (redirectBuilder.redirectOutput() == ProcessBuilder.Redirect.PIPE));
        redirectBuilder.redirectOutput(toFile);
        System.out.println("redirectOutput(Redirect) 保存该 Redirect -> " + (redirectBuilder.redirectOutput() == toFile));
        try {
            ProcessBuilder.Redirect.from(null);
        } catch (NullPointerException e) {
            System.out.println("from(null) -> " + e.getClass().getSimpleName());
        }

        section("command-get");
        ProcessBuilder commandBuilder = new ProcessBuilder("/bin/echo", "one");
        List<String> exposed = commandBuilder.command();
        System.out.println("command() -> " + exposed);
        exposed.add("two");
        System.out.println("返回的列表不是副本，修改后 command() 变为 -> " + commandBuilder.command());

        section("command-set");
        ProcessBuilder setBuilder = new ProcessBuilder("/bin/echo", "one");
        ProcessBuilder returnedBuilder = setBuilder.command(Arrays.asList("/bin/pwd"));
        System.out.println("command(List) 返回 builder 本身 -> " + (returnedBuilder == setBuilder));
        System.out.println("设置后的 command() -> " + setBuilder.command());
        setBuilder.command("echo", "x", "y");
        System.out.println("command(String...) 设置后的 command() -> " + setBuilder.command());
        try {
            setBuilder.command((List<String>) null);
        } catch (NullPointerException e) {
            System.out.println("command(List) 传 null -> " + e.getClass().getSimpleName());
        }

        section("directory-basic");
        ProcessBuilder dirBuilder = new ProcessBuilder("/bin/pwd");
        System.out.println("初始 directory() 为 null -> " + (dirBuilder.directory() == null));
        File root = new File("/");
        ProcessBuilder dirReturned = dirBuilder.directory(root);
        System.out.println("directory(File) 返回 builder 本身 -> " + (dirReturned == dirBuilder));
        System.out.println("directory() 返回传入的 File 本身 -> " + (dirBuilder.directory() == root));
        Process pwdProcess = dirBuilder.start();
        System.out.println("子进程工作目录 -> " + readOutput(pwdProcess));
        System.out.println("退出码 -> " + pwdProcess.waitFor());
        dirBuilder.directory(null);
        System.out.println("传 null 恢复为当前进程工作目录 -> " + (dirBuilder.directory() == null));

        section("environment-modify");
        ProcessBuilder envBuilder = new ProcessBuilder("/bin/sh", "-c", "echo $JAVA_MDN_JOB068_ENV");
        Map<String, String> env = envBuilder.environment();
        env.put("JAVA_MDN_JOB068_ENV", "from-builder");
        System.out.println("System.getenv 看不到 builder 的修改 -> " + (System.getenv("JAVA_MDN_JOB068_ENV") == null));
        ProcessBuilder otherBuilder = new ProcessBuilder("/bin/echo", "other");
        System.out.println("另一个 builder 的环境独立 -> " + !otherBuilder.environment().containsKey("JAVA_MDN_JOB068_ENV"));
        Process envProcess = envBuilder.start();
        System.out.println("子进程读到的环境变量 -> " + readOutput(envProcess));
        System.out.println("退出码 -> " + envProcess.waitFor());

        section("environment-null");
        ProcessBuilder nullEnvBuilder = new ProcessBuilder("/bin/echo", "x");
        Map<String, String> nullEnv = nullEnvBuilder.environment();
        try {
            nullEnv.put(null, "value");
        } catch (NullPointerException e) {
            System.out.println("put(null, value) -> " + e.getClass().getSimpleName());
        }
        try {
            nullEnv.put("KEY", null);
        } catch (NullPointerException e) {
            System.out.println("put(key, null) -> " + e.getClass().getSimpleName());
        }

        section("inheritIO-basic");
        ProcessBuilder inheritBuilder = new ProcessBuilder("/bin/echo", "hello");
        System.out.println("初始 redirectInput() == PIPE -> " + (inheritBuilder.redirectInput() == ProcessBuilder.Redirect.PIPE));
        inheritBuilder.redirectOutput(ProcessBuilder.Redirect.to(new File("job068-inherit-out.txt")));
        ProcessBuilder inheritReturned = inheritBuilder.inheritIO();
        System.out.println("inheritIO() 返回 builder 本身 -> " + (inheritReturned == inheritBuilder));
        System.out.println("redirectInput() == INHERIT -> " + (inheritBuilder.redirectInput() == ProcessBuilder.Redirect.INHERIT));
        System.out.println("redirectOutput() == INHERIT -> " + (inheritBuilder.redirectOutput() == ProcessBuilder.Redirect.INHERIT));
        System.out.println("redirectError() == INHERIT -> " + (inheritBuilder.redirectError() == ProcessBuilder.Redirect.INHERIT));

        section("redirectError-basic");
        ProcessBuilder errBuilder = new ProcessBuilder("/bin/sh", "-c", "echo oops 1>&2");
        System.out.println("初始 redirectError() == PIPE -> " + (errBuilder.redirectError() == ProcessBuilder.Redirect.PIPE));
        File errFile = tempFile("job068-err-", "");
        try {
            ProcessBuilder errReturned = errBuilder.redirectError(errFile);
            System.out.println("redirectError(File) 返回 builder 本身 -> " + (errReturned == errBuilder));
            System.out.println("等价于 Redirect.to(file) -> " + errBuilder.redirectError().equals(ProcessBuilder.Redirect.to(errFile)));
            Process errProcess = errBuilder.start();
            System.out.println("退出码 -> " + errProcess.waitFor());
            System.out.println("标准错误写入文件 -> " + readFile(errFile));
            System.out.println("getErrorStream() 是空输入流，read() 返回 -1 -> " + (errProcess.getErrorStream().read() == -1));
        } finally {
            errFile.delete();
        }

        section("redirectError-invalid");
        ProcessBuilder invalidErrBuilder = new ProcessBuilder("/bin/echo", "x");
        File dummyErr = new File("job068-dummy-err.txt");
        try {
            invalidErrBuilder.redirectError(ProcessBuilder.Redirect.from(dummyErr));
        } catch (IllegalArgumentException e) {
            System.out.println("标准错误不能用 READ 类型重定向 -> " + e.getClass().getSimpleName());
        }

        section("redirectOutput-basic");
        ProcessBuilder outBuilder = new ProcessBuilder("/bin/echo", "hello-output");
        System.out.println("初始 redirectOutput() == PIPE -> " + (outBuilder.redirectOutput() == ProcessBuilder.Redirect.PIPE));
        File outFile = tempFile("job068-out-", "");
        try {
            ProcessBuilder outReturned = outBuilder.redirectOutput(outFile);
            System.out.println("redirectOutput(File) 返回 builder 本身 -> " + (outReturned == outBuilder));
            System.out.println("等价于 Redirect.to(file) -> " + outBuilder.redirectOutput().equals(ProcessBuilder.Redirect.to(outFile)));
            Process outProcess = outBuilder.start();
            System.out.println("退出码 -> " + outProcess.waitFor());
            System.out.println("标准输出写入文件 -> " + readFile(outFile));
            System.out.println("getInputStream() 是空输入流，read() 返回 -1 -> " + (outProcess.getInputStream().read() == -1));
        } finally {
            outFile.delete();
        }

        section("redirectOutput-invalid");
        ProcessBuilder invalidOutBuilder = new ProcessBuilder("/bin/echo", "x");
        File dummyOut = new File("job068-dummy-out.txt");
        try {
            invalidOutBuilder.redirectOutput(ProcessBuilder.Redirect.from(dummyOut));
        } catch (IllegalArgumentException e) {
            System.out.println("标准输出不能用 READ 类型重定向 -> " + e.getClass().getSimpleName());
        }

        section("redirectInput-basic");
        ProcessBuilder inBuilder = new ProcessBuilder("/bin/cat");
        System.out.println("初始 redirectInput() == PIPE -> " + (inBuilder.redirectInput() == ProcessBuilder.Redirect.PIPE));
        File inFile = tempFile("job068-in-", "hello redirectInput\n");
        try {
            ProcessBuilder inReturned = inBuilder.redirectInput(inFile);
            System.out.println("redirectInput(File) 返回 builder 本身 -> " + (inReturned == inBuilder));
            System.out.println("等价于 Redirect.from(file) -> " + inBuilder.redirectInput().equals(ProcessBuilder.Redirect.from(inFile)));
            Process inProcess = inBuilder.start();
            System.out.println("标准输入读自文件 -> " + readOutput(inProcess));
            System.out.println("退出码 -> " + inProcess.waitFor());
            try {
                inProcess.getOutputStream().write('x');
            } catch (IOException e) {
                System.out.println("getOutputStream() 是空输出流，write 抛 IOException -> " + (e instanceof IOException));
            }
        } finally {
            inFile.delete();
        }

        section("redirectInput-invalid");
        ProcessBuilder invalidInBuilder = new ProcessBuilder("/bin/cat");
        File dummyIn = new File("job068-dummy-in.txt");
        try {
            invalidInBuilder.redirectInput(ProcessBuilder.Redirect.to(dummyIn));
        } catch (IllegalArgumentException e) {
            System.out.println("标准输入不能用 WRITE 类型重定向 -> " + e.getClass().getSimpleName());
        }

        section("redirectErrorStream-basic");
        ProcessBuilder mergeBuilder = new ProcessBuilder("/bin/sh", "-c", "echo out; echo err 1>&2");
        System.out.println("初始 redirectErrorStream() -> " + mergeBuilder.redirectErrorStream());
        ProcessBuilder mergeReturned = mergeBuilder.redirectErrorStream(true);
        System.out.println("redirectErrorStream(boolean) 返回 builder 本身 -> " + (mergeReturned == mergeBuilder));
        System.out.println("设置后 redirectErrorStream() -> " + mergeBuilder.redirectErrorStream());
        Process mergeProcess = mergeBuilder.start();
        System.out.println("合并后的输出 -> " + readOutput(mergeProcess));
        System.out.println("退出码 -> " + mergeProcess.waitFor());
        System.out.println("getErrorStream() 是空输入流，read() 返回 -1 -> " + (mergeProcess.getErrorStream().read() == -1));
        mergeBuilder.redirectErrorStream(false);
        System.out.println("设为 false 后 -> " + mergeBuilder.redirectErrorStream());

        section("start-basic");
        ProcessBuilder startBuilder = new ProcessBuilder("/bin/echo", "first");
        Process firstProcess = startBuilder.start();
        System.out.println("第一次 start() 输出 -> " + readOutput(firstProcess));
        System.out.println("退出码 -> " + firstProcess.waitFor());
        startBuilder.command("/bin/echo", "second");
        Process secondProcess = startBuilder.start();
        System.out.println("同一 builder 再次 start() 输出 -> " + readOutput(secondProcess));
        System.out.println("退出码 -> " + secondProcess.waitFor());

        section("start-empty-command");
        ProcessBuilder emptyBuilder = new ProcessBuilder();
        try {
            emptyBuilder.start();
        } catch (IndexOutOfBoundsException e) {
            System.out.println("空 command 抛 IndexOutOfBoundsException 或其子类 -> " + (e instanceof IndexOutOfBoundsException));
        }

        section("start-null-element");
        ProcessBuilder nullElementBuilder = new ProcessBuilder(Arrays.asList("/bin/echo", null));
        try {
            nullElementBuilder.start();
        } catch (NullPointerException e) {
            System.out.println("command 含 null 元素 -> " + e.getClass().getSimpleName());
        }

        section("start-missing-program");
        ProcessBuilder missingBuilder = new ProcessBuilder("/no/such/program-job068");
        try {
            missingBuilder.start();
        } catch (IOException e) {
            System.out.println("程序不存在 -> IOException 或其子类 -> " + (e instanceof IOException));
        }

        section("start-bad-directory");
        ProcessBuilder badDirBuilder = new ProcessBuilder("/bin/echo", "x").directory(new File("/no/such/dir-job068"));
        try {
            badDirBuilder.start();
        } catch (IOException e) {
            System.out.println("工作目录不存在 -> IOException 或其子类 -> " + (e instanceof IOException));
        }
    }
}
