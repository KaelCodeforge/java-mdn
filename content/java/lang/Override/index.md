---
title: Override
compat: java.lang.Override
---

# Override

**`@Override`** 声明一个方法意在重写父类型中的方法；如果实际并没有重写或实现父类型里的任何方法，编译器会直接报错。

```java
public @interface Override extends java.lang.annotation.Annotation
```

## 描述

`@Override` 表示被标注的方法声明意在重写（override）一个父类型（父类或接口）中的方法声明。

**编译器的强制检查。** 如果某个方法带有这个注解，编译器必须生成错误信息，除非满足以下条件之一：

- 该方法确实重写或实现了父类型中声明的某个方法；
- 该方法的签名与 `Object` 中声明的某个 `public` 方法具有重写等价（override-equivalent）的签名。

这两个条件覆盖了常见场景：重写父类方法、实现接口方法，以及重写 `Object` 的 `equals`、`hashCode`、`toString` 等方法。有了这项检查，父类方法被改名或参数列表发生变化、接口方法签名对不上等问题都会在编译期暴露，而不是悄悄变成一个与父类无关的新方法。

**只标注方法、只保留在源码。** 该注解的元注解为 `@Target(ElementType.METHOD)` 和 `@Retention(RetentionPolicy.SOURCE)`：它只能用在方法上，并且只保留在源码级别，不会写入字节码，因此运行期通过反射读不到它。它的价值完全体现在编译期的检查和源码可读性上。

## 示例

**重写父类方法**

<!-- doctest java/lang/Override/OverrideJob113.java#override-superclass -->
```java
Animal animal = new Dog();
System.out.println("animal.sound(): " + animal.sound());
// => animal.sound(): woof
```
<!-- /doctest -->

**实现接口方法**

<!-- doctest java/lang/Override/OverrideJob113.java#override-interface -->
```java
Greeter greeter = new FormalGreeter();
System.out.println("greeter.greet(\"Tom\"): " + greeter.greet("Tom"));
// => greeter.greet("Tom"): Hello, Tom
```
<!-- /doctest -->

**重写 `Object` 的方法**

<!-- doctest java/lang/Override/OverrideJob113.java#override-object-method -->
```java
Value a = new Value(1);
Value b = new Value(1);
System.out.println("a.equals(b): " + a.equals(b));
// => a.equals(b): true
System.out.println("a.hashCode() == b.hashCode(): " + (a.hashCode() == b.hashCode()));
// => a.hashCode() == b.hashCode(): true
```
<!-- /doctest -->

**只在源码保留**

<!-- doctest java/lang/Override/OverrideJob113.java#source-retention -->
```java
Retention retention = Override.class.getAnnotation(Retention.class);
System.out.println("Retention -> " + retention.value());
// => Retention -> SOURCE
Method sound = Dog.class.getDeclaredMethod("sound");
System.out.println("运行期读到 @Override -> " + sound.getAnnotation(Override.class));
// => 运行期读到 @Override -> null
```
<!-- /doctest -->

{{Members java.lang.Override}}

## 版本兼容性

{{Compat java.lang.Override}}

{{MemberCompat java.lang.Override}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`FunctionalInterface`](../FunctionalInterface/index.md) —— 声明函数式接口的注解
- [`SuppressWarnings`](../SuppressWarnings/index.md) —— 精确抑制指定编译告警的注解
- [`Object`](../Object/index.md) —— 声明 `equals`、`hashCode`、`toString` 等可被重写的 `public` 方法
