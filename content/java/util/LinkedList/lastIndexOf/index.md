---
title: lastIndexOf()
compat: java.util.LinkedList#lastIndexOf
---

# lastIndexOf()

```java
public int lastIndexOf(Object object)
```

## 描述

`LinkedList.lastIndexOf` 返回指定元素在链表中**最后一次出现**的下标；如果链表不包含该元素则返回 `-1`。更正式地说，返回满足 `(object == null ? get(i) == null : object.equals(get(i)))` 的最大下标 `i`，不存在这样的下标时返回 `-1`。

查找从链表尾部向前线性扫描，比较使用 `equals`，并正确处理 `null`。因此越靠后的重复元素越先被找到，但返回的仍然是普通的正向数组下标。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要查找的元素，允许为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `int`：元素最后一次出现的最大下标；链表中不存在该元素时返回 `-1`，不会抛异常。

## 示例

**返回最后一次出现的下标；支持 <code>null</code>；不存在返回 <code>-1</code>**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#lastIndexOf -->
```java
System.out.println("lastIndexOf(甲): " + dup.lastIndexOf("甲") + "，lastIndexOf(null): " + dup.lastIndexOf(null) + "，lastIndexOf(丙): " + dup.lastIndexOf("丙"));
// => lastIndexOf(甲): 2，lastIndexOf(null): 3，lastIndexOf(丙): -1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#lastIndexOf}}

## 参见

- {{Jref java.util.LinkedList#indexOf}}：返回第一次出现的下标
- {{Jref java.util.LinkedList#contains}}：判断元素是否存在
- {{Jref java.util.LinkedList#descendingIterator}}：从尾部向头部遍历链表
- [`LinkedList`](../index.md)：这个类型的全部成员
