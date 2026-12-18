---
title: Record
compat: java.lang.Record
---

# Record

**`Record`** 是所有 `record` 类的公共基类：每个 `record` 声明在编译后都隐式继承它，`equals`、`hashCode`、`toString` 的隐式实现也都由它定义。

## 描述

`Record` 是 Java 语言中所有 record 类的公共基类。关于 record 的更多信息（包括编译器隐式声明并合成的方法的描述），可以查阅 Java 语言规范中关于 Record Types 的章节。

```java
public abstract class Record
```

**record 类**是为一组固定值（称为**记录组件**，record components）提供的浅层不可变、透明的载体。Java 语言提供了简洁的声明语法：在 record 头部声明记录组件，头部声明的组件列表构成**记录描述符**（record descriptor）。

一个 record 类必须有以下成员：

| 强制成员 | 要求 |
|---|---|
| **规范构造器**（canonical constructor） | 访问权限至少与 record 类本身一样宽；描述符与记录描述符相同 |
| 每个组件一个 `private final` 字段 | 名称和类型与对应组件相同 |
| 每个组件一个 `public` 访问器方法 | 名称和返回类型与对应组件相同 |

如果这些成员没有在 record 类体中显式声明，编译器会提供隐式实现：

- 隐式的规范构造器访问权限与 record 类相同，用对应的构造器参数初始化各个组件字段。
- 隐式的访问器方法返回对应组件字段的值。
- 隐式声明的 `Object.equals(Object)`、`Object.hashCode()`、`Object.toString()` 由全部组件字段派生。

需要显式声明规范构造器或访问器方法，主要出于这些目的：校验构造器参数、对可变组件做防御性拷贝，或者对一组组件做规范化（例如把有理数约到最简）。

所有 record 类都必须满足下面这条不变量：若 record `R` 的组件为 `c1, c2, ... cn`，则按如下方式复制一个 record 实例：

```java
R copy = new R(r.c1(), r.c2(), ..., r.cn());
```

必须满足 `r.equals(copy)`。

关于序列化：实现了 `java.io.Serializable` 的 record 类称为可序列化 record。可序列化 record 的序列化与反序列化方式与普通可序列化对象不同：反序列化时会调用 record 的规范构造器来构造对象，且 `readObject`、`writeObject` 等某些序列化相关方法对可序列化 record 会被忽略。

关于反射：可以在运行时通过反射获取 record 类的结构，详见 `Class.isRecord()` 与 `Class.getRecordComponents()`。

| 想做的事 | 成员 |
|---|---|
| record 构造器隐式调用的父类构造器 | [`Record(...)`](Record/index.md) |
| 按组件比较是否相等 | {{Jref java.lang.Record#equals}} |
| 生成哈希值 | {{Jref java.lang.Record#hashCode}} |
| 生成文本表示 | {{Jref java.lang.Record#toString}} |

## 示例

<!-- doctest java/lang/Record/RecordBasics.java#class-basics -->
```java
Point p = new Point(3, 4);
System.out.println("访问器 x(): " + p.x() + "，y(): " + p.y());
// => 访问器 x(): 3，y(): 4
System.out.println("toString(): " + p);
// => toString(): Point[x=3, y=4]
System.out.println("Record 是所有 record 的父类: " + (p instanceof Record));
// => Record 是所有 record 的父类: true
Record base = p;
System.out.println("通过 Record 引用调用 toString(): " + base.toString());
// => 通过 Record 引用调用 toString(): Point[x=3, y=4]
System.out.println("Class.isRecord(): " + Point.class.isRecord());
// => Class.isRecord(): true
```
<!-- /doctest -->

`Point` 是一个 record，`new Point(3, 4)` 自动拥有访问器 `x()`、`y()` 以及 `equals`、`hashCode`、`toString`，并且它确实是 `Record` 的子类。

{{Members java.lang.Record}}

## 版本兼容性

{{Compat java.lang.Record}}

{{MemberCompat java.lang.Record}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`Class`](../Class/index.md) —— `isRecord()` 与 `getRecordComponents()` 提供运行时反射信息
- [`Object`](../Object/index.md) —— `equals`、`hashCode`、`toString` 的一般契约
