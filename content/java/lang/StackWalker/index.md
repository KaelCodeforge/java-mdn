---
title: StackWalker
compat: java.lang.StackWalker
---

# StackWalker

**`StackWalker`** 是按需遍历当前线程调用栈的工具：通过 `walk` 或 `forEach` 取得一个只含真实调用帧的流，可以只取前几层、按条件过滤，不必像 `getStackTrace` 那样一次性生成整份栈数组。

## 描述

官方 javadoc 的定义：`StackWalker` 是一个栈遍历器。`options` 用于配置 `StackWalker` 获取哪些栈帧信息：默认收集类名和方法信息，但不收集 `Class` 引用；可以通过 `Option.DROP_METHOD_INFO` 选项丢弃方法信息，通过 `RETAIN_CLASS_REFERENCE` 选项保留 `Class` 对象，反射 API 和实现类的栈帧默认被隐藏。

`walk` 方法为当前线程打开一个顺序的 `StackFrame` 流，并把给定的函数应用到这条流上。流里的栈帧按顺序排列：从最顶层的帧（生成栈时的执行点）到最底层的帧。`walk` 返回时这条流会被关闭；如果试图复用已关闭的流，会抛出 `IllegalStateException`。

之所以传入一个 `Function<Stream<StackFrame>, T>` 而不是直接返回 `Stream<StackFrame>`，是因为虚拟机可以重组线程的控制栈（例如反优化），函数式入参让访问发生在一个稳定的栈视图里。流的并行执行是关闭的，流水线只在当前线程上执行。

```java
public final class StackWalker
```

`StackWalker` 用一组 `Option` 配置要收集哪些栈帧信息：

| 选项 | 作用 |
|---|---|
| {{Jref java.lang.StackWalker#Option}} 默认 | 收集类名和方法信息，但不保留 `Class` 引用；反射帧与实现类帧被隐藏 |
| `RETAIN_CLASS_REFERENCE` | 保留 `Class` 对象，`StackFrame.getDeclaringClass()` 与 `getCallerClass()` 才可用 |
| `DROP_METHOD_INFO` | 丢弃方法名、行号、字节码索引、源文件名等与方法有关的信息 |
| `SHOW_REFLECT_FRAMES` | 显示反射帧，包括 `Method.invoke`、`Constructor.newInstance` 及其反射实现类 |
| `SHOW_HIDDEN_FRAMES` | 显示所有隐藏帧（包含反射帧以及其他实现相关的帧） |

`StackWalker` 是线程安全的：多个线程可以共享同一个 `StackWalker` 对象，各自遍历自己的栈。除特别说明外，向 `StackWalker` 的任何方法传 `null` 都会抛出 `NullPointerException`。

和 `Thread.getStackTrace()` / `Throwable.getStackTrace()` 相比，它的优势在于**按需**：可以 `limit` 只取前几帧、用 `anyMatch` 提前停止，也不会在内存里垫一份中间数组。

常用入口：

| 想做的事 | 成员 |
|---|---|
| 取得遍历器 | {{Jref java.lang.StackWalker#getInstance}} |
| 在回调里读取栈帧流并返回结果 | {{Jref java.lang.StackWalker#walk}} |
| 逐帧执行动作，不返回值 | {{Jref java.lang.StackWalker#forEach}} |
| 直接取得调用者的 `Class` | {{Jref java.lang.StackWalker#getCallerClass}} |
| 单个栈帧的信息 | [`StackFrame`](StackFrame/index.md) |
| 配置选项 | [`Option`](Option/index.md) |

## 示例

<!-- doctest java/lang/StackWalker/StackWalkerBasics.java#class-walk -->
```java
System.out.println("从深到浅: " + outerWalk());
// => 从深到浅: [StackWalkerBasics.innerWalk, StackWalkerBasics.outerWalk, StackWalkerBasics.main]
```
<!-- /doctest -->

`innerWalk` 调用 `walk`，`outerWalk` 再调用 `innerWalk`，`main` 调用 `outerWalk`：流里从深到浅依次是 `innerWalk`、`outerWalk`、`main`，最顶层的那一帧正是调用 `walk` 的方法。

{{Members java.lang.StackWalker}}

## 版本兼容性

{{Compat java.lang.StackWalker}}

{{MemberCompat java.lang.StackWalker}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`Throwable`](../Throwable/index.md) —— `getStackTrace()` 生成完整的栈追踪数组
- [`Thread`](../Thread/index.md) —— `getStackTrace()` 是更早的整栈快照入口
- [`StackTraceElement`](../StackTraceElement/index.md) —— `StackFrame.toStackTraceElement()` 转换后的对象类型
