---
title: estimateSize()
compat: java.util.Spliterator#estimateSize
---

# estimateSize()

```java
public abstract long estimateSize()
```

## 描述

`Spliterator` 的 **`estimateSize`** 返回一个估计值：一次 `forEachRemaining` 遍历将会遇到的元素个数。如果元素数量无限、未知，或者计算代价太高，则返回 `Long.MAX_VALUE`。

如果这个 Spliterator 报告了 {{Jref java.util.Spliterator#SIZED}} 且尚未被部分遍历或分片，或者报告了 {{Jref java.util.Spliterator#SUBSIZED}} 且尚未被部分遍历，那么这个估计值必须是完整遍历会遇到的确切元素个数。否则估计值可以任意不精确，但必须随着 `trySplit()` 的调用按约定递减。

即使不精确，一个便宜的估计值也常常有用：例如近似平衡二叉树的一个子 Spliterator 可以估计自己的元素数大约是父节点的一半；如果根 Spliterator 不维护准确计数，也可以按最大深度对应的 2 的幂来估计。

## 返回值

返回 `long`，即估计的剩余元素个数；无限、未知或计算代价太高时返回 `Long.MAX_VALUE`。它只读地估计，不会消费元素；报告了 `SIZED` 且未开始遍历时它等于精确大小。

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#estimateSize-basic -->
```java
{
Spliterator<String> sp = new ArrayList<String>(Arrays.asList("a", "b", "c", "d")).spliterator();
System.out.println("初始 estimateSize() -> " + sp.estimateSize());
// => 初始 estimateSize() -> 4
sp.tryAdvance(v -> { });
System.out.println("tryAdvance 一次后 -> " + sp.estimateSize());
// => tryAdvance 一次后 -> 3
Spliterator<String> prefix = sp.trySplit();
System.out.println("trySplit 后：原 spliterator -> " + sp.estimateSize() + "，分出的 -> " + prefix.estimateSize());
// => trySplit 后：原 spliterator -> 2，分出的 -> 1
Spliterator<String> unknown = Spliterators.spliteratorUnknownSize(
        new ArrayList<String>(Arrays.asList("a", "b")).iterator(), 0);
System.out.println("未知大小（spliteratorUnknownSize）-> " + unknown.estimateSize());
// => 未知大小（spliteratorUnknownSize）-> 9223372036854775807
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#estimateSize}}

## 参见

- {{Jref java.util.Spliterator#getExactSizeIfKnown}}：`SIZED` 时给精确值，否则 `-1`
- {{Jref java.util.Spliterator#SIZED}}：大小已知且精确的特征
- {{Jref java.util.Spliterator#SUBSIZED}}：分片后的子 Spliterator 也报告 `SIZED`
- {{Jref java.util.Spliterator#trySplit}}：分片时大小关系的约束
- [`Spliterator`](../index.md)：这个接口的全部成员
