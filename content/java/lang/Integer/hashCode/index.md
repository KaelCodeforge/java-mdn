---
title: hashCode()
compat: java.lang.Integer#hashCode
---

# hashCode()

```java
public int hashCode()
public static int hashCode(int value)
```

## 描述

两个重载：实例版返回**被包装的值本身**（`42` 的 `hashCode` 就是 42）；静态版是同一规则对裸 `int` 的提取，写 `hash(Object)` 时用得上。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要计算哈希值的 <code>int</code>（仅静态重载 <code>hashCode(int)</code> 有参数；实例方法 <code>hashCode()</code> 无参数）。</dd>
</dl>

## 返回值

- 实例方法 `hashCode()`：返回被包装的值本身（`Integer.valueOf(42).hashCode()` 返回 `42`）。
- 静态方法 `hashCode(int value)`：返回传入的 `int` 值本身。

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#hashcode -->
```java
Integer y = Integer.valueOf(42);
System.out.println("hashCode() 直接就是值：" + y.hashCode());
// => hashCode() 直接就是值：42
System.out.println("静态 hashCode(int) 一样：" + Integer.hashCode(42));
// => 静态 hashCode(int) 一样：42
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#hashCode, java.lang.Integer#hashCode-int}}
