---
title: retainAll()
compat: java.util.Collection#retainAll
---

# retainAll()

```java
public abstract boolean retainAll(java.util.Collection<?> collection)
```

## 描述

只保留当前集合中也存在于指定集合里的元素（可选操作）。换句话说，从当前集合中移除所有不在指定集合里的元素。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>包含要从当前集合中保留的元素的集合。</dd>
</dl>

## 返回值

调用导致当前集合发生变化时返回 `true`；当前集合没有元素被移除时返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前集合不支持 `retainAll` 操作 | `UnsupportedOperationException` |
| 当前集合中一个或多个元素的类型与指定集合不兼容（可选行为） | `ClassCastException` |
| 当前集合包含 `null` 元素而指定集合不允许 `null`（可选行为），或指定集合本身为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Collection/CollectionJob058.java#retain-all -->
```java
Collection<String> keep = new ArrayList<String>(Arrays.asList("a", "b", "c", "d"));
System.out.println("retainAll [b, c]: " + keep.retainAll(Arrays.asList("b", "c")) + ", 结果 " + keep);
// => retainAll [b, c]: true, 结果 [b, c]
System.out.println("再 retainAll 同样集合: " + keep.retainAll(Arrays.asList("b", "c")));
// => 再 retainAll 同样集合: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collection#retainAll}}

## 参见

- {{Jref java.util.Collection#removeAll}}：反过来，移除与指定集合相同的元素
- {{Jref java.util.Collection#containsAll}}：检查是否包含指定集合的全部元素
- [`Collection`](../index.md)：这个接口的全部成员
