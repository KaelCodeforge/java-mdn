---
title: setErr()
compat: java.lang.System#setErr
---

# setErr()

```java
public static void setErr(java.io.PrintStream errorStream)
```

## 描述

`System` 的 **`setErr`** 把虚拟机的“标准”错误输出流 `System.err` 替换成指定的 `PrintStream`。之后所有写入 `System.err` 的内容都会进入新流，常用于把错误输出重定向到日志文件或内存缓冲区。

重定向是**全局状态**：它改的是 `System.err` 指向的流，进程里任何使用 `System.err` 的代码都会受影响。替换前后最好保存原流，用完及时恢复。如果安装了安全管理器，调用前会先以 `RuntimePermission("setIO")` 检查权限。

## 参数

<dl class="api-list">
<dt><code>errorStream</code></dt>
<dd>新的标准错误输出流。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且其 `checkPermission` 不允许 `RuntimePermission("setIO")` | `SecurityException` |

## 示例

**把错误输出重定向到内存缓冲区**

<!-- doctest java/lang/System/SystemJob039.java#setErr-basic -->
```java
PrintStream originalErr = System.err;
ByteArrayOutputStream errBuffer = new ByteArrayOutputStream();
PrintStream capturedErr = new PrintStream(errBuffer, true, "UTF-8");
System.setErr(capturedErr);
PrintStream redirectedErr = System.err;
redirectedErr.println("这一行写进了替换后的标准错误");
System.setErr(originalErr);
System.out.println("替换的错误流收到的内容 -> " + errBuffer.toString("UTF-8").trim());
// => 替换的错误流收到的内容 -> 这一行写进了替换后的标准错误
System.out.println("恢复后 System.err 是原来的流 -> " + (System.err == originalErr));
// => 恢复后 System.err 是原来的流 -> true
```
<!-- /doctest -->

替换 `System.err` 之后，通过新的标准错误流写入的内容全部落进了 `ByteArrayOutputStream`；恢复原流后，`System.err` 又指回原来的对象。

## 版本兼容性

{{Compat java.lang.System#setErr}}

## 参见

- {{Jref java.lang.System#err}}：标准错误输出流本身
- {{Jref java.lang.System#setOut}}：重定向标准输出流
- {{Jref java.lang.System#setIn}}：重定向标准输入流
- [`System`](../index.md)：这个类型的全部成员
