---
title: FunctionalInterface
compat: java.lang.FunctionalInterface
---

# FunctionalInterface

**`@FunctionalInterface`** 是提示性的注解，表明一个接口类型的声明意图上是函数式接口；如果被标注的接口不满足函数式接口的定义，编译器会报错。

```java
public @interface FunctionalInterface extends java.lang.annotation.Annotation
```

## 描述

`@FunctionalInterface` 是一个信息性（informative）的注解类型，用于表明某个接口类型声明意图上是一个**函数式接口**（functional interface），其含义由 Java 语言规范定义。

**函数式接口的定义。** 概念上，函数式接口恰好只有一个抽象方法。`default` 方法有实现，因此不算抽象方法。如果接口声明了一个重写 `Object` 的 `public` 方法的抽象方法（例如 `equals(Object)`、`toString()`、`hashCode()`），它同样不计入该接口的抽象方法数量，因为接口的任何实现都会从 `Object` 或其他地方得到这个方法的实现。

**创建实例。** 函数式接口的实例可以用 lambda 表达式、方法引用或构造器引用创建。

**编译器的强制检查。** 如果某个类型被这个注解标注，编译器必须生成错误信息，除非同时满足以下两个条件：

- 该类型是接口类型，而不是注解类型、枚举或类；
- 被标注的类型满足函数式接口的要求。

**不标注也是函数式接口。** 无论接口声明上有没有 `@FunctionalInterface`，只要它满足函数式接口的定义，编译器就会把它当作函数式接口处理，照常可以用 lambda 表达式创建实例。这个注解的作用是让编译器**主动检查**接口是否仍然只有一个抽象方法，避免后续维护中不小心多加一个抽象方法而破坏 lambda 兼容性，同时也在源码里表明设计意图。常见的函数式接口如 `Runnable`、`Comparator`、`Function`、`Predicate` 都带有这个注解。

**元注解。** 该注解带 `@Documented`、`@Retention(RetentionPolicy.RUNTIME)` 和 `@Target(ElementType.TYPE)`，只能标注类型，并会保留到运行期。

## 示例

**注解是否出现在常见接口上**

<!-- doctest java/lang/FunctionalInterface/FunctionalInterfaceJob113.java#annotation-present -->
```java
System.out.println("Calculator 有注解: " + Calculator.class.isAnnotationPresent(FunctionalInterface.class));
// => Calculator 有注解: true
System.out.println("Predicate 有注解: " + Predicate.class.isAnnotationPresent(FunctionalInterface.class));
// => Predicate 有注解: true
System.out.println("Function 有注解: " + Function.class.isAnnotationPresent(FunctionalInterface.class));
// => Function 有注解: true
System.out.println("Comparator 有注解: " + Comparator.class.isAnnotationPresent(FunctionalInterface.class));
// => Comparator 有注解: true
System.out.println("Plain 有注解: " + Plain.class.isAnnotationPresent(FunctionalInterface.class));
// => Plain 有注解: false
```
<!-- /doctest -->

**lambda 表达式与方法引用**

<!-- doctest java/lang/FunctionalInterface/FunctionalInterfaceJob113.java#lambda-and-method-reference -->
```java
Calculator add = (left, right) -> left + right;
Calculator max = Math::max;
System.out.println("add.apply(2, 3): " + add.apply(2, 3));
// => add.apply(2, 3): 5
System.out.println("max.apply(2, 3): " + max.apply(2, 3));
// => max.apply(2, 3): 3
Plain plain = () -> 7;
System.out.println("未标注注解的 Plain 也能用 lambda: " + plain.run());
// => 未标注注解的 Plain 也能用 lambda: 7
```
<!-- /doctest -->

**`default` 方法与 `Object` 方法不计入抽象方法**

<!-- doctest java/lang/FunctionalInterface/FunctionalInterfaceJob113.java#default-and-object-methods -->
```java
Named named = () -> "alice";
System.out.println("named.name(): " + named.name());
// => named.name(): alice
System.out.println("named.upperName(): " + named.upperName());
// => named.upperName(): ALICE
System.out.println("Named.of(\"bob\").name(): " + Named.of("bob").name());
// => Named.of("bob").name(): bob
System.out.println("named.equals(\"alice\"): " + named.equals("alice"));
// => named.equals("alice"): false
```
<!-- /doctest -->

**元注解**

<!-- doctest java/lang/FunctionalInterface/FunctionalInterfaceJob113.java#meta-annotations -->
```java
Retention retention = FunctionalInterface.class.getAnnotation(Retention.class);
Target target = FunctionalInterface.class.getAnnotation(Target.class);
System.out.println("Retention -> " + retention.value());
// => Retention -> RUNTIME
System.out.println("Target -> " + Arrays.toString(target.value()));
// => Target -> [TYPE]
```
<!-- /doctest -->

{{Members java.lang.FunctionalInterface}}

## 版本兼容性

{{Compat java.lang.FunctionalInterface}}

{{MemberCompat java.lang.FunctionalInterface}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`Override`](../Override/index.md) —— 声明方法重写的注解
- [`Deprecated`](../Deprecated/index.md) —— 标记程序元素已弃用的注解
