---
title: remove()
compat: java.util.Collection#remove
---

# remove()

```java
public abstract boolean remove(Object object)
```

## 描述

从集合中移除一个指定的元素（若存在，可选操作）。更正式地说，如果集合里有一个或多个满足 `(o == null ? e == null : o.equals(e))` 的元素 `e`，就移除其中一个；一次调用最多移除一个。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>若存在则要从集合中移除的元素。</dd>
</dl>

## 返回值

集合原先包含指定元素（等价于调用导致集合发生了变化）时返回 `true`，否则返回 `false`。只移除一个匹配元素，重复元素不会被一起删掉。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定元素的类型与集合不兼容（可选行为） | `ClassCastException` |
| 指定元素为 `null` 且集合不允许 `null` 元素（可选行为） | `NullPointerException` |
| 这个集合不支持 `remove` 操作 | `UnsupportedOperationException` |

## 示例

<!-- doctest java/util/Collection/CollectionJob058.java#remove -->
```java
Collection<String> dup = new ArrayList<String>(Arrays.asList("a", "b", "a"));
System.out.println("remove a: " + dup.remove("a") + ", 结果 " + dup);
// => remove a: true, 结果 [b, a]
System.out.println("remove z: " + dup.remove("z"));
// => remove z: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collection#remove}}

## 参见

- {{Jref java.util.Collection#removeAll}}：移除与另一个集合交集的所有元素
- {{Jref java.util.Collection#removeIf}}：按条件批量移除
- [`Collection`](../index.md)：这个接口的全部成员
