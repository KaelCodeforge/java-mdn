---
title: toString()
compat: java.lang.Module#toString
---

# toString()

```java
public String toString()
```

## 描述

`Module` 的 **`toString()`** 返回模块的字符串表示：命名模块是 `"module "` 加模块名，未命名模块是 `"unnamed module @"` 加一段由实现决定的标识。

命名模块的格式固定为 `"module " + getName()`，例如 `"module java.base"`。未命名模块在 `"unnamed module @"` 后面的部分是具体实现生成的标识，内容不保证，不要依赖它做解析或比较。

## 返回值

返回 `String`，不会返回 `null`。命名模块的格式可预测；未命名模块带一段实现相关的标识。

## 示例

<!-- doctest java/lang/Module/ModuleJob051Queries.java#toString -->
```java
Module unnamed4 = ModuleJob051Queries.class.getModule();
Module base4 = Object.class.getModule();
System.out.println("java.base: " + base4);
// => java.base: module java.base
System.out.println("未命名模块以固定前缀开头: " + unnamed4.toString().startsWith("unnamed module @"));
// => 未命名模块以固定前缀开头: true
System.out.println("toString 与 getName 的关系: " + base4.toString().equals("module " + base4.getName()));
// => toString 与 getName 的关系: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Module#toString}}

## 参见

- {{Jref java.lang.Module#getName}} —— 只取模块名
- {{Jref java.lang.Module#isNamed}} —— 命名模块与未命名模块的区分
- [`Module`](../index.md) —— 这个类型的全部成员
