---
title: stream()
compat: java.util.Collection#stream
---

# stream()

```java
public Stream<E> stream()
```

## 描述

返回以当前集合为源的一个顺序 `Stream`。

当 `spliterator()` 无法返回 `IMMUTABLE`、`CONCURRENT` 或**延迟绑定**的 spliterator 时，应当覆写这个方法（细节见 `spliterator()`）。默认实现从集合的 `Spliterator` 创建一个顺序流。

## 返回值

返回以这个集合元素为源、可能按集合迭代顺序处理的顺序 `Stream<E>`。流是惰性的，中途修改集合会影响终止操作看到的内容（取决于 spliterator 的绑定策略）。

## 示例

<!-- doctest java/util/Collection/CollectionJob058.java#stream -->
```java
Collection<String> src = Arrays.asList("a", "b", "c");
List<String> upper = src.stream().map(String::toUpperCase).collect(Collectors.toList());
System.out.println("stream map: " + upper);
// => stream map: [A, B, C]
System.out.println("stream filter count: " + src.stream().filter(s -> s.compareTo("b") > 0).count());
// => stream filter count: 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collection#stream}}

## 参见

- {{Jref java.util.Collection#parallelStream}}：可能并行的流
- {{Jref java.util.Collection#spliterator}}：流底层使用的可切分迭代器
- [`Collection`](../index.md)：这个接口的全部成员
