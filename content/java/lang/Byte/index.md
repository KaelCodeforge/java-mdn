---
title: Byte
compat: java.lang.Byte
---

# Byte

**`Byte`** 把基本类型 `byte` 的值包装成对象：一个 `Byte` 对象内部只有一个 `byte` 字段，同时这个类还提供 `byte` 与 `String` 互转的方法、若干常量，以及处理 `byte` 值时常用的其他方法。

## 描述

`Byte` 是不可变的 `final` 类，继承 `Number` 并实现 `Comparable<Byte>`。`byte` 是 8 位有符号二进制补码整数，取值范围 `-128` 到 `127`（即 -2<sup>7</sup> 到 2<sup>7</sup> - 1）。

```java
public final class Byte extends Number implements java.lang.Comparable<java.lang.Byte>
```

### 常量

| 字段 | 值 | 含义 |
|---|---|---|
| {{Jref java.lang.Byte#MAX_VALUE}} | `127` | `byte` 能表示的最大值，即 2<sup>7</sup> - 1 |
| {{Jref java.lang.Byte#MIN_VALUE}} | `-128` | `byte` 能表示的最小值，即 -2<sup>7</sup> |
| {{Jref java.lang.Byte#SIZE}} | `8` | 二进制补码形式表示的位数 |
| {{Jref java.lang.Byte#BYTES}} | `1` | 二进制补码形式表示的字节数，等于 `SIZE / Byte.SIZE` |
| {{Jref java.lang.Byte#TYPE}} | `byte.class` | 表示基本类型 `byte` 的 `Class` 实例 |

`byte` 的算术运算会先拓宽为 `int` 再计算，把结果转回 `byte` 时只保留低 8 位：最大值加一回绕成最小值，最小值减一回绕成最大值，不抛异常。

### 装箱、拆箱与比较

- **装箱**：{{Jref java.lang.Byte#valueOf}} 对全部 `256` 个 `byte` 值都预先缓存，同一数值总是返回同一个对象；`new Byte(...)` 每次都新建对象，日常应优先用 `valueOf` 或自动装箱。构造器见 [Byte(...)](constructors/)。
- **拆箱与数值转换**：{{Jref java.lang.Byte#byteValue}} 返回原始的 `byte`；{{Jref java.lang.Byte#shortValue}}、{{Jref java.lang.Byte#intValue}}、{{Jref java.lang.Byte#longValue}}、{{Jref java.lang.Byte#floatValue}}、{{Jref java.lang.Byte#doubleValue}} 都是拓宽基本类型转换，`byte` 的全部取值都能被这些类型精确表示。
- **比较与哈希**：{{Jref java.lang.Byte#compare}} 与 {{Jref java.lang.Byte#compareTo}} 按有符号数值返回 `0`、负数或正数；{{Jref java.lang.Byte#equals}} 只在参数是非 `null` 的 `Byte` 且数值相同时返回 `true`，因此比较两个包装对象要用 `equals` 而不是 `==`。{{Jref java.lang.Byte#hashCode}} 的哈希值就是数值本身（可能为负）。

### 文本解析与格式化

- {{Jref java.lang.Byte#parseByte}} 把字符串解析为原始 `byte`：单参数按十进制，双参数支持 2 到 36 进制，解析结果必须落在 `-128` 到 `127` 之间。
- {{Jref java.lang.Byte#decode}} 自动识别进制前缀：`0x`、`0X`、`#` 是十六进制，前导 `0` 是八进制，其余是十进制；可带正负号，但不接受下划线和空白字符。
- {{Jref java.lang.Byte#toString}} 负责反向转换：实例方法输出当前对象的十进制文本，静态方法把指定的 `byte` 转成十进制字符串。

### 无符号转换

`byte` 是有符号类型，{{Jref java.lang.Byte#toUnsignedInt}} 与 {{Jref java.lang.Byte#toUnsignedLong}} 把它的 8 位按无符号数解释：零和正数得到同值的 `int`/`long`，负数得到原值加 2<sup>8</sup> 的结果（例如 `-1` 变成 `255`）。

### 示例

<!-- doctest java/lang/Byte/ByteJob049.java#class-overview -->
```java
Byte boxed = 100;
byte primitive = boxed;
System.out.println("boxed = " + boxed + ", primitive = " + primitive);
// => boxed = 100, primitive = 100
System.out.println("boxed 的类名 = " + boxed.getClass().getName());
// => boxed 的类名 = java.lang.Byte
System.out.println("范围 = " + Byte.MIN_VALUE + " ~ " + Byte.MAX_VALUE);
// => 范围 = -128 ~ 127
System.out.println("valueOf 复用缓存对象: " + (Byte.valueOf((byte) 100) == Byte.valueOf((byte) 100)));
// => valueOf 复用缓存对象: true
System.out.println("new Byte 每次新建对象: " + (new Byte((byte) 100) != Byte.valueOf((byte) 100)));
// => new Byte 每次新建对象: true
```
<!-- /doctest -->

{{Members java.lang.Byte}}

## 版本兼容性

{{Compat java.lang.Byte}}

{{MemberCompat java.lang.Byte}}

## 参见

- [parseByte()](parseByte/) / [decode()](decode/) / [toString()](toString/) —— 文本与 `byte` 互转
- [compare()](compare/) / [compareTo()](compareTo/) / [equals()](equals/) —— 比较与相等
- {{Jref java.lang.Short#parseShort}} —— 同类的包装类，`byte` 的取值范围是它的子集
- {{Jref java.lang.Number}} —— 父类，拆箱转换方法来自这里
- [`java.lang`](../index.md) —— 本包全部类型
