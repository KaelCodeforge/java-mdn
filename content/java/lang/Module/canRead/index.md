---
title: canRead()
compat: java.lang.Module#canRead
---

# canRead()

```java
public boolean canRead(Module other)
```

## 描述

`Module` 的 **`canRead(Module)`** 判断本模块是否读取指定模块。

以下情况返回 `true`：本模块是未命名模块（未命名模块读取所有模块）；本模块读取自己；本模块在模块图中读取了该模块；或者通过 {{Jref java.lang.Module#addReads}} 之类的方式添加过读取关系。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>要检查的另一个模块。不能为 <code>null</code>。</dd>
</dl>

## 返回值

本模块读取 `other` 时返回 `true`，否则返回 `false`。本模块是未命名模块、或者 `other` 就是本模块自身时总是返回 `true`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `other` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Module/ModuleJob051Queries.java#canRead -->
```java
Module unnamed12 = ModuleJob051Queries.class.getModule();
Module base12 = Object.class.getModule();
System.out.println("未命名模块读取所有模块: " + unnamed12.canRead(base12));
// => 未命名模块读取所有模块: true
System.out.println("模块读取自己: " + base12.canRead(base12));
// => 模块读取自己: true
System.out.println("java.base 读取未命名模块: " + base12.canRead(unnamed12));
// => java.base 读取未命名模块: false
try {
    base12.canRead(null);
} catch (NullPointerException e) {
    System.out.println("canRead(null): " + e.getClass().getSimpleName());
// => canRead(null): NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Module#canRead}}

## 参见

- {{Jref java.lang.Module#addReads}} —— 让本模块读取另一个模块
- {{Jref java.lang.Module#isNamed}} —— 未命名模块读取所有模块
- [`Module`](../index.md) —— 这个类型的全部成员
