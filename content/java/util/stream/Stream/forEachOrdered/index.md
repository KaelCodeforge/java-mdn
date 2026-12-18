---
title: forEachOrdered()
compat: java.util.stream.Stream#forEachOrdered
---

# forEachOrdered()

`Stream` 的 **`forEachOrdered`** 对流中的每个元素执行给定动作；如果流有定义的遇到顺序，就严格按遇到顺序执行。它是终端操作。

```java
public abstract void forEachOrdered(java.util.function.Consumer<? super T> action)
```

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>非干扰的 <code>Consumer</code>，对每个元素执行一次。为 <code>null</code> 时会在求值过程中抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

没有返回值。

## 说明

与 `forEach` 不同，`forEachOrdered` 一次只处理一个元素，并且按遇到顺序处理：对某个元素执行动作 happens-before 对后续元素执行动作。不过对任意给定元素，动作仍可能在库选择的任意线程上执行。在并行流中它保留顺序保证，但会损失部分并行带来的收益。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `action` 为 `null` | `NullPointerException` |

## 示例

**顺序流**

<!-- doctest java/util/stream/Stream/StreamJob033.java#forEachOrdered-basic -->
```java
StringBuilder orderedSb = new StringBuilder();
Stream.of("a", "b", "c").forEachOrdered(s -> orderedSb.append(s).append(' '));
System.out.println("顺序流 forEachOrdered: " + orderedSb.toString().trim());
// => 顺序流 forEachOrdered: a b c
```
<!-- /doctest -->

**并行流仍保持遇到顺序**

<!-- doctest java/util/stream/Stream/StreamJob033.java#forEachOrdered-parallel -->
```java
StringBuilder parallelSb = new StringBuilder();
Stream.of("a", "b", "c", "d").parallel().forEachOrdered(parallelSb::append);
System.out.println("并行流 forEachOrdered 仍按遇到顺序: " + parallelSb);
// => 并行流 forEachOrdered 仍按遇到顺序: abcd
```
<!-- /doctest -->

并行流的 `forEachOrdered` 仍按 `a`、`b`、`c`、`d` 的遇到顺序执行，输出顺序是确定的。

## 版本兼容性

{{Compat java.util.stream.Stream#forEachOrdered}}

## 参见

- {{Jref java.util.stream.Stream#forEach}}：并行时不保证顺序，通常更快
- {{Jref java.util.stream.Stream#peek}}：中间操作，观察流经的元素
- [`BaseStream`](../BaseStream/index.md)：`sequential`、`parallel` 与执行顺序
- [`Stream`](../index.md)：这个类型的全部成员
