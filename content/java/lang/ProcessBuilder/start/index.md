---
title: start()
compat: java.lang.ProcessBuilder#start
---

# start()

```java
public Process start()
```

## 描述

使用该 `ProcessBuilder` 的属性启动一个新的操作系统进程，返回用于管理这个子进程的 `Process` 对象。

新进程会执行 {{Jref java.lang.ProcessBuilder#command}} 给出的命令与参数，使用 {{Jref java.lang.ProcessBuilder#directory}} 给出的工作目录，以及 {{Jref java.lang.ProcessBuilder#environment}} 给出的进程环境。

这个方法会检查命令是否是合法的操作系统命令。哪些命令合法取决于系统，但至少要求命令是一个**非空**且元素**均不为 `null`** 的字符串列表。某些操作系统还可能需要一组最小的系统相关环境变量才能启动进程，因此子进程的环境可能比 builder 的 `environment()` 多出一些额外设置。

启动操作系统进程与系统高度相关，常见失败原因包括：

- 找不到操作系统程序文件；
- 无权访问该程序文件；
- 工作目录不存在。

出现这些情况会抛出异常，具体异常类型取决于系统，但始终是 `IOException` 的子类。

如果存在安全管理器，它的 `checkExec` 方法会以命令数组的第一个元素为参数被调用，这可能抛出 `SecurityException`。

同一个 `ProcessBuilder` 可以反复调用 `start()`，每次都会创建一个新的子进程。启动之后对该 builder 的修改**不会影响**已经返回的 `Process`。另外，大部分错误检查都推迟到 `start()` 时才做：例如把命令设为空列表，直到调用 `start()` 才会抛异常。

## 返回值

返回 `Process`，一个用于管理新子进程的 `Process` 对象，可用来读取子进程的输出/错误流、向子进程输入流写入数据、等待子进程结束以及销毁子进程。每次调用 `start()` 都返回一个新的 `Process`，代表一个新启动的子进程。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 命令列表中的某个元素为 `null` | `NullPointerException` |
| 命令是空列表（大小为 0） | `IndexOutOfBoundsException` |
| 存在安全管理器，且不允许创建子进程；或标准输入被重定向自文件而 `checkRead` 拒绝读取该文件；或标准输出/标准错误被重定向到文件而 `checkWrite` 拒绝写入该文件 | `SecurityException` |
| 发生 I/O 错误（例如找不到程序文件、无权访问、工作目录不存在） | `IOException` |

## 示例

**启动子进程、读取输出并反复使用同一个 builder**

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#start-basic -->
```java
ProcessBuilder startBuilder = new ProcessBuilder("/bin/echo", "first");
Process firstProcess = startBuilder.start();
System.out.println("第一次 start() 输出 -> " + readOutput(firstProcess));
// => 第一次 start() 输出 -> first
System.out.println("退出码 -> " + firstProcess.waitFor());
// => 退出码 -> 0
startBuilder.command("/bin/echo", "second");
Process secondProcess = startBuilder.start();
System.out.println("同一 builder 再次 start() 输出 -> " + readOutput(secondProcess));
// => 同一 builder 再次 start() 输出 -> second
System.out.println("退出码 -> " + secondProcess.waitFor());
// => 退出码 -> 0
```
<!-- /doctest -->

**命令为空列表**

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#start-empty-command -->
```java
ProcessBuilder emptyBuilder = new ProcessBuilder();
try {
    emptyBuilder.start();
} catch (IndexOutOfBoundsException e) {
    System.out.println("空 command 抛 IndexOutOfBoundsException 或其子类 -> " + (e instanceof IndexOutOfBoundsException));
// => 空 command 抛 IndexOutOfBoundsException 或其子类 -> true
}
```
<!-- /doctest -->

**命令列表含 null 元素**

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#start-null-element -->
```java
ProcessBuilder nullElementBuilder = new ProcessBuilder(Arrays.asList("/bin/echo", null));
try {
    nullElementBuilder.start();
} catch (NullPointerException e) {
    System.out.println("command 含 null 元素 -> " + e.getClass().getSimpleName());
// => command 含 null 元素 -> NullPointerException
}
```
<!-- /doctest -->

**程序文件不存在**

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#start-missing-program -->
```java
ProcessBuilder missingBuilder = new ProcessBuilder("/no/such/program-job068");
try {
    missingBuilder.start();
} catch (IOException e) {
    System.out.println("程序不存在 -> IOException 或其子类 -> " + (e instanceof IOException));
// => 程序不存在 -> IOException 或其子类 -> true
}
```
<!-- /doctest -->

**工作目录不存在**

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#start-bad-directory -->
```java
ProcessBuilder badDirBuilder = new ProcessBuilder("/bin/echo", "x").directory(new File("/no/such/dir-job068"));
try {
    badDirBuilder.start();
} catch (IOException e) {
    System.out.println("工作目录不存在 -> IOException 或其子类 -> " + (e instanceof IOException));
// => 工作目录不存在 -> IOException 或其子类 -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ProcessBuilder#start}}

## 参见

- {{Jref java.lang.ProcessBuilder#command}} —— 子进程执行的程序与参数
- {{Jref java.lang.ProcessBuilder#directory}} —— 子进程的工作目录
- {{Jref java.lang.ProcessBuilder#environment}} —— 子进程的环境变量
- {{Jref java.lang.ProcessBuilder#redirectErrorStream}} —— 合并标准错误与标准输出
- [`Process`](../../Process/) —— 返回的子进程对象
- [`ProcessBuilder`](../index.md) —— 这个类型的全部成员
