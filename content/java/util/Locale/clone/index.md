---
title: clone()
compat: java.util.Locale#clone
---

# clone()

```java
public Object clone()
```

## 描述

`Locale` 重写了 `Object` 的 `clone`（并实现 `Cloneable`）：返回当前 `Locale` 的一个浅拷贝。`Locale` 对象本身不可变，所以拷贝出来的对象与原对象内容一致、彼此不会影响，日常几乎不需要手动调用。

实现里调用 `super.clone()`；`Locale` 实现了 `Cloneable`，所以不会抛 `CloneNotSupportedException`。

## 返回值

返回一个新的 `Locale` 实例，内容是当前区域的拷贝。返回类型在签名里是 `Object`，要当 `Locale` 用需要强转 `(Locale)`。

这是**拷贝**而不是原对象本身：`copy == original` 为 `false`，但 `copy.equals(original)` 为 `true`，`copy.getClass()` 仍是 `java.util.Locale`。

## 示例

<!-- doctest java/util/Locale/LocaleJob014.java#clone-basic -->
```java
{
    Locale original = Locale.forLanguageTag("fr-FR");
    Locale copy = (Locale) original.clone();
    System.out.println("original -> " + original + ", copy -> " + copy);
// => original -> fr_FR, copy -> fr_FR
    System.out.println("copy.equals(original) -> " + copy.equals(original));
// => copy.equals(original) -> true
    System.out.println("copy == original -> " + (copy == original));
// => copy == original -> false
    System.out.println("getClass() -> " + copy.getClass().getName());
// => getClass() -> java.util.Locale
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#clone}}

## 参见

- {{Jref java.util.Locale#equals}} —— 克隆出来的对象与原对象相等
- {{Jref java.util.Locale#toLanguageTag}} —— 把区域转成可读的标签字符串
- [`Locale`](../index.md) —— 这个类型的全部成员
