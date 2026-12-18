---
title: getConstructors()
compat: java.lang.Class#getConstructors
---

# getConstructors()

```java
public Constructor<?>[] getConstructors()
```

## 描述

`Class` 的 **`getConstructors()`** 方法返回一个数组，包含反射当前 `Class` 所代表类的所有 `public` 构造器的 `Constructor` 对象。

如果该类没有 `public` 构造器，或者当前 `Class` 表示数组类、基本类型或 `void`，返回长度为 0 的数组。返回元素不排序，顺序不确定。

需要注意：虽然元素实际都是 `Constructor<T>` 对象，方法的返回类型声明为 `Constructor<?>[]` 而不是 `Constructor<T>[]`。这是因为数组返回后可以被修改、放入其他类的 `Constructor`，那样会破坏 `Constructor<T>[]` 的类型保证，所以使用了信息量更少的类型。

## 返回值

返回 `Constructor<?>[]`，表示当前类的 `public` 构造器；没有 `public` 构造器或类型不支持时返回长度为 0 的数组。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器 `s`，调用方类加载器不是当前类类加载器的同一或祖先，且 `s.checkPackageAccess()` 拒绝访问当前类的包 | `SecurityException` |

## 示例

<!-- doctest java/lang/Class/ClassJob009Constructors.java#getConstructors-basic -->
```java
Constructor<?>[] publicCtors = Sample.class.getConstructors();
System.out.println("public 构造器个数 -> " + publicCtors.length);
// => public 构造器个数 -> 2
String[] descriptions = new String[publicCtors.length];
for (int i = 0; i < publicCtors.length; i++) {
    descriptions[i] = describe(publicCtors[i]);
}
Arrays.sort(descriptions);
System.out.println("public 构造器列表 -> " + Arrays.toString(descriptions));
// => public 构造器列表 -> [public params=0, public params=1 int]
System.out.println("int.class 的 public 构造器个数 -> " + int.class.getConstructors().length);
// => int.class 的 public 构造器个数 -> 0
System.out.println("String[] 的 public 构造器个数 -> " + String[].class.getConstructors().length);
// => String[] 的 public 构造器个数 -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getConstructors}}

## 参见

- {{Jref java.lang.Class#getConstructor}} —— 按参数类型获取单个 public 构造器
- {{Jref java.lang.Class#getDeclaredConstructors}} —— 返回所有声明的构造器（不限访问级别）
- {{Jref java.lang.Class#getDeclaredConstructor}} —— 按参数类型获取任意可见性的构造器
- [`Class`](../index.md) —— 这个类型的全部成员
