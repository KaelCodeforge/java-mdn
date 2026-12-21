---
title: containsAll()
compat: java.util.Set#containsAll
---

# containsAll()

```java
public abstract boolean containsAll(java.util.Collection<?> collection)
```

## 描述

如果这个 set 包含指定集合中的所有元素，返回 `true`。如果指定集合本身也是一个 set，那么这个方法在判断前者是不是后者的**子集**。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要检查是否被这个 set 全部包含的集合。</dd>
</dl>

## 返回值

这个 set 包含指定集合的每一个元素时返回 `true`，否则返回 `false`。指定集合为空时恒为 `true`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定集合中一个或多个元素的类型与这个 set 不兼容（可选） | `ClassCastException` |
| 指定集合包含一个或多个 `null` 元素且这个 set 不允许 `null` 元素（可选），或者指定集合本身为 `null` | `NullPointerException` |

前两条标记为“可选”的异常由具体实现决定是否抛出；指定集合为 `null` 时的 `NullPointerException` 则是普遍行为。

## 示例

<!-- doctest java/util/Set/SetJob063.java#containsAll-subset -->
```java
Set<String> all = new LinkedHashSet<String>(Arrays.asList("a", "b", "c"));
System.out.println("containsAll [a, c] -> " + all.containsAll(Arrays.asList("a", "c")));
// => containsAll [a, c] -> true
System.out.println("containsAll [a, z] -> " + all.containsAll(Arrays.asList("a", "z")));
// => containsAll [a, z] -> false
System.out.println("containsAll 空集合 -> " + all.containsAll(Collections.<String>emptyList()));
// => containsAll 空集合 -> true
try {
    all.containsAll(null);
} catch (NullPointerException ex) {
    System.out.println("containsAll(null) -> " + ex.getClass().getSimpleName());
// => containsAll(null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Set#containsAll}}

## 参见

- {{Jref java.util.Set#contains}} —— 只判断一个元素
- {{Jref java.util.Set#retainAll}} —— 求交集
- [`Set`](../index.md) —— 这个接口的全部成员
