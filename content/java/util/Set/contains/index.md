---
title: contains()
compat: java.util.Set#contains
---

# contains()

```java
public abstract boolean contains(Object object)
```

## 描述

如果这个 set 包含指定的元素，返回 `true`。更正式地，当且仅当 set 中存在元素 `e` 满足 `(object==null ? e==null : object.equals(e))` 时返回 `true`。

判断依据是 `equals`，与元素如何存储无关；顺序、哈希值都不影响结果。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要检查是否存在于这个 set 中的元素。</dd>
</dl>

## 返回值

这个 set 包含指定元素（按 `equals` 判定）时返回 `true`，否则返回 `false`。元素为 `null` 时按上面的规则与 set 中的 `null` 元素比较。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定元素的类型与这个 set 不兼容（可选） | `ClassCastException` |
| 指定元素为 `null` 且这个 set 不允许 `null` 元素（可选） | `NullPointerException` |

这两条例外都标记为“可选”：有些实现会抛出，有些实现直接返回 `false`。

## 示例

<!-- doctest java/util/Set/SetJob063.java#contains-basic -->
```java
Set<String> present = new LinkedHashSet<String>(Arrays.asList("apple", "banana"));
System.out.println("contains banana -> " + present.contains("banana"));
// => contains banana -> true
System.out.println("contains cherry -> " + present.contains("cherry"));
// => contains cherry -> false
System.out.println("contains null -> " + present.contains(null));
// => contains null -> false
Set<String> sortedContains = new TreeSet<String>(present);
try {
    sortedContains.contains(Integer.valueOf(1));
} catch (ClassCastException ex) {
    System.out.println("TreeSet contains 类型不兼容元素 -> " + ex.getClass().getSimpleName());
// => TreeSet contains 类型不兼容元素 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Set#contains}}

## 参见

- {{Jref java.util.Set#containsAll}} —— 一次判断多个元素是否都在
- {{Jref java.util.Set#add}} —— 放入一个元素
- {{Jref java.util.Set#remove}} —— 删掉一个元素
- [`Set`](../index.md) —— 这个接口的全部成员
