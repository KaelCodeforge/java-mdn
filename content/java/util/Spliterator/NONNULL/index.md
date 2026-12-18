---
title: NONNULL
compat: java.util.Spliterator#NONNULL
---

# NONNULL

```java
public static final int NONNULL
```

## 描述

`Spliterator` 的 **`NONNULL`** 特征常量表示元素源保证遇到的元素**不会为 `null`**。大多数并发集合、队列和映射都报告这个特征。

它提醒客户端不必对每个元素做判空，也意味着依赖“元素为 `null`”来表示特殊语义的代码不适用于这类源。

## 字段值

类型 `int`，常量值 `0x00000100`（十进制 256），以 `static final` 声明。用 `hasCharacteristics(Spliterator.NONNULL)` 检查即可。

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#NONNULL-basic -->
```java
{
String[] names = {"a", "b"};
Spliterator<String> nonNull = Spliterators.spliterator(names, Spliterator.NONNULL | Spliterator.ORDERED);
System.out.println("带 NONNULL 特征创建 -> " + nonNull.hasCharacteristics(Spliterator.NONNULL));
// => 带 NONNULL 特征创建 -> true
Spliterator<String> plain = Spliterators.spliterator(names, Spliterator.ORDERED);
System.out.println("未声明 NONNULL -> " + plain.hasCharacteristics(Spliterator.NONNULL));
// => 未声明 NONNULL -> false
Queue<String> queue = new ConcurrentLinkedQueue<String>(Arrays.asList("x", "y"));
Spliterator<String> queueSp = queue.spliterator();
System.out.println("ConcurrentLinkedQueue 是否 NONNULL -> " + queueSp.hasCharacteristics(Spliterator.NONNULL));
// => ConcurrentLinkedQueue 是否 NONNULL -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#NONNULL}}

## 参见

- {{Jref java.util.Spliterator#CONCURRENT}}：元素源可被安全地并发修改
- {{Jref java.util.Spliterator#IMMUTABLE}}：元素源不可结构性修改
- {{Jref java.util.Spliterator#characteristics}}：读取全部特征位
- {{Jref java.util.Spliterator#hasCharacteristics}}：检查是否包含某个特征
- [`Spliterator`](../index.md)：这个接口的全部成员
