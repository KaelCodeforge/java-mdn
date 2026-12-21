---
title: getPackages()
compat: java.lang.Module#getPackages
---

# getPackages()

```java
public Set<String> getPackages()
```

## 描述

`Module` 的 **`getPackages()`** 返回这个模块所含包的包名集合。

包名是《Java 语言规范》定义的完全限定名，例如 `"java.lang"`。对命名模块，返回集合包含模块里的每一个包；对未命名模块，返回集合包含已经在该未命名模块中定义的每一个包。默认包对应的包名是空字符串 `""`：空字符串打印出来看不见，所以集合打印成 `[]` 时不一定真的为空，用 `contains("")` 判断更可靠。

## 返回值

返回包名集合（`Set<String>`）。命名模块返回描述符里的包集合；未命名模块返回其中已定义的包名集合。集合不会为 `null`。

## 示例

<!-- doctest java/lang/Module/ModuleJob051Queries.java#getPackages -->
```java
Module unnamed7 = ModuleJob051Queries.class.getModule();
Module base7 = Object.class.getModule();
System.out.println("java.base 含 java.lang: " + base7.getPackages().contains("java.lang"));
// => java.base 含 java.lang: true
System.out.println("java.base 含 java.util: " + base7.getPackages().contains("java.util"));
// => java.base 含 java.util: true
System.out.println("java.base 含 no.such: " + base7.getPackages().contains("no.such"));
// => java.base 含 no.such: false
System.out.println("未命名模块含默认包（空字符串）: " + unnamed7.getPackages().contains(""));
// => 未命名模块含默认包（空字符串）: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Module#getPackages}}

## 参见

- {{Jref java.lang.Module#isExported-String}} —— 某个包是否导出
- {{Jref java.lang.Module#isOpen-String}} —— 某个包是否开放
- [`Module`](../index.md) —— 这个类型的全部成员
