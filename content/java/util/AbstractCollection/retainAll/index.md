---
title: retainAll()
compat: java.util.AbstractCollection#retainAll
---

# retainAll()

```java
public boolean retainAll(java.util.Collection<?> collection)
```

## 描述

只保留本集合中**也包含在指定集合里**的元素，其余全部删除。`AbstractCollection` 的默认实现遍历本集合，对迭代器返回的每个元素检查它是否在参数集合中，若不在则调用迭代器的 `remove` 方法删除。

调用返回后，本集合只包含同时属于参数集合的元素。实现上会先调用 `Objects.requireNonNull(collection)`，所以参数为 `null` 时即使本集合为空也会立刻抛 `NullPointerException`。

默认实现依赖迭代器支持 `remove`：如果迭代器没有实现 `remove`，并且本集合至少有一个元素不在参数集合中，就会抛 `UnsupportedOperationException`；如果本集合的元素全都在参数集合里，则不会调用 `remove`，也就不会抛异常。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>包含要保留的元素的集合。本集合中不在这个集合里的元素都会被删除。</dd>
</dl>

## 返回值

返回 `boolean`：本集合因为这次调用发生了变化（至少删掉了一个元素）时返回 `true`，否则返回 `false`。参数集合为空时，本集合非空则删光并返回 `true`，本集合本来就空则返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 本集合的迭代器不支持 `remove`，且本集合含有至少一个不在参数集合中的元素 | `UnsupportedOperationException` |
| 参数集合中一个或多个元素的类型与本集合不兼容 | `ClassCastException`（可选异常） |
| 参数集合含有 `null` 元素且本集合不允许 `null` 元素 | `NullPointerException`（可选异常） |
| 参数集合本身为 `null` | `NullPointerException` |

## 示例

**可修改集合**

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#retainAll-modified -->
```java
SimpleList<String> list = new SimpleList<String>();
list.addAll(Arrays.asList("甲", "乙", "丙"));
System.out.println("retainAll([甲, 丙]) 返回: " + list.retainAll(Arrays.asList("甲", "丙")) + "，内容: " + list);
// => retainAll([甲, 丙]) 返回: true，内容: [甲, 丙]
System.out.println("再删一次返回: " + list.retainAll(Arrays.asList("甲", "丙")) + "，内容: " + list);
// => 再删一次返回: false，内容: [甲, 丙]
System.out.println("保留空集合返回: " + list.retainAll(Collections.<String>emptyList()) + "，内容: " + list);
// => 保留空集合返回: true，内容: []
```
<!-- /doctest -->

**参数为 `null`**

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#retainAll-npe -->
```java
SimpleList<String> list = new SimpleList<String>();
try {
    list.retainAll(null);
} catch (NullPointerException e) {
    System.out.println("retainAll(null) 抛: " + e.getClass().getSimpleName());
// => retainAll(null) 抛: NullPointerException
}
```
<!-- /doctest -->

**只读集合：无需删除时不抛，需要删除才抛**

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#retainAll-readonly -->
```java
ReadOnly<String> readOnly = new ReadOnly<String>(Arrays.asList("甲", "乙"));
System.out.println("全部保留时返回: " + readOnly.retainAll(Arrays.asList("甲", "乙")));
// => 全部保留时返回: false
try {
    readOnly.retainAll(Arrays.asList("甲"));
} catch (UnsupportedOperationException e) {
    System.out.println("需要删除时抛: " + e.getClass().getSimpleName());
// => 需要删除时抛: UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractCollection#retainAll}}

## 参见

- {{Jref java.util.AbstractCollection#removeAll}}：反过来，删除也在参数集合里的元素
- {{Jref java.util.AbstractCollection#remove}}：删除单个匹配元素
- {{Jref java.util.AbstractCollection#containsAll}}：判断是否包含参数集合的全部元素
- [`AbstractCollection`](../index.md)：这个类型的全部成员
