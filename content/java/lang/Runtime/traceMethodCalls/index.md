---
title: traceMethodCalls()
compat: java.lang.Runtime#traceMethodCalls
---

# traceMethodCalls()

```java
public void traceMethodCalls(boolean enabled)
```

## 描述

> **已删除**：该成员已在后续 JDK 中删除；此处仅保留供对照旧代码。

`Runtime` 的 **`traceMethodCalls(boolean)`** 请求启用或禁用方法调用级别的调试追踪。

参数为 `true` 时，建议 Java 虚拟机在每次方法被调用时输出调试信息；追踪信息的格式以及输出目标取决于宿主环境。如果虚拟机不支持该特性，可能会忽略这个请求。参数为 `false` 时，请求虚拟机停止逐次调用的调试信息输出。

这个开关只用于虚拟机调试，正常应用代码不应依赖它；是否生效由具体实现决定。

## 参数

<dl class="api-list">
<dt><code>enabled</code></dt>
<dd><code>true</code> 表示请求启用方法调用追踪，<code>false</code> 表示请求关闭。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/Runtime/RuntimeJob056.java#traceMethodCalls-basic -->
```java
Runtime traceMethodRuntime = Runtime.getRuntime();
traceMethodRuntime.traceMethodCalls(false);
System.out.println("traceMethodCalls(false) 调用完成：请求停止方法调用追踪");
// => traceMethodCalls(false) 调用完成：请求停止方法调用追踪
traceMethodRuntime.traceMethodCalls(true);
traceMethodRuntime.traceMethodCalls(false);
System.out.println("traceMethodCalls(true) 后再调用 false 关闭追踪");
// => traceMethodCalls(true) 后再调用 false 关闭追踪
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runtime#traceMethodCalls}}

## 参见

- {{Jref java.lang.Runtime#traceInstructions}}：指令级别的追踪开关
- [`Runtime`](../index.md)：这个类型的全部成员
