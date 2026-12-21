---
title: containsAll()
compat: java.util.Collection#containsAll
---

# containsAll()

```java
public abstract boolean containsAll(java.util.Collection<?> collection)
```

## 描述

判断这个集合是否包含指定集合中的全部元素。对参数集合里的每个元素，都相当于调用一次 `contains`。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要检查是否被当前集合全部包含的集合。</dd>
</dl>

## 返回值

当前集合包含指定集合里的所有元素时返回 `true`，否则返回 `false`。指定集合为空时返回 `true`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定集合中有一个或多个元素的类型与当前集合不兼容（可选行为） | `ClassCastException` |
| 指定集合包含 `null` 元素而当前集合不允许 `null`（可选行为），或指定集合本身为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Collection/CollectionJob058.java#contains-all -->
```java
Collection<String> all = new ArrayList<String>(Arrays.asList("a", "b", "c"));
System.out.println("containsAll [a, c]: " + all.containsAll(Arrays.asList("a", "c")));
// => containsAll [a, c]: true
System.out.println("containsAll [a, z]: " + all.containsAll(Arrays.asList("a", "z")));
// => containsAll [a, z]: false
try {
    all.containsAll(null);
} catch (NullPointerException e) {
    System.out.println("参数为 null 抛: " + e.getClass().getSimpleName());
// => 参数为 null 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collection#containsAll}}

## 参见

- {{Jref java.util.Collection#contains}}：检查单个元素
- {{Jref java.util.Collection#retainAll}}：只保留两个集合的交集
- [`Collection`](../index.md)：这个接口的全部成员
