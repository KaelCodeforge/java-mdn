---
title: redirectInput()
compat: java.lang.ProcessBuilder#redirectInput
---

# redirectInput()

```java
public ProcessBuilder.Redirect redirectInput()
public ProcessBuilder redirectInput(java.io.File file)
public ProcessBuilder redirectInput(ProcessBuilder.Redirect source)
```

## 描述

读取或设置该 `ProcessBuilder` 的标准输入来源。之后通过这个对象的 `start()` 启动的子进程会从这个来源获取标准输入。初始值是 `Redirect.PIPE`。

三种用法的区别：

- 无参 `redirectInput()` 返回当前的标准输入来源；
- `redirectInput(Redirect source)` 设置标准输入来源。如果来源是 `Redirect.PIPE`（初始值），子进程的标准输入可以通过 `Process.getOutputStream()` 返回的输出流写入；如果设为其他任何值，`Process.getOutputStream()` 会返回一个空输出流：写方法总是抛出 `IOException`，`close` 什么也不做；
- `redirectInput(File file)` 是便利方法，效果与 `redirectInput(Redirect.from(file))` 完全相同。

## 参数

<dl class="api-list">
<dt><code>file</code></dt>
<dd>新的标准输入来源文件（<code>File</code> 重载）。</dd>
<dt><code>source</code></dt>
<dd>新的标准输入来源（<code>Redirect</code> 重载）。</dd>
</dl>

## 返回值

- 无参 `redirectInput()`：返回 `ProcessBuilder.Redirect`，即该 builder 当前的标准输入来源。
- `redirectInput(File)` 与 `redirectInput(Redirect)`：返回这个 `ProcessBuilder` 对象本身（`this`）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 重定向不对应有效的数据来源，即类型为 `WRITE` 或 `APPEND` | `IllegalArgumentException` |

## 示例

**从文件读取标准输入，并通过空输出流观察 `getOutputStream()`**

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#redirectInput-basic -->
```java
ProcessBuilder inBuilder = new ProcessBuilder("/bin/cat");
System.out.println("初始 redirectInput() == PIPE -> " + (inBuilder.redirectInput() == ProcessBuilder.Redirect.PIPE));
// => 初始 redirectInput() == PIPE -> true
File inFile = tempFile("job068-in-", "hello redirectInput\n");
try {
    ProcessBuilder inReturned = inBuilder.redirectInput(inFile);
    System.out.println("redirectInput(File) 返回 builder 本身 -> " + (inReturned == inBuilder));
// => redirectInput(File) 返回 builder 本身 -> true
    System.out.println("等价于 Redirect.from(file) -> " + inBuilder.redirectInput().equals(ProcessBuilder.Redirect.from(inFile)));
// => 等价于 Redirect.from(file) -> true
    Process inProcess = inBuilder.start();
    System.out.println("标准输入读自文件 -> " + readOutput(inProcess));
// => 标准输入读自文件 -> hello redirectInput
    System.out.println("退出码 -> " + inProcess.waitFor());
// => 退出码 -> 0
    try {
        inProcess.getOutputStream().write('x');
    } catch (IOException e) {
        System.out.println("getOutputStream() 是空输出流，write 抛 IOException -> " + (e instanceof IOException));
// => getOutputStream() 是空输出流，write 抛 IOException -> true
    }
} finally {
    inFile.delete();
}
```
<!-- /doctest -->

**标准输入不能使用 WRITE 类型的重定向**

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#redirectInput-invalid -->
```java
ProcessBuilder invalidInBuilder = new ProcessBuilder("/bin/cat");
File dummyIn = new File("job068-dummy-in.txt");
try {
    invalidInBuilder.redirectInput(ProcessBuilder.Redirect.to(dummyIn));
} catch (IllegalArgumentException e) {
    System.out.println("标准输入不能用 WRITE 类型重定向 -> " + e.getClass().getSimpleName());
// => 标准输入不能用 WRITE 类型重定向 -> IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ProcessBuilder#redirectInput, java.lang.ProcessBuilder#redirectInput-File, java.lang.ProcessBuilder#redirectInput-ProcessBuilderRedirect}}

## 参见

- {{Jref java.lang.ProcessBuilder#redirectOutput}} —— 设置标准输出目的地
- {{Jref java.lang.ProcessBuilder#redirectError}} —— 设置标准错误目的地
- {{Jref java.lang.ProcessBuilder#inheritIO}} —— 一次性继承当前进程的三路标准 I/O
- [`Redirect`](../Redirect/) —— 重定向目标类型与常量
- [`ProcessBuilder`](../index.md) —— 这个类型的全部成员
