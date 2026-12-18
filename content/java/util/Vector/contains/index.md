---
title: contains()
compat: java.util.Vector#contains
---

# contains()

```java
public boolean contains(Object object)
```

## 描述

`Vector.contains(Object)` 判断这个 `Vector` 是否包含指定元素。

更正式地说，当且仅当 `Vector` 中至少存在一个元素 `e` 满足 `(o == null ? e == null : o.equals(e))` 时返回 `true`。比较用的是元素自己的 `equals` 方法，线性扫描全部元素；`null` 也是合法的查找目标。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要在本 <code>Vector</code> 中检查是否存在的元素。</dd>
</dl>

## 返回值

返回 `boolean`：包含指定元素（按 `equals` 判定）时返回 `true`，否则返回 `false`。用 `null` 查找时，表中存在 `null` 元素才返回 `true`。

## 示例

<!-- doctest java/util/Vector/VectorJob017.java#contains -->
```java
Vector<String> has = new Vector<String>(Arrays.asList("甲", "乙", null));
System.out.println("contains(\"乙\"): " + has.contains("乙"));
// => contains("乙"): true
System.out.println("contains(\"丙\"): " + has.contains("丙"));
// => contains("丙"): false
System.out.println("contains(null): " + has.contains(null));
// => contains(null): true
Vector<String> containsEmpty = new Vector<String>();
System.out.println("空里找 null: " + containsEmpty.contains(null));
// => 空里找 null: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#contains}}

## 参见

- {{Jref java.util.Vector#containsAll}} —— 判断是否包含另一个集合的全部元素
- {{Jref java.util.Vector#indexOf-Object}} —— 返回元素第一次出现的下标，找不到为 `-1`
- [`Vector`](../index.md) —— 这个类型的全部成员
