---
title: Enum(...)
compat: java.lang.Enum#Enum
---

# Enum(...)

```java
protected Enum(String name, int ordinal)
```

## 描述

`Enum` 的唯一构造器：程序员不能调用它，它只供编译器针对 `enum` 类型声明生成的代码使用。

声明一个 `enum` 时，编译器会为它生成一个继承 `Enum` 的类，并在该类的构造器里调用 `super(name, ordinal)`：名字就是常量声明的标识符，序号就是它在声明中的位置（从 0 开始）。因此你在枚举构造器里写代码时，传入的参数已经由编译器填好，自己不需要也无法显式调用这个构造器。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>该枚举常量的名字，也就是声明它时使用的标识符。</dd>
<dt><code>ordinal</code></dt>
<dd>该枚举常量的序号，即它在枚举声明中的位置；第一个常量的序号为 0。</dd>
</dl>

## 返回值

没有返回值。

## 异常

`Enum(String name, int ordinal)` 是 `protected` 构造器，从 `Enum` 及其子类之外无法直接调用；通过反射调用同样会因访问权限被拒绝。

## 示例

<!-- doctest java/lang/Enum/EnumJob068.java#Enum-constructor -->
```java
System.out.println("枚举常量初始化时由编译器调用构造器，name/ordinal 随之确定 -> " + Planet.MERCURY.name() + "#" + Planet.MERCURY.ordinal() + "，自定义字段 order=" + Planet.MERCURY.order);
// => 枚举常量初始化时由编译器调用构造器，name/ordinal 随之确定 -> MERCURY#0，自定义字段 order=1
Constructor<?> enumCtor = Enum.class.getDeclaredConstructor(String.class, int.class);
System.out.println("Enum 构造器签名 -> " + enumCtor);
// => Enum 构造器签名 -> protected java.lang.Enum(java.lang.String,int)
System.out.println("protected 修饰 -> " + Modifier.isProtected(enumCtor.getModifiers()));
// => protected 修饰 -> true
try {
    enumCtor.newInstance("X", 99);
} catch (IllegalAccessException e) {
    System.out.println("外部代码直接反射调用 -> IllegalAccessException");
// => 外部代码直接反射调用 -> IllegalAccessException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Enum#Enum}}

## 参见

- {{Jref java.lang.Enum#name}} —— 取构造时传入的名字
- {{Jref java.lang.Enum#ordinal}} —— 取构造时传入的序号
- [`Enum`](../index.md) —— 这个类型的全部成员
