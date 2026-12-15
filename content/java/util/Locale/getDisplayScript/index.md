---
title: getDisplayScript()
compat: java.util.Locale#getDisplayScript
generated: true
---

# getDisplayScript()

`Locale` 的 `getDisplayScript` 是实例方法，不接收参数，返回 `String`，共 2 个重载。

```java
public String getDisplayScript()
public String getDisplayScript(java.util.Locale inLocale)
```

> 规范原文：Returns a name for the the locale's script that is appropriate for display to the user. If possible, the name will be localized for the default DISPLAY locale. Returns the empty string if this locale doesn't specify a script code

> 其余重载：Returns a name for the locale's script that is appropriate for display to the user. If possible, the name will be localized for the given locale. Returns the empty string if this locale doesn't specify a script code

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>inLocale</code></dt>
<dd>The locale for which to retrieve the display script</dd>
</dl>

## 返回值

the display name of the script code for the current default DISPLAY locale

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if inLocale is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#getDisplayScript, java.util.Locale#getDisplayScript-Locale}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员