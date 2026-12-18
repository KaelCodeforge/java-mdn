---
title: UUID
compat: java.util.UUID
---

# UUID

**`UUID`** 表示一个不可变的通用唯一标识符（universally unique identifier）：一个 128 位的值。

## 语法

```java
public final class UUID implements java.io.Serializable, java.lang.Comparable<java.util.UUID>
```

## 描述

`UUID` 的实例不可变，表示一个 128 位的值。这类全局标识符存在不同的**变体（variant）**：这个类的方法用于操作 Leach-Salz 变体，而构造器允许创建任意变体的 UUID。

### 位布局

2 号变体（Leach-Salz）的 UUID 布局如下。高 64 位（most significant long）由以下无符号字段组成：

| 掩码 | 字段 | 含义 |
|---|---|---|
| `0xFFFFFFFF00000000` | `time_low` | 时间戳低位 |
| `0x00000000FFFF0000` | `time_mid` | 时间戳中位 |
| `0x000000000000F000` | `version` | 版本号，4 位 |
| `0x0000000000000FFF` | `time_hi` | 时间戳高位 |

低 64 位（least significant long）由以下无符号字段组成：

| 掩码 | 字段 | 含义 |
|---|---|---|
| `0xC000000000000000` | `variant` | 变体 |
| `0x3FFF000000000000` | `clock_seq` | 时钟序列 |
| `0x0000FFFFFFFFFFFF` | `node` | 节点标识 |

变体字段包含一个标识 UUID 布局的值。上面的位布局只对变体值为 2、即 Leach-Salz 变体的 UUID 有效。

版本字段包含一个描述这个 UUID 类型的值。UUID 有四种基本类型：基于时间的 UUID、DCE 安全 UUID、基于名字的 UUID 和随机生成的 UUID，它们的版本值分别为 1、2、3、4（见 {{Jref java.util.UUID#version}}）。变体取值的含义见 {{Jref java.util.UUID#variant}}。

关于创建 UUID 的算法等更多信息，参见 RFC 4122: A Universally Unique IDentifier (UUID) URN Namespace 第 4.2 节 “Algorithms for Creating a Time-Based UUID”。

### 创建方式与常用操作

| 需求 | 成员 | 说明 |
|---|---|---|
| 随机生成（版本 4） | {{Jref java.util.UUID#randomUUID}} | 用密码学强度的伪随机数生成器产生 |
| 按名字生成（版本 3） | {{Jref java.util.UUID#nameUUIDFromBytes}} | 对字节数组做 MD5，再写入版本位和变体位 |
| 从字符串解析 | {{Jref java.util.UUID#fromString}} | 解析标准 36 字符表示，非法输入抛 `IllegalArgumentException` |
| 由两个 long 直接构造 | {{Jref java.util.UUID#UUID}} | 高 64 位与低 64 位原样存入，不修正版本位、变体位 |
| 还原字符串 | {{Jref java.util.UUID#toString}} | 小写十六进制，`8-4-4-4-12` 分组 |
| 取两个 long | {{Jref java.util.UUID#getMostSignificantBits}} / {{Jref java.util.UUID#getLeastSignificantBits}} | 128 位值的两半 |
| 判断类型 | {{Jref java.util.UUID#version}} / {{Jref java.util.UUID#variant}} | 从对应字段取出版本号、变体号 |
| 基于时间的字段 | {{Jref java.util.UUID#timestamp}} / {{Jref java.util.UUID#clockSequence}} / {{Jref java.util.UUID#node}} | 只对版本 1 有意义，否则抛 `UnsupportedOperationException` |
| 比较、相等、哈希 | {{Jref java.util.UUID#compareTo}} / {{Jref java.util.UUID#equals}} / {{Jref java.util.UUID#hashCode}} | 按两个 64 位字段比较、按位判等、合成哈希 |

`UUID` 实现了 `Comparable<UUID>`：排序时先比较高 64 位，再比较低 64 位。`equals` 要求参数非 `null`、是 `UUID` 对象，并且两个 64 位字段逐位相同。

## 示例

<!-- doctest java/util/UUID/UuidJob063.java#class-overview -->
```java
UUID overview = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
System.out.println("fromString -> " + overview);
// => fromString -> 123e4567-e89b-12d3-a456-426614174000
System.out.println("version -> " + overview.version() + "，variant -> " + overview.variant());
// => version -> 1，variant -> 2
System.out.println("timestamp -> " + overview.timestamp());
// => timestamp -> 203762160885450087
System.out.println("toString 往返后 equals -> " + overview.equals(UUID.fromString(overview.toString())));
// => toString 往返后 equals -> true
```
<!-- /doctest -->

{{Members java.util.UUID}}

## 版本兼容性

{{Compat java.util.UUID}}

{{MemberCompat java.util.UUID}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- {{Jref java.util.UUID#randomUUID}} —— 最常用的随机 UUID 工厂
- {{Jref java.util.UUID#fromString}} / {{Jref java.util.UUID#toString}} —— 与标准字符串互转
- {{Jref java.util.UUID#nameUUIDFromBytes}} —— 确定性的名字 UUID
