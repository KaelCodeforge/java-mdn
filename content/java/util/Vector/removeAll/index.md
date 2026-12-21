---
title: removeAll()
compat: java.util.Vector#removeAll
---

# removeAll()

```java
public boolean removeAll(java.util.Collection<?> collection)
```

## 描述

从 `Vector` 中删除所有包含在指定集合里的元素。

逐个检查向量元素，凡是 `collection.contains(element)` 为 `true` 的都删除，剩余元素保持原有相对顺序。传入集合中那些不在向量里的元素会被忽略。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要删除的元素集合，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：本次调用是否实际改变了向量（至少删掉了一个元素）。没有元素被删除时返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 向量中元素的类型与指定集合不兼容（可选行为） | `ClassCastException` |
| 向量含 `null` 元素而指定集合不支持 `null`（可选行为），或 `collection` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Vector/VectorOps.java#removeAll-basic -->
```java
Vector<String> v10 = new Vector<>(Arrays.asList("a", "b", "c", "d"));
boolean changed1 = v10.removeAll(Arrays.asList("b", "d", "z"));
System.out.println("removeAll 返回: " + changed1 + "，剩余: " + v10);
// => removeAll 返回: true，剩余: [a, c]
boolean changed2 = v10.removeAll(Collections.singletonList("z"));
System.out.println("没有可删时返回: " + changed2 + "，剩余: " + v10);
// => 没有可删时返回: false，剩余: [a, c]
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#removeAll-null -->
```java
try {
    v10.removeAll(null);
} catch (NullPointerException e) {
    System.out.println("传入 null 抛: " + e.getClass().getSimpleName());
// => 传入 null 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#removeAll}}

## 参见

- {{Jref java.util.Vector#retainAll}} —— 只保留出现在指定集合中的元素
- {{Jref java.util.Vector#removeAllElements}} —— 不分条件清空全部元素
- {{Jref java.util.Vector#removeIf}} —— 用谓词描述要删除的元素
- [`Vector`](../index.md) —— 这个类型的全部成员
