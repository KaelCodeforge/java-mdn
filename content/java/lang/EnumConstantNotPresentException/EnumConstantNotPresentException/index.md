---
title: EnumConstantNotPresentException(...)
compat: java.lang.EnumConstantNotPresentException#EnumConstantNotPresentException
---

# EnumConstantNotPresentException(...)

构造一个 `EnumConstantNotPresentException`，为指定的枚举常量记录缺失信息：枚举类型和常量名都会保存起来供 `enumType()`、`constantName()` 读取，详细消息由二者拼接而成。

```java
public EnumConstantNotPresentException(java.lang.Class<? extends java.lang.Enum> enumType, String constantName)
```

## 参数

<dl class="api-list">
<dt><code>enumType</code></dt>
<dd>缺失常量所属的枚举类型。它被保存起来供 <code>enumType()</code> 返回，同时其全名也用于拼接详细消息。</dd>
<dt><code>constantName</code></dt>
<dd>缺失常量的名字。它被保存起来供 <code>constantName()</code> 返回，同时拼接进详细消息。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- 这是该类唯一的构造器。它调用父类 `RuntimeException` 的构造器，把详细消息设置为 `enumType.getName() + "." + constantName`；因此 `getMessage()` 得到的就是“枚举类型全名.常量名”。
- 两个参数都会被保存：`enumType()` 返回构造时传入的 `Class` 对象本身，`constantName()` 返回传入的字符串本身。
- 构造器不会校验枚举类型里是否真的缺少这个常量，也不会校验 `constantName` 是否为合法 Java 标识符；它只负责构造异常对象，判定缺失是调用方（例如反射读取注解的代码）的事。
- 与大多数异常不同，它不用 `cause` 记录底层原因：`getCause()` 返回 `null`，也没有接收 `Throwable` 的重载。

## 示例

**构造并查看自动生成的详细消息**

<!-- doctest java/lang/EnumConstantNotPresentException/EnumConstantNotPresentExceptionBasics.java#constructor-message -->
```java
EnumConstantNotPresentException e = new EnumConstantNotPresentException(Color.class, "BLUE");
System.out.println("getMessage(): " + e.getMessage());
// => getMessage(): EnumConstantNotPresentExceptionBasics$Color.BLUE
System.out.println("toString(): " + e);
// => toString(): java.lang.EnumConstantNotPresentException: EnumConstantNotPresentExceptionBasics$Color.BLUE
System.out.println("getClass().getName(): " + e.getClass().getName());
// => getClass().getName(): java.lang.EnumConstantNotPresentException
```
<!-- /doctest -->

**嵌套枚举类型的全名**

<!-- doctest java/lang/EnumConstantNotPresentException/EnumConstantNotPresentExceptionBasics.java#nested-enum-name -->
```java
EnumConstantNotPresentException state = new EnumConstantNotPresentException(Thread.State.class, "SLEEPING");
System.out.println("嵌套枚举的消息: " + state.getMessage());
// => 嵌套枚举的消息: java.lang.Thread$State.SLEEPING
System.out.println("constantName(): " + state.constantName());
// => constantName(): SLEEPING
```
<!-- /doctest -->

嵌套枚举类型的 `getName()` 会把外围类与内部类用 `$` 连接起来，拼出的消息也随之如此。

## 版本兼容性

{{Compat java.lang.EnumConstantNotPresentException#EnumConstantNotPresentException}}

## 参见

- {{Jref java.lang.EnumConstantNotPresentException#enumType}} —— 读取保存的枚举类型
- {{Jref java.lang.EnumConstantNotPresentException#constantName}} —— 读取保存的常量名
- [`EnumConstantNotPresentException`](../index.md) —— 这个类型的全部成员
