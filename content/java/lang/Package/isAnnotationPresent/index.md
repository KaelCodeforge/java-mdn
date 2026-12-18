---
title: isAnnotationPresent()
compat: java.lang.Package#isAnnotationPresent
---

# isAnnotationPresent()

判断这个包上是否存在**指定类型的注解**。它是 `AnnotatedElement` 的默认方法，等价于 `getAnnotation(annotationClass) != null`，主要方便读取标记注解（没有成员的注解）。

```java
public boolean isAnnotationPresent(java.lang.Class<? extends java.lang.annotation.Annotation> annotationClass)
```

和 `getAnnotation` 一样，包上的注解来自同包的 `package-info` 类；如果包里没有 `package-info`，结果就是 `false`。

## 参数

<dl class="api-list">
<dt><code>annotationClass</code></dt>
<dd>要检查的注解类型的 <code>Class</code> 对象。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：该类型的注解直接出现在包的 <code>package-info</code> 上时返回 <code>true</code>，否则返回 <code>false</code>。由于底层用的是 <code>getAnnotation</code>，被包进容器注解的可重复注解，对单个注解类型查询时也会返回 <code>false</code>。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `annotationClass` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#isAnnotationPresent-basic -->
```java
Package tagged2 = annotatedPackage();
System.out.println("包上有 Tag 注解: " + tagged2.isAnnotationPresent(demoAnnotation("Tag")));
// => 包上有 Tag 注解: true
System.out.println("java.lang 上没有 Tag 注解: " + String.class.getPackage().isAnnotationPresent(demoAnnotation("Tag")));
// => java.lang 上没有 Tag 注解: false
try {
    tagged2.isAnnotationPresent(null);
} catch (NullPointerException e) {
    System.out.println("annotationClass 为 null 抛: " + e.getClass().getSimpleName());
// => annotationClass 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

`demo.pkg` 的 `package-info` 上标了 `Tag`，返回 `true`；对没有该注解的 `java.lang` 返回 `false`；参数为 `null` 时抛异常。

## 版本兼容性

{{Compat java.lang.Package#isAnnotationPresent}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#getAnnotation}} —— 取出注解本身
- {{Jref java.lang.Package#getAnnotations}} —— 列出全部注解
