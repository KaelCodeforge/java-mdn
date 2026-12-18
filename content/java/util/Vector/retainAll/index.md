---
title: retainAll()
compat: java.util.Vector#retainAll
---

# retainAll()

```java
public boolean retainAll(java.util.Collection<?> collection)
```

## 描述

只保留这个 `Vector` 中同时出现在指定集合里的元素；换句话说，删除所有不在指定集合中的元素。

剩余元素保持它们在向量中原有的相对顺序。传入集合里的元素即使不在向量中也没关系，不会被添加进来。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要保留的元素集合，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：本次调用是否实际改变了向量。所有元素本来就在集合中、没有删除任何元素时返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 向量中元素的类型与指定集合不兼容（可选行为） | `ClassCastException` |
| 向量含 `null` 元素而指定集合不支持 `null`（可选行为），或 `collection` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Vector/VectorOps.java#retainAll-basic -->
```java
Vector<String> v17 = new Vector<>(Arrays.asList("a", "b", "c", "d"));
boolean kept = v17.retainAll(Arrays.asList("b", "d", "z"));
System.out.println("retainAll 返回: " + kept + "，剩余: " + v17);
// => retainAll 返回: true，剩余: [b, d]
boolean unchanged = v17.retainAll(Arrays.asList("b", "d"));
System.out.println("没有变化时返回: " + unchanged + "，剩余: " + v17);
// => 没有变化时返回: false，剩余: [b, d]
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#retainAll-null -->
```java
try {
    v17.retainAll(null);
} catch (NullPointerException e) {
    System.out.println("传入 null 抛: " + e.getClass().getSimpleName());
// => 传入 null 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#retainAll}}

## 参见

- {{Jref java.util.Vector#removeAll}} —— 反向操作：删除集合内的元素
- {{Jref java.util.Vector#removeIf}} —— 用谓词决定保留哪些元素
- [`Vector`](../index.md) —— 这个类型的全部成员
