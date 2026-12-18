---
title: removeAll()
compat: java.util.AbstractCollection#removeAll
---

# removeAll()

```java
public boolean removeAll(java.util.Collection<?> collection)
```

## 描述

删除本集合中**也包含在指定集合里**的全部元素。`AbstractCollection` 的默认实现遍历本集合，对迭代器返回的每个元素检查它是否在参数集合中，若在则调用迭代器的 `remove` 方法删除。

调用返回后，本集合与参数集合不再有公共元素。实现上会先调用 `Objects.requireNonNull(collection)`，所以参数为 `null` 时即使本集合为空也会立刻抛 `NullPointerException`。

默认实现依赖迭代器支持 `remove`：如果迭代器没有实现 `remove`，并且本集合与参数集合至少有一个公共元素，就会抛 `UnsupportedOperationException`；如果没有任何公共元素，则不会调用 `remove`，也就不会抛异常。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>包含要从本集合中删除的元素的集合。</dd>
</dl>

## 返回值

返回 `boolean`：本集合因为这次调用发生了变化（至少删掉了一个元素）时返回 `true`，否则返回 `false`。参数集合为空、或与本集合没有交集时返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 本集合的迭代器不支持 `remove`，且本集合与参数集合存在至少一个公共元素 | `UnsupportedOperationException` |
| 参数集合中一个或多个元素的类型与本集合不兼容 | `ClassCastException`（可选异常） |
| 参数集合含有 `null` 元素且本集合不允许 `null` 元素 | `NullPointerException`（可选异常） |
| 参数集合本身为 `null` | `NullPointerException` |

## 示例

**可修改集合**

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#removeAll-modified -->
```java
SimpleList<String> list = new SimpleList<String>();
list.addAll(Arrays.asList("甲", "乙", "丙", "丁"));
System.out.println("removeAll([乙, 丁]) 返回: " + list.removeAll(Arrays.asList("乙", "丁")) + "，内容: " + list);
// => removeAll([乙, 丁]) 返回: true，内容: [甲, 丙]
System.out.println("没有交集时返回: " + list.removeAll(Arrays.asList("戊")) + "，内容: " + list);
// => 没有交集时返回: false，内容: [甲, 丙]
System.out.println("参数为空集合时返回: " + list.removeAll(Collections.<String>emptyList()));
// => 参数为空集合时返回: false
```
<!-- /doctest -->

**参数为 `null`**

默认实现一开始就做非空检查，所以空集合也会抛：

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#removeAll-npe -->
```java
SimpleList<String> list = new SimpleList<String>();
try {
    list.removeAll(null);
} catch (NullPointerException e) {
    System.out.println("removeAll(null) 抛: " + e.getClass().getSimpleName());
// => removeAll(null) 抛: NullPointerException
}
```
<!-- /doctest -->

**只读集合：没有交集不抛，有交集才抛**

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#removeAll-readonly -->
```java
ReadOnly<String> readOnly = new ReadOnly<String>(Arrays.asList("甲", "乙"));
System.out.println("没有交集时返回: " + readOnly.removeAll(Arrays.asList("丙")));
// => 没有交集时返回: false
try {
    readOnly.removeAll(Arrays.asList("甲"));
} catch (UnsupportedOperationException e) {
    System.out.println("有交集时抛: " + e.getClass().getSimpleName());
// => 有交集时抛: UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractCollection#removeAll}}

## 参见

- {{Jref java.util.AbstractCollection#retainAll}}：反过来，只保留也在参数集合里的元素
- {{Jref java.util.AbstractCollection#remove}}：删除单个匹配元素
- {{Jref java.util.AbstractCollection#containsAll}}：判断是否包含参数集合的全部元素
- [`AbstractCollection`](../index.md)：这个类型的全部成员
