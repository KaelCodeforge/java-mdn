---
title: setOut()
compat: java.lang.System#setOut
---

# setOut()

```java
public static void setOut(java.io.PrintStream outputStream)
```

## 描述

`System` 的 **`setOut`** 把虚拟机的“标准”输出流 `System.out` 替换成指定的 `PrintStream`。之后所有 `System.out.println` 之类的输出都会进入新流，常用于捕获输出或把标准输出写进日志。

重定向是**全局状态**：它改的是 `System.out` 指向的流，进程里任何使用 `System.out` 的代码都会受影响。替换前后最好保存原流，用完及时恢复。如果安装了安全管理器，调用前会先以 `RuntimePermission("setIO")` 检查权限。

## 参数

<dl class="api-list">
<dt><code>outputStream</code></dt>
<dd>新的标准输出流。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且其 `checkPermission` 不允许 `RuntimePermission("setIO")` | `SecurityException` |

## 示例

**把标准输出重定向到内存缓冲区**

<!-- doctest java/lang/System/SystemJob039.java#setOut-basic -->
```java
PrintStream originalOut = System.out;
ByteArrayOutputStream outBuffer = new ByteArrayOutputStream();
PrintStream capturedOut = new PrintStream(outBuffer, true, "UTF-8");
System.setOut(capturedOut);
PrintStream redirectedOut = System.out;
redirectedOut.println("这一行写进了替换后的标准输出");
System.setOut(originalOut);
System.out.println("替换流收到的内容 -> " + outBuffer.toString("UTF-8").trim());
// => 替换流收到的内容 -> 这一行写进了替换后的标准输出
System.out.println("恢复后 System.out 是原来的流 -> " + (System.out == originalOut));
// => 恢复后 System.out 是原来的流 -> true
```
<!-- /doctest -->

替换期间从 `System.out` 写出的一行内容进到了 `ByteArrayOutputStream`；恢复原流后，`System.out` 重新指向调用前保存的原始流。

## 版本兼容性

{{Compat java.lang.System#setOut}}

## 参见

- {{Jref java.lang.System#out}}：标准输出流本身
- {{Jref java.lang.System#setErr}}：重定向标准错误输出流
- {{Jref java.lang.System#setIn}}：重定向标准输入流
- [`System`](../index.md)：这个类型的全部成员
