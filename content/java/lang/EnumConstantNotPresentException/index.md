---
title: EnumConstantNotPresentException
compat: java.lang.EnumConstantNotPresentException
---

# EnumConstantNotPresentException

**`EnumConstantNotPresentException`** 表示应用程序按名字访问某个枚举常量，但该枚举类型里不存在这个名称的常量。

```java
public class EnumConstantNotPresentException extends RuntimeException
```

## 描述

当应用程序尝试按名字访问一个枚举常量，而对应的枚举类型中并没有指定名字的常量时，抛出此异常。javadoc 明确指出，这个异常可以由以反射方式读取注解的 `java.lang.reflect.AnnotatedElement` API 抛出。

**它是怎么产生的。** 注解的元素可以是枚举类型，例如 `@Retention(RetentionPolicy.RUNTIME)` 里的 `RetentionPolicy`。编译器会把枚举常量的名字写进 class 文件；如果运行时 classpath 上的枚举类是一个旧版本或新版本，少了注解里引用的那个常量，反射读取注解元素时就无法把名字解析成枚举常量，于是抛出 `EnumConstantNotPresentException`。异常对象里带着两样信息：缺失常量所属的枚举类型，以及缺失常量的名字。

**异常消息。** 构造器把详细消息设成 `枚举类型的全名 + "." + 常量名`，例如 `java.lang.Thread$State.SLEEPING`。`getMessage()` 返回的就是这个字符串。

**不要与 `IllegalArgumentException` 混淆。** 直接写代码调用 `Enum.valueOf(Class, String)` 或枚举自带的 `valueOf(String)`，传入不存在的常量名时抛出的是 `IllegalArgumentException`；`EnumConstantNotPresentException` 则专门服务于反射读取注解、按名字取枚举常量的场景。它是 `RuntimeException` 的子类，属于非受检异常。

**成员。** 它提供两个访问方法：

| 方法 | 返回 |
|---|---|
| {{Jref java.lang.EnumConstantNotPresentException#enumType}} | 缺失常量所属的枚举类型（`Class<? extends Enum>`） |
| {{Jref java.lang.EnumConstantNotPresentException#constantName}} | 缺失常量的名字（`String`） |

构造器 [`EnumConstantNotPresentException(...)`](EnumConstantNotPresentException/index.md) 接收枚举类型和常量名两个参数。

## 示例

**构造异常并读取缺失常量的信息**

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

详细消息由 `枚举类型全名 + "." + 常量名` 拼成，`getMessage()` 与 `toString()` 都能看到它。

**`enumType()` 返回枚举类型**

<!-- doctest java/lang/EnumConstantNotPresentException/EnumConstantNotPresentExceptionBasics.java#enumType -->
```java
System.out.println("enumType() == Color.class: " + (e.enumType() == Color.class));
// => enumType() == Color.class: true
System.out.println("enumType().getName(): " + e.enumType().getName());
// => enumType().getName(): EnumConstantNotPresentExceptionBasics$Color
System.out.println("enumType().getSimpleName(): " + e.enumType().getSimpleName());
// => enumType().getSimpleName(): Color
System.out.println("enumType().isEnum(): " + e.enumType().isEnum());
// => enumType().isEnum(): true
EnumConstantNotPresentException other = new EnumConstantNotPresentException(Priority.class, "URGENT");
System.out.println("另一个枚举: " + other.enumType().getSimpleName() + " -> " + other.getMessage());
// => 另一个枚举: Priority -> EnumConstantNotPresentExceptionBasics$Priority.URGENT
```
<!-- /doctest -->

**`constantName()` 返回缺失常量的名字**

<!-- doctest java/lang/EnumConstantNotPresentException/EnumConstantNotPresentExceptionBasics.java#constantName -->
```java
System.out.println("constantName(): " + e.constantName());
// => constantName(): BLUE
System.out.println("constantName() 大小写敏感: " + new EnumConstantNotPresentException(Color.class, "red").constantName());
// => constantName() 大小写敏感: red
System.out.println("other.constantName(): " + other.constantName());
// => other.constantName(): URGENT
```
<!-- /doctest -->

`constantName()` 原样返回构造时传入的名字，不会做大小写归一化，也不会去枚举里校验它是否真的存在。

{{Members java.lang.EnumConstantNotPresentException}}

## 版本兼容性

{{Compat java.lang.EnumConstantNotPresentException}}

{{MemberCompat java.lang.EnumConstantNotPresentException}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`RuntimeException`](../RuntimeException/index.md) —— 直接父类，非受检异常
- [`Enum`](../Enum/index.md) —— 枚举的公共基类，`valueOf` 找不到常量时抛的是 `IllegalArgumentException`
- {{Jref java.lang.EnumConstantNotPresentException#enumType}} —— 缺失常量所属的枚举类型
- {{Jref java.lang.EnumConstantNotPresentException#constantName}} —— 缺失常量的名字
- [`EnumConstantNotPresentException(...)`](EnumConstantNotPresentException/index.md) —— 构造器
