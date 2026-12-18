---
title: getExtension()
compat: java.util.Locale#getExtension
---

# getExtension()

```java
public String getExtension(char key)
```

## 描述

返回与该 `Locale` 关联的、指定 key 的扩展值（或私有使用扩展值）；该 key 没有对应扩展时返回 `null`。格式良好的 key 必须是 `[0-9A-Za-z]` 中的一个字符。key 不区分大小写，例如 `'z'` 和 `'Z'` 表示同一个扩展。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>扩展的键，单字符，合法范围是 <code>[0-9A-Za-z]</code>。常见的键有 <code>'u'</code>（Unicode 区域扩展）和 <code>'x'</code>（私有使用扩展），分别见 <code>UNICODE_LOCALE_EXTENSION</code> 和 <code>PRIVATE_USE_EXTENSION</code>。</dd>
</dl>

## 返回值

返回扩展的值字符串；没有这个扩展时返回 `null`。例如 `Locale.forLanguageTag("en-US-u-ca-buddhist").getExtension('u')` 返回 `ca-buddhist`，传 `'U'` 结果相同；`getExtension('x')` 返回 `null`。私有使用扩展 `en-US-x-private` 的 `getExtension('x')` 返回 `private`。完全没有扩展的 `Locale.US` 对任何合法 key 都返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 不是 `[0-9A-Za-z]` 中的字符（如 `'-'`、空格） | `IllegalArgumentException`，消息形如 `Ill-formed extension key: -` |

## 示例

**按 key 取扩展值**

<!-- doctest java/util/Locale/LocaleJob014.java#getExtension-basic -->
```java
{
    Locale loc = Locale.forLanguageTag("en-US-u-ca-buddhist");
    System.out.println("u -> " + loc.getExtension('u'));
// => u -> ca-buddhist
    System.out.println("U（不区分大小写）-> " + loc.getExtension('U'));
// => U（不区分大小写）-> ca-buddhist
    System.out.println("x（没有这个扩展）-> " + loc.getExtension('x'));
// => x（没有这个扩展）-> null
    Locale priv = Locale.forLanguageTag("en-US-x-private");
    System.out.println("en-US-x-private getExtension('x') -> " + priv.getExtension('x'));
// => en-US-x-private getExtension('x') -> private
    System.out.println("Locale.US getExtension('u') -> " + Locale.US.getExtension('u'));
// => Locale.US getExtension('u') -> null
}
```
<!-- /doctest -->

**不合法的 key 抛异常**

<!-- doctest java/util/Locale/LocaleJob014.java#getExtension-invalid -->
```java
{
    try {
        Locale.US.getExtension('-');
    } catch (IllegalArgumentException e) {
        System.out.println("'-' -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => '-' -> IllegalArgumentException: Ill-formed extension key: -
    }
    try {
        Locale.US.getExtension(' ');
    } catch (IllegalArgumentException e) {
        System.out.println("空格 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 空格 -> IllegalArgumentException: Ill-formed extension key:  
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getExtension}}

## 参见

- {{Jref java.util.Locale#getExtensionKeys}} —— 列出该区域拥有的全部扩展键
- {{Jref java.util.Locale#UNICODE_LOCALE_EXTENSION}} / {{Jref java.util.Locale#PRIVATE_USE_EXTENSION}} —— 两个常用键常量
- {{Jref java.util.Locale#getUnicodeLocaleType}} —— 从 Unicode 扩展里按类型取值
- [`Locale`](../index.md) —— 这个类型的全部成员
