---
title: redirectErrorStream()
compat: java.lang.ProcessBuilder#redirectErrorStream
---

# redirectErrorStream()

```java
public boolean redirectErrorStream()
public ProcessBuilder redirectErrorStream(boolean redirectErrorStream)
```

## 描述

查询或设置该 `ProcessBuilder` 是否把标准错误合并到标准输出。初始值是 `false`。

如果这个属性为 `true`，之后通过 `start()` 启动的子进程产生的任何错误输出都会与标准输出合并，两者都可以通过 `Process.getInputStream()` 读取，这样更容易把错误消息与对应的输出关联起来。

属性为 `true` 时几条连带效果：

- 标准错误始终与标准输出发送到同一个目的地，该共同目的地可以用 {{Jref java.lang.ProcessBuilder#redirectOutput}} 重定向；
- {{Jref java.lang.ProcessBuilder#redirectError}} 设置的重定向会被忽略；
- `Process.getErrorStream()` 返回的始终是空输入流（`read` 返回 `-1`）。

属性为 `false` 时，标准输出和标准错误进入两个独立的流，分别通过 `Process.getInputStream()` 和 `Process.getErrorStream()` 读取。

## 参数

<dl class="api-list">
<dt><code>redirectErrorStream</code></dt>
<dd>新的属性值：<code>true</code> 表示把标准错误合并到标准输出，<code>false</code> 表示两者分开。</dd>
</dl>

## 返回值

- 无参 `redirectErrorStream()`：返回 `boolean`，即该 builder 当前 `redirectErrorStream` 属性的值，初始为 `false`。
- `redirectErrorStream(boolean)`：返回这个 `ProcessBuilder` 对象本身（`this`）。

## 示例

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#redirectErrorStream-basic -->
```java
ProcessBuilder mergeBuilder = new ProcessBuilder("/bin/sh", "-c", "echo out; echo err 1>&2");
System.out.println("初始 redirectErrorStream() -> " + mergeBuilder.redirectErrorStream());
// => 初始 redirectErrorStream() -> false
ProcessBuilder mergeReturned = mergeBuilder.redirectErrorStream(true);
System.out.println("redirectErrorStream(boolean) 返回 builder 本身 -> " + (mergeReturned == mergeBuilder));
// => redirectErrorStream(boolean) 返回 builder 本身 -> true
System.out.println("设置后 redirectErrorStream() -> " + mergeBuilder.redirectErrorStream());
// => 设置后 redirectErrorStream() -> true
Process mergeProcess = mergeBuilder.start();
System.out.println("合并后的输出 -> " + readOutput(mergeProcess));
// => 合并后的输出 -> out | err
System.out.println("退出码 -> " + mergeProcess.waitFor());
// => 退出码 -> 0
System.out.println("getErrorStream() 是空输入流，read() 返回 -1 -> " + (mergeProcess.getErrorStream().read() == -1));
// => getErrorStream() 是空输入流，read() 返回 -1 -> true
mergeBuilder.redirectErrorStream(false);
System.out.println("设为 false 后 -> " + mergeBuilder.redirectErrorStream());
// => 设为 false 后 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ProcessBuilder#redirectErrorStream, java.lang.ProcessBuilder#redirectErrorStream-boolean}}

## 参见

- {{Jref java.lang.ProcessBuilder#redirectError}} —— 单独设置标准错误目的地
- {{Jref java.lang.ProcessBuilder#redirectOutput}} —— 设置合并后的共同目的地
- {{Jref java.lang.ProcessBuilder#start}} —— 启动子进程时应用该属性
- [`ProcessBuilder`](../index.md) —— 这个类型的全部成员
