---
title: exec()
compat: java.lang.Runtime#exec
---

# exec()

```java
public Process exec(String command)
public Process exec(String[] commandArray)
public Process exec(String command, String[] environment)
public Process exec(String[] commandArray, String[] environment)
public Process exec(String command, String[] environment, java.io.File directory)
public Process exec(String[] commandArray, String[] environment, java.io.File directory)
```

## 描述

> **已废弃**：`Runtime.exec` 系列方法已废弃，新代码应改用 `ProcessBuilder` 启动子进程。

`Runtime` 的 **`exec`** 系列方法在一个单独的进程中执行指定的系统命令，共 6 个重载：既可以传一整条命令字符串，也可以传命令与参数数组；还可以附带环境变量数组和工作目录。

各重载之间的关系：

| 调用形式 | 等价于 |
|---|---|
| `exec(command)` | `exec(command, null, null)` |
| `exec(commandArray)` | `exec(commandArray, null, null)` |
| `exec(command, environment)` | `exec(command, environment, null)` |
| `exec(commandArray, environment)` | `exec(commandArray, environment, null)` |
| `exec(command, environment, directory)` | 先把 `command` 按 `StringTokenizer` 切成词数组，再调用 `exec(commandArray, environment, directory)` |

最完整的重载把 `commandArray` 当作命令行各词元组成的数组，把 `environment` 当作 `名称=值` 形式的环境变量数组来创建新进程。需要注意：

- `commandArray` 必须是合法的操作系统命令，具体哪些命令合法取决于系统，但至少是非空且元素非 `null` 的字符串列表；
- `environment` 为 `null` 时，子进程继承当前进程的环境变量设置；某些操作系统可能需要一组最小的系统环境变量才能启动进程，因此子进程可能继承超出显式指定环境之外的变量；
- 如需修改环境变量后启动进程，更推荐使用 `ProcessBuilder.start()`；
- 工作目录由 `directory` 指定，为 `null` 时继承当前进程的工作目录；
- 如果存在安全管理器，会以 `commandArray` 的第一个元素调用其 `checkExec`，可能抛 `SecurityException`；
- 启动操作系统进程高度依赖平台：程序文件找不到、无权访问、工作目录不存在等情况都会抛出异常，具体类型随系统而异，但一定是 `IOException` 的子类。

## 参数

<dl class="api-list">
<dt><code>command</code></dt>
<dd>要执行的系统命令字符串。三参数字符串重载会按 <code>StringTokenizer</code> 的默认规则把它拆成命令词元，不做额外的字符类别处理。</dd>
<dt><code>commandArray</code></dt>
<dd>包含要调用的命令及其参数的字符串数组，第一个元素是命令本身，其余是参数。</dd>
<dt><code>environment</code></dt>
<dd>字符串数组，每个元素是 <code>名称=值</code> 格式的环境变量设置；传 <code>null</code> 表示子进程继承当前进程的环境。</dd>
<dt><code>directory</code></dt>
<dd>子进程的工作目录；传 <code>null</code> 表示继承当前进程的工作目录。</dd>
</dl>

## 返回值

返回一个新的 `Process` 对象，用于管理该子进程：读取它的标准输入输出、等待它结束、获取退出码或销毁它。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且它的 `checkExec` 不允许创建子进程 | `SecurityException` |
| 发生 I/O 错误，或子进程启动失败（程序不存在、无权访问、工作目录不存在等） | `IOException` |
| `command` 或 `commandArray` 为 `null`；`commandArray` 的某个元素为 `null`；`environment` 的某个元素为 `null` | `NullPointerException` |
| 字符串形式的 `command` 为空串 | `IllegalArgumentException` |
| `commandArray` 是空数组（长度为 0） | `IndexOutOfBoundsException` |

## 示例

**执行整条命令字符串**

`exec(String)` 把字符串按空白切成词元后交给系统执行，输出通过 `Process` 的标准输出流读取。

