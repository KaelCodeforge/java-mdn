---
title: Enum
compat: java.lang.Enum
---

# Enum

**`Enum`** 是所有枚举类型的公共基类：每个 `enum` 声明在编译后都会隐式继承它，从而获得 `name()`、`ordinal()`、`compareTo()` 等所有枚举常量共享的能力。

```java
public abstract class Enum<E> implements Comparable<E>, java.io.Serializable
```

## 描述

`Enum` 是所有 Java 语言枚举类型的公共基类。枚举是语言层面的类型，声明出来的每个常量都是所属枚举类的一个**单例实例**，编译器会为它合成 `public static T[] values()` 和 `public static T valueOf(String)` 两个隐式方法，分别用来取全部常量和按名称查常量。关于枚举语法的完整说明（包括编译器合成的方法）见《Java 语言规范》第 8.9 节。

类型参数 `E` 是枚举类型的子类，也就是枚举类型自身（自限定泛型 `E extends Enum<E>`）；此外，通过 `Class.getEnumConstants()` 也能从某个枚举类的 `Class` 对象取得它的全部枚举常量。所以 `compareTo`、`getDeclaringClass` 的返回类型都能精确到具体的枚举类型，不需要强转。`Enum` 实现了 `Comparable<E>` 与 `Serializable`。

`Enum` 对枚举常量做了几条固定约定，这些约定由它的 `final` 方法保证，枚举类无法推翻：

| 约定 | 体现 | 说明 |
|---|---|---|
| 单例身份 | {{Jref java.lang.Enum#equals}}、{{Jref java.lang.Enum#hashCode}}、{{Jref java.lang.Enum#clone}} | `equals` 就是引用比较 `==`；`clone` 永远抛 `CloneNotSupportedException`，保证枚举常量不会被复制 |
| 声明顺序 | {{Jref java.lang.Enum#ordinal}}、{{Jref java.lang.Enum#compareTo}} | 第一个常量的序号是 0，`compareTo` 按序号比较，自然顺序就是声明顺序 |
| 精确名称 | {{Jref java.lang.Enum#name}}、{{Jref java.lang.Enum#getDeclaringClass}} | `name()` 原样返回声明标识符；带常量专属类体的常量，`getDeclaringClass()` 仍返回枚举类本身 |
| 可重写显示 | {{Jref java.lang.Enum#toString}} | 默认返回名字，枚举类可以重写它以输出更友好的文本 |
| 按名查找 | {{Jref java.lang.Enum#valueOf}} | 既可以用 `Enum.valueOf(SomeEnum.class, "NAME")`，通常也直接用枚举类型上隐式的 `SomeEnum.valueOf("NAME")` |

还有一个使用上的建议：把枚举类型当作集合元素类型或 `Map` 的键类型时，有专门面向枚举实现的高效版本 [`EnumSet`](../../util/EnumSet/index.md) 和 [`EnumMap`](../../util/EnumMap/index.md)，它们内部直接按枚举的序号索引，比通用集合实现更快，也天然保持声明顺序。

枚举的构造器是 `protected` 的 {{Jref java.lang.Enum#Enum}}，只由编译器为 `enum` 声明生成的代码调用，程序员不能自己 `new` 一个 `Enum`。枚举类也不能定义自己的 `finalize` 方法，见 {{Jref java.lang.Enum#finalize}}。

## 示例

**枚举常量的名称、序号、比较与按名查找**

<!-- doctest java/lang/Enum/EnumJob068.java#Enum-overview -->
```java
System.out.println("values() 按声明顺序 -> " + Arrays.toString(Color.values()));
// => values() 按声明顺序 -> [RED, GREEN, BLUE]
System.out.println("name() -> " + Color.GREEN.name() + "，ordinal() -> " + Color.GREEN.ordinal());
// => name() -> GREEN，ordinal() -> 1
System.out.println("valueOf 找回同一常量 -> " + (Color.valueOf("BLUE") == Color.BLUE));
// => valueOf 找回同一常量 -> true
System.out.println("Enum.valueOf 也得到同一常量 -> " + (Enum.valueOf(Color.class, "RED") == Color.RED));
// => Enum.valueOf 也得到同一常量 -> true
System.out.println("compareTo 按声明顺序 -> " + Color.RED.compareTo(Color.BLUE));
// => compareTo 按声明顺序 -> -2
System.out.println("EnumSet 按声明顺序 -> " + EnumSet.of(Color.BLUE, Color.RED));
// => EnumSet 按声明顺序 -> [RED, BLUE]
EnumMap<Color, Integer> scores = new EnumMap<Color, Integer>(Color.class);
scores.put(Color.GREEN, 5);
scores.put(Color.RED, 7);
System.out.println("EnumMap 按声明顺序遍历 -> " + scores);
// => EnumMap 按声明顺序遍历 -> {RED=7, GREEN=5}
```
<!-- /doctest -->

{{Members java.lang.Enum}}

## 版本兼容性

{{Compat java.lang.Enum}}

{{MemberCompat java.lang.Enum}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`EnumSet`](../../util/EnumSet/index.md) —— 枚举专用的集合实现，按声明顺序遍历
- [`EnumMap`](../../util/EnumMap/index.md) —— 以枚举为键的映射实现
- [`Comparable`](../Comparable/index.md) —— `Enum` 实现的自然顺序比较约定
- [`Object`](../Object/index.md) —— `equals` / `hashCode` / `toString` 的原始约定
