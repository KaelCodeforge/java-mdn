---
title: lastIndexOf()
compat: java.util.Vector#lastIndexOf
---

# lastIndexOf()

```java
public int lastIndexOf(Object object)
public int lastIndexOf(Object object, int index)
```

## 描述

从后往前查找指定元素，返回它最后一次出现的下标。

两个重载都按“从高到低”的顺序检查下标，判断元素是否相等时用 `o == null ? get(i) == null : o.equals(get(i))`：参数为 `null` 时只匹配 `null` 元素，否则用 `equals` 比较。两参数重载从 `index` 开始向前搜索，只在 `i <= index` 的范围内找。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要查找的元素，可以为 <code>null</code>。</dd>
<dt><code>index</code></dt>
<dd>向前搜索的起始下标（包含该位置）。</dd>
</dl>

## 返回值

返回 `int`。

- `lastIndexOf(Object)`：返回该元素最后一次出现的下标；如果向量不包含它，返回 `-1`。
- `lastIndexOf(Object, int)`：返回下标小于等于 `index` 的范围内该元素最后出现的下标；找不到同样返回 `-1`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 两参数重载的 `index >= size()` | `IndexOutOfBoundsException` |

`index` 为负数时不会抛异常，而是返回 `-1`。

## 示例

<!-- doctest java/util/Vector/VectorOps.java#lastIndexOf-basic -->
```java
Vector<String> v5 = new Vector<>(Arrays.asList("a", "b", "a", "c", "a"));
System.out.println("最后出现 a 的下标: " + v5.lastIndexOf("a"));
// => 最后出现 a 的下标: 4
System.out.println("不存在的 z: " + v5.lastIndexOf("z"));
// => 不存在的 z: -1
System.out.println("从下标 3 向前找 a: " + v5.lastIndexOf("a", 3));
// => 从下标 3 向前找 a: 2
System.out.println("从下标 0 向前找 a: " + v5.lastIndexOf("a", 0));
// => 从下标 0 向前找 a: 0
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#lastIndexOf-out-of-range -->
```java
try {
    v5.lastIndexOf("a", 5);
} catch (IndexOutOfBoundsException e) {
    System.out.println("下标越界抛: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
// => 下标越界抛: IndexOutOfBoundsException -> 5 >= 5
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#lastIndexOf-Object, java.util.Vector#lastIndexOf-Object-int}}

## 参见

- {{Jref java.util.Vector#indexOf-Object}} —— 从前往后查找第一次出现的位置
- {{Jref java.util.Vector#contains}} —— 只关心存在与否
- [`Vector`](../index.md) —— 这个类型的全部成员
