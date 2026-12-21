---
title: canUse()
compat: java.lang.Module#canUse
---

# canUse()

```java
public boolean canUse(Class<?> service)
```

## 描述

`Module` 的 **`canUse(Class<?>)`** 判断本模块是否对指定服务类型有服务依赖（模块声明里的 `uses`，或者运行期用 {{Jref java.lang.Module#addUses}} 添加的）。

在未命名模块或自动模块上调用时总是返回 `true`。

## 参数

<dl class="api-list">
<dt><code>service</code></dt>
<dd>服务类型。不能为 <code>null</code>。</dd>
</dl>

## 返回值

本模块使用了该服务类型时返回 `true`，否则返回 `false`。未命名模块和自动模块总是返回 `true`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `service` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Module/ModuleJob051Queries.java#canUse -->
```java
Module unnamed13 = ModuleJob051Queries.class.getModule();
Module base13 = Object.class.getModule();
System.out.println("未命名模块 canUse 恒为 true: " + unnamed13.canUse(String.class));
// => 未命名模块 canUse 恒为 true: true
System.out.println("java.base 使用 FileSystemProvider: " + base13.canUse(FileSystemProvider.class));
// => java.base 使用 FileSystemProvider: true
System.out.println("java.base 使用 CharSequence: " + base13.canUse(CharSequence.class));
// => java.base 使用 CharSequence: false
try {
    base13.canUse(null);
} catch (NullPointerException e) {
    System.out.println("canUse(null): " + e.getClass().getSimpleName());
// => canUse(null): NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Module#canUse}}

## 参见

- {{Jref java.lang.Module#addUses}} —— 运行期增加服务依赖
- {{Jref java.lang.Module#isNamed}} —— 未命名模块与自动模块总是可用
- [`Module`](../index.md) —— 这个类型的全部成员
