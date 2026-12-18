---
title: peek()
compat: java.util.stream.Stream#peek
---

# peek()

```java
public abstract Stream<T> peek(java.util.function.Consumer<? super T> action)
```

## 描述

`Stream` 的 **`peek`** 返回一条与原流元素相同的流，并在每个元素被消费时顺手执行一次给定动作（`Consumer`）。它主要用于调试：想看清元素流经管道某个中间点时的样子，把 `peek` 插在那里打印即可。

这是**中间操作**：动作不是在调用 `peek` 时执行，而是在元素被下游操作消费时逐个执行，因此不经过终结操作就看不到任何输出，动作的调用次数也受短路操作影响。

在并行流中，动作可能在任意线程、元素的任意可用时刻被调用；如果动作修改了共享状态，调用方必须自己提供同步措施。正因为 `peek` 的行为依赖下游消费，正式逻辑不应依赖它产生副作用，改变数据请用 `map` 等有明确语义的操作。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>元素被从结果流中消费时执行的非干扰动作（<code>Consumer&lt;? super T&gt;</code>）。不要修改流的数据源。</dd>
</dl>

## 返回值

返回一条新的 `Stream<T>`，其元素与当前流完全相同；`action` 只是旁路执行的附加动作，不会改变元素值。原流未被消费，返回的是新流对象而不是原流本身。

## 示例

<!-- doctest java/util/stream/Stream/StreamJob034.java#peek-basic -->
```java
List<String> seen = new java.util.ArrayList<>();
List<String> upper = Stream.of("one", "two", "three")
        .filter(s -> s.length() > 3)
        .peek(s -> seen.add("过滤后: " + s))
        .map(String::toUpperCase)
        .peek(s -> seen.add("转换后: " + s))
        .collect(Collectors.toList());
System.out.println("结果 -> " + upper);
// => 结果 -> [THREE]
System.out.println("peek 记录 -> " + seen);
// => peek 记录 -> [过滤后: three, 转换后: THREE]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#peek}}

## 参见

- {{Jref java.util.stream.Stream#map}}：需要真正转换元素时用它
- {{Jref java.util.stream.Stream#filter}}：筛选元素
- {{Jref java.util.stream.Stream#forEach}}：只做终结遍历，不再往下游传元素
- [`Stream`](../index.md)：这个类型的全部成员
