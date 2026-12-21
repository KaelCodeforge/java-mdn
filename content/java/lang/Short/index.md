---
title: Short
compat: java.lang.Short
---

# Short

**`Short`** 是基本类型 `short` 的包装类：把一个 16 位有符号整数（范围 `-32768` 到 `32767`）装箱成对象，同时提供文本与数值互转、比较以及字节反转、无符号转换等静态工具方法。

## 描述

`Short` 类把基本类型 `short` 的值包装在对象中：一个 `Short` 类型的对象包含一个类型为 `short` 的单一字段（实现中是私有的 `short` 字段），是不可变类。除了封装一个 `short`，它还提供了把 `short` 转成 `String`、把 `String` 转成 `short` 的若干方法，以及若干常量和其他处理 `short` 值时常用的方法。

```java
public final class Short extends Number implements java.lang.Comparable<java.lang.Short>
```

它是 `final` 类，不能被继承；继承自 `Number`，实现 `Comparable<Short>`，因此可以直接比较大小、排序，也能放进需要 `Number` 的泛型结构。

### 常量

| 字段 | 值 | 含义 |
|---|---|---|
| {{Jref java.lang.Short#MAX_VALUE}} | `32767` | `short` 能表示的最大值，即 2<sup>15</sup> - 1 |
| {{Jref java.lang.Short#MIN_VALUE}} | `-32768` | `short` 能表示的最小值，即 -2<sup>15</sup> |
| {{Jref java.lang.Short#SIZE}} | `16` | 二进制补码形式表示的位数 |
| {{Jref java.lang.Short#BYTES}} | `2` | 二进制补码形式表示的字节数，等于 `SIZE / Byte.SIZE` |
| {{Jref java.lang.Short#TYPE}} | `short.class` | 表示基本类型 `short` 的 `Class` 实例 |

`short` 是 16 位补码：最大值加一会回绕成最小值，最小值减一会回绕成最大值，不抛异常。

### 装箱、拆箱与比较

- **装箱**：自动装箱和 {{Jref java.lang.Short#valueOf}} 对 `-128 ~ 127` 使用缓存数组，同一数值返回同一对象；`new Short(...)` 每次都新建对象，日常应优先用 `valueOf` 或自动装箱。构造器见 [Short(...)](constructors/)。
- **拆箱与数值转换**：{{Jref java.lang.Short#shortValue}} 返回原始的 `short`；{{Jref java.lang.Short#byteValue}} 是窄化转换，只保留低 8 位；{{Jref java.lang.Short#intValue}}、{{Jref java.lang.Short#longValue}}、{{Jref java.lang.Short#floatValue}}、{{Jref java.lang.Short#doubleValue}} 是拓宽转换，`short` 的全部取值都能被这些类型精确表示。
- **比较与哈希**：{{Jref java.lang.Short#compare}} 与 {{Jref java.lang.Short#compareTo}} 返回 `0` / 负数 / 正数；{{Jref java.lang.Short#equals}} 只在参数是数值相同的 `Short` 时为真，因此比较两个包装对象要用 `equals`，不要用 `==`。{{Jref java.lang.Short#hashCode}} 的哈希值就是数值本身（可能为负）。

### 文本解析与格式化

- {{Jref java.lang.Short#parseShort}} 把文本解析为原始 `short`：单参数按十进制，双参数支持 2 到 36 进制。
- {{Jref java.lang.Short#decode}} 自动识别进制前缀：`0x`、`0X`、`#` 是十六进制，前导 `0` 是八进制，其余是十进制，可带正负号，但不接受下划线和空格。
- {{Jref java.lang.Short#toString}} 负责反向转换：实例方法输出当前对象的十进制文本，静态方法把指定的 `short` 转成十进制字符串。

### 位操作与无符号转换

`short` 本身只有有符号类型，{{Jref java.lang.Short#toUnsignedInt}} 与 {{Jref java.lang.Short#toUnsignedLong}} 把它的 16 位按无符号数解释：负数映射为原值加 2<sup>16</sup> 的 `int` 或 `long`。{{Jref java.lang.Short#reverseBytes}} 交换补码表示中的高、低字节。

### 示例

<!-- doctest java/lang/Short/ShortJob046.java#class-basics -->
```java
Short boxed = 120;
short primitive = boxed;
System.out.println("boxed = " + boxed + ", primitive = " + primitive);
// => boxed = 120, primitive = 120
System.out.println("boxed 的类名 = " + boxed.getClass().getName());
// => boxed 的类名 = java.lang.Short
System.out.println("缓存范围内同一个对象: " + (Short.valueOf((short) 120) == Short.valueOf((short) 120)));
// => 缓存范围内同一个对象: true
System.out.println("超出缓存范围不是同一个对象: " + (Short.valueOf((short) 300) == Short.valueOf((short) 300)));
// => 超出缓存范围不是同一个对象: false
System.out.println("相等用 equals: " + Short.valueOf((short) 300).equals(Short.valueOf((short) 300)));
// => 相等用 equals: true
```
<!-- /doctest -->

{{Members java.lang.Short}}

## 版本兼容性

{{Compat java.lang.Short}}

{{MemberCompat java.lang.Short}}

## 参见

- [parseShort()](parseShort/) / [decode()](decode/) / [toString()](toString/) —— 文本与 `short` 互转
- [compare()](compare/) / [compareTo()](compareTo/) / [equals()](equals/) —— 比较与相等
- {{Jref java.lang.Integer#parseInt}} —— 同类的包装类，`short` 的解析与转换内部也借用 `Integer` 的实现
- {{Jref java.lang.Number}} —— 父类，拆箱转换方法来自这里
- [`java.lang`](../index.md) —— 本包全部类型
