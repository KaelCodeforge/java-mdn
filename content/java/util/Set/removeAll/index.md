---
title: removeAll()
compat: java.util.Set#removeAll
---

# removeAll()

```java
public abstract boolean removeAll(java.util.Collection<?> collection)
```

## 描述

从这个 set 中删除所有也包含在指定集合里的元素（可选操作）。如果指定集合本身也是一个 set，那么本次操作实际上把这个 set 修改为两个 set 的**不对称差集**：只留下属于当前 set 而不属于指定集合的元素。

和 `addAll`、`retainAll` 一样，操作过程中若指定集合被修改，行为未定义。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>包含要从此 set 中删除的元素集合。</dd>
</dl>

## 返回值

如果本次调用改变了这个 set（至少删掉了一个元素），返回 `true`；没有元素被删掉时返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 set 不支持 `removeAll` 操作 | `UnsupportedOperationException` |
| 这个 set 中某个元素的类型与指定集合不兼容（可选） | `ClassCastException` |
| 这个 set 包含 `null` 元素且指定集合不允许 `null` 元素（可选），或者指定集合本身为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Set/SetJob063.java#removeAll-diff -->
```java
Set<String> diff = new LinkedHashSet<String>(Arrays.asList("a", "b", "c", "d"));
System.out.println("removeAll [b, d] -> " + diff.removeAll(Arrays.asList("b", "d")) + "，结果 -> " + diff);
// => removeAll [b, d] -> true，结果 -> [a, c]
System.out.println("再 removeAll [x]（无交集） -> " + diff.removeAll(Arrays.asList("x")));
// => 再 removeAll [x]（无交集） -> false
Set<String> left = new LinkedHashSet<String>(Arrays.asList("a", "b", "c"));
Set<String> right = new LinkedHashSet<String>(Arrays.asList("b", "c", "d"));
left.removeAll(right);
System.out.println("两个 Set 的差集（不对称） -> " + left);
// => 两个 Set 的差集（不对称） -> [a]
try {
    diff.removeAll(null);
} catch (NullPointerException ex) {
    System.out.println("removeAll(null) -> " + ex.getClass().getSimpleName());
// => removeAll(null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Set#removeAll}}

## 参见

- {{Jref java.util.Set#retainAll}} —— 反向操作：只保留指定集合里也有的元素
- {{Jref java.util.Set#addAll}} —— 并集
- {{Jref java.util.Set#remove}} —— 只删掉一个元素
- [`Set`](../index.md) —— 这个接口的全部成员
