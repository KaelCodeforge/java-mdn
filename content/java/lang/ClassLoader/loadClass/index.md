---
title: loadClass()
compat: java.lang.ClassLoader#loadClass
---

# loadClass()

```java
public Class<?> loadClass(String name)
protected Class<?> loadClass(String name, boolean resolve)
```

## 描述

`ClassLoader` 的 **`loadClass`** 按二进制名加载类，是类加载器对外的主要入口，也是虚拟机解析类引用时调用的方法。它体现了**双亲委派**模型：先查自己是否已经加载过，再把请求交给父加载器，父加载器也找不到时才调用当前加载器的 `findClass`。

两个重载的关系：单参数版本等价于 `loadClass(name, false)`，不会解析类；`protected` 的 `(String, boolean)` 版本可以控制是否在返回前调用 `resolveClass` 解析类。

默认实现按以下顺序查找：

1. 调用 `findLoadedClass(name)` 检查类是否已经加载；
2. 调用父加载器的 `loadClass(name, false)`；父加载器为 `null` 时改用虚拟机内置的引导类加载器；
3. 仍然没找到，就调用 `findClass(name)` 查找并定义类。

找到类后，如果 `resolve` 为 `true`，会对得到的 `Class` 调用 `resolveClass`。子类应当重写 `findClass` 而不是重写本方法。除非被重写，本方法会在整个加载过程中同步在 `getClassLoadingLock(name)` 返回的锁对象上。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>要加载的类的二进制名，例如 <code>java.lang.String</code> 或 <code>Outer$Inner</code>。</dd>
<dt><code>resolve</code></dt>
<dd>仅 <code>loadClass(String, boolean)</code> 使用：为 <code>true</code> 时在返回前解析（resolve）该类。</dd>
</dl>

## 返回值

返回加载得到的 `Class<?>` 对象。同一个类名在同一个定义加载器下多次加载返回同一个 `Class` 对象；返回的不是字符串或字节数组。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 查找不到指定名字的类 | `ClassNotFoundException` |

## 示例

**委派加载与找不到时的异常**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#loadClass-basic -->
```java
DemoLoader plainLoader = new DemoLoader();
Class<?> stringClass = plainLoader.loadClass("java.lang.String");
System.out.println("委派给父加载器加载：" + stringClass.getName() + "，就是 String.class：" + (stringClass == String.class));
// => 委派给父加载器加载：java.lang.String，就是 String.class：true
try {
    plainLoader.loadClass("demo.NoSuchClass");
} catch (ClassNotFoundException e) {
    System.out.println("找不到抛：" + e.getClass().getSimpleName() + "，消息：" + e.getMessage());
// => 找不到抛：ClassNotFoundException，消息：demo.NoSuchClass
}
```
<!-- /doctest -->

**控制是否解析类**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#loadClass-resolve -->
```java
BytesLoader bytesLoader = new BytesLoader("ClassLoaderJob037", classBytes);
Class<?> resolved = bytesLoader.loadWithResolve("ClassLoaderJob037", true);
System.out.println("resolve 为 true 时返回：" + resolved.getName()
        + "，由自定义加载器定义：" + (resolved.getClassLoader() == bytesLoader));
// => resolve 为 true 时返回：ClassLoaderJob037，由自定义加载器定义：true
Class<?> unresolved = new BytesLoader("ClassLoaderJob037", classBytes).loadWithResolve("ClassLoaderJob037", false);
System.out.println("resolve 为 false 时同样返回：" + unresolved.getName());
// => resolve 为 false 时同样返回：ClassLoaderJob037
```
<!-- /doctest -->

**父加载器优先，父加载器找不到时回退到 `findClass`**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#loadClass-delegation -->
```java
ResourceLoader resLoader = new ResourceLoader(new URL("file:/demo/res.txt"));
Class<?> delegated = resLoader.loadClass("java.util.ArrayList");
System.out.println("自定义加载器先委派父加载器：" + (delegated == ArrayList.class));
// => 自定义加载器先委派父加载器：true
BytesLoader ownLoader = new BytesLoader("ClassLoaderJob037", classBytes);
Class<?> ownClass = ownLoader.loadClass("ClassLoaderJob037");
System.out.println("父加载器找不到时由本加载器的 findClass 定义：" + (ownClass.getClassLoader() == ownLoader)
        + "，findLoadedClass 已记录：" + (ownLoader.findLoadedClassPublic("ClassLoaderJob037") != null));
// => 父加载器找不到时由本加载器的 findClass 定义：true，findLoadedClass 已记录：true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#loadClass-String, java.lang.ClassLoader#loadClass-String-boolean}}

## 参见

- {{Jref java.lang.ClassLoader#findClass}} —— 子类应当重写的查找方法
- {{Jref java.lang.ClassLoader#findLoadedClass}} —— 加载流程的第一步检查
- {{Jref java.lang.ClassLoader#resolveClass}} —— `resolve` 为 `true` 时调用的解析方法
- {{Jref java.lang.ClassLoader#getClassLoadingLock}} —— 加载过程使用的锁
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
