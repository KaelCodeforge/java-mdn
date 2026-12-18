---
title: iterator()
compat: java.util.stream.BaseStream#iterator
---

# iterator()

```java
public abstract Iterator<T> iterator()
```

## 描述

`BaseStream` 的 **`iterator()`** 返回一个用于遍历这条流全部元素的 `Iterator`。这是一项**终结操作**：一旦调用，这条流就被消费，不能再进行其他流操作。

拿到迭代器后，流的元素改为通过 `hasNext()`、`next()` 逐个取出，之后用的就是老式 `Iterator` 那套写法。如果只想让流内部执行遍历，通常用 `forEach` 更直接；需要把流适配到只接受 `Iterator` 的旧 API 时，`iterator()` 就派上用场。

## 返回值

返回 `Iterator<T>`，按流的遭遇顺序逐个给出元素。调用本方法会把流标记为已消费，后续再对同一条流做终结操作（包括再次调用 `iterator()`）会抛 `IllegalStateException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 对已经执行过终结操作或已关闭的流再次调用 | `IllegalStateException` |

## 示例

**用迭代器遍历流元素**

<!-- doctest java/util/stream/BaseStream/BaseStreamJob080.java#iterator-basic -->
```java
Iterator<String> it = Stream.of("a", "b", "c").iterator();
StringBuilder sb = new StringBuilder();
while (it.hasNext()) {
    sb.append(it.next());
}
System.out.println("iterator 遍历结果 = " + sb);
// => iterator 遍历结果 = abc
Stream<String> consumed = Stream.of("x", "y");
consumed.iterator();
try {
    consumed.iterator();
} catch (IllegalStateException e) {
    System.out.println("再次取 iterator: " + e.getMessage());
// => 再次取 iterator: stream has already been operated upon or closed
}
```
<!-- /doctest -->

第一次 `iterator()` 正常拿到迭代器并依次取出 `a`、`b`、`c`；同一流上再次调用 `iterator()` 时，因为流已经被消费，抛出了 `IllegalStateException`。

## 版本兼容性

{{Compat java.util.stream.BaseStream#iterator}}

## 参见

- {{Jref java.util.stream.BaseStream#spliterator}} —— 另一个终结操作，返回支持并行拆分的遍历器
- {{Jref java.util.stream.BaseStream#onClose}} —— 遍历完可关闭流以触发清理
- [`BaseStream`](../index.md) —— 这个类型的全部成员
