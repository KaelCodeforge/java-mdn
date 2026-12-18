---
title: empty()
compat: java.util.stream.Stream#empty
---

# empty()

```java
public static Stream<T> empty()
```

## 描述

`Stream` 的静态方法 **`empty()`** 返回一个空的顺序流，不包含任何元素。需要空流时直接用它，比新建空集合再调用 `stream()` 更直接。

## 返回值

返回一个空的顺序 `Stream<T>`。类型参数由调用处的目标类型推断，例如 `Stream.<String>empty()`；它满足流接口的全部约定：`count()` 为 0，`findFirst()`、`findAny()` 为空，匹配类操作按空集语义返回，任何中间操作之后仍是空流。

## 示例

**基本用法**

<!-- doctest java/util/stream/Stream/StreamJob033.java#empty-basic -->
```java
System.out.println("empty.count() = " + Stream.empty().count());
// => empty.count() = 0
System.out.println("empty.collect = " + Stream.empty().collect(Collectors.toList()));
// => empty.collect = []
```
<!-- /doctest -->

**空流上的各种操作**

<!-- doctest java/util/stream/Stream/StreamJob033.java#empty-operations -->
```java
System.out.println("empty.findFirst() = " + Stream.empty().findFirst());
// => empty.findFirst() = Optional.empty
System.out.println("empty.anyMatch = " + Stream.empty().anyMatch(e -> true));
// => empty.anyMatch = false
System.out.println("empty.map 后仍为空: " + Stream.<String>empty().map(String::length).collect(Collectors.toList()));
// => empty.map 后仍为空: []
```
<!-- /doctest -->

空流上 `findFirst()` 返回 `Optional.empty()`，`anyMatch` 返回 `false`；经过 `map` 等中间操作后仍是空流。

## 版本兼容性

{{Compat java.util.stream.Stream#empty}}

## 参见

- {{Jref java.util.stream.Stream#of}}：用给定元素创建流
- {{Jref java.util.stream.Stream#builder}}：逐个添加元素构建流
- {{Jref java.util.stream.Stream#count}}：空流的计数是 0
- [`Stream`](../index.md)：这个类型的全部成员
