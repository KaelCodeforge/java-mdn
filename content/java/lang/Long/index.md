---
title: Long
compat: java.lang.Long
---

# Long

**`Long`** 是基本类型 `long` 的包装类：把一个 64 位有符号整数装箱成对象，同时提供文本与数值互转、位运算、无符号算术等一整套静态工具。

## 描述

`Long` 用一个私有的 `long` 字段保存值，是不可变类。除了封装一个 `long`，它还承担了围绕 `long` 的全部常用操作：`long` 与 `String` 的相互转换、若干常量，以及处理 `long` 值时用到的各种工具方法。

```java
public final class Long extends Number implements java.lang.Comparable<java.lang.Long>
```

它是 `final` 类，不能被继承；继承自 `Number`，实现 `Comparable<Long>`，因此可以直接比较大小、排序，也能放进需要 `Number` 的泛型结构。

### 装箱、拆箱与比较

- **装箱**：`valueOf(long)` 和 `valueOf(String)` 是推荐的入口，前者对 `-128 ~ 127` 的值使用缓存数组，同一数值返回同一对象；`new Long(...)` 每次都新建对象，日常应优先用 `valueOf` 或自动装箱。
- **拆箱**：`longValue()` 返回原始的 `long`；`intValue()`、`shortValue()`、`byteValue()` 是窄化转换，只保留低位；`floatValue()`、`doubleValue()` 是拓宽转换，大整数可能丢失精度。
- **比较与哈希**：`compareTo(Long)`、静态 `compare(long, long)` 返回 `-1` / `0` / `1`；`compareUnsigned` 把两数当无符号数比大小。`equals(Object)` 只在参数是数值相同的 `Long` 时为真，因此判断相等一律用 `equals`，不要用 `==`。`hashCode()` 把 64 位值的高、低 32 位异或起来，与 `hashCode(long)` 一致。

### 文本解析与格式化

- `parseLong(String)` 按十进制解析文本，`parseLong(String, int)` 支持 2 到 36 进制；`parseUnsignedLong` 把结果解释为无符号数。
- `decode(String)` 自动识别进制前缀：`0x`、`0X`、`#` 是十六进制，前导 `0` 是八进制，其余是十进制，可带正负号，但不接受下划线和空格。
- `toString(long)` 与带进制的 `toString(long, int)`、`toHexString`、`toOctalString`、`toBinaryString`、`toUnsignedString` 负责反向转换；无符号版本把负数当作无符号 64 位数输出。
- `getLong(String)` 一族从系统属性读取文本，再按 `decode` 的语法解释成 `long`。

### 位运算与无符号算术

`long` 有 64 个比特位，`Long` 提供了一整套位操作工具，`SIZE` 为 `64`、`BYTES` 为 `8`：

| 工具 | 作用 |
|---|---|
| {{Jref java.lang.Long#bitCount}} | 统计 1 的个数（population count） |
| {{Jref java.lang.Long#highestOneBit}} / {{Jref java.lang.Long#lowestOneBit}} | 只保留最高位 / 最低位的那个 1 |
| `numberOfLeadingZeros` / `numberOfTrailingZeros` | 前导零 / 末尾零的个数 |
| `rotateLeft` / `rotateRight` | 循环移位，移出的位从另一侧补回 |
| `reverse` / `reverseBytes` | 按位反转 / 按字节反转 |
| `signum` | 取出符号：负数 -1、零 0、正数 1 |

因为 `long` 没有无符号类型，`compareUnsigned`、`divideUnsigned`、`remainderUnsigned`、`parseUnsignedLong`、`toUnsignedString` 这一组方法把它当作无符号 64 位整数来处理。补码下加、减、乘的位结果在有符号与无符号解释下完全相同，所以只补了无符号的除法和取余。这些位操作方法的实现参考了 Henry S. Warren, Jr. 的《Hacker's Delight》。

### 边界与溢出

`long` 是 64 位补码：`MAX_VALUE` 是 2 的 63 次方减 1，`MIN_VALUE` 是负的 2 的 63 次方。算术溢出不会抛异常，而是直接回绕，`MAX_VALUE + 1` 变成 `MIN_VALUE`；`Math.abs(MIN_VALUE)` 也没有对应的正数，结果仍是它自己。要比较两个 `long`，用 `compare` 而不是相减，可以避开差值的溢出。

<!-- doctest java/lang/Long/LongJob24Overview.java#overview-basics -->
```java
Long boxed = 42L;
long unboxed = boxed;
System.out.println("自动装箱: " + boxed);
// => 自动装箱: 42
System.out.println("自动拆箱: " + unboxed);
// => 自动拆箱: 42
System.out.println("Long.MAX_VALUE = " + Long.MAX_VALUE);
// => Long.MAX_VALUE = 9223372036854775807
System.out.println("Long.MIN_VALUE = " + Long.MIN_VALUE);
// => Long.MIN_VALUE = -9223372036854775808
System.out.println("Long.compare(MIN_VALUE, MAX_VALUE) = " + Long.compare(Long.MIN_VALUE, Long.MAX_VALUE));
// => Long.compare(MIN_VALUE, MAX_VALUE) = -1
System.out.println("0x7fffffffffffffffL == Long.MAX_VALUE: " + (0x7fffffffffffffffL == Long.MAX_VALUE));
// => 0x7fffffffffffffffL == Long.MAX_VALUE: true
```
<!-- /doctest -->

{{Members java.lang.Long}}

## 版本兼容性

下表逐行列出全部成员的兼容情况：

{{Compat java.lang.Long}}

{{MemberCompat java.lang.Long}}

## 参见

- [Integer](../Integer/index.md)：32 位包装类，方法与 `Long` 大体对称
- [Object](../Object/index.md)：`equals` / `hashCode` / `toString` 的通用约定
- [Number](../Number/index.md)：`Long` 的父类，定义各种数值转换方法
- {{Jref java.lang.Long#parseLong-String}} / {{Jref java.lang.Long#decode}}：文本解析的两种入口
- {{Jref java.lang.Long#valueOf-long}} / {{Jref java.lang.Long#equals}}：装箱缓存与相等判断
- [`java.lang`](../index.md)：本包全部类型
