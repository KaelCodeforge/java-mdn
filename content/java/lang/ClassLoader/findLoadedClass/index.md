---
title: findLoadedClass()
compat: java.lang.ClassLoader#findLoadedClass
---

# findLoadedClass()

```java
protected final Class<?> findLoadedClass(String name)
```

## 描述

`ClassLoader` 的 **`findLoadedClass`** 查询虚拟机是否已经把指定名字的类记录为「由当前加载器发起加载」：如果是，返回对应的 `Class` 对象；否则返回 `null`。它不会触发任何加载动作，只是检查缓存。

方法为 `final`，子类不能重写。`loadClass` 的默认实现第一步就是调用它，检查类是否已经加载过，避免重复定义。如果 `name` 不是合法的二进制名（例如包含 `/`），直接返回 `null`。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>类的二进制名，例如 <code>java.lang.String</code>。</dd>
</dl>

## 返回值

返回该加载器作为发起加载器时已加载的 `Class<?>` 对象；尚未加载或名称不合法时返回 `null`。

## 示例

**加载前后查询结果不同**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#findLoadedClass-basic -->
```java
BytesLoader loaded = new BytesLoader("ClassLoaderJob037", classBytes);
System.out.println("加载前：" + loaded.findLoadedClassPublic("ClassLoaderJob037"));
// => 加载前：null
loaded.loadClass("ClassLoaderJob037");
System.out.println("加载后：" + loaded.findLoadedClassPublic("ClassLoaderJob037").getName());
// => 加载后：ClassLoaderJob037
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#findLoadedClass}}

## 参见

- {{Jref java.lang.ClassLoader#loadClass}} —— 默认实现会先用本方法检查是否已加载
- {{Jref java.lang.ClassLoader#findClass}} —— 已加载检查失败后才调用它查找类
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
