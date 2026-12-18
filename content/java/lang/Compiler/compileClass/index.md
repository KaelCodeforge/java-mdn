---
title: compileClass()
compat: java.lang.Compiler#compileClass
---

# compileClass()

```java
public static boolean compileClass(Class<?> type)
```

## 描述

> **已删除**：`Compiler` 类已在后续 JDK 中删除；此处仅保留供对照旧代码。

`Compiler.compileClass(Class<?>)` 请求编译器编译指定的类。

这是 `Compiler` 预留的原生静态方法：有可用的编译器实现时交由它编译；没有可用编译器时什么都不做，直接返回 `false`。

## 参数

<dl class="api-list">
<dt><code>type</code></dt>
<dd>要编译的类，即某个类的 <code>Class</code> 对象。</dd>
</dl>

## 返回值

返回 `boolean`：编译成功时为 `true`；编译失败或没有可用编译器时为 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `type` 为 `null` | `NullPointerException` |

官方文档要求传入 `null` 时抛 `NullPointerException`。在没有可用编译器的虚拟机中，这些方法会直接按“什么都不做”返回，通常不会再执行参数检查。

## 示例

**没有可用编译器时返回 false**

<!-- doctest java/lang/Compiler/CompilerJob084.java#compileClass-basic -->
```java
boolean compiled = Compiler.compileClass(String.class);
System.out.println("无编译器时 compileClass(String.class) -> " + compiled);
// => 无编译器时 compileClass(String.class) -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Compiler#compileClass}}

## 参见

- {{Jref java.lang.Compiler#compileClasses}} —— 按名称匹配编译一批类
- {{Jref java.lang.Compiler#command}} —— 执行编译器相关的自定义命令
- [`Compiler`](../index.md) —— 这个类型的全部成员
