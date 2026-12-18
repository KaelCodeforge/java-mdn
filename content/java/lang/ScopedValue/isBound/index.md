---
title: isBound()
compat: java.lang.ScopedValue#isBound
---

# isBound()

```java
public boolean isBound()
```

## 描述

判断该作用域值在当前线程中是否处于绑定状态。

## 返回值

返回 `boolean`：当前线程已绑定该作用域值时返回 `true`，否则返回 `false`。绑定到 `null` 也属于已绑定，此时返回 `true`。绑定是按线程的，所以同一时刻不同线程得到的返回值可能不同；在未进入绑定作用域前，以及 `Carrier.run` 或 `Carrier.call` 执行结束后，返回值均为 `false`。

## 示例

<!-- doctest java/lang/ScopedValue/ScopedValueJob073.java#isBound -->
```java
System.out.println("作用域外 -> " + NAME.isBound());
// => 作用域外 -> false
ScopedValue.where(NAME, "duke").run(() -> {
    System.out.println("作用域内 -> " + NAME.isBound());
// => 作用域内 -> true
    ScopedValue.where(NAME, "duchess").run(() -> System.out.println("嵌套作用域内 -> " + NAME.isBound()));
// => 嵌套作用域内 -> true
    System.out.println("嵌套结束后仍绑定 -> " + NAME.isBound());
// => 嵌套结束后仍绑定 -> true
});
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ScopedValue#isBound}}

## 参见

- {{Jref java.lang.ScopedValue#get}} —— 已绑定时读取值
- {{Jref java.lang.ScopedValue#orElse}} —— 未绑定时提供默认值
- {{Jref java.lang.ScopedValue#where}} —— 建立绑定
- [`ScopedValue`](../index.md) —— 这个类型的全部成员
