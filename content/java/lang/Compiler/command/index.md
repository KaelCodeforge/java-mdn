---
title: command()
compat: java.lang.Compiler#command
---

# command()

```java
public static Object command(Object any)
```

## 描述

> **已删除**：`Compiler` 类已在后续 JDK 中删除；此处仅保留供对照旧代码。

`Compiler.command(Object)` 检查参数的类型及其字段，并执行某种由编译器实现定义的操作。

官方文档没有规定必须支持哪些具体操作，具体行为取决于加载的编译器实现。没有可用编译器时什么都不做，返回 `null`。

## 参数

<dl class="api-list">
<dt><code>any</code></dt>
<dd>传给编译器的参数，具体含义由编译器实现决定。</dd>
</dl>

## 返回值

返回 `Object`：编译器实现特定的值；没有可用编译器时返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `any` 为 `null` | `NullPointerException` |

官方文档要求传入 `null` 时抛 `NullPointerException`。在没有可用编译器的虚拟机中，这些方法会直接按“什么都不做”返回，通常不会再执行参数检查。

## 示例

**没有可用编译器时返回 null**

<!-- doctest java/lang/Compiler/CompilerJob084.java#command-basic -->
```java
Object result = Compiler.command("some-command");
System.out.println("无编译器时 command -> " + result);
// => 无编译器时 command -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Compiler#command}}

## 参见

- {{Jref java.lang.Compiler#compileClass}} —— 编译指定的类
- {{Jref java.lang.Compiler#compileClasses}} —— 编译名称匹配的类
- [`Compiler`](../index.md) —— 这个类型的全部成员
