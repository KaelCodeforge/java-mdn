---
title: hashCode()
compat: java.lang.Short#hashCode
---

# hashCode()

`Short` 的 **`hashCode`** 返回对象的哈希码：实例方法与静态方法结果一致，值就是被哈希的 `short` 数值转为 `int`。

```java
public int hashCode()
public static int hashCode(short value)
```

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要计算哈希码的 <code>short</code> 值，仅静态重载使用。</dd>
</dl>

## 返回值

返回 `int`。无参实例方法的结果等于 `intValue()`，静态方法返回 `(int) value`，两者对同一数值完全一致，因此满足 `equals` 为 `true` 的两个 `Short` 哈希码相同。负数 `short` 的哈希码就是它本身（例如 `-7`），`int` 允许负的哈希码。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#hashCode-basic -->
```java
Short h1 = Short.valueOf((short) 123);
Short h2 = new Short((short) 123);
System.out.println("h1.hashCode() = " + h1.hashCode());
// => h1.hashCode() = 123
System.out.println("h2.hashCode() = " + h2.hashCode());
// => h2.hashCode() = 123
System.out.println("Short.hashCode((short) 123) = " + Short.hashCode((short) 123));
// => Short.hashCode((short) 123) = 123
System.out.println("相等对象哈希相同: " + (h1.hashCode() == h2.hashCode()));
// => 相等对象哈希相同: true
System.out.println("与 intValue() 一致: " + (h1.hashCode() == h1.intValue()));
// => 与 intValue() 一致: true
System.out.println("负数的哈希值就是它本身: " + Short.valueOf((short) -7).hashCode());
// => 负数的哈希值就是它本身: -7
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#hashCode, java.lang.Short#hashCode-short}}

## 参见

- {{Jref java.lang.Short#equals}} —— 判断相等
- {{Jref java.lang.Short#intValue}} —— 实例哈希码等于它的结果
- [`Short`](../index.md) —— 这个类型的全部成员
