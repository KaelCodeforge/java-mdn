---
title: concat()
compat: java.util.stream.Stream#concat
---

# concat()

```java
public static Stream<T> concat(java.util.stream.Stream<? extends T> stream, java.util.stream.Stream<? extends T> otherStream)
```

## 描述

`Stream` 的静态方法 **`concat`** 创建一条**惰性拼接**的流：先包含第一条流的全部元素，再接上第二条流的全部元素。

官方提醒不要用重复拼接的方式构造含大量元素的流：对嵌套很深的拼接流访问元素可能形成很深的调用链，甚至抛出 `StackOverflowError`。元素很多时优先用 `flatMap` 或一次构造好集合再生成流。

返回的流具有以下特性：

- **惰性**：调用 `concat` 时不会消费任何一条输入流，要等终结操作启动才按需遍历；
- **有序性**：两条输入流都有序时，结果流有序，先遍历第一条流再遍历第二条流；
- **并行性**：只要有一条输入流是并行的，结果流就是并行的；
- **关闭**：关闭结果流时，两条输入流的关闭处理器都会被调用（先第一条，再第二条）。

## 参数

<dl class="api-list">
<dt><code>stream</code></dt>
<dd>第一条流，不能为 <code>null</code>。</dd>
<dt><code>otherStream</code></dt>
<dd>第二条流，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回一条表示两条输入流首尾拼接的新流。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `stream` 或 `otherStream` 为 `null` | `NullPointerException` |

## 示例

**基本拼接**

<!-- doctest java/util/stream/Stream/StreamJob033.java#concat-basic -->
```java
Stream<String> first = Stream.of("a", "b");
Stream<String> second = Stream.of("c", "d");
System.out.println("拼接结果: " + Stream.concat(first, second).collect(Collectors.toList()));
// => 拼接结果: [a, b, c, d]
```
<!-- /doctest -->

**惰性求值**

<!-- doctest java/util/stream/Stream/StreamJob033.java#concat-lazy -->
```java
List<String> evaluated = new ArrayList<>();
Stream<String> left = Stream.of("a", "b").peek(evaluated::add);
Stream<String> right = Stream.of("c", "d").peek(evaluated::add);
Stream<String> concatenated = Stream.concat(left, right);
System.out.println("concat 之后尚未求值: " + evaluated);
// => concat 之后尚未求值: []
System.out.println("终结操作结果: " + concatenated.collect(Collectors.toList())
        + "，求值记录: " + evaluated);
// => 终结操作结果: [a, b, c, d]，求值记录: [a, b, c, d]
```
<!-- /doctest -->

只调用 `concat` 时上游的 `peek` 一次都没触发；接上终结操作后，两条输入流的元素才依次被求值，顺序是先第一条、后第二条。

**关闭处理器的传播**

<!-- doctest java/util/stream/Stream/StreamJob033.java#concat-close -->
```java
StringBuilder closed = new StringBuilder();
Stream<String> withClose = Stream.concat(
        Stream.of("a").onClose(() -> closed.append("first;")),
        Stream.of("b").onClose(() -> closed.append("second;")));
withClose.close();
System.out.println("关闭 concat 流后的处理记录: " + closed);
// => 关闭 concat 流后的处理记录: first;second;
```
<!-- /doctest -->

关闭结果流时，两条输入流通过 `onClose` 注册的处理器都会被执行。

**空流**

<!-- doctest java/util/stream/Stream/StreamJob033.java#concat-empty -->
```java
System.out.println("与空流拼接: "
        + Stream.concat(Stream.of("a", "b"), Stream.<String>empty()).collect(Collectors.toList()));
// => 与空流拼接: [a, b]
System.out.println("两个空流拼接: "
        + Stream.concat(Stream.<String>empty(), Stream.<String>empty()).collect(Collectors.toList()));
// => 两个空流拼接: []
```
<!-- /doctest -->

任一或两条输入流为空时，结果就是另一条流（或空流）。

**参数为 null**

<!-- doctest java/util/stream/Stream/StreamJob033.java#concat-null -->
```java
try {
    Stream.concat(Stream.of("a"), null);
} catch (NullPointerException e) {
    System.out.println("concat(stream, null): " + e.getClass().getName());
// => concat(stream, null): java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#concat}}

## 参见

- {{Jref java.util.stream.Stream#flatMap}}：把一个元素映射成流再摊平
- {{Jref java.util.stream.Stream#limit}}：截断流长度
- {{Jref java.util.stream.Stream#builder}}：逐个添加元素构建流
- [`BaseStream`](../../BaseStream/)：`onClose` 与关闭语义
- [`Stream`](../index.md)：这个类型的全部成员
