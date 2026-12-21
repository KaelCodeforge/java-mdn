---
title: subList()
compat: java.util.ArrayList#subList
---

# subList()

```java
public List<E> subList(int fromIndex, int toIndex)
```

## 描述

`ArrayList` 的 **`subList`** 返回 `[fromIndex, toIndex)` 这一段，返回的**不是拷贝，而是视图**——它背后还是同一个列表。

这是最容易出事的地方：「视图」意味着改子列表就是改原列表，原列表变化子列表也跟着变。要一份独立快照，得自己复制：`new ArrayList<>(list.subList(a, b))`。

视图对原列表的影响是双向的：

| 对视图的操作 | 对原列表的影响 |
|---|---|
| `get` / `set` | 直接读写原列表对应位置 |
| `add` | 插到原列表对应位置，长度 +1 |
| `remove` / `clear` | 删掉原列表对应区间的元素 |
| 原列表被结构性修改后再用视图 | `ConcurrentModificationException` |

## 参数

<dl class="api-list">
<dt><code>fromIndex</code></dt>
<dd>起始下标，<strong>包含</strong>，取值 <code>0..size()</code>。</dd>
<dt><code>toIndex</code></dt>
<dd>结束下标，<strong>不包含</strong>，取值 <code>fromIndex..size()</code>。</dd>
</dl>

## 返回值

返回一个 `List<E>` 视图（不是拷贝），长度恒为 `toIndex - fromIndex`，背后还是原列表；对视图或原列表的修改会互相反映。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `fromIndex > toIndex` | `IllegalArgumentException` |
| `fromIndex < 0` 或 `toIndex > size()` | `IndexOutOfBoundsException` |

`fromIndex == toIndex` 是合法的空视图。

## 示例

**视图和原列表联动**

<!-- doctest java/util/ArrayList/Iterate.java#sub-list -->
```java
ArrayList<String> all = new ArrayList<String>(Arrays.asList("a", "b", "c", "d"));
List<String> view = all.subList(1, 3);
System.out.println("subList(1, 3) = " + view);
// => subList(1, 3) = [b, c]
view.set(0, "B");
System.out.println("改视图，原 list 跟着变: " + all);
// => 改视图，原 list 跟着变: [a, B, c, d]
view.clear();
System.out.println("清空视图 = 删掉原 list 这一段: " + all);
// => 清空视图 = 删掉原 list 这一段: [a, d]
```
<!-- /doctest -->

`view.set(0, "B")` 之后原列表里下标 1 变成 `B`；`view.clear()` 直接把原列表这一段删掉了，原列表只剩 `[a, d]`。

**删除一段的惯用写法**

```java
list.subList(1, 3).clear();    // 删掉下标 1、2
```

比「倒着循环 remove」干净得多。

**要大写、要快照、要可序列化**

```java
List<String> copy = new ArrayList<>(list.subList(1, 3));   // 真正独立的一段
```

## 版本兼容性

{{Compat java.util.ArrayList#subList}}

## 参见

- {{Jref java.util.ArrayList#clone}} —— 复制整个列表
- {{Jref java.util.ArrayList#toArray}} —— 想拿一段数组时用它配 `Arrays.copyOfRange`
- {{Jref java.util.ArrayList#remove}} —— 只想删一个元素
