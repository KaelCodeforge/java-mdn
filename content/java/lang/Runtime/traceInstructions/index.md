---
title: traceInstructions()
compat: java.lang.Runtime#traceInstructions
---

# traceInstructions()

```java
public void traceInstructions(boolean enabled)
```

## 描述

> **已删除**：该成员已在后续 JDK 中删除；此处仅保留供对照旧代码。

`Runtime` 的 **`traceInstructions(boolean)`** 请求启用或禁用虚拟机指令级的调试追踪。

参数为 `true` 时，建议 Java 虚拟机在每条指令执行时输出调试信息；追踪信息的格式以及输出到文件还是其他流取决于宿主环境。如果虚拟机不支持该特性，可能会忽略这个请求。参数为 `false` 时，请求停止之前正在进行的详细指令追踪。

这个开关只用于虚拟机调试，正常应用代码不应依赖它；是否生效、输出到哪里都由具体实现决定。

## 参数

<dl class="api-list">
<dt><code>enabled</code></dt>
<dd><code>true</code> 表示请求启用指令追踪，<code>false</code> 表示请求关闭。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/Runtime/RuntimeJob056.java#traceInstructions-basic -->
```java
Runtime traceRuntime = Runtime.getRuntime();
traceRuntime.traceInstructions(false);
System.out.println("traceInstructions(false) 调用完成：请求停止指令追踪");
// => traceInstructions(false) 调用完成：请求停止指令追踪
traceRuntime.traceInstructions(true);
traceRuntime.traceInstructions(false);
System.out.println("traceInstructions(true) 后再调用 false 关闭追踪");
// => traceInstructions(true) 后再调用 false 关闭追踪
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runtime#traceInstructions}}

## 参见

- {{Jref java.lang.Runtime#traceMethodCalls}}：方法调用级别的追踪开关
- [`Runtime`](../index.md)：这个类型的全部成员
