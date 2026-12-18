---
title: getClassName()
compat: java.util.MissingResourceException#getClassName
---

# getClassName()

```java
public String getClassName()
```

## 描述

返回构造时传入的资源类名。

返回值就是构造器 `className` 参数的引用，即请求的资源类（资源包）名称。由 `ResourceBundle.getBundle` 抛出时，它通常是基名加下划线加 locale 后缀，例如 `no.such.Bundle_en_US`；缺键时则是资源包自身的类名。构造时传了 `null` 的情况下，这里也返回 `null`。

## 返回值

返回类型为 `String`，可能为 `null`。返回的是构造时传入的同一个字符串引用，不会被复制或改写。

## 示例

<!-- doctest java/util/MissingResourceException/MissingResourceExceptionBasics.java#getClassName -->
```java
String className = new String("com.example.Messages");
MissingResourceException classEx = new MissingResourceException("找不到资源", className, "greeting");
System.out.println("getClassName(): " + classEx.getClassName());
// => getClassName(): com.example.Messages
System.out.println("返回构造时传入的同一个字符串引用: " + (classEx.getClassName() == className));
// => 返回构造时传入的同一个字符串引用: true
try {
    ResourceBundle.getBundle("no.such.Bundle", Locale.US);
} catch (MissingResourceException ex) {
    System.out.println("真实异常的 getClassName(): " + ex.getClassName());
// => 真实异常的 getClassName(): no.such.Bundle_en_US
}
```
<!-- /doctest -->

直接构造时返回传入的同一个字符串引用；`ResourceBundle.getBundle("no.such.Bundle", Locale.US)` 抛出的异常中，`getClassName()` 为 `no.such.Bundle_en_US`。

## 版本兼容性

{{Compat java.util.MissingResourceException#getClassName}}

## 参见

- {{Jref java.util.MissingResourceException#getKey}} —— 与资源类名配套的缺失键
- {{Jref java.util.MissingResourceException#MissingResourceException}} —— 构造时传入资源类名
- [`MissingResourceException`](../index.md) —— 这个类型的全部成员
