---
title: getExactSizeIfKnown()
compat: java.util.Spliterator#getExactSizeIfKnown
---

# getExactSizeIfKnown()

```java
public long getExactSizeIfKnown()
```

## 描述

`Spliterator` 的 **`getExactSizeIfKnown`** 是一个便捷方法：如果这个 Spliterator 报告了 {{Jref java.util.Spliterator#SIZED}}，就返回 `estimateSize()` 的结果；否则返回 `-1`。

默认实现就是 `(characteristics() & SIZED) == 0 ? -1L : estimateSize()`。它让调用方用一个方法就能判断“大小是否已知”，而不必先查特征位再决定要不要调用 `estimateSize()`。注意返回值 `-1` 只表示**大小未知**，并不代表元素个数为负；未知大小也不等于无限，实际可能仍有有限个元素，例如 `Spliterators.spliteratorUnknownSize` 创建出来的 Spliterator。

## 返回值

返回 `long`：报告了 `SIZED` 时返回当前 `estimateSize()` 的值（此时是精确的剩余元素个数）；没有报告 `SIZED` 时返回 `-1`。方法只读，不消费元素，也不改变 Spliterator 的状态。

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#getExactSizeIfKnown-basic -->
```java
{
Spliterator<String> sized = new ArrayList<String>(Arrays.asList("a", "b", "c")).spliterator();
System.out.println("SIZED 的 spliterator -> " + sized.getExactSizeIfKnown());
// => SIZED 的 spliterator -> 3
sized.tryAdvance(v -> { });
System.out.println("消费一个后 -> " + sized.getExactSizeIfKnown());
// => 消费一个后 -> 2
Spliterator<String> unknown = Spliterators.spliteratorUnknownSize(
        new ArrayList<String>(Arrays.asList("a", "b")).iterator(), 0);
System.out.println("非 SIZED 的 spliterator -> " + unknown.getExactSizeIfKnown());
// => 非 SIZED 的 spliterator -> -1
System.out.println("此时 estimateSize() -> " + unknown.estimateSize());
// => 此时 estimateSize() -> 9223372036854775807
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#getExactSizeIfKnown}}

## 参见

- {{Jref java.util.Spliterator#estimateSize}}：未检查特征时的通用估计值
- {{Jref java.util.Spliterator#SIZED}}：决定本方法返回精确值还是 `-1` 的特征
- {{Jref java.util.Spliterator#characteristics}}：直接读取特征位
- [`Spliterator`](../index.md)：这个接口的全部成员
