---
title: Integer
compat: java.lang.Integer
---

# Integer

**`Integer`** 是基本类型 `int` 的包装类：把 `int` 装箱成对象（缓存 `-128 ~ 127`），也是 `parseInt`、进制转换和整套位运算工具的宿主。

## 描述

`Integer` 是 8 个包装类里最常打交道的一个。除了 5 个字段和 2 个构造器，40 多个方法分四类角色：

- **装箱与拆箱**：`valueOf` / `intValue` 系列撑起自动装箱，`equals` / `compareTo` / `hashCode` 让 `Integer` 能进集合。**两个构造器从 JDK 9 起废弃**，装箱永远走 `valueOf`。
- **解析与转换**：`parseInt` 把文本变成 `int`，`decode` 认 `0x` / `#` / 前导 `0` 三种进制记号，`toString(int, radix)` 与 `toHexString` 一族反着走；数值转换由继承自 `Number` 的 `byteValue` ~ `doubleValue` 承担。
- **位运算工具箱**：`bitCount`、`highestOneBit`、`rotateLeft`、`reverse`、`signum`……这些静态方法就是 `int` 的 32 个比特位的"操作面板"，JDK 里的 `HashMap`、`Arrays.sort` 都靠它们。
- **无符号算术**：`int` 本身没有无符号类型，JDK 1.8 起用 `compareUnsigned` / `divideUnsigned` / `toUnsignedLong` 这一组把 `int` 的 32 位**当无符号数**解释。

### 装箱缓存：-128 ~ 127

`valueOf(int)` 不一定新建对象：`-128 ~ 127` 落在 JVM 启动时就建好的缓存数组里，**同一数值返回同一个对象**，所以 `Integer.valueOf(127) == Integer.valueOf(127)` 是 `true`，超出这个范围就是两个对象。这是包装类比较必须用 `equals` 的根本原因（见 [valueOf()](valueOf/)）。

### int 的边界：回绕而非异常

`int` 是 32 位补码，`MAX_VALUE + 1` 回绕成 `MIN_VALUE`，不抛任何异常；`Math.abs(MIN_VALUE)` 没有对应的正数，结果还是它自己（见 [MAX_VALUE](MAX_VALUE/) / [MIN_VALUE](MIN_VALUE/)）。跨边界的比较要避开减法溢出，用 [compare](compare/)。

{{Members java.lang.Integer}}

## 版本兼容性

`Integer` 从 JDK 1.0 就有，54 个成员里最晚加入的是 JDK 1.8 的无符号算术与 `BYTES` / `sum` / `max` / `min` / `hashCode(int)` 一批；三个进制字符串方法细标为 1.0.2。构造器两个重载自 JDK 9 起废弃：

{{Compat java.lang.Integer}}

{{MemberCompat java.lang.Integer}}

## 参见

- [valueOf()](valueOf/) / [equals()](equals/) —— 装箱缓存与 `==` 陷阱
- [parseInt()](parseInt/) / [decode()](decode/) / [toString()](toString/) —— 文本 ↔ 数值互转
- {{Jref java.lang.String#format-String-Object}} —— 要宽度、千分位等格式控制时，从 int 到字符串的另一条路
- [Object](../Object/index.md) —— `equals` / `hashCode` / `toString` 的通用契约
- [`java.lang`](../index.md) —— 本包全部类型
