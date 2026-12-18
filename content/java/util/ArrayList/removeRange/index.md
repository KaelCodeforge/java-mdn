---
title: removeRange()
compat: java.util.ArrayList#removeRange
---

# removeRange()

```java
protected void removeRange(int value, int other)
```

## 描述

`ArrayList` 的 **`removeRange(int, int)`** 是受保护的实例方法，删除列表中指定下标区间 `[fromIndex, toIndex)` 内的全部元素，区间左闭右开。

- 被删除区间内的元素全部移除，之后的元素整体左移（下标相应减小），列表长度减少 `toIndex - fromIndex`。
- 当 `toIndex == fromIndex` 时区间为空，操作不产生任何效果。
- 这是 `protected` 方法，不能在外部直接对一个 `ArrayList` 实例调用；子类可以继承它，或在子类里公开一个转发方法把自己暴露出去。`ArrayList` 内部的 `subList` 视图在删除区间时也会调用它。
- 和逐个调用 `remove(int)` 相比，一次删除连续区间只做一次数组搬移，效率更高。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>起始下标 <code>fromIndex</code>（包含）。</dd>
<dt><code>other</code></dt>
<dd>结束下标 <code>toIndex</code>（不包含）。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `fromIndex` 或 `toIndex` 越界（`fromIndex < 0`、`fromIndex >= size()`、`toIndex > size()` 或 `toIndex < fromIndex`） | `IndexOutOfBoundsException` |

## 示例

**删除中间区间**

<!-- doctest java/util/ArrayList/ArrayListRemoveRangeDemo.java#removeRange-basic -->
```java
RemovableList<String> list = new RemovableList<String>(Arrays.asList("a", "b", "c", "d", "e"));
System.out.println("删除前 -> " + list);
// => 删除前 -> [a, b, c, d, e]
list.dropRange(1, 3);
System.out.println("removeRange(1, 3) 后 -> " + list);
// => removeRange(1, 3) 后 -> [a, d, e]
System.out.println("size() -> " + list.size());
// => size() -> 3
```
<!-- /doctest -->

**空区间不产生效果**

<!-- doctest java/util/ArrayList/ArrayListRemoveRangeDemo.java#removeRange-empty-range -->
```java
// ArrayList.removeRange 在 fromIndex == toIndex 时不删除任何元素
RemovableList<String> same = new RemovableList<String>(Arrays.asList("a", "b", "c"));
same.dropRange(1, 1);
System.out.println("fromIndex == toIndex 时 -> " + same);
// => fromIndex == toIndex 时 -> [a, b, c]
```
<!-- /doctest -->

**删除到列表末尾**

<!-- doctest java/util/ArrayList/ArrayListRemoveRangeDemo.java#removeRange-to-end -->
```java
// ArrayList.removeRange 的 toIndex 可以等于 size()
RemovableList<String> tail = new RemovableList<String>(Arrays.asList("a", "b", "c", "d"));
tail.dropRange(2, 4);
System.out.println("removeRange(2, 4) 后 -> " + tail);
// => removeRange(2, 4) 后 -> [a, b]
```
<!-- /doctest -->

**越界抛出 IndexOutOfBoundsException**

<!-- doctest java/util/ArrayList/ArrayListRemoveRangeDemo.java#removeRange-out-of-range -->
```java
// ArrayList.removeRange 的 toIndex 超过 size() 时抛出 IndexOutOfBoundsException
RemovableList<String> bad = new RemovableList<String>(Arrays.asList("a", "b", "c"));
try {
    bad.dropRange(0, 5);
} catch (IndexOutOfBoundsException e) {
    System.out.println("toIndex 大于 size() 抛出 IndexOutOfBoundsException 的子类 -> "
            + (e instanceof IndexOutOfBoundsException));
// => toIndex 大于 size() 抛出 IndexOutOfBoundsException 的子类 -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayList#removeRange}}

## 参见

- {{Jref java.util.ArrayList#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ArrayList#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`ArrayList`](../index.md) —— 这个类型的全部成员
