---
title: subList()
compat: java.util.Vector#subList
---

# subList()

```java
public List<E> subList(int fromIndex, int toIndex)
```

## 描述

返回此列表中下标 `fromIndex`（含）到 `toIndex`（不含）之间部分的**视图**。若 `fromIndex` 与 `toIndex` 相等，返回空列表。

返回的列表由原 `Vector` 支撑，**不是拷贝**：通过返回列表做的修改会反映到原列表上，反之亦然；它支持原列表所支持的全部可选 `List` 操作。这样任何接收 `List` 的操作都能作用在区间上，省去专门的区间参数。例如删除一段区间的惯用写法是：

```java
list.subList(from, to).clear();
```

同样的思路也能用于 `indexOf`、`lastIndexOf`，以及把 `Collections` 里的算法应用到子列表上。注意：如果原列表（支撑列表）以返回列表之外的任何方式被**结构修改**（改变大小，或以会让进行中的遍历产生错误结果的方式扰动列表），返回列表的语义会变成未定义。

## 参数

<dl class="api-list">
<dt><code>fromIndex</code></dt>
<dd>子列表的起始端（包含）。</dd>
<dt><code>toIndex</code></dt>
<dd>子列表的结束端（不包含）。</dd>
</dl>

## 返回值

返回 `List<E>`，是原 `Vector` 中指定范围的视图而非新容器。通过它写入元素或 `clear()` 会直接作用于原向量；`Vector` 返回的实现是在原视图外包了一层以本向量为锁的同步列表。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 端点下标越界：`fromIndex < 0` 或 `toIndex > size()` | `IndexOutOfBoundsException` |
| 端点顺序颠倒：`fromIndex > toIndex` | `IllegalArgumentException` |

## 示例

<!-- doctest java/util/Vector/VectorOps.java#subList-basic -->
```java
Vector<String> v27 = new Vector<>(Arrays.asList("a", "b", "c", "d", "e"));
List<String> sub = v27.subList(1, 4);
System.out.println("子列表 [1, 4): " + sub);
// => 子列表 [1, 4): [b, c, d]
sub.set(0, "B");
System.out.println("改子列表影响原列表: " + v27);
// => 改子列表影响原列表: [a, B, c, d, e]
sub.clear();
System.out.println("清空子列表后原列表: " + v27);
// => 清空子列表后原列表: [a, e]
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#subList-empty-and-errors -->
```java
Vector<String> v28 = new Vector<>(Arrays.asList("a", "b", "c"));
System.out.println("空子列表: " + v28.subList(1, 1));
// => 空子列表: []
try {
    v28.subList(2, 1);
} catch (IllegalArgumentException e) {
    System.out.println("fromIndex > toIndex 抛: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
// => fromIndex > toIndex 抛: IllegalArgumentException -> fromIndex(2) > toIndex(1)
}
try {
    v28.subList(0, 5);
} catch (IndexOutOfBoundsException e) {
    System.out.println("toIndex 越界抛: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
// => toIndex 越界抛: IndexOutOfBoundsException -> toIndex = 5
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#subList}}

## 参见

- {{Jref java.util.Vector#removeRange}} —— 子类里直接按区间删除元素的 protected 方法
- {{Jref java.util.Vector#removeElementAt}} —— 删除单个下标
- [`Vector`](../index.md) —— 这个类型的全部成员
