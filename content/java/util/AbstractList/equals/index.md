---
title: equals()
compat: java.util.AbstractList#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

`equals(Object)` 把指定对象与当前列表比较是否相等：当且仅当指定对象也是一个列表（`instanceof List`）、两个列表大小相同、且所有对应位置的元素都相等时返回 `true`。两个元素 `e1` 与 `e2` 相等是指 `(e1 == null ? e2 == null : e1.equals(e2))`。换句话说，两个列表只要包含相同顺序的相同元素就相等，与具体的列表实现类无关。

默认实现先检查 `object == this`，是则返回 `true`；再检查它是不是 `List`，不是则返回 `false`；然后用两个 `listIterator()` 同步遍历并逐一比较元素，任何一对不相等或有一方先遍历完都返回 `false`，全部走完才返回 `true`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与此列表比较相等性的对象，可以是任意类型，包括 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：是同一个对象，或与另一个 `List` 元素、顺序、长度都一致时返回 `true`；`null`、非 `List`、长度不同、顺序不同或元素不同时返回 `false`，不抛异常。

## 示例

**不同实现按内容比较**

<!-- doctest java/util/AbstractList/AbstractListJob060.java#equals-compare -->
```java
List<String> fixed = Arrays.asList("甲", "乙", "丙");
ArrayBacked<String> ours = new ArrayBacked<String>(fixed);
System.out.println("与 Arrays.asList 相等: " + ours.equals(fixed));
// => 与 Arrays.asList 相等: true
System.out.println("与 ArrayList 相等: " + ours.equals(new ArrayList<String>(fixed)));
// => 与 ArrayList 相等: true
System.out.println("与 LinkedList 相等: " + ours.equals(new LinkedList<String>(fixed)));
// => 与 LinkedList 相等: true
System.out.println("顺序不同相等: " + ours.equals(Arrays.asList("乙", "甲", "丙")));
// => 顺序不同相等: false
System.out.println("元素不同相等: " + ours.equals(Arrays.asList("甲", "乙", "丁")));
// => 元素不同相等: false
System.out.println("长度不同相等: " + ours.equals(Arrays.asList("甲", "乙")));
// => 长度不同相等: false
```
<!-- /doctest -->

**自身、null、非列表与 null 元素**

<!-- doctest java/util/AbstractList/AbstractListJob060.java#equals-null-self -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙"));
System.out.println("list.equals(list): " + list.equals(list));
// => list.equals(list): true
System.out.println("list.equals(null): " + list.equals(null));
// => list.equals(null): false
System.out.println("list.equals(\"甲\"): " + list.equals("甲"));
// => list.equals("甲"): false
ArrayBacked<String> withNull = new ArrayBacked<String>(Arrays.asList("甲", null));
System.out.println("含 null 的列表相等: " + withNull.equals(Arrays.asList("甲", null)));
// => 含 null 的列表相等: true
System.out.println("含 null 与不含 null 相等: " + withNull.equals(Arrays.asList("甲", "乙")));
// => 含 null 与不含 null 相等: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractList#equals}}

## 参见

- {{Jref java.util.AbstractList#hashCode}}: 与 `equals` 一致的哈希计算
- {{Jref java.util.List#equals}}: 接口层面的相等约定
- [`AbstractList`](../index.md): 这个类型的全部成员
