---
title: ProcessBuilder
compat: java.lang.ProcessBuilder
---

# ProcessBuilder

**`ProcessBuilder`** 用来创建和管理操作系统进程：每个实例保存一组进程属性（命令、环境变量、工作目录、标准 I/O 重定向等），调用 `start()` 就按这些属性启动一个新的子进程。

```java
public final class ProcessBuilder
```

## 描述

每个 `ProcessBuilder` 实例管理一组进程属性，{{Jref java.lang.ProcessBuilder#start}} 会根据这些属性创建一个新的 `Process` 实例。同一个实例可以反复调用 `start()`，用来启动属性相同或相关的多个子进程。

每个 builder 管理以下进程属性：

| 属性 | 相关成员 | 说明 |
|---|---|---|
| 命令 command | {{Jref java.lang.ProcessBuilder#command}} / [`ProcessBuilder(...)`](constructors/index.md) | 一个字符串列表，表示要调用的外部程序文件及其参数。哪些字符串列表构成合法的操作系统命令取决于系统：常见情况是每个概念上的参数占列表中的一个元素，但也有系统要求程序自己切分命令行字符串——在这样的系统上，Java 实现可能要求命令恰好包含两个元素 |
| 环境 environment | {{Jref java.lang.ProcessBuilder#environment}} | 变量名到变量值的系统相关映射。初始值是当前进程环境的一份副本（见 `System.getenv()`） |
| 工作目录 working directory | {{Jref java.lang.ProcessBuilder#directory}} | 默认是当前进程的工作目录，通常就是系统属性 `user.dir` 指定的目录 |
| 标准输入来源 | {{Jref java.lang.ProcessBuilder#redirectInput}} | 默认子进程从管道读取输入，Java 代码通过 `Process.getOutputStream()` 拿到的输出流访问这个管道。用 `redirectInput` 改向其他来源后，`Process.getOutputStream()` 返回一个**空输出流**：写方法总是抛出 `IOException`，`close` 什么也不做 |
| 标准输出与标准错误目的地 | {{Jref java.lang.ProcessBuilder#redirectOutput}}、{{Jref java.lang.ProcessBuilder#redirectError}} | 默认子进程把标准输出和标准错误写入两个管道，分别通过 `Process.getInputStream()` 与 `Process.getErrorStream()` 读取。用 `redirectOutput` / `redirectError` 改向其他目的地后，对应的流变成**空输入流**：`read` 方法总是返回 `-1`，`available` 总是返回 `0`，`close` 什么也不做 |
| redirectErrorStream 属性 | {{Jref java.lang.ProcessBuilder#redirectErrorStream}} | 初始为 `false`，标准输出和标准错误分别进入两个流。设为 `true` 后见下方说明 |

当 `redirectErrorStream` 为 `true` 时：

- 标准错误会合并到标准输出中，并且始终发送到同一个目的地，便于把错误信息和对应的正常输出对照起来；
- 标准输出与标准错误的共同目的地可以用 `redirectOutput` 重定向；
- `redirectError` 设置的重定向在创建子进程时会被忽略；
- `Process.getErrorStream()` 返回的流始终是空输入流。

修改 builder 的属性会影响之后由它的 `start()` 启动的进程，但**永远不会**影响已经启动的进程，也不会影响当前 Java 进程本身。

大部分错误检查由 `start()` 完成：你可以把对象改成一个 `start()` 必然失败的状态，例如把命令设为空列表，在真正调用 `start()` 之前并不会抛异常。

另请注意：**这个类不是线程安全的。** 如果多个线程并发访问同一个 `ProcessBuilder` 实例，并且至少有一个线程从结构上修改了某个属性，调用方必须在外部做同步。

最简单的用法是直接启动一个使用默认工作目录和环境的进程：

```java
Process p = new ProcessBuilder("myCommand", "myArg").start();
```

更完整的用法：修改环境与工作目录，把标准输出和标准错误追加到同一个日志文件：

```java
ProcessBuilder pb =
  new ProcessBuilder("myCommand", "myArg1", "myArg2");
Map<String, String> env = pb.environment();
env.put("VAR1", "myValue");
env.remove("OTHERVAR");
env.put("VAR2", env.get("VAR1") + "suffix");
pb.directory(new File("myDir"));
File log = new File("log");
pb.redirectErrorStream(true);
pb.redirectOutput(ProcessBuilder.Redirect.appendTo(log));
Process p = pb.start();
assert pb.redirectInput() == ProcessBuilder.Redirect.PIPE;
assert pb.redirectOutput().file() == log;
assert p.getInputStream().read() == -1;
```

如果想用一个**全新且明确**的环境变量集合启动进程，先调用 `Map.clear()` 清空环境映射，再放入需要的变量。

## 示例

**启动一个子进程并读取它的输出**

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#ProcessBuilder-overview -->
```java
Process overviewProcess = new ProcessBuilder("/bin/echo", "hello ProcessBuilder").start();
System.out.println("子进程输出 -> " + readOutput(overviewProcess));
// => 子进程输出 -> hello ProcessBuilder
System.out.println("退出码 -> " + overviewProcess.waitFor());
// => 退出码 -> 0
```
<!-- /doctest -->

{{Members java.lang.ProcessBuilder}}

## 版本兼容性

{{Compat java.lang.ProcessBuilder}}

{{MemberCompat java.lang.ProcessBuilder}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`Process`](../Process/index.md) —— 由 `start()` 返回的子进程对象，用来访问子进程的流、等待退出和销毁进程
- [`Runtime`](../Runtime/index.md) —— `Runtime.exec` 是另一种启动进程的旧方式
- [`ProcessHandle`](../ProcessHandle/index.md) —— 查询与终止本机进程的句柄
- [`Redirect`](Redirect/index.md) —— 子进程 I/O 重定向目标
