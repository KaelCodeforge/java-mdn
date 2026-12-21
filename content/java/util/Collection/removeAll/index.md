---
title: removeAll()
compat: java.util.Collection#removeAll
---

# removeAll()

```java
public abstract boolean removeAll(java.util.Collection<?> collection)
```

## 描述

移除当前集合中那些也存在于指定集合里的所有元素（可选操作）。调用返回后，当前集合与指定集合不再有任何共同元素。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>包含要从当前集合中移除的元素的集合。</dd>
</dl>

## 返回值

调用导致当前集合发生变化时返回 `true`，否则返回 `false`。注意重复元素会被全部移除，这一点与单元素版的 `remove` 不同。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前集合不支持 `removeAll` 操作 | `UnsupportedOperationException` |
| 当前集合中一个或多个元素的类型与指定集合不兼容（可选行为） | `ClassCastException` |
| 当前集合包含 `null` 元素而指定集合不支持 `null`（可选行为），或指定集合本身为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Collection/CollectionJob058.java#remove-all -->
```java
Collection<String> mixed = new ArrayList<String>(Arrays.asList("a", "b", "c", "a"));
System.out.println("removeAll [a, c]: " + mixed.removeAll(Arrays.asList("a", "c")) + ", 结果 " + mixed);
// => removeAll [a, c]: true, 结果 [b]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collection#removeAll}}

## 参见

- {{Jref java.util.Collection#remove}}：只移除一个匹配元素
- {{Jref java.util.Collection#retainAll}}：反过来，只保留交集
- [`Collection`](../index.md)：这个接口的全部成员
