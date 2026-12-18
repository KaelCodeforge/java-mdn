---
title: getDeclaredConstructor()
compat: java.lang.Class#getDeclaredConstructor
---

# getDeclaredConstructor()

```java
public Constructor<T> getDeclaredConstructor(Class<?>[] parameterTypes)
```

## 描述

`Class` 的 **`getDeclaredConstructor(Class<?>[])`** 方法返回一个 `Constructor` 对象，反射当前 `Class` 所代表类或接口的指定构造器。与 `getConstructor` 不同，它不限制访问级别，`public`、`protected`、包级和 `private` 构造器都能找到。

`parameterTypes` 是按声明顺序标识构造器形参类型的 `Class` 对象数组。如果当前 `Class` 表示在非静态上下文中声明的内部类，形参列表的第一个参数是显式的封闭实例类型。找不到匹配的构造器时抛出 `NoSuchMethodException`。

## 参数

<dl class="api-list">
<dt><code>parameterTypes</code></dt>
<dd>按声明顺序给出构造器形参类型的 <code>Class</code> 数组；匹配无参构造器时为空数组。</dd>
</dl>

## 返回值

返回具有指定参数列表的构造器的 `Constructor` 对象。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 找不到匹配的构造器 | `NoSuchMethodException` |
| 存在安全管理器 `s`，调用方类加载器与该类的类加载器不同，且以 `RuntimePermission("accessDeclaredMembers")` 调用 `s.checkPermission` 拒绝访问该类声明的构造器 | `SecurityException` |
| 存在安全管理器 `s`，调用方类加载器不是当前类类加载器的同一或祖先，且 `s.checkPackageAccess()` 拒绝访问当前类的包 | `SecurityException` |

## 示例

**获取 private 与 protected 构造器**

<!-- doctest java/lang/Class/ClassJob009Constructors.java#getDeclaredConstructor-basic -->
```java
Constructor<Sample> stringCtor = Sample.class.getDeclaredConstructor(String.class);
System.out.println("getDeclaredConstructor(String.class) -> " + describe(stringCtor));
// => getDeclaredConstructor(String.class) -> private params=1 String
stringCtor.setAccessible(true);
Sample created = stringCtor.newInstance("hello");
System.out.println("通过 private 构造器创建实例 -> " + (created instanceof Sample));
// => 通过 private 构造器创建实例 -> true
Constructor<Sample> twoArgs = Sample.class.getDeclaredConstructor(String.class, int.class);
System.out.println("protected (String, int) -> " + describe(twoArgs));
// => protected (String, int) -> protected params=2 String int
```
<!-- /doctest -->

**签名不存在**

<!-- doctest java/lang/Class/ClassJob009Constructors.java#getDeclaredConstructor-missing -->
```java
try {
    Sample.class.getDeclaredConstructor(double.class);
} catch (NoSuchMethodException ex) {
    System.out.println("不存在的签名 -> " + ex.getClass().getName());
// => 不存在的签名 -> java.lang.NoSuchMethodException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getDeclaredConstructor}}

## 参见

- {{Jref java.lang.Class#getConstructor}} —— 只查找 public 构造器
- {{Jref java.lang.Class#getDeclaredConstructors}} —— 返回所有声明的构造器数组
- {{Jref java.lang.Class#getDeclaringClass}} —— 获取声明当前对象的类
- [`Class`](../index.md) —— 这个类型的全部成员
