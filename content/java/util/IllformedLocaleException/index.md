---
title: IllformedLocaleException
compat: java.util.IllformedLocaleException
---

# IllformedLocaleException

**`IllformedLocaleException`** 表示传给 `Locale` 或 `Locale.Builder` 的参数不是格式良好的 BCP 47 语言标签。

```java
public class IllformedLocaleException extends RuntimeException
```

## 描述

`Locale` 与 `Locale.Builder` 中的方法在参数不是格式良好的 BCP 47 标签时抛出这个异常。BCP 47 语言标签由连字符分隔的若干子标签组成，例如 `zh-Hans-CN`、`en-US`；语言、文字、地区、变体等都各有格式约束，用错分隔符（如 `en_US`）、留下空子标签（如 `zh-`）或写了不合法的地区代码（如 `USA`）都会被判定为 ill-formed。

它是 `RuntimeException` 的子类，属于非受检异常，调用 `Locale.Builder` 的各个 `set...` 方法时不必强制捕获，但需要处理用户输入语言标签的代码通常会捕获它来做降级。

**错误索引。** 除无参和只带消息的构造器外，还可以在构造异常时给出一个错误索引：从被解析值的开头算起，到解析器首次检测到错误的位置为止的近似偏移量。索引为负数表示错误索引不适用或未知。带非负索引构造时，异常消息末尾会自动附上 ` [at index N]`；通过 [`getErrorIndex()`](getErrorIndex/index.md) 可以单独读取这个索引。

| 成员 | 作用 |
|---|---|
| [`IllformedLocaleException(...)`](constructors/index.md) | 三个构造器：无参、只带消息、带消息与错误索引 |
| [`getErrorIndex()`](getErrorIndex/index.md) | 返回首次检测到错误的位置，负值表示未知或不适用 |

## 示例

用 `Locale.Builder` 解析不合法的 BCP 47 标签，捕获异常并读取消息与错误索引。

<!-- doctest java/util/IllformedLocaleException/IllformedLocaleExceptionBasics.java#IllformedLocaleException-class -->
```java
try {
    Locale.Builder builder = new Locale.Builder();
    builder.setLanguageTag("en_US");
} catch (IllformedLocaleException e) {
    System.out.println("异常类型: " + e.getClass().getName());
// => 异常类型: java.util.IllformedLocaleException
    System.out.println("是 RuntimeException: " + (e instanceof RuntimeException));
// => 是 RuntimeException: true
    System.out.println("消息: " + e.getMessage());
// => 消息: Invalid subtag: en_US [at index 0]
    System.out.println("错误索引: " + e.getErrorIndex());
// => 错误索引: 0
}
try {
    new Locale.Builder().setLanguageTag("zh-");
} catch (IllformedLocaleException e) {
    System.out.println("zh- 的消息: " + e.getMessage());
// => zh- 的消息: Empty subtag [at index 3]
    System.out.println("zh- 的错误索引: " + e.getErrorIndex());
// => zh- 的错误索引: 3
}
```
<!-- /doctest -->

{{Members java.util.IllformedLocaleException}}

## 版本兼容性

{{Compat java.util.IllformedLocaleException}}

{{MemberCompat java.util.IllformedLocaleException}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`Locale`](../Locale/index.md) —— 语言标签的核心类型
- `Locale.Builder` —— 解析与校验 BCP 47 标签的构建器，大量抛出本异常
- {{Jref java.util.IllformedLocaleException#getErrorIndex}} —— 读取错误位置的近似偏移量
