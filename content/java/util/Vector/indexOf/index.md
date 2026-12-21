---
title: indexOf()
compat: java.util.Vector#indexOf
---

# indexOf()

```java
public int indexOf(Object object)
public int indexOf(Object object, int index)
```

## 描述

`Vector.indexOf` 有两个重载：`indexOf(Object)` 返回指定元素第一次出现的下标，`indexOf(Object, int)` 从指定下标 `index` 开始向后查找第一次出现的位置。

更正式地说，`indexOf(Object)` 返回满足 `(o == null ? get(i) == null : o.equals(get(i)))` 的最小下标 `i`；带起始位置的重载返回满足 `i >= index` 且同样条件的下标 `i`。找不到时都返回 `-1`。查找从前往后线性扫描，比较用元素的 `equals`，`null` 也可以作为查找目标。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要查找的元素。</dd>
<dt><code>index</code></dt>
<dd>开始向后查找的起始下标（包含该位置），只用于双参数重载。</dd>
</dl>

## 返回值

返回 `int`：找到时返回元素第一次出现的下标；找不到返回 `-1`。双参数重载在 `index` 到 `size() - 1` 的范围内查找，`index >= size()` 时找不到返回 `-1`。`object` 为 `null` 时查找值为 `null` 的元素。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的起始下标 `index` 为负数（只针对 `indexOf(Object, int)`） | `IndexOutOfBoundsException` |

## 示例

<!-- doctest java/util/Vector/VectorJob017.java#indexOf -->
```java
Vector<String> found = new Vector<String>(Arrays.asList("甲", "乙", "丙", "乙"));
System.out.println("indexOf(\"乙\") 返回第一个: " + found.indexOf("乙"));
// => indexOf("乙") 返回第一个: 1
System.out.println("indexOf(\"丁\") 不存在: " + found.indexOf("丁"));
// => indexOf("丁") 不存在: -1
System.out.println("indexOf(null): " + found.indexOf(null));
// => indexOf(null): -1
System.out.println("从下标 2 往后找 \"乙\": " + found.indexOf("乙", 2));
// => 从下标 2 往后找 "乙": 3
System.out.println("从下标 4 往后找: " + found.indexOf("乙", 4));
// => 从下标 4 往后找: -1
try {
    found.indexOf("乙", -1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("index 为负: " + ex.getClass().getSimpleName()
            + "（属于 IndexOutOfBoundsException: " + (ex instanceof IndexOutOfBoundsException) + "）");
// => index 为负: ArrayIndexOutOfBoundsException（属于 IndexOutOfBoundsException: true）
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#indexOf-Object, java.util.Vector#indexOf-Object-int}}

## 参见

- {{Jref java.util.Vector#lastIndexOf-Object}} —— 从后往前找最后一次出现的位置
- {{Jref java.util.Vector#contains}} —— 只关心是否存在，不关心下标
- [`Vector`](../index.md) —— 这个类型的全部成员
