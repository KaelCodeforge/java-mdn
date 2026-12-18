---
title: isOpen()
compat: java.lang.Module#isOpen
---

# isOpen()

```java
public boolean isOpen(String pn)
public boolean isOpen(String pn, Module other)
```

## 描述

`Module` 的 **`isOpen`** 判断本模块是否开放指定包，有两个重载：单参数版本检查是否**无条件**开放，双参数版本检查是否至少开放给指定模块。

- `isOpen(String pn)`：本模块无条件开放该包时返回 `true`。在未命名模块上调用总是返回 `true`；在开放模块（`ModuleDescriptor.isOpen()` 为 `true`）上测试模块里的包时也总是返回 `true`。
- `isOpen(String pn, Module other)`：本模块至少把该包开放给 `other` 时返回 `true`。测试本模块里的包是否开放给自身时返回 `true`；在开放模块上测试模块里的包时返回 `true`；在未命名模块上调用总是返回 `true`。

两个重载都**不检查**给定模块是否读取本模块。

补充说明：包 `p` 开放给模块 `M` 后，`M` 里的代码可以对包里所有类型做**深度反射**（`AccessibleObject.setAccessible(true)`）；而且如果 `M` 读取本模块，`M` 还能获得一个 `MethodHandles.Lookup` 对象，允许它在包 `p` 里定义类（`Lookup.defineClass`）。

## 参数

<dl class="api-list">
<dt><code>pn</code></dt>
<dd>包名（完全限定名，例如 <code>java.lang</code>）。不能为 <code>null</code>。</dd>
<dt><code>other</code></dt>
<dd>目标模块，双参数重载使用。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：

- 单参数重载：本模块无条件开放 `pn` 时返回 `true`，否则返回 `false`。
- 双参数重载：本模块把 `pn` 至少开放给 `other` 时返回 `true`，否则返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `pn` 为 `null`；双参数重载里 `other` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Module/ModuleJob051Queries.java#isOpen -->
```java
Module unnamed15 = ModuleJob051Queries.class.getModule();
Module base15 = Object.class.getModule();
System.out.println("java.base 无条件开放 java.lang: " + base15.isOpen("java.lang"));
// => java.base 无条件开放 java.lang: false
System.out.println("java.base 对未命名模块开放 java.lang: " + base15.isOpen("java.lang", unnamed15));
// => java.base 对未命名模块开放 java.lang: false
System.out.println("java.base 对自己开放 java.lang: " + base15.isOpen("java.lang", base15));
// => java.base 对自己开放 java.lang: true
System.out.println("java.base 开放不存在的包: " + base15.isOpen("no.such"));
// => java.base 开放不存在的包: false
System.out.println("未命名模块的 isOpen 恒为 true: " + unnamed15.isOpen("no.such"));
// => 未命名模块的 isOpen 恒为 true: true
try {
    base15.isOpen(null);
} catch (NullPointerException e) {
    System.out.println("isOpen(null): " + e.getClass().getSimpleName());
// => isOpen(null): NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Module#isOpen-String, java.lang.Module#isOpen-String-Module}}

## 参见

- {{Jref java.lang.Module#addOpens}} —— 在运行期把包开放给另一个模块
- {{Jref java.lang.Module#isExported-String}} —— 查询包是否导出
- {{Jref java.lang.Module#getDescriptor}} —— 模块声明里的静态开放信息
- [`Module`](../index.md) —— 这个类型的全部成员
