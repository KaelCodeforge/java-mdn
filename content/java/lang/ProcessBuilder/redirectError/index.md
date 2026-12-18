---
title: redirectError()
compat: java.lang.ProcessBuilder#redirectError
---

# redirectError()

```java
public ProcessBuilder.Redirect redirectError()
public ProcessBuilder redirectError(java.io.File file)
public ProcessBuilder redirectError(ProcessBuilder.Redirect destination)
```

## 描述

读取或设置该 `ProcessBuilder` 的标准错误目的地。之后通过这个对象的 `start()` 启动的子进程会把标准错误发送到这个目的地。初始值是 `Redirect.PIPE`。

三种用法的区别：

- 无参 `redirectError()` 返回当前的标准错误目的地；
- `redirectError(Redirect destination)` 设置标准错误目的地。如果目的地是 `Redirect.PIPE`（初始值），子进程的错误输出可以通过 `Process.getErrorStream()` 返回的输入流读取；如果设为其他任何值，`Process.getErrorStream()` 会返回一个空输入流（`read` 返回 `-1`，`available` 返回 `0`，`close` 什么也不做）；
- `redirectError(File file)` 是便利方法，效果与 `redirectError(Redirect.to(file))` 完全相同。

注意：如果把 {{Jref java.lang.ProcessBuilder#redirectErrorStream}} 属性设为 `true`，标准错误会合并进标准输出，本方法设置的重定向在创建子进程时不生效。

## 参数

<dl class="api-list">
<dt><code>file</code></dt>
<dd>新的标准错误目的地文件（<code>File</code> 重载）。</dd>
<dt><code>destination</code></dt>
<dd>新的标准错误目的地（<code>Redirect</code> 重载）。</dd>
</dl>

## 返回值

- 无参 `redirectError()`：返回 `ProcessBuilder.Redirect`，即该 builder 当前的标准错误目的地。
- `redirectError(File)` 与 `redirectError(Redirect)`：返回这个 `ProcessBuilder` 对象本身（`this`）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 重定向不对应有效的数据目的地，即类型为 `READ` | `IllegalArgumentException` |

## 示例

**重定向到文件，并通过空输入流观察 `getErrorStream()`**

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#redirectError-basic -->
```java
ProcessBuilder errBuilder = new ProcessBuilder("/bin/sh", "-c", "echo oops 1>&2");
System.out.println("初始 redirectError() == PIPE -> " + (errBuilder.redirectError() == ProcessBuilder.Redirect.PIPE));
// => 初始 redirectError() == PIPE -> true
File errFile = tempFile("job068-err-", "");
try {
    ProcessBuilder errReturned = errBuilder.redirectError(errFile);
    System.out.println("redirectError(File) 返回 builder 本身 -> " + (errReturned == errBuilder));
// => redirectError(File) 返回 builder 本身 -> true
    System.out.println("等价于 Redirect.to(file) -> " + errBuilder.redirectError().equals(ProcessBuilder.Redirect.to(errFile)));
// => 等价于 Redirect.to(file) -> true
    Process errProcess = errBuilder.start();
    System.out.println("退出码 -> " + errProcess.waitFor());
// => 退出码 -> 0
    System.out.println("标准错误写入文件 -> " + readFile(errFile));
// => 标准错误写入文件 -> oops
    System.out.println("getErrorStream() 是空输入流，read() 返回 -1 -> " + (errProcess.getErrorStream().read() == -1));
// => getErrorStream() 是空输入流，read() 返回 -1 -> true
} finally {
    errFile.delete();
}
```
<!-- /doctest -->

**标准错误不能使用 READ 类型的重定向**

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#redirectError-invalid -->
```java
ProcessBuilder invalidErrBuilder = new ProcessBuilder("/bin/echo", "x");
File dummyErr = new File("job068-dummy-err.txt");
try {
    invalidErrBuilder.redirectError(ProcessBuilder.Redirect.from(dummyErr));
} catch (IllegalArgumentException e) {
    System.out.println("标准错误不能用 READ 类型重定向 -> " + e.getClass().getSimpleName());
// => 标准错误不能用 READ 类型重定向 -> IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ProcessBuilder#redirectError, java.lang.ProcessBuilder#redirectError-File, java.lang.ProcessBuilder#redirectError-ProcessBuilderRedirect}}

## 参见

- {{Jref java.lang.ProcessBuilder#redirectErrorStream}} —— 设为 `true` 时标准错误并入标准输出，本重定向失效
- {{Jref java.lang.ProcessBuilder#redirectOutput}} —— 设置标准输出目的地
- {{Jref java.lang.ProcessBuilder#redirectInput}} —— 设置标准输入来源
- {{Jref java.lang.ProcessBuilder#inheritIO}} —— 一次性继承当前进程的三路标准 I/O
- [`Redirect`](../Redirect/) —— 重定向目标类型与常量
- [`ProcessBuilder`](../index.md) —— 这个类型的全部成员
