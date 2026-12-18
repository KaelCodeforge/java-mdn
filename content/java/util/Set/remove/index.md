---
title: remove()
compat: java.util.Set#remove
---

# remove()

```java
public abstract boolean remove(Object object)
```

## 描述

如果指定元素存在于这个 set 中，就把它删掉（可选操作）。更正式地，当这个 set 中存在满足 `(object==null ? e==null : object.equals(e))` 的元素 `e` 时删除它。如果这个 set 包含该元素就返回 `true`（等价地说，如果调用改变了这个 set）。

方法返回后，这个 set 不再包含该元素。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要从这个 set 中删除的对象（如果存在的话）。</dd>
</dl>

## 返回值

这个 set 原本包含指定元素（本次调用确实删掉了它）时返回 `true`；否则返回 `false`。注意比较用的是 `equals`，参数对象不需要与 set 中的元素是同一个实例。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定元素的类型与这个 set 不兼容（可选） | `ClassCastException` |
| 指定元素为 `null` 且这个 set 不允许 `null` 元素（可选） | `NullPointerException` |
| 这个 set 不支持 `remove` 操作 | `UnsupportedOperationException` |

前两条是可选异常：部分实现会抛出，部分实现直接返回 `false`。最后一条在不可修改的 set 上必定抛出。

## 示例

<!-- doctest java/util/Set/SetJob063.java#remove-basic -->
```java
Set<String> removed = new LinkedHashSet<String>(Arrays.asList("a", "b", "c"));
System.out.println("remove b -> " + removed.remove("b") + "，结果 -> " + removed);
// => remove b -> true，结果 -> [a, c]
System.out.println("remove z（不存在） -> " + removed.remove("z"));
// => remove z（不存在） -> false
Set<String> nulls = new LinkedHashSet<String>();
nulls.add(null);
System.out.println("remove null -> " + nulls.remove(null) + "，结果 -> " + nulls);
// => remove null -> true，结果 -> []
Set<String> fixedRemove = Collections.unmodifiableSet(new LinkedHashSet<String>(Arrays.asList("a")));
try {
    fixedRemove.remove("a");
} catch (UnsupportedOperationException ex) {
    System.out.println("不可修改 Set remove -> " + ex.getClass().getSimpleName());
// => 不可修改 Set remove -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Set#remove}}

## 参见

- {{Jref java.util.Set#add}} —— 反向操作：加入一个元素
- {{Jref java.util.Set#removeAll}} —— 批量删除或求差集
- {{Jref java.util.Set#retainAll}} —— 只保留指定集合里的元素
- [`Set`](../index.md) —— 这个接口的全部成员
