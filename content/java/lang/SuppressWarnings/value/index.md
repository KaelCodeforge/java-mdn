---
title: value()
compat: java.lang.SuppressWarnings#value
---

# value()

```java
public abstract String[] value()
```

## 描述

`SuppressWarnings` 的 **`value`** 元素返回要抑制的编译告警名称数组。

- **`"unchecked"`** 用于抑制未检查告警（例如未经检查的强制转换、原始类型的使用）；各编译器还会支持并文档化额外的告警名称。
- **名称允许重复**：同一个名称出现多次时，第二次及之后出现的名称会被忽略。
- **未识别的名称不是错误**：编译器必须忽略自己不认识的告警名称；不过如果注解中包含未识别的名称，编译器也可以发出告警。
- 注解不带默认值，因此使用 `@SuppressWarnings` 时必须显式提供名称，例如 `@SuppressWarnings("unchecked")` 或 `@SuppressWarnings({"unchecked", "deprecation"})`。
- 该注解只在源码阶段保留（`RetentionPolicy.SOURCE`），所以这里描述的是编译器读取的元素，运行期通过反射读不到注解。

## 返回值

返回 `String[]`：列出要被抑制的告警名称。

## 示例

**通过注解提供要抑制的名称**

<!-- doctest java/lang/SuppressWarnings/SuppressWarningsValue.java#value-usage -->
```java
System.out.println("注解类型 -> " + SuppressWarnings.class.getName());
// => 注解类型 -> java.lang.SuppressWarnings
List<String> names = uncheckedValues();
System.out.println("被注解方法返回值 -> " + names);
// => 被注解方法返回值 -> [one, two]
```
<!-- /doctest -->

**`value()` 的声明形状**

<!-- doctest java/lang/SuppressWarnings/SuppressWarningsValue.java#value-declaration -->
```java
Method valueMethod = SuppressWarnings.class.getDeclaredMethod("value");
System.out.println("value() 返回类型是数组 -> " + valueMethod.getReturnType().isArray());
// => value() 返回类型是数组 -> true
System.out.println("value() 元素类型 -> "
        + valueMethod.getReturnType().getComponentType().getName());
// => value() 元素类型 -> java.lang.String
System.out.println("value() 是抽象方法 -> " + Modifier.isAbstract(valueMethod.getModifiers()));
// => value() 是抽象方法 -> true
```
<!-- /doctest -->

**只在编译期生效：运行期读不到**

<!-- doctest java/lang/SuppressWarnings/SuppressWarningsValue.java#value-source-retention -->
```java
Method annotated = SuppressWarningsValue.class.getDeclaredMethod("uncheckedValues");
System.out.println("运行时读到 SuppressWarnings -> "
        + annotated.getAnnotation(SuppressWarnings.class));
// => 运行时读到 SuppressWarnings -> null
System.out.println("SuppressWarnings 本身是注解类型 -> "
        + SuppressWarnings.class.isAnnotation());
// => SuppressWarnings 本身是注解类型 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SuppressWarnings#value}}

## 参见

- [`SuppressWarnings`](../index.md) —— 这个类型的全部成员与语义说明
- [`SuppressWarnings` 类页](../index.md) —— 使用原则与作用范围
- [`java.lang`](../../index.md) —— 本包全部类型
