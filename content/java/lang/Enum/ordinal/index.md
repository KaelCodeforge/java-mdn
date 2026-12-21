---
title: ordinal()
compat: java.lang.Enum#ordinal
---

# ordinal()

```java
public final int ordinal()
```

## 描述

`Enum` 的 `ordinal` 返回枚举常量在枚举声明中的序号：第一个常量是 0，之后按声明顺序依次递增。

序号代表常量在声明里的位置，编译器把它们逐个传给构造器保存下来。多数业务代码用不到这个方法，它是为 `EnumSet`、`EnumMap` 这类高级枚举数据结构设计的，它们靠序号做高效的位运算或数组索引。序号只取决于声明顺序：调整常量的先后会改变所有常量的序号，因此不要把 `ordinal()` 当作长期稳定的编码写进持久化数据，需要稳定名称请用 `name()`。

## 返回值

返回 `int`，该枚举常量在声明中的序号，从 0 开始，按声明顺序递增。

## 示例

<!-- doctest java/lang/Enum/EnumJob068.java#ordinal-position -->
```java
System.out.println("RED.ordinal() -> " + Color.RED.ordinal());
// => RED.ordinal() -> 0
System.out.println("GREEN.ordinal() -> " + Color.GREEN.ordinal());
// => GREEN.ordinal() -> 1
System.out.println("BLUE.ordinal() -> " + Color.BLUE.ordinal());
// => BLUE.ordinal() -> 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Enum#ordinal}}

## 参见

- {{Jref java.lang.Enum#compareTo}} —— 按序号比较两个常量
- {{Jref java.lang.Enum#name}} —— 取稳定的声明名
- [`Enum`](../index.md) —— 这个类型的全部成员
