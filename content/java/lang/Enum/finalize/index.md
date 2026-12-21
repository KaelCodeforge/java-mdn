---
title: finalize()
compat: java.lang.Enum#finalize
---

# finalize()

```java
protected final void finalize()
```

## 描述

`Enum` 的 `finalize` 是空实现，并被声明为 `protected final`：枚举类不能定义自己的 `finalize` 方法。

javadoc 的说明很直接：「枚举类不能有 finalize 方法」。`Enum` 把这个方法定成 `final` 的空方法，枚举类型就无法重写它；在枚举声明里写 `finalize()` 会编译失败。调用它本身什么也不做。

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/Enum/EnumJob068.java#finalize-cannot-override -->
```java
Method finalizeMethod = Enum.class.getDeclaredMethod("finalize");
System.out.println("finalize 修饰符 -> " + Modifier.toString(finalizeMethod.getModifiers()));
// => finalize 修饰符 -> protected final
finalizeMethod.setAccessible(true);
finalizeMethod.invoke(Color.RED);
System.out.println("反射调用 finalize 什么也不做，正常返回");
// => 反射调用 finalize 什么也不做，正常返回
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Enum#finalize}}

## 参见

- {{Jref java.lang.Enum#clone}} —— 同样被 `final` 固定住的保护方法
- [`Enum`](../index.md) —— 这个类型的全部成员
- [`Object`](../../Object/index.md) —— `finalize` 的原始定义
