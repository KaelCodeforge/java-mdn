---
title: compileClasses()
compat: java.lang.Compiler#compileClasses
---

# compileClasses()

```java
public static boolean compileClasses(String string)
```

## 描述

> **已删除**：`Compiler` 类已在后续 JDK 中删除；此处仅保留供对照旧代码。

`Compiler.compileClasses(String)` 请求编译器编译名称与给定字符串匹配的所有类。

这是 `Compiler` 预留的原生静态方法：有可用的编译器实现时交由它编译；没有可用编译器时什么都不做，直接返回 `false`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要编译的类的名称（用于匹配类名）。</dd>
</dl>

## 返回值

返回 `boolean`：编译成功时为 `true`；编译失败或没有可用编译器时为 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `string` 为 `null` | `NullPointerException` |

官方文档要求传入 `null` 时抛 `NullPointerException`。在没有可用编译器的虚拟机中，这些方法会直接按“什么都不做”返回，通常不会再执行参数检查。

## 示例

**没有可用编译器时返回 false**

<!-- doctest java/lang/Compiler/CompilerJob084.java#compileClasses-basic -->
```java
System.out.println("无编译器时 compileClasses(\"java.lang.String\") -> " + Compiler.compileClasses("java.lang.String"));
// => 无编译器时 compileClasses("java.lang.String") -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Compiler#compileClasses}}

## 参见

- {{Jref java.lang.Compiler#compileClass}} —— 按 `Class` 对象编译单个类
- {{Jref java.lang.Compiler#command}} —— 执行编译器相关的自定义命令
- [`Compiler`](../index.md) —— 这个类型的全部成员
