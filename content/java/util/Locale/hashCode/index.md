---
title: hashCode()
compat: java.util.Locale#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

返回该 `Locale` 的哈希码。实现上会缓存计算结果（`Locale` 常被放进哈希表），同一个实例多次调用直接返回缓存值。

## 返回值

返回 `int`。哈希码与 {{Jref java.util.Locale#equals}} 的语义一致：语言、书写系统、国家/地区、变体和扩展全部相同的两个 `Locale` 相等，哈希码也相同，因此可以放心作为 `HashMap`、`HashSet` 的键。扩展会参与哈希计算，所以同一个 `Locale` 加上扩展后哈希码通常不同。

## 示例

**相等对象的哈希一致性**

<!-- doctest java/util/Locale/LocaleJob015.java#hashCode-basic -->
```java
{
    Locale a = new Locale("en", "US");
    Locale b = Locale.forLanguageTag("en-US");
    System.out.println("a.equals(b) -> " + a.equals(b));
// => a.equals(b) -> true
    System.out.println("a.hashCode() == b.hashCode() -> " + (a.hashCode() == b.hashCode()));
// => a.hashCode() == b.hashCode() -> true
    System.out.println("a.hashCode() == Locale.US.hashCode() -> "
            + (a.hashCode() == Locale.US.hashCode()));
// => a.hashCode() == Locale.US.hashCode() -> true
    System.out.println("hasExtensions 前后 hashCode 变化 -> "
            + (Locale.US.hashCode() != Locale.forLanguageTag("en-US-u-ca-gregory").hashCode()));
// => hasExtensions 前后 hashCode 变化 -> true
    System.out.println("多次调用结果一致 -> " + (a.hashCode() == a.hashCode()));
// => 多次调用结果一致 -> true
    System.out.println("ROOT.hashCode() 稳定 -> " + (Locale.ROOT.hashCode() == Locale.ROOT.hashCode()));
// => ROOT.hashCode() 稳定 -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#hashCode}}

## 参见

- {{Jref java.util.Locale#equals}} —— `Locale` 相等的判定条件
- {{Jref java.util.Locale#toLanguageTag}} —— Locale 的语言标签表示
- [`Locale`](../index.md) —— 这个类型的全部成员
