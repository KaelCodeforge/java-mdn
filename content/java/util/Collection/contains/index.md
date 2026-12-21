---
title: contains()
compat: java.util.Collection#contains
---

# contains()

```java
public abstract boolean contains(Object object)
```

## 描述

判断这个集合是否包含指定元素。更正式地说，当且仅当集合中存在至少一个元素 `e` 满足 `(o == null ? e == null : o.equals(e))` 时返回 `true`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要检查是否存在于集合中的元素。</dd>
</dl>

## 返回值

集合包含指定元素时返回 `true`，否则返回 `false`。实现为了优化可以先比较哈希值，因此不保证一定会对每个元素调用 `equals`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定元素的类型与集合不兼容（可选行为） | `ClassCastException` |
| 指定元素为 `null` 且集合不允许 `null` 元素（可选行为） | `NullPointerException` |

## 示例

<!-- doctest java/util/Collection/CollectionJob058.java#contains -->
```java
Collection<String> c = new ArrayList<String>(Arrays.asList("a", "b"));
System.out.println("contains b: " + c.contains("b"));
// => contains b: true
System.out.println("contains z: " + c.contains("z"));
// => contains z: false
System.out.println("contains null: " + c.contains(null));
// => contains null: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collection#contains}}

## 参见

- {{Jref java.util.Collection#containsAll}}：判断另一个集合的元素是否全部包含在内
- {{Jref java.util.Collection#add}}：向集合里添加元素
- [`Collection`](../index.md)：这个接口的全部成员
