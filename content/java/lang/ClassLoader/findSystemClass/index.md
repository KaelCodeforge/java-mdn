---
title: findSystemClass()
compat: java.lang.ClassLoader#findSystemClass
---

# findSystemClass()

```java
protected final Class<?> findSystemClass(String name)
```

## 描述

`ClassLoader` 的 **`findSystemClass`** 通过**系统类加载器**查找并加载指定二进制名的类，必要时完成加载。它和 `loadClass` 的区别是它绕过了当前加载器的委派链，固定走 `getSystemClassLoader()`。

方法为 `final`，不能重写。返回的 `Class` 对象可能关联多个类加载器（发起加载的和定义它的）。多数自定义类加载器只需要重写 `findClass`，不需要调用这个方法。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>类的二进制名，例如 <code>java.lang.String</code>。</dd>
</dl>

## 返回值

返回系统类加载器加载出来的 `Class<?>` 对象；如果系统类加载器为 `null` 则退回引导类加载器。找不到时不返回，抛 `ClassNotFoundException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 找不到指定名字的类 | `ClassNotFoundException` |

## 示例

**通过系统类加载器查找类及找不到时的异常**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#findSystemClass-basic -->
```java
DemoLoader sysFinder = new DemoLoader(null);
Class<?> viaSystem = sysFinder.findSystemClassPublic("java.lang.String");
System.out.println("通过系统加载器找到：" + viaSystem.getName() + "，就是 String.class：" + (viaSystem == String.class));
// => 通过系统加载器找到：java.lang.String，就是 String.class：true
try {
    sysFinder.findSystemClassPublic("demo.NoSuchClass");
} catch (ClassNotFoundException e) {
    System.out.println("找不到抛：" + e.getClass().getSimpleName());
// => 找不到抛：ClassNotFoundException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#findSystemClass}}

## 参见

- {{Jref java.lang.ClassLoader#getSystemClassLoader}} —— 本方法内部使用的系统类加载器
- {{Jref java.lang.ClassLoader#loadClass}} —— 走当前加载器委派链的加载入口
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
