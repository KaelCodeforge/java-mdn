---
title: getExtensionKeys()
compat: java.util.Locale#getExtensionKeys
---

# getExtensionKeys()

返回该 `Locale` 关联的全部扩展键集合；没有扩展时返回空集合。返回的集合不可修改，其中的键全部是小写字符。

```java
public Set<Character> getExtensionKeys()
```

## 返回值

返回 `Set<Character>` 类型的扩展键集合。没有扩展时返回空集合（`Collections.emptySet()`，`isEmpty()` 为 `true`）；有扩展时包含各扩展的单字符键，例如同时带 Unicode 扩展和私有扩展的 `en-US-u-ca-buddhist-x-posix` 返回包含 `'u'`、`'x'` 的集合。所有 key 都是小写。

返回的集合是**不可修改**的视图：调用 `add`、`clear` 等方法会抛 `UnsupportedOperationException`。要修改请先自己复制一份（如 `new HashSet<>(keys)`）。

## 示例

**查询扩展键**

<!-- doctest java/util/Locale/LocaleJob014.java#getExtensionKeys-basic -->
```java
{
    Set<Character> none = Locale.US.getExtensionKeys();
    System.out.println("Locale.US -> " + none + ", isEmpty -> " + none.isEmpty());
// => Locale.US -> [], isEmpty -> true
    Locale loc = Locale.forLanguageTag("en-US-u-ca-buddhist-x-posix");
    Set<Character> keys = loc.getExtensionKeys();
    System.out.println("keys -> " + new TreeSet<Character>(keys));
// => keys -> [u, x]
    System.out.println("contains 'u' -> " + keys.contains('u') + ", contains 'x' -> "
            + keys.contains('x'));
// => contains 'u' -> true, contains 'x' -> true
}
```
<!-- /doctest -->

**集合不可修改**

<!-- doctest java/util/Locale/LocaleJob014.java#getExtensionKeys-unmodifiable -->
```java
{
    Set<Character> keys = Locale.forLanguageTag("en-US-u-ca-buddhist").getExtensionKeys();
    try {
        keys.add('z');
    } catch (UnsupportedOperationException e) {
        System.out.println("add -> " + e.getClass().getSimpleName());
// => add -> UnsupportedOperationException
    }
    try {
        keys.clear();
    } catch (UnsupportedOperationException e) {
        System.out.println("clear -> " + e.getClass().getSimpleName());
// => clear -> UnsupportedOperationException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getExtensionKeys}}

## 参见

- {{Jref java.util.Locale#getExtension}} —— 按 key 取扩展值
- {{Jref java.util.Locale#hasExtensions}} —— 是否有任何扩展
- {{Jref java.util.Locale#stripExtensions}} —— 去掉扩展后的副本
- {{Jref java.util.Locale#getUnicodeLocaleKeys}} —— Unicode 扩展内部的键
- [`Locale`](../index.md) —— 这个类型的全部成员
