---
title: TypeNotPresentException
compat: java.lang.TypeNotPresentException
---

# TypeNotPresentException

**`TypeNotPresentException`** 表示应用程序用字符串形式的类型名去访问一个类型时，找不到该名字对应的类型定义。它是一个**非受检异常**。

```java
public class TypeNotPresentException extends RuntimeException
```

## 描述

当应用程序尝试用代表类型名的字符串访问某个类型，而指定名字的类型定义不存在时，抛出此异常。它和 `ClassNotFoundException` 的区别在于：`ClassNotFoundException` 是受检异常，而此异常是非受检的（继承自 `RuntimeException`，可随时抛出，不必在方法签名上声明 `throws`）。

| 对比项 | `TypeNotPresentException` | `ClassNotFoundException` |
|---|---|---|
| 父类 | `RuntimeException` | `ReflectiveOperationException`（受检） |
| 何时抛出 | 访问类型变量或反射读取注解等场景中发现类型缺失 | 显式按名字加载类（如 `Class.forName`）失败 |
| 调用方处理 | 可捕获，也可不捕获 | 必须捕获或声明抛出 |

这个异常不仅用于加载类、接口或注解类型时，也可能在访问**未定义的类型变量**时使用。尤其是通过 `java.lang.reflect.AnnotatedElement` 反射读取注解的 API，在注解引用了找不到的类型时可能抛出它：注解在类文件里按名字记录类型，如果被引用类型在运行时类路径上缺失，解析时就会抛出 `TypeNotPresentException`。

异常对象由 [`TypeNotPresentException(String, Throwable)`](TypeNotPresentException/index.md) 构造，保留缺失类型的全限定名与底层原因；全限定名可通过 [`typeName()`](typeName/index.md) 取回。

| 成员 | 作用 |
|---|---|
| [`TypeNotPresentException(...)`](TypeNotPresentException/index.md) | 用缺失类型名与可选原因构造异常 |
| [`typeName()`](typeName/index.md) | 返回缺失类型的全限定名 |

## 示例

直接构造一个 `TypeNotPresentException`，观察它的消息格式、`typeName()` 与底层原因；它是 `RuntimeException`，所以不需要 `throws` 声明。

<!-- doctest java/lang/TypeNotPresentException/TypeNotPresentExceptionBasics.java#TypeNotPresentException-class -->
```java
TypeNotPresentException ex = new TypeNotPresentException(
        "com.example.MissingType", new ClassNotFoundException("com.example.MissingType"));
System.out.println("异常类型: " + ex.getClass().getName());
// => 异常类型: java.lang.TypeNotPresentException
System.out.println("是 RuntimeException（非受检）: " + (ex instanceof RuntimeException));
// => 是 RuntimeException（非受检）: true
System.out.println("消息: " + ex.getMessage());
// => 消息: Type com.example.MissingType not present
System.out.println("typeName(): " + ex.typeName());
// => typeName(): com.example.MissingType
System.out.println("cause 类型: " + ex.getCause().getClass().getSimpleName());
// => cause 类型: ClassNotFoundException
```
<!-- /doctest -->

{{Members java.lang.TypeNotPresentException}}

## 版本兼容性

{{Compat java.lang.TypeNotPresentException}}

{{MemberCompat java.lang.TypeNotPresentException}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`ClassNotFoundException`](../ClassNotFoundException/index.md) —— 按名加载类失败时抛出的受检异常
- `java.lang.reflect.AnnotatedElement` —— 反射读取注解时可能抛出本异常
- {{Jref java.lang.TypeNotPresentException#typeName}} —— 取回找不到的类型名
