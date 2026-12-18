---
title: compare()
compat: java.lang.Byte#compare
---

# compare()

```java
public static int compare(byte value, byte other)
```

## 描述

`Byte` 的静态方法 **`compare(byte, byte)`** 按数值比较两个 `byte`，返回 `0`、负数或正数。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要比较的第一个 <code>byte</code>。</dd>
<dt><code>other</code></dt>
<dd>要比较的第二个 <code>byte</code>。</dd>
</dl>

## 返回值

返回 `int`：`value == other` 时为 `0`，`value < other` 时小于 `0`，`value > other` 时大于 `0`。返回值等同于 `Byte.valueOf(value).compareTo(Byte.valueOf(other))`，按有符号数值排序，可直接用于比较器。

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#compare-basic -->
```java
System.out.println("compare(1, 2) < 0: " + (Byte.compare((byte) 1, (byte) 2) < 0));
// => compare(1, 2) < 0: true
System.out.println("compare(2, 2) == 0: " + (Byte.compare((byte) 2, (byte) 2) == 0));
// => compare(2, 2) == 0: true
System.out.println("compare(3, 2) > 0: " + (Byte.compare((byte) 3, (byte) 2) > 0));
// => compare(3, 2) > 0: true
System.out.println("compare(-1, 1) < 0: " + (Byte.compare((byte) -1, (byte) 1) < 0));
// => compare(-1, 1) < 0: true
System.out.println("MIN 与 MAX: " + (Byte.compare(Byte.MIN_VALUE, Byte.MAX_VALUE) < 0));
// => MIN 与 MAX: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#compare}}

## 参见

- {{Jref java.lang.Byte#compareTo}} —— 实例版本，比较两个 `Byte` 对象
- {{Jref java.lang.Byte#equals}} —— 只关心是否相等时用它
- [`Byte`](../index.md) —— 这个类型的全部成员
