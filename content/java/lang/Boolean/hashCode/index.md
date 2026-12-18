---
title: hashCode()
compat: java.lang.Boolean#hashCode
---

# hashCode()

```java
public int hashCode()
public static int hashCode(boolean value)
```

## 描述

`hashCode` 返回 `Boolean` 的哈希码：`true` 对应整数 `1231`，`false` 对应整数 `1237`。无参实例方法把计算委托给静态重载 `hashCode(boolean)`；静态重载则可以直接对基本类型 `boolean` 计算哈希，结果与 `Boolean.hashCode()` 兼容。

两个重载对同一个布尔值返回相同的整数，因此 `equals` 为 `true` 的两个 `Boolean` 对象哈希码必然相等。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要计算哈希的 <code>boolean</code> 值，仅静态重载 <code>hashCode(boolean)</code> 接收此参数；无参实例方法使用对象自身保存的值。</dd>
</dl>

## 返回值

返回 `int`：

- `hashCode()`：按对象保存的布尔值返回 `1231` 或 `1237`。
- `hashCode(boolean)`：按参数值返回 `1231` 或 `1237`。

## 示例

**实例方法**

<!-- doctest java/lang/Boolean/BooleanJob060.java#hashCode-instance -->
```java
System.out.println("Boolean.TRUE.hashCode()  -> " + Boolean.TRUE.hashCode());
// => Boolean.TRUE.hashCode()  -> 1231
System.out.println("Boolean.FALSE.hashCode() -> " + Boolean.FALSE.hashCode());
// => Boolean.FALSE.hashCode() -> 1237
System.out.println("new Boolean(true).hashCode() 与 TRUE 相同: "
        + (new Boolean(true).hashCode() == Boolean.TRUE.hashCode()));
// => new Boolean(true).hashCode() 与 TRUE 相同: true
```
<!-- /doctest -->

**静态重载**

<!-- doctest java/lang/Boolean/BooleanJob060.java#hashCode-static -->
```java
System.out.println("Boolean.hashCode(true)  -> " + Boolean.hashCode(true));
// => Boolean.hashCode(true)  -> 1231
System.out.println("Boolean.hashCode(false) -> " + Boolean.hashCode(false));
// => Boolean.hashCode(false) -> 1237
System.out.println("与实例方法一致: "
        + (Boolean.hashCode(true) == Boolean.TRUE.hashCode() && Boolean.hashCode(false) == Boolean.FALSE.hashCode()));
// => 与实例方法一致: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Boolean#hashCode, java.lang.Boolean#hashCode-boolean}}

## 参见

- {{Jref java.lang.Boolean#equals}}: 与哈希码配套的相等判断
- {{Jref java.lang.Boolean#booleanValue}}: 取出参与哈希计算的值
- [`Boolean`](../index.md): 这个类型的全部成员
