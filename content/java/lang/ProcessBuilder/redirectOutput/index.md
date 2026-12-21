---
title: redirectOutput()
compat: java.lang.ProcessBuilder#redirectOutput
---

# redirectOutput()

```java
public ProcessBuilder.Redirect redirectOutput()
public ProcessBuilder redirectOutput(java.io.File file)
public ProcessBuilder redirectOutput(ProcessBuilder.Redirect destination)
```

## 描述

读取或设置该 `ProcessBuilder` 的标准输出目的地。之后通过这个对象的 `start()` 启动的子进程会把标准输出重定向到这个目的地。初始值是 `Redirect.PIPE`。

三种用法的区别：

- 无参 `redirectOutput()` 返回当前的标准输出目的地；
- `redirectOutput(Redirect destination)` 设置标准输出目的地。如果目的地是 `Redirect.PIPE`（初始值），子进程的标准输出可以通过 `Process.getInputStream()` 返回的输入流读取；如果设为其他任何值，`Process.getInputStream()` 会返回一个空输入流（`read` 返回 `-1`，`available` 返回 `0`，`close` 什么也不做）；
- `redirectOutput(File file)` 是便利方法，效果与 `redirectOutput(Redirect.to(file))` 完全相同；文件已存在时，原有内容会被丢弃。

如果 {{Jref java.lang.ProcessBuilder#redirectErrorStream}} 为 `true`，标准错误也会合并到标准输出，并一起发送到本方法设置的目的地。

## 参数

<dl class="api-list">
<dt><code>file</code></dt>
<dd>新的标准输出目的地文件（<code>File</code> 重载）。</dd>
<dt><code>destination</code></dt>
<dd>新的标准输出目的地（<code>Redirect</code> 重载）。</dd>
</dl>

## 返回值

- 无参 `redirectOutput()`：返回 `ProcessBuilder.Redirect`，即该 builder 当前的标准输出目的地。
- `redirectOutput(File)` 与 `redirectOutput(Redirect)`：返回这个 `ProcessBuilder` 对象本身（`this`）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 重定向不对应有效的数据目的地，即类型为 `READ` | `IllegalArgumentException` |

## 示例

**重定向到文件，并通过空输入流观察 `getInputStream()`**

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#redirectOutput-basic -->
```java
ProcessBuilder outBuilder = new ProcessBuilder("/bin/echo", "hello-output");
System.out.println("初始 redirectOutput() == PIPE -> " + (outBuilder.redirectOutput() == ProcessBuilder.Redirect.PIPE));
// => 初始 redirectOutput() == PIPE -> true
File outFile = tempFile("job068-out-", "");
try {
    ProcessBuilder outReturned = outBuilder.redirectOutput(outFile);
    System.out.println("redirectOutput(File) 返回 builder 本身 -> " + (outReturned == outBuilder));
// => redirectOutput(File) 返回 builder 本身 -> true
    System.out.println("等价于 Redirect.to(file) -> " + outBuilder.redirectOutput().equals(ProcessBuilder.Redirect.to(outFile)));
// => 等价于 Redirect.to(file) -> true
    Process outProcess = outBuilder.start();
    System.out.println("退出码 -> " + outProcess.waitFor());
// => 退出码 -> 0
    System.out.println("标准输出写入文件 -> " + readFile(outFile));
// => 标准输出写入文件 -> hello-output
    System.out.println("getInputStream() 是空输入流，read() 返回 -1 -> " + (outProcess.getInputStream().read() == -1));
// => getInputStream() 是空输入流，read() 返回 -1 -> true
} finally {
    outFile.delete();
}
```
<!-- /doctest -->

**标准输出不能使用 READ 类型的重定向**

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#redirectOutput-invalid -->
```java
ProcessBuilder invalidOutBuilder = new ProcessBuilder("/bin/echo", "x");
File dummyOut = new File("job068-dummy-out.txt");
try {
    invalidOutBuilder.redirectOutput(ProcessBuilder.Redirect.from(dummyOut));
} catch (IllegalArgumentException e) {
    System.out.println("标准输出不能用 READ 类型重定向 -> " + e.getClass().getSimpleName());
// => 标准输出不能用 READ 类型重定向 -> IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ProcessBuilder#redirectOutput, java.lang.ProcessBuilder#redirectOutput-File, java.lang.ProcessBuilder#redirectOutput-ProcessBuilderRedirect}}

## 参见

- {{Jref java.lang.ProcessBuilder#redirectError}} —— 设置标准错误目的地
- {{Jref java.lang.ProcessBuilder#redirectInput}} —— 设置标准输入来源
- {{Jref java.lang.ProcessBuilder#redirectErrorStream}} —— 把标准错误合并到标准输出
- {{Jref java.lang.ProcessBuilder#inheritIO}} —— 一次性继承当前进程的三路标准 I/O
- [`Redirect`](../Redirect/) —— 重定向目标类型与常量
- [`ProcessBuilder`](../index.md) —— 这个类型的全部成员
