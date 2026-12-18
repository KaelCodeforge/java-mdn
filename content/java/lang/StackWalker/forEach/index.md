---
title: forEach()
compat: java.lang.StackWalker#forEach
---

# forEach()

```java
public void forEach(java.util.function.Consumer<? super java.lang.StackWalker.StackFrame> action)
```

## 描述

对当前线程栈帧流中的每个 `StackFrame` 执行指定动作，从调用本方法的栈顶帧开始，自顶向下遍历到栈底。

它等价于调用 `walk(s -> { s.forEach(action); return null; })`：不返回值，只把每一帧交给回调。回调拿到的 `StackFrame` 仍然受该 `StackWalker` 的 `Option` 配置影响（例如未开启反射帧时看不到反射帧，未开启 `RETAIN_CLASS_REFERENCE` 时不能从帧上取 `Class`）。

与 `walk` 一样，最顶层的那一帧就是调用 `forEach` 的方法本身，所以回调里看到的第一帧通常是当前方法。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>要对当前线程调用栈中每个 <code>StackFrame</code> 执行的动作。不能为 <code>null</code>，否则抛出 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/StackWalker/StackWalkerBasics.java#forEach -->
```java
List<String> visited = new ArrayList<>();
StackWalker.getInstance().forEach(frame -> visited.add(frame.getMethodName()));
System.out.println("forEach 首帧是当前方法: " + visited.get(0));
// => forEach 首帧是当前方法: main
System.out.println("forEach 至少访问 1 帧: " + (visited.size() >= 1));
// => forEach 至少访问 1 帧: true
```
<!-- /doctest -->

回调把每一帧的方法名收进列表：第一个访问到的是 `main` 本身，且至少会访问到当前方法这一帧。

## 版本兼容性

{{Compat java.lang.StackWalker#forEach}}

## 参见

- {{Jref java.lang.StackWalker#walk}} —— 同样遍历栈帧，但可以从流里计算并返回结果
- {{Jref java.lang.StackWalker#getInstance}} —— 创建并配置 `StackWalker`
- [`StackFrame`](../StackFrame/index.md) —— 回调拿到的单个栈帧
- [`StackWalker`](../index.md) —— 这个类型的全部成员
