---
title: getAnnotation()
compat: java.lang.Module#getAnnotation
---

# getAnnotation()

```java
public T getAnnotation(Class<T> type)
```

## 描述

`Module` 的 **`getAnnotation(Class<T>)`** 返回这个模块上指定类型的注解，没有则返回 `null`；在未命名模块上调用始终返回 `null`。

它实现的是 `AnnotatedElement` 接口的约定：返回该元素上**存在**的指定类型注解，没有就是 `null`。模块上的注解来自模块声明（`module-info`），并且返回的是**声明注解**（declaration annotation），不是类型注解。未命名模块没有模块声明，所以总是返回 `null`。

## 参数

<dl class="api-list">
<dt><code>type</code></dt>
<dd>要查询的注解类型。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回该类型的注解实例；这个模块上没有该注解，或在未命名模块上调用时返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `type` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Module/ModuleJob051Queries.java#getAnnotation -->
```java
Module unnamed9 = ModuleJob051Queries.class.getModule();
Module base9 = Object.class.getModule();
System.out.println("未命名模块 getAnnotation: " + unnamed9.getAnnotation(Deprecated.class));
// => 未命名模块 getAnnotation: null
System.out.println("java.base getAnnotation: " + base9.getAnnotation(Deprecated.class));
// => java.base getAnnotation: null
try {
    base9.getAnnotation(null);
} catch (NullPointerException e) {
    System.out.println("getAnnotation(null): " + e.getClass().getSimpleName());
// => getAnnotation(null): NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Module#getAnnotation}}

## 参见

- {{Jref java.lang.Module#getAnnotations}} —— 返回全部注解
- {{Jref java.lang.Module#getDeclaredAnnotations}} —— 只返回直接声明的注解
- [`Module`](../index.md) —— 这个类型的全部成员
