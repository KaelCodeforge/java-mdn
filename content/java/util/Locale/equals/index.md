---
title: equals()
compat: java.util.Locale#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

判断两个 `Locale` 是否相等：语言、文字（script）、国家、变体、扩展字段全部相同才返回 `true`；与任何不是 `Locale` 的对象（包括 `null`）比较都返回 `false`。

比较的是规范化后的各字段，所以大小写不敏感的写法会相等：`new Locale("ZH", "cn")` 构造时就被归一成 `zh_CN`，与 `Locale.SIMPLIFIED_CHINESE` 相等、哈希值也相同。存在扩展字段也参与比较：`en-US` 与 `en-US-u-ca-buddhist` 不相等。两个 `Locale` 只有在五个字段都一致时才相等，与国家或语言相近无关（`zh_CN` 与 `zh_TW` 不相等）。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要比较的另一个对象。不是 <code>Locale</code> 时（含 <code>null</code>）直接视为不相等。</dd>
</dl>

## 返回值

相等返回 `true`，否则返回 `false`。

## 示例

**字段相同即相等**

<!-- doctest java/util/Locale/LocaleJob014.java#equals-same-values -->
```java
{
    Locale a = new Locale("zh", "CN");
    Locale b = Locale.SIMPLIFIED_CHINESE;
    System.out.println("new Locale(\"zh\",\"CN\") equals SIMPLIFIED_CHINESE -> " + a.equals(b));
// => new Locale("zh","CN") equals SIMPLIFIED_CHINESE -> true
    System.out.println("hashCode 相同 -> " + (a.hashCode() == b.hashCode()));
// => hashCode 相同 -> true
    Locale upper = new Locale("ZH", "cn");
    System.out.println("new Locale(\"ZH\",\"cn\") toString -> " + upper + ", equals zh_CN -> "
            + upper.equals(b));
// => new Locale("ZH","cn") toString -> zh_CN, equals zh_CN -> true
}
```
<!-- /doctest -->

**字段不同或类型不同即不相等**

<!-- doctest java/util/Locale/LocaleJob014.java#equals-differences -->
```java
{
    System.out.println("US equals UK -> " + Locale.US.equals(Locale.UK));
// => US equals UK -> false
    System.out.println("zh_CN equals zh_TW -> "
            + Locale.SIMPLIFIED_CHINESE.equals(Locale.TRADITIONAL_CHINESE));
// => zh_CN equals zh_TW -> false
    Locale plain = Locale.forLanguageTag("en-US");
    Locale withExt = Locale.forLanguageTag("en-US-u-ca-buddhist");
    System.out.println("en-US equals en-US-u-ca-buddhist -> " + plain.equals(withExt));
// => en-US equals en-US-u-ca-buddhist -> false
    System.out.println("US.equals(null) -> " + Locale.US.equals(null));
// => US.equals(null) -> false
    System.out.println("US.equals(\"en_US\") -> " + Locale.US.equals("en_US"));
// => US.equals("en_US") -> false
    System.out.println("US.equals(US) -> " + Locale.US.equals(Locale.US));
// => US.equals(US) -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#equals}}

## 参见

- {{Jref java.util.Locale#hashCode}} —— 与 `equals` 保持一致
- {{Jref java.util.Locale#forLanguageTag}} —— 扩展字段会让两个区域不相等
- [`Locale`](../index.md) —— 这个类型的全部成员
