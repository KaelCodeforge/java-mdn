---
title: disable()
compat: java.lang.Compiler#disable
---

# disable()

`Compiler.disable()` 让编译器停止工作。

```java
public static void disable()
```

这是 `Compiler` 预留的原生静态方法：有可用的编译器实现时通知它暂停；没有可用编译器时什么都不做。

## 返回值

没有返回值。

## 示例

**调用 disable()；没有可用编译器时为空操作**

<!-- doctest java/lang/Compiler/CompilerJob084.java#disable-basic -->
```java
Compiler.disable();
System.out.println("disable() 调用完成，无返回值");
// => disable() 调用完成，无返回值
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Compiler#disable}}

## 参见

- {{Jref java.lang.Compiler#enable}} —— 让编译器恢复工作
- [`Compiler`](../index.md) —— 这个类型的全部成员
