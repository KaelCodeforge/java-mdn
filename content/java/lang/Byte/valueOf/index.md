---
title: valueOf()
compat: java.lang.Byte#valueOf
---

# valueOf()

```java
public static Byte valueOf(String string)
public static Byte valueOf(String string, int radix)
public static Byte valueOf(byte value)
```

## 描述

`Byte` 的静态工厂方法 **`valueOf`** 有三个重载：两个把字符串解析成 `Byte` 对象（分别按十进制和指定进制），一个把原始 `byte` 装箱成 `Byte` 对象。

- `valueOf(String)`：等价于 `new Byte(Byte.parseByte(string))`，按十进制解析。
- `valueOf(String, int)`：等价于 `new Byte(Byte.parseByte(string, radix))`，按指定进制解析。
- `valueOf(byte)`：返回表示该值的缓存 `Byte` 对象；不需要新实例时应优先用它而不是构造器 `Byte(byte)`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要解析的字符串：单参数重载按有符号十进制解析，双参数重载按 <code>radix</code> 指定的进制解析。</dd>
<dt><code>radix</code></dt>
<dd>解析 <code>string</code> 时使用的进制，取值范围为 2 到 36（仅双参数重载有）。</dd>
<dt><code>value</code></dt>
<dd>要包装的 <code>byte</code> 值。</dd>
</dl>

## 返回值

返回 `Byte` 对象：

- `valueOf(String)` 按十进制解析并返回结果；
- `valueOf(String, int)` 按指定进制解析并返回结果；
- `valueOf(byte)` 返回表示该值的 `Byte` 实例。全部 `byte` 取值都被缓存，同一数值返回同一个对象。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 字符串无法解析为 `byte`（空串、`null`、非法字符、进制越界或数值超出 `-128` 到 `127`） | `NumberFormatException` |

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#valueOf-basic -->
```java
System.out.println("valueOf(\"123\") = " + Byte.valueOf("123"));
// => valueOf("123") = 123
System.out.println("valueOf(\"-128\") = " + Byte.valueOf("-128"));
// => valueOf("-128") = -128
System.out.println("valueOf(\"7f\", 16) = " + Byte.valueOf("7f", 16));
// => valueOf("7f", 16) = 127
System.out.println("valueOf(\"1111111\", 2) = " + Byte.valueOf("1111111", 2));
// => valueOf("1111111", 2) = 127
System.out.println("valueOf((byte) 100) == valueOf((byte) 100): "
        + (Byte.valueOf((byte) 100) == Byte.valueOf((byte) 100)));
// => valueOf((byte) 100) == valueOf((byte) 100): true
System.out.println("valueOf 与 new 不同: " + (Byte.valueOf((byte) 100) != new Byte((byte) 100)));
// => valueOf 与 new 不同: true
try {
    Byte.valueOf("128");
} catch (NumberFormatException e) {
    System.out.println("valueOf(\"128\") -> " + e.getClass().getSimpleName());
// => valueOf("128") -> NumberFormatException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#valueOf-String, java.lang.Byte#valueOf-String-int, java.lang.Byte#valueOf-byte}}

## 参见

- {{Jref java.lang.Byte#parseByte-String}} —— 只解析为原始 `byte`
- {{Jref java.lang.Byte#decode}} —— 自动识别进制前缀
- [Byte(...)](../constructors/) —— 每次都新建对象的构造器
- [`Byte`](../index.md) —— 这个类型的全部成员
