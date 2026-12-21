---
title: resolveClass()
compat: java.lang.ClassLoader#resolveClass
---

# resolveClass()

```java
protected final void resolveClass(Class<?> type)
```

## 描述

`ClassLoader` 的 **`resolveClass(Class<?> type)`** 用于链接（link）指定的类。这个名字容易引起误解：它做的是“链接”而不是“解析符号”。类加载器在定义类之后可以调用它；如果指定的类已经链接过，方法直接返回，否则按 Java 语言规范“执行”一章的描述完成链接。实际加载类时，`loadClass` 等方法也会在需要时自动完成链接。

## 参数

<dl class="api-list">
<dt><code>type</code></dt>
<dd>要链接的类对象。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `type` 为 `null` | `NullPointerException` |

## 示例

自定义的 `ClassLoader` 子类可以在类内部暴露一个方法，用来调用受保护的 `resolveClass`：

<!-- doctest java/lang/ClassLoader/ClassLoaderJob038Examples.java#resolveClass-basic -->
```java
IsolatedJob038 resolveLoader = new IsolatedJob038();
Class<?> resolvedClass = resolveLoader.loadClass(targetName);
resolveLoader.resolve(resolvedClass);
System.out.println("resolveClass 对已链接的类调用后正常返回 -> true");
// => resolveClass 对已链接的类调用后正常返回 -> true
try {
    resolveLoader.resolve(null);
} catch (NullPointerException e) {
    System.out.println("resolveClass(null) -> " + e.getClass().getSimpleName());
// => resolveClass(null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#resolveClass}}

## 参见

- {{Jref java.lang.ClassLoader#defineClass-String-byte-int-int}}：定义类后通常紧接着链接
- {{Jref java.lang.ClassLoader#findLoadedClass}}：查找已经由该加载器加载的类
- [`ClassLoader`](../index.md)：这个类型的全部成员
