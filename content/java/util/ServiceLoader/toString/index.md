---
title: toString()
compat: java.util.ServiceLoader#toString
---

# toString()

```java
public String toString()
```

## 描述

`toString` 返回一个描述这个服务加载器所对应服务的字符串。

## 返回值

返回 `String`，内容是描述性的字符串。当前实现返回 `java.util.ServiceLoader[服务类型全名]` 的形式，例如加载 `com.example.CodecSet` 时得到 `java.util.ServiceLoader[com.example.CodecSet]`。

## 示例

<!-- doctest java/util/ServiceLoader/ServiceLoaderBasics.java#toString-basic -->
```java
ServiceLoader<Greeter> named = ServiceLoader.load(Greeter.class, providerLoader());
System.out.println(named.toString());
// => java.util.ServiceLoader[ServiceLoaderBasics$Greeter]
System.out.println("格式为 java.util.ServiceLoader[服务类型名] -> "
        + named.toString().equals("java.util.ServiceLoader[" + Greeter.class.getName() + "]"));
// => 格式为 java.util.ServiceLoader[服务类型名] -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ServiceLoader#toString}}

## 参见

- {{Jref java.util.ServiceLoader#iterator}} —— 遍历加载到的提供者
- {{Jref java.util.ServiceLoader#load-Class}} —— 创建服务加载器
- [`ServiceLoader`](../index.md) —— 这个类型的全部成员
