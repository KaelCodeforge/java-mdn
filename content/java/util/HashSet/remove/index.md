---
title: remove()
compat: java.util.HashSet#remove
---

# remove()

```java
public boolean remove(Object object)
```

## 描述

如果指定元素存在，就把它从集合中移除。更正式地说，如果集合中存在满足 `object == null ? e == null : object.equals(e)` 的元素 `e`，就移除这个元素。

元素按 `equals` 匹配，不要求传入的是同一个实例。本方法返回后，集合中不会再包含与 `object` 相等的元素（原本就没有的话自然也没有变化）。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要从此集合中移除的对象（若存在），可以为 <code>null</code>。按 <code>equals</code> 与集合中的元素比较。</dd>
</dl>

## 返回值

返回 `boolean`：集合原本包含该元素（调用改变了集合）时返回 `true`；集合中不存在相等的元素时返回 `false`，集合不变。

## 示例

<!-- doctest java/util/HashSet/HashSetJob072.java#remove -->
```java
HashSet<String> removed = new HashSet<String>(Arrays.asList("a", "b", "c"));
System.out.println("remove(\"b\"): " + removed.remove("b"));
// => remove("b"): true
System.out.println("再 remove(\"b\"): " + removed.remove("b"));
// => 再 remove("b"): false
removed.add(null);
System.out.println("remove(null): " + removed.remove(null));
// => remove(null): true
System.out.println("remove 后内容(排序后): " + sorted(removed));
// => remove 后内容(排序后): [a, c]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashSet#remove}}

## 参见

- {{Jref java.util.HashSet#add}}：加入元素
- {{Jref java.util.HashSet#contains}}：只判断是否存在
- {{Jref java.util.HashSet#clear}}：一次清空全部元素
- [`HashSet`](../index.md)：这个类型的全部成员
