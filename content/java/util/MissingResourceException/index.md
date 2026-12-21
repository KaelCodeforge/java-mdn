---
title: MissingResourceException
compat: java.util.MissingResourceException
---

# MissingResourceException

**`MissingResourceException`** 表示请求的资源缺失：在 `ResourceBundle` 里找不到指定的资源包，或者资源包里找不到指定的键时抛出。

## 描述

官方 javadoc 的表述是：`MissingResourceException` 表示某个资源缺失（Signals that a resource is missing）。`ResourceBundle` 及其子类在加载资源失败时抛出这个异常，用来区分两类缺失情况：

- **整个资源包找不到**：例如 `ResourceBundle.getBundle("no.such.Bundle", Locale.US)` 找不到对应的资源类或属性文件，抛出本异常，详细消息为 `Can't find bundle for base name no.such.Bundle, locale en_US`；
- **资源包存在但键缺失**：例如对资源包调用 `getString("hello")` 而包中没有这个键，抛出本异常，详细消息为 `Can't find resource for bundle <类名>, key <键>`。

异常对象除了继承自 `RuntimeException` 的详细消息外，还保存两部分定位信息：请求的资源类名（`getClassName()`）与缺失资源的键（`getKey()`）。整个资源包找不到时，实现把资源类名记为带 locale 后缀的基名（如 `no.such.Bundle_en_US`），并把键记为空字符串。

本类继承自 `RuntimeException`，属于非受检异常，调用方不必强制捕获；需要给出友好的缺省文案时可以捕获它并读取 `getClassName()`、`getKey()` 做诊断。

实现中还提供一个包级私有的四参构造器（额外接收 `Throwable cause`），供 `ResourceBundle.getBundle` 在保留原始异常链时使用，不属于公开 API。

| 成员 | 作用 |
|---|---|
| [`MissingResourceException(...)`](MissingResourceException/index.md) | 用详细消息、资源类名和缺失键构造异常 |
| [`getClassName()`](getClassName/index.md) | 返回请求的资源类名 |
| [`getKey()`](getKey/index.md) | 返回缺失资源的键 |

```java
public class MissingResourceException extends RuntimeException
```

## 示例

下面用一个最小的 `ListResourceBundle` 子类演示「键缺失」，并演示「资源包找不到」：

<!-- doctest java/util/MissingResourceException/MissingResourceExceptionBasics.java#MissingResourceException-class -->
```java
try {
    ResourceBundle.getBundle("no.such.Bundle", Locale.US);
} catch (MissingResourceException ex) {
    System.out.println("找不到资源包抛: " + ex.getClass().getName());
// => 找不到资源包抛: java.util.MissingResourceException
    System.out.println("消息: " + ex.getMessage());
// => 消息: Can't find bundle for base name no.such.Bundle, locale en_US
    System.out.println("getClassName(): " + ex.getClassName() + "，getKey(): [" + ex.getKey() + "]");
// => getClassName(): no.such.Bundle_en_US，getKey(): []
    System.out.println("是 RuntimeException 子类（非受检）: " + (ex instanceof RuntimeException));
// => 是 RuntimeException 子类（非受检）: true
}
try {
    new DemoBundle().getString("missing");
} catch (MissingResourceException ex) {
    System.out.println("缺少键抛: " + ex.getMessage());
// => 缺少键抛: Can't find resource for bundle MissingResourceExceptionBasics$DemoBundle, key missing
    System.out.println("getClassName(): " + ex.getClassName() + "，getKey(): " + ex.getKey());
// => getClassName(): MissingResourceExceptionBasics$DemoBundle，getKey(): missing
}
```
<!-- /doctest -->

资源包整体找不到时，`getClassName()` 是带 locale 后缀的基名、`getKey()` 为空字符串；包存在而键缺失时，`getClassName()` 就是资源包类名、`getKey()` 是查不到的那个键。

{{Members java.util.MissingResourceException}}

## 版本兼容性

{{Compat java.util.MissingResourceException}}

{{MemberCompat java.util.MissingResourceException}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`ResourceBundle`](../ResourceBundle/index.md) —— 抛出本异常的资源包基类
- [`ListResourceBundle`](../ListResourceBundle/index.md) —— 用数组表定义资源的资源包子类
- [`PropertyResourceBundle`](../PropertyResourceBundle/index.md) —— 从属性文件读取资源的资源包子类
- {{Jref java.util.MissingResourceException#getClassName}} —— 读取请求的资源类名
- {{Jref java.util.MissingResourceException#getKey}} —— 读取缺失资源的键
