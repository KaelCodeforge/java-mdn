---
title: addReads()
compat: java.lang.Module#addReads
---

# addReads()

```java
public Module addReads(Module other)
```

## 描述

`Module` 的 **`addReads(Module)`** 在调用方模块就是本模块时，更新本模块，使其读取指定模块。

以下情况是空操作：`other` 就是本模块（所有模块都读取自己）；本模块是未命名模块（未命名模块读取所有模块）；本模块已经读取 `other`。本模块是命名模块且调用方模块不是本模块时，抛 `IllegalCallerException`。

实现说明：本方法添加的**读取边是弱引用**，当本模块强可达时，不会阻止 `other` 被垃圾回收。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>要让本模块读取的另一个模块。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `this`，即本模块对象本身（不是副本），便于链式调用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 本模块是命名模块，且调用方模块不是本模块 | `IllegalCallerException` |
| `other` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Module/ModuleJob051Relations.java#addReads -->
```java
Module unnamed = ModuleJob051Relations.class.getModule();
Module base = Object.class.getModule();
System.out.println("未命名模块 addReads 返回自身: " + (unnamed.addReads(base) == unnamed));
// => 未命名模块 addReads 返回自身: true
System.out.println("调用后仍可读 java.base: " + unnamed.canRead(base));
// => 调用后仍可读 java.base: true
try {
    unnamed.addReads(null);
} catch (NullPointerException e) {
    System.out.println("addReads(null): " + e.getClass().getSimpleName());
// => addReads(null): NullPointerException
}
try {
    base.addReads(base);
} catch (IllegalCallerException e) {
    System.out.println("非本模块调用 java.base.addReads: " + e.getClass().getSimpleName());
// => 非本模块调用 java.base.addReads: IllegalCallerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Module#addReads}}

## 参见

- {{Jref java.lang.Module#canRead}} —— 判断是否已读取某个模块
- {{Jref java.lang.Module#addExports}} —— 导出包给另一个模块
- {{Jref java.lang.Module#addUses}} —— 增加服务依赖
- [`Module`](../index.md) —— 这个类型的全部成员
