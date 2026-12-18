---
title: findClass()
compat: java.lang.ClassLoader#findClass
---

# findClass()

```java
protected Class<?> findClass(String name)
```

## 描述

`ClassLoader` 的 **`findClass`** 是自定义类加载器寻找类的地方：遵循委派模型的子类应当重写它，`loadClass` 在检查过父加载器仍未找到类之后会调用它。默认实现什么都不找，直接抛出 `ClassNotFoundException`。

重写时的典型写法是根据二进制名 `name` 去文件系统、网络或别处读取字节码，然后调用 `defineClass(name, bytes, 0, bytes.length)` 返回 `Class` 对象；找不到时抛出 `ClassNotFoundException`。直接重写 `loadClass` 而不是 `findClass` 会破坏父加载器优先的委派约定，因此官方建议重写本方法。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>要查找的类的二进制名，例如 <code>java.lang.String</code> 或 <code>Outer$Inner</code>。</dd>
</dl>

## 返回值

返回查找到的 `Class<?>` 对象（通常由 `defineClass` 创建）；找不到时默认实现不返回，而是抛出 `ClassNotFoundException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 找不到指定名字的类 | `ClassNotFoundException` |

## 示例

**默认实现与重写实现**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#findClass-basic -->
```java
DemoLoader findBase = new DemoLoader(null);
try {
    findBase.findClassPublic("demo.Missing");
} catch (ClassNotFoundException e) {
    System.out.println("默认实现抛：" + e.getClass().getSimpleName() + "，消息：" + e.getMessage());
// => 默认实现抛：ClassNotFoundException，消息：demo.Missing
}
BytesLoader findOverride = new BytesLoader("ClassLoaderJob037", classBytes);
System.out.println("重写 findClass 找到：" + findOverride.findClassPublic("ClassLoaderJob037").getName());
// => 重写 findClass 找到：ClassLoaderJob037
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#findClass}}

## 参见

- {{Jref java.lang.ClassLoader#defineClass}} —— 把字节码定义成类
- {{Jref java.lang.ClassLoader#loadClass}} —— 先检查已加载、再委派父级、最后调用 `findClass`
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
