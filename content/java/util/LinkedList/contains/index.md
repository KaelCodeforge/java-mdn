---
title: contains()
compat: java.util.LinkedList#contains
---

# contains()

```java
public boolean contains(Object object)
```

## 描述

`LinkedList.contains` 判断链表是否包含指定元素。更正式地说：当且仅当链表中至少存在一个元素 `e` 满足 `(object == null ? e == null : object.equals(e))` 时返回 `true`。查找从头到尾线性扫描，比较用的是 `equals` 而不是 `==`，并正确处理 `null`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要在链表中检查是否存在的元素，允许为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：链表中存在与该参数相等的元素时返回 `true`，否则返回 `false`。链表为空或参数不在链表中时返回 `false`。

## 示例

**按 <code>equals</code> 比较；链表里有 <code>null</code> 时 <code>contains(null)</code> 返回 <code>true</code>**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#contains -->
```java
LinkedList<String> has = new LinkedList<String>(Arrays.asList("甲", "乙", null));
System.out.println("contains(乙): " + has.contains("乙") + "，contains(丙): " + has.contains("丙") + "，contains(null): " + has.contains(null));
// => contains(乙): true，contains(丙): false，contains(null): true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#contains}}

## 参见

- {{Jref java.util.LinkedList#indexOf}}：返回元素第一次出现的下标
- {{Jref java.util.LinkedList#lastIndexOf}}：返回元素最后一次出现的下标
- {{Jref java.util.LinkedList#remove-Object}}：移除第一个相等的元素
- [`LinkedList`](../index.md)：这个类型的全部成员
