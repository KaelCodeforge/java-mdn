---
title: getKey()
compat: java.util.MissingResourceException#getKey
---

# getKey()

```java
public String getKey()
```

## 描述

返回构造时传入的、缺失资源的键。

返回值就是构造器 `key` 参数的引用。缺键时由 `ResourceBundle.getString` 等查找方法抛出，键就是查不到的那个键；整个资源包找不到时，实现会把键记为空字符串。构造时传了 `null` 的情况下，这里也返回 `null`。

## 返回值

返回类型为 `String`，可能为 `null`。返回的是构造时传入的同一个字符串引用，不会被复制或改写。

## 示例

<!-- doctest java/util/MissingResourceException/MissingResourceExceptionBasics.java#getKey -->
```java
String key = new String("greeting");
MissingResourceException keyEx = new MissingResourceException("找不到资源", "com.example.Messages", key);
System.out.println("getKey(): " + keyEx.getKey());
// => getKey(): greeting
System.out.println("返回构造时传入的同一个字符串引用: " + (keyEx.getKey() == key));
// => 返回构造时传入的同一个字符串引用: true
try {
    new DemoBundle().getString("missing");
} catch (MissingResourceException ex) {
    System.out.println("真实异常的 getKey(): " + ex.getKey());
// => 真实异常的 getKey(): missing
}
```
<!-- /doctest -->

直接构造时返回传入的同一个字符串引用；对缺少 `missing` 键的资源包调用 `getString("missing")`，抛出的异常里 `getKey()` 正好是 `missing`。

## 版本兼容性

{{Compat java.util.MissingResourceException#getKey}}

## 参见

- {{Jref java.util.MissingResourceException#getClassName}} —— 与缺失键配套的资源类名
- {{Jref java.util.MissingResourceException#MissingResourceException}} —— 构造时传入缺失键
- [`MissingResourceException`](../index.md) —— 这个类型的全部成员
