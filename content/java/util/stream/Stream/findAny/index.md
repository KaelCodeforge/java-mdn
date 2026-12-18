---
title: findAny()
compat: java.util.stream.Stream#findAny
---

# findAny()

```java
public abstract Optional<T> findAny()
```

## 描述

`Stream` 的 **`findAny`** 返回一个描述流中某个元素的 `Optional`；流为空时返回空的 `Optional`。它是短路终端操作，拿到任意一个元素就可以结束。

这个操作的行为明确是不确定的：它可以自由选择流中的任意元素，以换取并行执行时的最大性能；代价是对同一个源多次调用可能返回不同的结果。如果需要稳定的结果，用 `findFirst()`。在无序流上 `findAny` 通常比 `findFirst` 更划算。

## 返回值

返回 `Optional<T>`：流非空时包含某个元素，流为空时是 `Optional.empty()`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 选中的元素为 `null` | `NullPointerException` |

## 示例

**单元素流与空流**

<!-- doctest java/util/stream/Stream/StreamJob033.java#findAny-basic -->
```java
System.out.println("单元素流 findAny: " + Stream.of("only").findAny());
// => 单元素流 findAny: Optional[only]
```
<!-- /doctest -->

<!-- doctest java/util/stream/Stream/StreamJob033.java#findAny-empty -->
```java
System.out.println("空流 findAny: " + Stream.<String>empty().findAny());
// => 空流 findAny: Optional.empty
```
<!-- /doctest -->

**多元素流只保证返回其中一个**

<!-- doctest java/util/stream/Stream/StreamJob033.java#findAny-multi -->
```java
Optional<String> any = Stream.of("a", "b", "c").findAny();
System.out.println("多元素流结果非空: " + any.isPresent());
// => 多元素流结果非空: true
System.out.println("结果来自原元素: " + Arrays.asList("a", "b", "c").contains(any.get()));
// => 结果来自原元素: true
```
<!-- /doctest -->

由于选择是任意的，示例只断言结果非空、且确实来自原流的元素，不写死具体返回哪一个。

**选中 null 元素**

<!-- doctest java/util/stream/Stream/StreamJob033.java#findAny-null -->
```java
try {
    Stream.of((String) null).findAny();
} catch (NullPointerException e) {
    System.out.println("选中的元素为 null: " + e.getClass().getName());
// => 选中的元素为 null: java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#findAny}}

## 参见

- {{Jref java.util.stream.Stream#findFirst}}：按遇到顺序取第一个，结果稳定
- {{Jref java.util.stream.Stream#anyMatch}}：只判断是否存在匹配元素
- {{Jref java.util.stream.Stream#filter}}：先筛选再查找
- [`Stream`](../index.md)：这个类型的全部成员
