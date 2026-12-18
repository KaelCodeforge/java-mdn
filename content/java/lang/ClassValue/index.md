---
title: ClassValue
compat: java.lang.ClassValue
---

# ClassValue

**`ClassValue<T>`** 用来把一个计算出来的值与每个 `Class` 惰性关联（缓存）：第一次对某个类型调用 `get` 时通过 `computeValue` 算出值，之后对同一个类型直接返回缓存值。

## 描述

「惰性地把计算值关联到（潜在）每一个类型上」是 `ClassValue` 的定位。javadoc 给的典型例子是动态语言：如果它需要为每个遇到的消息发送调用点类构造消息分派表，就可以用 `ClassValue` 缓存快速完成消息发送所需的信息，每个类一份。

```java
public abstract class ClassValue<T>
```

`ClassValue<T>` 是抽象类，使用方式是定义子类并实现抽象方法 {{Jref java.lang.ClassValue#computeValue}}，再由框架把这个子类实例保存为静态字段：

| 想做的事 | 成员 |
|---|---|
| 提供子类构造器 | [`ClassValue(...)`](ClassValue/index.md) |
| 定义值怎么算 | {{Jref java.lang.ClassValue#computeValue}} |
| 读取某类型的值（没有就算） | {{Jref java.lang.ClassValue#get}} |
| 丢弃某类型的缓存值 | {{Jref java.lang.ClassValue#remove}} |

几个关键语义：

- **按「类型」分桶**：`get` 和 `remove` 接收 `Class<?>`。通常传类，但也可以是接口、基本类型（如 `int.class`）或 `void.class`。同一个 `ClassValue` 实例对不同类型各存一份值。
- **惰性计算**：`get(type)` 发现尚未计算时调用 `computeValue(type)`。正常情况下每个类最多调用一次，但在 `remove` 之后可能再次调用。
- **线程安全的原子安装**：计算的安装是原子的；若多个线程竞争并都算出了值，只选其中一个安装，并返回给所有竞争线程。`remove` 与 `get` 交错的状态转换见 {{Jref java.lang.ClassValue#remove}}。
- **计算抛异常**：`computeValue` 抛出的异常会让对应的 `get` 异常终止，且不会记录任何值；之后再 `get` 会重新计算。
- **缓存随类生命周期回收**：值关联在 `Class` 上，不会阻止类被卸载，所以适合框架按类缓存元数据，而不必在 `Map<Class<?>, ?>` 里长期持有类引用。

## 示例

<!-- doctest java/lang/ClassValue/ClassValueBasics.java#class-basics -->
```java
NameLength lengths = new NameLength();
System.out.println("String 的值: " + lengths.get(String.class));
// => String 的值: 16
System.out.println("Integer 的值: " + lengths.get(Integer.class));
// => Integer 的值: 17
System.out.println("再次 get String: " + lengths.get(String.class) + "，String 计算次数: " + lengths.callsFor(String.class));
// => 再次 get String: 16，String 计算次数: 1
System.out.println("Integer 计算次数: " + lengths.callsFor(Integer.class));
// => Integer 计算次数: 1
System.out.println("每个 Class 各自缓存一份值: " + (lengths.get(String.class) != lengths.get(Integer.class)));
// => 每个 Class 各自缓存一份值: true
```
<!-- /doctest -->

`NameLength` 重写 `computeValue`，按 `type.getName().length()` 算值。第一次 `get(String.class)` 触发计算，之后再次 `get` 直接命中缓存，计算次数仍是 1；`String.class` 与 `Integer.class` 各自持有一份值。

{{Members java.lang.ClassValue}}

## 版本兼容性

{{Compat java.lang.ClassValue}}

{{MemberCompat java.lang.ClassValue}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`Class`](../Class/index.md) —— `get` 与 `remove` 的键类型
- [`ThreadLocal`](../ThreadLocal/index.md) —— 另一类「按上下文缓存值」的机制，按线程而不是按类分桶
