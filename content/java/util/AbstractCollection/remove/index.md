---
title: remove()
compat: java.util.AbstractCollection#remove
---

# remove()

```java
public boolean remove(Object object)
```

## 描述

删除集合中与指定元素相等的**一个**元素。`AbstractCollection` 的默认实现遍历本集合查找该元素，找到后调用迭代器的 `remove` 方法把它删掉。

相等判断的约定与 `contains` 一致：存在元素 `e` 使得 `object == null ? e == null : object.equals(e)`。默认实现对 `null` 做了特判，参数为 `null` 时用 `==` 找到第一个 `null` 元素。找到第一个匹配项后立即调用 `it.remove()` 并返回 `true`，不会继续删除后面的重复元素。

这个默认实现依赖迭代器支持 `remove`：迭代器没实现 `remove` 且集合里确实含有该对象时，会抛 `UnsupportedOperationException`；如果集合里根本没有该对象，就不会调用 `remove`，也就不会抛异常。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要从本集合中删除的元素（如果存在）。可以是 <code>null</code>；最多少删一个匹配项。</dd>
</dl>

## 返回值

返回 `boolean`：集合中存在该元素并且被这次调用删除了，返回 `true`；集合里没有该元素则返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 本集合的迭代器不支持 `remove`，且本集合包含指定对象 | `UnsupportedOperationException` |
| 指定元素的类型与本集合不兼容 | `ClassCastException`（可选异常） |
| 指定元素为 `null` 且本集合不允许 `null` 元素 | `NullPointerException`（可选异常） |

## 示例

**只删第一个匹配项**

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#remove-first -->
```java
SimpleList<String> list = new SimpleList<String>();
list.addAll(Arrays.asList("甲", "乙", "甲"));
System.out.println("remove(甲) 返回: " + list.remove("甲") + "，内容: " + list);
// => remove(甲) 返回: true，内容: [乙, 甲]
System.out.println("remove(丙) 返回: " + list.remove("丙") + "，内容: " + list);
// => remove(丙) 返回: false，内容: [乙, 甲]
```
<!-- /doctest -->

**删除 `null` 元素**

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#remove-null -->
```java
SimpleList<String> list = new SimpleList<String>();
list.addAll(Arrays.asList("甲", null, "乙"));
System.out.println("remove(null) 返回: " + list.remove(null) + "，内容: " + list);
// => remove(null) 返回: true，内容: [甲, 乙]
System.out.println("再 remove(null) 返回: " + list.remove(null));
// => 再 remove(null) 返回: false
```
<!-- /doctest -->

**只读集合：找不到不抛，找到才抛**

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#remove-readonly -->
```java
List<String> backing = new ArrayList<String>(Arrays.asList("甲", "乙"));
ReadOnly<String> readOnly = new ReadOnly<String>(backing);
System.out.println("不存在的元素 remove 返回: " + readOnly.remove("丙"));
// => 不存在的元素 remove 返回: false
try {
    readOnly.remove("甲");
} catch (UnsupportedOperationException e) {
    System.out.println("存在的元素 remove 抛: " + e.getClass().getSimpleName());
// => 存在的元素 remove 抛: UnsupportedOperationException
}
System.out.println("底层列表未被改动: " + backing);
// => 底层列表未被改动: [甲, 乙]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractCollection#remove}}

## 参见

- {{Jref java.util.AbstractCollection#contains}}：只判断不删除，相等条件相同
- {{Jref java.util.AbstractCollection#removeAll}}：批量删除满足条件的元素
- {{Jref java.util.AbstractCollection#clear}}：清空整个集合
- [`AbstractCollection`](../index.md)：这个类型的全部成员
