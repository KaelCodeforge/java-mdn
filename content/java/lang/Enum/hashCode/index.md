---
title: hashCode()
compat: java.lang.Enum#hashCode
---

# hashCode()

```java
public final int hashCode()
```

## 描述

`Enum` 的 `hashCode` 返回该枚举常量的哈希码，与 `equals` 的引用身份判等约定保持一致。

实现直接调用 `super.hashCode()`，也就是按对象身份计算哈希。同一常量多次调用得到相同的值，`equals` 为 `true` 的两个引用必然是同一个对象，哈希码自然也相等，所以枚举常量可以安全地放进 `HashSet`、`HashMap` 等基于哈希的集合。方法被声明为 `final`，枚举类不能重写它。

## 返回值

返回 `int`，该枚举常量的哈希码。javadoc 只保证它与 `equals` 的约定一致：同一常量多次调用结果相同，相等的常量哈希码相等。

## 示例

<!-- doctest java/lang/Enum/EnumJob068.java#hashCode-stable -->
```java
System.out.println("同一常量 hashCode() 稳定 -> " + (Color.RED.hashCode() == Color.RED.hashCode()));
// => 同一常量 hashCode() 稳定 -> true
System.out.println("equals 相等的常量 hashCode() 相等 -> " + (Color.RED.equals(Color.valueOf("RED")) && Color.RED.hashCode() == Color.valueOf("RED").hashCode()));
// => equals 相等的常量 hashCode() 相等 -> true
Set<Color> set = new HashSet<Color>();
set.add(Color.RED);
set.add(Color.valueOf("RED"));
System.out.println("放入 HashSet 后去重 -> " + set.size());
// => 放入 HashSet 后去重 -> 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Enum#hashCode}}

## 参见

- {{Jref java.lang.Enum#equals}} —— 仅当是同一个常量时相等
- [`Enum`](../index.md) —— 这个类型的全部成员
- [`Object`](../../Object/index.md) —— `hashCode` 的原始约定
