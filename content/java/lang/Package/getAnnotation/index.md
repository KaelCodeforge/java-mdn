---
title: getAnnotation()
compat: java.lang.Package#getAnnotation
---

# getAnnotation()

```java
public A getAnnotation(Class<A> annotationClass)
```

## 描述

返回这个包上**指定类型的注解**，没有则返回 `null`。类型参数 `T`（方法签名中的 `A`）是要查询并在存在时返回的注解类型。`Package` 实现了 `AnnotatedElement`，包上的注解实际写在同包的 `package-info` 类里；本方法内部找到该包的 `package-info` 类并把查询委托给它。

这里的“存在”指注解**直接出现**在 `package-info` 上。对于可重复注解，如果同一注解写了多次、编译后被包进容器注解，`getAnnotation` 只认容器而不“穿透”它，因此对单个注解类型会返回 `null`；需要展开重复注解时改用 `getAnnotationsByType`。

## 参数

<dl class="api-list">
<dt><code>annotationClass</code></dt>
<dd>要查询的注解类型的 <code>Class</code> 对象，例如 <code>Deprecated.class</code>。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `A`：注解存在时返回该注解的实例（实现该注解接口的动态代理，各成员方法返回标注时的值）；不存在、或包里没有 `package-info` 时返回 `null`。每次调用得到的注解对象不可变。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `annotationClass` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#getAnnotation-basic -->
```java
Package tagged = annotatedPackage();
System.out.println("取到 package-info 上的 Tag: " + tagged.getAnnotation(demoAnnotation("Tag")));
// => 取到 package-info 上的 Tag: @demo.pkg.Tag(value=包级标签)
System.out.println("没有该注解时: " + String.class.getPackage().getAnnotation(demoAnnotation("Tag")));
// => 没有该注解时: null
System.out.println("重复注解被容器包住时 getAnnotation 取不到: " + tagged.getAnnotation(demoAnnotation("Mark")));
// => 重复注解被容器包住时 getAnnotation 取不到: null
try {
    tagged.getAnnotation(null);
} catch (NullPointerException e) {
    System.out.println("annotationClass 为 null 抛: " + e.getClass().getSimpleName());
// => annotationClass 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

包上有 `Tag` 注解时取到对应实例；查询不存在的注解返回 `null`；写了多次的可重复注解被容器包住，`getAnnotation` 直接查单个注解看不到。

## 版本兼容性

{{Compat java.lang.Package#getAnnotation}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#getAnnotationsByType}} —— 支持展开可重复注解的查询
- {{Jref java.lang.Package#getAnnotations}} —— 一次取出全部注解
- {{Jref java.lang.Package#isAnnotationPresent}} —— 只判断是否存在
