---
title: StackTraceElement
compat: java.lang.StackTraceElement
---

# StackTraceElement

**`StackTraceElement`** 表示栈追踪中的一个元素，也就是一个栈帧：类名、方法名、源文件名和行号。

```java
public final class StackTraceElement implements java.io.Serializable
```

## 描述

栈追踪中的一个元素，由 {{Jref java.lang.Throwable#getStackTrace}} 返回。每个元素代表一个单独的栈帧；除栈顶的那一帧外，其余栈帧都表示一次方法调用，栈顶帧表示生成该栈追踪时的执行点，通常就是与这条栈追踪对应的 `Throwable` 被创建的位置。

一个栈帧元素包含四项信息，分别通过getter读取：

| 想读取什么 | 成员 | 说明 |
|---|---|---|
| 类名 | {{Jref java.lang.StackTraceElement#getClassName}} | 全限定类名 |
| 方法名 | {{Jref java.lang.StackTraceElement#getMethodName}} | 构造器与静态初始化块分别是 `<init>`、`<clinit>` |
| 源文件名 | {{Jref java.lang.StackTraceElement#getFileName}} | 不可用时为 `null` |
| 行号 | {{Jref java.lang.StackTraceElement#getLineNumber}} | 不可用时为负数，`-2` 专指 native 方法 |
| 是否 native 方法 | {{Jref java.lang.StackTraceElement#isNativeMethod}} | 等价于行号是否等于 `-2` |

**创建与显示。** 除从异常中取得外，也可以用 [`StackTraceElement(...)`](StackTraceElement/index.md) 构造器手工创建表示某个执行点的元素，例如给 {{Jref java.lang.Throwable#setStackTrace}} 准备合成栈帧。{{Jref java.lang.StackTraceElement#toString}} 把四项信息拼成 `类名.方法名(文件名:行号)` 这样的可读字符串；文件名或行号缺失、以及 native 方法都有各自对应的格式。

**判等与哈希。** {{Jref java.lang.StackTraceElement#equals}} 按文件名、行号、类名、方法名四个字段判定两个元素是否表示同一个执行点，其中文件名的比较允许 `null`；{{Jref java.lang.StackTraceElement#hashCode}} 使用同一组字段计算，因此相等元素的哈希码必然相同。`StackTraceElement` 是 `final` 类，不可变且实现了 `java.io.Serializable`，可以在需要传递栈信息的场景中安全共享。

## 示例

**从异常中读取栈帧**

<!-- doctest java/lang/StackTraceElement/StackTraceElementJob073.java#class -->
```java
Throwable thrown = new RuntimeException("boom");
StackTraceElement[] frames = thrown.getStackTrace();
System.out.println("getStackTrace() 返回 StackTraceElement[] -> " + (frames instanceof StackTraceElement[]));
// => getStackTrace() 返回 StackTraceElement[] -> true
System.out.println("首元素是 StackTraceElement -> " + (frames[0] instanceof StackTraceElement));
// => 首元素是 StackTraceElement -> true
System.out.println("首元素类名 -> " + frames[0].getClassName());
// => 首元素类名 -> StackTraceElementJob073
System.out.println("首元素方法名 -> " + frames[0].getMethodName());
// => 首元素方法名 -> main
System.out.println("首元素文件名 -> " + frames[0].getFileName());
// => 首元素文件名 -> StackTraceElementJob073.java
```
<!-- /doctest -->

## 成员一览

{{Members java.lang.StackTraceElement}}

## 版本兼容性

{{Compat java.lang.StackTraceElement}}

{{MemberCompat java.lang.StackTraceElement}}

## 参见

- [`Throwable`](../Throwable/index.md) —— `getStackTrace()` 与 `printStackTrace()` 返回或打印栈帧
- [`StackTraceElement`](StackTraceElement/index.md) —— 手工构造栈帧元素
- [`java.lang`](../index.md) —— 本包全部类型
