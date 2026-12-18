---
title: newInstance()
compat: java.lang.ScopedValue#newInstance
---

# newInstance()

```java
public static ScopedValue<T> newInstance()
```

## 描述

创建一个作用域值，它在所有线程中初始都处于未绑定状态。

每次调用都返回彼此独立的新对象，不会返回缓存或共享实例；通常把它保存在 `static final` 字段里，作为同一类（或嵌套类）内访问该值的唯一钥匙。类型参数 `T` 指定之后绑定值的类型。

## 返回值

返回一个新的 `ScopedValue<T>` 对象，所有线程在绑定之前对它调用 {{Jref java.lang.ScopedValue#isBound}} 都得到 `false`。

## 示例

<!-- doctest java/lang/ScopedValue/ScopedValueJob073.java#newInstance -->
```java
ScopedValue<String> fresh = ScopedValue.newInstance();
System.out.println("新实例类名 -> " + fresh.getClass().getName());
// => 新实例类名 -> java.lang.ScopedValue
System.out.println("新实例当前线程未绑定 -> " + !fresh.isBound());
// => 新实例当前线程未绑定 -> true
System.out.println("每次调用得到独立对象 -> " + (fresh != ScopedValue.<String>newInstance()));
// => 每次调用得到独立对象 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ScopedValue#newInstance}}

## 参见

- {{Jref java.lang.ScopedValue#where}} —— 把作用域值绑定到值并执行操作
- {{Jref java.lang.ScopedValue#isBound}} —— 检查当前线程是否已绑定
- [`ScopedValue`](../index.md) —— 这个类型的全部成员