<!-- doctest java/lang/Runtime/RuntimeJob056.java#exec-string -->
```java
Runtime execRuntime = Runtime.getRuntime();
Process echo = execRuntime.exec("/bin/echo hello Runtime");
System.out.println("exec(String) 输出 -> " + readOutput(echo));
// => exec(String) 输出 -> hello Runtime
System.out.println("退出码 -> " + echo.waitFor());
// => 退出码 -> 0
```
<!-- /doctest -->

**命令与参数数组**

参数里含空格时用数组形式可以避免被错误地拆分。

<!-- doctest java/lang/Runtime/RuntimeJob056.java#exec-array -->
```java
Process arrayEcho = Runtime.getRuntime().exec(new String[] {"/bin/echo", "alpha", "beta"});
System.out.println("exec(String[]) 输出 -> " + readOutput(arrayEcho));
// => exec(String[]) 输出 -> alpha beta
System.out.println("退出码 -> " + arrayEcho.waitFor());
// => 退出码 -> 0
```
<!-- /doctest -->

**指定环境变量**

<!-- doctest java/lang/Runtime/RuntimeJob056.java#exec-env -->
```java
Process envEcho = Runtime.getRuntime().exec(
        new String[] {"/bin/sh", "-c", "echo $RUNTIME_JOB056"},
        new String[] {"RUNTIME_JOB056=from-exec"});
System.out.println("子进程读到的环境变量 -> " + readOutput(envEcho));
// => 子进程读到的环境变量 -> from-exec
System.out.println("退出码 -> " + envEcho.waitFor());
// => 退出码 -> 0
```
<!-- /doctest -->

**指定工作目录**

<!-- doctest java/lang/Runtime/RuntimeJob056.java#exec-directory -->
```java
Process pwd = Runtime.getRuntime().exec(new String[] {"/bin/pwd"}, null, new File("/"));
System.out.println("子进程工作目录 -> " + readOutput(pwd));
// => 子进程工作目录 -> /
System.out.println("退出码 -> " + pwd.waitFor());
// => 退出码 -> 0
```
<!-- /doctest -->

**非法参数与启动失败**

<!-- doctest java/lang/Runtime/RuntimeJob056.java#exec-errors -->
```java
Runtime errorRuntime = Runtime.getRuntime();
try {
    errorRuntime.exec((String) null);
} catch (NullPointerException e) {
    System.out.println("command 为 null -> " + e.getClass().getSimpleName());
// => command 为 null -> NullPointerException
}
try {
    errorRuntime.exec("");
} catch (IllegalArgumentException e) {
    System.out.println("command 为空串 -> " + e.getClass().getSimpleName() + "：" + e.getMessage());
// => command 为空串 -> IllegalArgumentException：Empty command
}
try {
    errorRuntime.exec(new String[0]);
} catch (IndexOutOfBoundsException e) {
    System.out.println("commandArray 为空数组 -> " + e.getClass().getSimpleName());
// => commandArray 为空数组 -> ArrayIndexOutOfBoundsException
}
try {
    errorRuntime.exec(new String[] {"/no/such/program-job056"});
} catch (IOException e) {
    System.out.println("程序不存在 -> 抛出 IOException 或其子类 -> " + (e instanceof IOException));
// => 程序不存在 -> 抛出 IOException 或其子类 -> true
}
try {
    errorRuntime.exec(new String[] {"/bin/echo", "x"}, new String[] {null});
} catch (NullPointerException e) {
    System.out.println("environment 含 null 元素 -> " + e.getClass().getSimpleName());
// => environment 含 null 元素 -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runtime#exec-String, java.lang.Runtime#exec-String-2, java.lang.Runtime#exec-String-String, java.lang.Runtime#exec-String-String-2, java.lang.Runtime#exec-String-String-File, java.lang.Runtime#exec-String-String-File-2}}

## 参见

- [`ProcessBuilder`](../../ProcessBuilder/)：设置环境与工作目录后启动进程的推荐方式，还可重定向输入输出
- [`Process`](../../Process/)：`exec` 返回的子进程句柄
- {{Jref java.lang.Runtime#exit}}：终止当前虚拟机
