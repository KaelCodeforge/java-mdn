---
title: compare()
compat: java.lang.Short#compare
---

# compare()

```java
public static int compare(short value, short other)
```

## 描述

`Short` 的静态方法 **`compare(short, short)`** 按数值比较两个 `short`，返回 `0`、负数或正数。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要比较的第一个 <code>short</code>。</dd>
<dt><code>other</code></dt>
<dd>要比较的第二个 <code>short</code>。</dd>
</dl>

## 返回值

返回 `int`：`value == other` 时为 `0`，`value < other` 时小于 `0`，`value > other` 时大于 `0`。结果与 `Short.valueOf(value).compareTo(Short.valueOf(other))` 完全相同；它与 `equals` 一样按有符号数值排序，可直接用于比较器。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#compare-basic -->
```java
System.out.println("compare(1, 2) < 0: " + (Short.compare((short) 1, (short) 2) < 0));
// => compare(1, 2) < 0: true
System.out.println("compare(2, 2) == 0: " + (Short.compare((short) 2, (short) 2) == 0));
// => compare(2, 2) == 0: true
System.out.println("compare(3, 2) > 0: " + (Short.compare((short) 3, (short) 2) > 0));
// => compare(3, 2) > 0: true
System.out.println("compare(-1, 1) < 0: " + (Short.compare((short) -1, (short) 1) < 0));
// => compare(-1, 1) < 0: true
System.out.println("MIN 与 MAX: " + (Short.compare(Short.MIN_VALUE, Short.MAX_VALUE) < 0));
// => MIN 与 MAX: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#compare}}

## 参见

- {{Jref java.lang.Short#compareTo}} —— 实例版本，比较两个 `Short` 对象
- {{Jref java.lang.Short#equals}} —— 只关心是否相等时用它
- [`Short`](../index.md) —— 这个类型的全部成员
