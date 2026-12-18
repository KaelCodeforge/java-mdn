---
title: Deprecated
compat: java.lang.Deprecated
---

# Deprecated

**`@Deprecated`** 是标记程序元素已弃用的注解：被标注的元素不鼓励再被使用，编译器会在使用或覆盖它的非弃用代码处给出警告。

```java
public @interface Deprecated extends java.lang.annotation.Annotation
```

## 描述

带 `@Deprecated` 注解的程序元素是建议程序员不要使用的元素，原因可能有多种：使用它容易引发错误；它可能在未来的版本中被不兼容地修改或移除；它已经被一个更新、通常更好的替代方案取代；或者它已经过时。

**编译器会告警。** 当弃用的程序元素在非弃用代码中被使用或被覆盖时，编译器会发出警告。把 `@Deprecated` 用在局部变量声明、参数声明或包声明上，对编译器发出的警告没有影响。

**弃用的原因写在文档里。** 规范强烈建议在文档中用 `@deprecated` javadoc 标签说明弃用的原因；如果存在推荐的替代 API，还应当在文档里建议并链接到替代 API。替代 API 的语义常常有细微差别，这种差异也应当一并说明。`@Deprecated` 注解与 `@deprecated` javadoc 标签应当始终成对出现：有其一就应有其二。

**两个可选元素。** `@Deprecated` 还定义了两个可选元素，用来补充弃用信息：

| 元素 | 类型 | 含义 |
|---|---|---|
| `since` | `String` | 被标注元素首次被弃用的版本 |
| `forRemoval` | `boolean` | `true` 表示打算在未来的版本中移除该元素；`false` 表示不鼓励使用，但标注时没有明确的移除计划 |

规范建议为新标注的元素都提供 `since` 的值，但它不能设为必填，因为已有大量注解没有这个元素。注解元素之间没有定义的顺序，按风格约定 `since` 应放在最前面。

**元注解。** 该注解带 `@Documented`、`@Retention(RetentionPolicy.RUNTIME)` 和 `@Target({CONSTRUCTOR, FIELD, LOCAL_VARIABLE, METHOD, PACKAGE, MODULE, PARAMETER, TYPE})`：它可以标注构造器、字段、局部变量、方法、包、模块、参数和类型，并且会保留到运行期，可以通过反射读取到。

## 示例

**在程序元素上使用 `@Deprecated`**

<!-- doctest java/lang/Deprecated/DeprecatedJob113.java#annotation-usage -->
```java
System.out.println("Legacy 上有 @Deprecated: " + Legacy.class.isAnnotationPresent(Deprecated.class));
// => Legacy 上有 @Deprecated: true
System.out.println("newApi(): " + newApi());
// => newApi(): 新接口
```
<!-- /doctest -->

**通过反射读取 `since` 与 `forRemoval`**

<!-- doctest java/lang/Deprecated/DeprecatedJob113.java#annotation-elements -->
```java
Method oldMethod = DeprecatedJob113.class.getDeclaredMethod("oldApi");
Deprecated annotation = oldMethod.getAnnotation(Deprecated.class);
System.out.println("since -> " + annotation.since());
// => since -> 1.8
System.out.println("forRemoval -> " + annotation.forRemoval());
// => forRemoval -> true
Method newMethod = DeprecatedJob113.class.getDeclaredMethod("newApi");
System.out.println("newApi 上有 @Deprecated: " + (newMethod.getAnnotation(Deprecated.class) != null));
// => newApi 上有 @Deprecated: false
```
<!-- /doctest -->

**元注解**

<!-- doctest java/lang/Deprecated/DeprecatedJob113.java#meta-annotations -->
```java
Retention retention = Deprecated.class.getAnnotation(Retention.class);
System.out.println("Retention -> " + retention.value());
// => Retention -> RUNTIME
System.out.println("Documented -> " + Deprecated.class.isAnnotationPresent(Documented.class));
// => Documented -> true
```
<!-- /doctest -->

{{Members java.lang.Deprecated}}

## 版本兼容性

{{Compat java.lang.Deprecated}}

{{MemberCompat java.lang.Deprecated}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`SuppressWarnings`](../SuppressWarnings/index.md) —— 精确抑制特定编译告警的注解
- [`Override`](../Override/index.md) —— 声明方法重写的注解
