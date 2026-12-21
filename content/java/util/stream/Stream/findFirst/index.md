---
title: findFirst()
compat: java.util.stream.Stream#findFirst
---

# findFirst()

```java
public abstract Optional<T> findFirst()
```

## 描述

`Stream` 的 **`findFirst`** 返回一个描述流中**第一个**元素的 `Optional`；流为空时返回空的 `Optional`。它是短路终端操作，拿到结果就停止处理后续元素。

如果流没有定义遇到顺序，则可能返回任意一个元素。在并行管道中保持「第一个」比 `findAny` 代价更高，因此只需要任意一个元素时优先用 `findAny`。

## 返回值

返回 `Optional<T>`：流非空时包含遇到顺序里的第一个元素，流为空时是 `Optional.empty()`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 选中的元素为 `null` | `NullPointerException` |

## 示例

**基本用法**

<!-- doctest java/util/stream/Stream/StreamJob033.java#findFirst-basic -->
```java
System.out.println("findFirst: " + Stream.of("a", "b", "c").findFirst());
// => findFirst: Optional[a]
System.out.println("过滤后 findFirst: " + Stream.of(1, 2, 3, 4).filter(n -> n > 2).findFirst());
// => 过滤后 findFirst: Optional[3]
```
<!-- /doctest -->

**空流**

<!-- doctest java/util/stream/Stream/StreamJob033.java#findFirst-empty -->
```java
System.out.println("空流 findFirst: " + Stream.<String>empty().findFirst());
// => 空流 findFirst: Optional.empty
```
<!-- /doctest -->

**短路：后面的元素不再处理**

<!-- doctest java/util/stream/Stream/StreamJob033.java#findFirst-short-circuit -->
```java
List<String> seenFirst = new ArrayList<>();
System.out.println("findFirst 结果: " + Stream.of("a", "b", "c").peek(seenFirst::add).findFirst()
        + "，上游被访问的元素: " + seenFirst);
// => findFirst 结果: Optional[a]，上游被访问的元素: [a]
```
<!-- /doctest -->

上游的 `peek` 只记录了 `a`，因为 `findFirst` 在拿到第一个元素后就结束了整条管道。

**首个元素为 null**

<!-- doctest java/util/stream/Stream/StreamJob033.java#findFirst-null -->
```java
try {
    Stream.of((String) null).findFirst();
} catch (NullPointerException e) {
    System.out.println("首个元素为 null: " + e.getClass().getName());
// => 首个元素为 null: java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#findFirst}}

## 参见

- {{Jref java.util.stream.Stream#findAny}}：任取一个元素，并行时更高效
- {{Jref java.util.stream.Stream#limit}}：取前 n 个元素
- {{Jref java.util.stream.Stream#anyMatch}}：只判断是否存在匹配元素
- [`Stream`](../index.md)：这个类型的全部成员
