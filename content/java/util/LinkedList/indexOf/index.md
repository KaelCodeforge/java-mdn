---
title: indexOf()
compat: java.util.LinkedList#indexOf
---

# indexOf()

```java
public int indexOf(Object object)
```

## 描述

`LinkedList.indexOf` 返回指定元素在链表中**第一次出现**的下标；如果链表不包含该元素则返回 `-1`。更正式地说，返回满足 `(object == null ? get(i) == null : object.equals(get(i)))` 的最小下标 `i`，不存在这样的下标时返回 `-1`。

查找从头开始线性扫描，比较使用 `equals`，并正确处理 `null`。链表允许重复元素和 `null`，所以可能出现多个匹配，这里只报告最靠前的那个。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要查找的元素，允许为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `int`：元素第一次出现的最小下标；链表中不存在该元素时返回 `-1`，不会抛异常。

## 示例

**返回第一次出现的下标；支持 <code>null</code>；不存在返回 <code>-1</code>**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#indexOf -->
```java
LinkedList<String> dup = new LinkedList<String>(Arrays.asList("甲", "乙", "甲", null));
System.out.println("indexOf(甲): " + dup.indexOf("甲") + "，indexOf(null): " + dup.indexOf(null) + "，indexOf(丙): " + dup.indexOf("丙"));
// => indexOf(甲): 0，indexOf(null): 3，indexOf(丙): -1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#indexOf}}

## 参见

- {{Jref java.util.LinkedList#lastIndexOf}}：返回最后一次出现的下标
- {{Jref java.util.LinkedList#contains}}：判断元素是否存在
- {{Jref java.util.LinkedList#remove-Object}}：移除第一个相等的元素
- [`LinkedList`](../index.md)：这个类型的全部成员
