---
title: forEach()
compat: java.util.stream.Stream#forEach
---

# forEach()

```java
public abstract void forEach(java.util.function.Consumer<? super T> action)
```

## 描述

`Stream` 的 **`forEach`** 对流中的每个元素执行给定动作，是终端操作。执行后流被消费，不再有返回值。

这个操作的行为明确是不确定的。对并行流管道，`forEach` **不保证**遵守流的遇到顺序，因为保序会牺牲并行的收益：对任意元素，动作在什么时间、在哪个线程执行都由库决定。如果动作访问共享状态，由调用方负责同步。需要按遇到顺序执行时用 `forEachOrdered`；只想观察或调试中间元素时可用 `peek`。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>非干扰的 <code>Consumer</code>，对每个元素执行一次。为 <code>null</code> 时会在求值过程中抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `action` 为 `null` | `NullPointerException` |

## 示例

**顺序流上的遍历**

<!-- doctest java/util/stream/Stream/StreamJob033.java#forEach-basic -->
```java
StringBuilder forEachResult = new StringBuilder();
Stream.of("a", "b", "c").forEach(s -> forEachResult.append(s).append(' '));
System.out.println("forEach 拼接: " + forEachResult.toString().trim());
// => forEach 拼接: a b c
```
<!-- /doctest -->

**动作为 null**

<!-- doctest java/util/stream/Stream/StreamJob033.java#forEach-null -->
```java
try {
    Stream.of("a").forEach(null);
} catch (NullPointerException e) {
    System.out.println("forEach(null): " + e.getClass().getName());
// => forEach(null): java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#forEach}}

## 参见

- {{Jref java.util.stream.Stream#forEachOrdered}}：并行时也按遇到顺序执行
- {{Jref java.util.stream.Stream#peek}}：中间操作，观察流经的元素
- {{Jref java.util.stream.Stream#collect}}：把元素收集成结果
- [`Stream`](../index.md)：这个类型的全部成员
