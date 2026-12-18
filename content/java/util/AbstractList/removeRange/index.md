---
title: removeRange()
compat: java.util.AbstractList#removeRange
---

# removeRange()

```java
protected void removeRange(int fromIndex, int toIndex)
```

## 描述

`removeRange(int fromIndex, int toIndex)` 从此列表中删除索引在 `[fromIndex, toIndex)` 范围内的所有元素：包含 `fromIndex`，不包含 `toIndex`。后继元素向左移动（索引减小），列表长度减少 `toIndex - fromIndex` 个元素；如果 `toIndex == fromIndex`，这个操作没有任何效果。

这个方法由本列表及其子列表的 `clear()` 调用。重写它以利用列表内部的存储结构，可以**显著**提升 `clear` 的性能。

`AbstractList` 的默认实现：取得一个定位在 `fromIndex` 之前的列表迭代器（`listIterator(fromIndex)`），反复调用 `ListIterator.next()` 再调用 `ListIterator.remove()`，直到整个范围被删完。注意：如果 `ListIterator.remove()` 本身需要线性时间，这个默认实现就需要平方级时间。

## 参数

<dl class="api-list">
<dt><code>fromIndex</code></dt>
<dd>要删除的第一个元素的索引（包含）。</dd>
<dt><code>toIndex</code></dt>
<dd>要删除的最后一个元素之后的索引（不包含）。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**直接删除一个范围**

`ArrayBacked` 暴露了一个调用 `super.removeRange(fromIndex, toIndex)` 的公开方法：

<!-- doctest java/util/AbstractList/AbstractListJob060.java#removeRange-basic -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙", "丁", "戊"));
list.removeRangePublic(1, 3);
System.out.println("removeRange(1, 3) 后: " + list);
// => removeRange(1, 3) 后: [甲, 丁, 戊]
ArrayBacked<String> same = new ArrayBacked<String>(Arrays.asList("甲", "乙"));
same.removeRangePublic(1, 1);
System.out.println("removeRange(1, 1) 无效果: " + same);
// => removeRange(1, 1) 无效果: [甲, 乙]
```
<!-- /doctest -->

**`clear()` 通过 `removeRange` 工作**

`TrackingList` 重写了 `removeRange` 记录调用参数，再委托回 `AbstractList` 的默认实现；可以看到 `clear()` 传入的正是 `(0, size())`：

<!-- doctest java/util/AbstractList/AbstractListJob060.java#removeRange-clear -->
```java
TrackingList<String> list = new TrackingList<String>(Arrays.asList("甲", "乙", "丙"));
list.clear();
System.out.println("clear 调用 removeRange 次数: " + list.rangeCalls);
// => clear 调用 removeRange 次数: 1
System.out.println("传入范围: (" + list.lastFrom + ", " + list.lastTo + ")");
// => 传入范围: (0, 3)
System.out.println("clear 后内容: " + list + "，size: " + list.size());
// => clear 后内容: []，size: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractList#removeRange}}

## 参见

- {{Jref java.util.AbstractList#clear}}: 默认实现调用 `removeRange(0, size())`
- {{Jref java.util.AbstractList#remove}}: 默认 `removeRange` 内部通过迭代器逐个调用它
- {{Jref java.util.AbstractList#subList}}: 重写 `removeRange` 同样能加速子列表的 `clear`
- [`AbstractList`](../index.md): 这个类型的全部成员
