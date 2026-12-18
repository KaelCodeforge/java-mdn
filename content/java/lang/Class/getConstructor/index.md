---
title: getConstructor()
compat: java.lang.Class#getConstructor
---

# getConstructor()

```java
public Constructor<T> getConstructor(Class<?>[] parameterTypes)
```

## 描述

`Class` 的 **`getConstructor(Class<?>[])`** 方法返回一个 `Constructor` 对象，反射当前 `Class` 所代表类的指定 `public` 构造器。

`parameterTypes` 是按声明顺序标识构造器形参类型的 `Class` 对象数组。如果要反射的类是在非静态上下文中声明的内部类，其形参列表的第一个参数类型是显式的封闭实例类型。被反射的是该 `Class` 所代表类中形参类型与 `parameterTypes` 匹配的 `public` 构造器；非 `public` 的构造器不会被找到。找不到匹配的构造器时抛出 `NoSuchMethodException`。

## 参数

<dl class="api-list">
<dt><code>parameterTypes</code></dt>
<dd>按声明顺序给出构造器形参类型的 <code>Class</code> 数组；匹配无参构造器时为空数组。</dd>
</dl>

## 返回值

返回与指定参数类型匹配的 `public` 构造器的 `Constructor` 对象。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 找不到匹配的方法/构造器 | `NoSuchMethodException` |
| 存在安全管理器 `s`，调用方类加载器不是当前类类加载器的同一或祖先，且 `s.checkPackageAccess()` 拒绝访问当前类的包 | `SecurityException` |

## 示例

**获取 public 构造器**

<!-- doctest java/lang/Class/ClassJob009Constructors.java#getConstructor-basic -->
```java
Constructor<Sample> noArg = Sample.class.getConstructor();
System.out.println("无参 public 构造器 -> params=" + noArg.getParameterTypes().length);
// => 无参 public 构造器 -> params=0
Constructor<Sample> intCtor = Sample.class.getConstructor(int.class);
System.out.println("getConstructor(int.class) -> params="
        + intCtor.getParameterTypes().length + "，类型 "
        + intCtor.getParameterTypes()[0].getName());
// => getConstructor(int.class) -> params=1，类型 int
System.out.println("声明类 -> " + intCtor.getDeclaringClass().getSimpleName());
// => 声明类 -> Sample
```
<!-- /doctest -->

**找不到时抛 NoSuchMethodException**

<!-- doctest java/lang/Class/ClassJob009Constructors.java#getConstructor-missing -->
```java
try {
    Sample.class.getConstructor(String.class);
} catch (NoSuchMethodException ex) {
    System.out.println("private 构造器不在 getConstructor 结果里 -> "
            + ex.getClass().getName());
// => private 构造器不在 getConstructor 结果里 -> java.lang.NoSuchMethodException
}
try {
    Sample.class.getConstructor(double.class);
} catch (NoSuchMethodException ex) {
    System.out.println("不存在的签名 -> " + ex.getClass().getName());
// => 不存在的签名 -> java.lang.NoSuchMethodException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getConstructor}}

## 参见

- {{Jref java.lang.Class#getConstructors}} —— 返回所有 public 构造器的数组
- {{Jref java.lang.Class#getDeclaredConstructor}} —— 可获取非 public 构造器
- {{Jref java.lang.Class#getDeclaredConstructors}} —— 返回所有声明的构造器
- [`Class`](../index.md) —— 这个类型的全部成员
