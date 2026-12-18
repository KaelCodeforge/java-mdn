---
title: get()
compat: java.lang.ScopedValue#get
---

# get()

返回当前线程中该作用域值所绑定的值；若当前线程没有绑定该作用域值，则抛出 `NoSuchElementException`。

```java
public T get()
```

## 返回值

返回类型为 `T`，即当前线程中绑定到该 `ScopedValue` 上的值。值本身允许为 `null`：把作用域值绑定到 `null` 时，`get()` 返回 `null` 而不会抛异常，判断是否已绑定要用 {{Jref java.lang.ScopedValue#isBound}}。若当前线程未绑定该作用域值，则抛出 `NoSuchElementException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程未绑定该作用域值 | `NoSuchElementException` |

## 示例

<!-- doctest java/lang/ScopedValue/ScopedValueJob073.java#get -->
```java
ScopedValue.where(NAME, "duke").run(() -> System.out.println("get -> " + greet()));
// => get -> hello duke
try {
    NAME.get();
} catch (NoSuchElementException ex) {
    System.out.println("未绑定调用 get -> " + ex.getClass().getSimpleName());
// => 未绑定调用 get -> NoSuchElementException
}
```
<!-- /doctest -->


## 版本兼容性

{{Compat java.lang.ScopedValue#get}}

## 参见

- {{Jref java.lang.ScopedValue#isBound}} —— 先判断是否绑定，再决定是否调用 `get()`
- {{Jref java.lang.ScopedValue#orElse}} —— 未绑定时返回默认值而不抛异常
- {{Jref java.lang.ScopedValue#where}} —— 建立绑定
- [`ScopedValue`](../index.md) —— 这个类型的全部成员
