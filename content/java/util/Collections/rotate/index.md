---
title: rotate()
compat: java.util.Collections#rotate
---

# rotate()

```java
public static void rotate(java.util.List<?> list, int distance)
```

## 描述

`Collections.rotate` 把指定列表中的元素按指定距离**循环移动**。调用之后，对 `0` 到 `list.size()-1` 之间的每个下标 `i`，下标 `i` 处的新元素是原来位于下标 `(i - distance) mod list.size()` 的元素。这个方法不改变列表的大小。

例如，`list` 为 `[t, a, n, k, s]` 时，调用 `Collections.rotate(list, 1)`（或 `Collections.rotate(list, -4)`）之后，`list` 变为 `[s, t, a, n, k]`。

这个方法很适合用在子列表上，在不打乱其余元素相对顺序的前提下把一段元素整体移动。例如，下面的写法把下标 `j` 处的元素向前移动到位置 `k`（`k` 必须大于或等于 `j`）：

`Collections.rotate(list.subList(j, k+1), -1)`

具体来说，若 `list` 为 `[a, b, c, d, e]`，要把下标 `1` 处的元素 `b` 向前移动两位，执行 `Collections.rotate(l.subList(1, 4), -1)`，结果列表为 `[a, c, d, b, e]`。要向前移动多个元素，增大旋转距离的绝对值；要向后移动元素，使用正的旋转距离。

实现上，如果列表较小或实现了 `RandomAccess` 接口，会先把第一个元素换到它应在的位置，再反复把被挤出的元素换到它应在的位置，直到某个被挤出的元素被换回第一个位置；必要时对第二个及后续元素重复这一过程，直到旋转完成。如果列表较大且未实现 `RandomAccess` 接口，会在下标 `-distance mod size` 处把列表拆成两个子列表视图，对每个子列表视图分别调用 `reverse`，最后对整个列表调用一次 `reverse`。两种算法的完整说明见 Jon Bentley 的 *Programming Pearls*（Addison-Wesley, 1986）第 2.3 节。

## 参数

<dl class="api-list">
<dt><code>list</code></dt>
<dd>要循环移动的列表。</dd>
<dt><code>distance</code></dt>
<dd>旋转距离。对这个值没有任何约束：可以是零、负数，也可以大于 <code>list.size()</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定列表或其列表迭代器不支持 `set` 操作（例如不可变列表） | `UnsupportedOperationException` |

## 示例

**整体旋转**

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#rotate-basic -->
```java
{
    List<String> list = new ArrayList<String>(Arrays.asList("t", "a", "n", "k", "s"));
    Collections.rotate(list, 1);
    System.out.println("rotate 1 -> " + list);
// => rotate 1 -> [s, t, a, n, k]
    Collections.rotate(list, 4);
    System.out.println("rotate 4 -> " + list);
// => rotate 4 -> [t, a, n, k, s]
    Collections.rotate(list, 0);
    System.out.println("rotate 0 -> " + list);
// => rotate 0 -> [t, a, n, k, s]
}
```
<!-- /doctest -->

**在子列表上移动单个元素**

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#rotate-sublist -->
```java
{
    List<String> list = new ArrayList<String>(Arrays.asList("a", "b", "c", "d", "e"));
    Collections.rotate(list.subList(1, 4), -1);
    System.out.println("moved b -> " + list);
// => moved b -> [a, c, d, b, e]
    List<String> unmodifiable = Collections.unmodifiableList(list);
    try {
        Collections.rotate(unmodifiable, 1);
    } catch (UnsupportedOperationException e) {
        System.out.println("unmodifiable -> " + e.getClass().getSimpleName());
// => unmodifiable -> UnsupportedOperationException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#rotate}}

## 参见

- {{Jref java.util.Collections#reverse}}：反转整个列表或子列表
- {{Jref java.util.Collections#shuffle}}：随机打乱列表
- {{Jref java.util.List#subList}}：取出子列表视图，作为旋转范围
- [`Collections`](../index.md)
