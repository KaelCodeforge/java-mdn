---
title: contains()
compat: java.util.Deque#contains
---

# contains()

```java
public abstract boolean contains(Object object)
```

## 描述

`Deque` 的 **`contains`** 判断双端队列里是否包含指定元素。更正式地说，当且仅当队列中至少有一个元素 `e` 满足 `(o == null ? e == null : o.equals(e))` 时返回 `true`。

比较按 `equals` 进行，与元素在队头、队中还是队尾无关。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要在双端队列中查找的元素，可以是 <code>null</code>（若该实现允许 <code>null</code> 元素）。</dd>
</dl>

## 返回值

包含该元素时返回 `true`，否则返回 `false`；空队列对任何元素都返回 `false`。

## 异常

| 情况 | 抛出的异常（可选行为） |
|---|---|
| 指定元素的类型与这个双端队列不兼容 | `ClassCastException` |
| 指定元素为 `null` 且该实现不允许 `null` 元素 | `NullPointerException` |

这两项在 `Collection` 的可选限制里都是可选的，具体是否抛出取决于实现。

## 示例

查找存在的和不存在的元素：

<!-- doctest java/util/Deque/DequeJob041.java#contains-basic -->
```java
{
Deque<String> d = dequeOf("a", "b", "c");
System.out.println("{a,b,c} contains(b) -> " + d.contains("b"));
// => {a,b,c} contains(b) -> true
System.out.println("contains(z) -> " + d.contains("z"));
// => contains(z) -> false
System.out.println("空双端队列 contains(a) -> " + new ArrayDeque<String>().contains("a"));
// => 空双端队列 contains(a) -> false
Deque<String> dup = dequeOf("a", "a");
System.out.println("重复元素也存在 -> " + dup.contains("a"));
// => 重复元素也存在 -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#contains}}

## 参见

- {{Jref java.util.Deque#remove}}：`remove(Object)` 会删掉第一个匹配的元素
- {{Jref java.util.Deque#removeFirstOccurrence}}：同样按 `equals` 从头部找并删除
- {{Jref java.util.Deque#iterator}}：需要逐个检查时可以遍历
- [`Deque`](../index.md)：这个类型的全部成员
