---
title: hashCode()
compat: java.lang.Float#hashCode
---

# hashCode()

```java
public int hashCode()
public static int hashCode(float value)
```

## 描述

返回 `Float` 的哈希码。有两个重载：无参实例方法 `hashCode()` 返回当前 `Float` 对象包装值的哈希码；静态方法 `Float.hashCode(float)` 返回一个 `float` 值的哈希码，两者结果一致。

实现上返回的正是 `Float.floatToIntBits(value)` 的结果，也就是该 `float` 的 32 位 IEEE 754 位模式。这一选择保证哈希码与 `Float.equals` 口径一致：

- 所有 NaN 的哈希码都是规范 NaN 的位模式 `0x7fc00000`，与 `NaN.equals(NaN)` 为 `true` 一致。
- `+0.0f` 的哈希码是 `0`，`-0.0f` 的哈希码是 `0x80000000`（负数），与两者 `equals` 为 `false` 一致。

在 `HashMap`、`HashSet` 里用 `Float` 作键时，不需要自己改哈希逻辑；静态重载则适合在手写 `hashCode()` 时把 `float` 字段混入哈希。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>静态重载要计算哈希码的 <code>float</code> 值；无参实例重载没有参数，计算的是对象自身包装的值。</dd>
</dl>

## 返回值

返回 `int`：该 `float` 值的哈希码，等于 `Float.floatToIntBits` 的结果。`Float.hashCode(float)` 与对应 `Float` 对象的 `hashCode()` 返回值相同。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#hashCode-basic -->
```java
System.out.println("new Float(1.0f).hashCode() = " + new Float(1.0f).hashCode());
// => new Float(1.0f).hashCode() = 1065353216
System.out.println("十六进制: 0x" + Integer.toHexString(new Float(1.0f).hashCode()));
// => 十六进制: 0x3f800000
System.out.println("Float.hashCode(1.0f) == new Float(1.0f).hashCode(): "
        + (Float.hashCode(1.0f) == new Float(1.0f).hashCode()));
// => Float.hashCode(1.0f) == new Float(1.0f).hashCode(): true
System.out.println("Float.hashCode(0.0f) = " + Float.hashCode(0.0f));
// => Float.hashCode(0.0f) = 0
System.out.println("Float.hashCode(-0.0f) = " + Float.hashCode(-0.0f));
// => Float.hashCode(-0.0f) = -2147483648
System.out.println("Float.hashCode(NaN) = " + Float.hashCode(Float.NaN));
// => Float.hashCode(NaN) = 2143289344
System.out.println("与 floatToIntBits 一致: " + (Float.hashCode(-1.0f) == Float.floatToIntBits(-1.0f)));
// => 与 floatToIntBits 一致: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#hashCode, java.lang.Float#hashCode-float}}

## 参见

- {{Jref java.lang.Float#equals}}：与哈希码保持一致的相等判定
- {{Jref java.lang.Float#floatToIntBits}}：哈希码的直接来源
- {{Jref java.lang.Float#compareTo}}：排序用的比较方法
- [`Float`](../index.md) —— 这个类型的全部成员
