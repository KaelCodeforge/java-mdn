---
title: ORDERED
compat: java.util.Spliterator#ORDERED
---

# ORDERED

```java
public static final int ORDERED
```

## 描述

`Spliterator` 的 **`ORDERED`** 特征常量表示这个 Spliterator 的元素**有相遇顺序**（encounter order）：`trySplit` 切出的是严格前缀，`tryAdvance` 按前缀顺序逐个前进，`forEachRemaining` 按相遇顺序执行动作。

对 `Collection` 来说，如果它的 `iterator()` 文档规定了顺序，它就有相遇顺序，并且 Spliterator 的相遇顺序与文档一致；否则这个集合没有相遇顺序。例如任何 `List` 的相遇顺序都保证是索引升序，`LinkedHashSet` 是插入顺序，而 `HashSet` 这类基于哈希的集合不保证任何顺序。

报告了 `ORDERED` 的 Spliterator，其客户端在非交换（non-commutative）的并行计算中应当保留顺序约束。另外，报告 {{Jref java.util.Spliterator#SORTED}} 的 Spliterator 必须同时报告 `ORDERED`。

## 字段值

类型 `int`，常量值 `0x00000010`（十进制 16），以 `static final` 声明。用 `hasCharacteristics(Spliterator.ORDERED)` 检查即可，也可以自己按位与：`(spliterator.characteristics() & Spliterator.ORDERED) != 0`。

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#ORDERED-basic -->
```java
{
Spliterator<String> listSp = new ArrayList<String>(Arrays.asList("a", "b", "c")).spliterator();
System.out.println("ArrayList 的 spliterator 是否 ORDERED -> " + listSp.hasCharacteristics(Spliterator.ORDERED));
// => ArrayList 的 spliterator 是否 ORDERED -> true
List<String> visited = new ArrayList<String>();
listSp.forEachRemaining(visited::add);
System.out.println("按相遇顺序遍历 -> " + visited);
// => 按相遇顺序遍历 -> [a, b, c]
Spliterator<String> linkedSp = new LinkedHashSet<String>(Arrays.asList("c", "a", "b")).spliterator();
System.out.println("LinkedHashSet 的 spliterator 是否 ORDERED -> " + linkedSp.hasCharacteristics(Spliterator.ORDERED));
// => LinkedHashSet 的 spliterator 是否 ORDERED -> true
List<String> linkedVisited = new ArrayList<String>();
linkedSp.forEachRemaining(linkedVisited::add);
System.out.println("LinkedHashSet 按插入顺序遍历 -> " + linkedVisited);
// => LinkedHashSet 按插入顺序遍历 -> [c, a, b]
Spliterator<String> hashSp = new HashSet<String>(Arrays.asList("a", "b", "c")).spliterator();
System.out.println("HashSet 的 spliterator 是否 ORDERED -> " + hashSp.hasCharacteristics(Spliterator.ORDERED));
// => HashSet 的 spliterator 是否 ORDERED -> false
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#ORDERED}}

## 参见

- {{Jref java.util.Spliterator#DISTINCT}}：每个元素都互不相同
- {{Jref java.util.Spliterator#SORTED}}：相遇顺序遵循某种排序，隐含 `ORDERED`
- {{Jref java.util.Spliterator#characteristics}}：读取全部特征位
- {{Jref java.util.Spliterator#hasCharacteristics}}：检查是否包含某个特征
- [`Spliterator`](../index.md)：这个接口的全部成员
