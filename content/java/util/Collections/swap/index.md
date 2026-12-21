---
title: swap()
compat: java.util.Collections#swap
---

# swap()

```java
public static void swap(java.util.List<?> list, int index, int otherIndex)
```

## 描述

`Collections.swap` 交换指定列表中两个下标位置的元素。如果两个下标相等，调用后列表保持不变。

它直接修改传入的列表，用法等价于手写一次“用临时变量交换两次 `set`”，但不需要关心元素类型（参数是 `List<?>`，不需要强转）。

## 参数

<dl class="api-list">
<dt><code>list</code></dt>
<dd>要在其中交换元素的列表。</dd>
<dt><code>index</code></dt>
<dd>被交换的第一个元素的下标。</dd>
<dt><code>otherIndex</code></dt>
<dd>被交换的另一个元素的下标。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index` 或 `otherIndex` 越界：小于 0，或大于等于 `list.size()` | `IndexOutOfBoundsException` |

## 示例

**交换两个位置的元素**

<!-- doctest java/util/Collections/CollectionsJob013.java#swap-basic -->
```java
List<String> letters = new ArrayList<>(Arrays.asList("a", "b", "c", "d"));
Collections.swap(letters, 0, 3);
System.out.println("swap(0, 3) = " + letters);
// => swap(0, 3) = [d, b, c, a]
Collections.swap(letters, 1, 1);
System.out.println("swap(1, 1) 不变 = " + letters);
// => swap(1, 1) 不变 = [d, b, c, a]
```
<!-- /doctest -->

**下标越界**

<!-- doctest java/util/Collections/CollectionsJob013.java#swap-out-of-range -->
```java
List<String> items = new ArrayList<>(Arrays.asList("a", "b", "c"));
try {
    Collections.swap(items, 0, 3);
} catch (IndexOutOfBoundsException e) {
    System.out.println("swap(0, 3) size=3 -> " + e.getClass().getSimpleName());
// => swap(0, 3) size=3 -> IndexOutOfBoundsException
}
try {
    Collections.swap(items, -1, 0);
} catch (IndexOutOfBoundsException e) {
    System.out.println("swap(-1, 0) -> " + e.getClass().getSimpleName());
// => swap(-1, 0) -> ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#swap}}

## 参见

- {{Jref java.util.Collections#sort}}：排序时也会用到交换
- {{Jref java.util.Collections#reverse}}：把列表倒序
- [`Collections`](../index.md)：这个类型的全部成员
