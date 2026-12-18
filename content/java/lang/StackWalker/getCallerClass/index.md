---
title: getCallerClass()
compat: java.lang.StackWalker#getCallerClass
---

# getCallerClass()

```java
public Class<?> getCallerClass()
```

## 描述

返回**调用者的调用者**的 `Class` 对象：也就是调用了「调用 `getCallerClass` 的那个方法」的类。典型场景是工具方法替调用方做事（例如用调用方的类加载器加载资源），需要知道是谁在调用自己。

方法会过滤掉反射帧、`java.lang.invoke.MethodHandle` 帧和隐藏帧，无论创建这个 `StackWalker` 时是否配置了 `SHOW_REFLECT_FRAMES` 或 `SHOW_HIDDEN_FRAMES`。因此反射调用不会改变它返回的结果。

它只能在存在调用者帧时调用。如果是在栈的最底层帧里调用（例如由 `java` 启动器直接启动的 `static public void main` 方法），没有调用者，会抛出 `IllegalCallerException`。

要通过 `StackWalker` 使用它，必须创建时带上 `RETAIN_CLASS_REFERENCE` 选项；等价地，也可以用 `walk` 写出同样的效果：

```java
Optional<Class<?>> caller = walker.walk(s ->
        s.map(StackFrame::getDeclaringClass)
         .skip(2)
         .findFirst());
```

## 返回值

返回调用者的调用者的 `Class<?>` 对象。没有调用者帧时不返回，抛出 `IllegalCallerException`；未配置 `RETAIN_CLASS_REFERENCE` 时不返回，抛出 `UnsupportedOperationException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 `StackWalker` 创建时没有配置 `RETAIN_CLASS_REFERENCE` | `UnsupportedOperationException` |
| 不存在调用者帧，即从栈最后一个帧调用本方法（如直接在 `main` 中调用） | `IllegalCallerException` |

## 示例

<!-- doctest java/lang/StackWalker/StackWalkerBasics.java#getCallerClass -->
```java
System.out.println("helper 的调用者: " + Helper.callerOfHelper().getSimpleName());
// => helper 的调用者: StackWalkerBasics
try {
    StackWalker.getInstance().getCallerClass();
} catch (UnsupportedOperationException e) {
    System.out.println("未开 RETAIN_CLASS_REFERENCE: " + e.getClass().getSimpleName());
// => 未开 RETAIN_CLASS_REFERENCE: UnsupportedOperationException
}
try {
    StackWalker.getInstance(Option.RETAIN_CLASS_REFERENCE).getCallerClass();
} catch (IllegalCallerException e) {
    System.out.println("从栈底帧调用: " + e.getClass().getSimpleName());
// => 从栈底帧调用: IllegalCallerException
}
```
<!-- /doctest -->

`Helper.callerOfHelper()` 里调用 `getCallerClass()`，「调用 `callerOfHelper` 的方法」是 `main`，所以返回 `StackWalkerBasics`；而在 `main` 里直接调用时，`main` 本身就是栈底帧，没有调用者，于是得到 `IllegalCallerException`。没带 `RETAIN_CLASS_REFERENCE` 的遍历器则直接抛 `UnsupportedOperationException`。

## 版本兼容性

{{Compat java.lang.StackWalker#getCallerClass}}

## 参见

- {{Jref java.lang.StackWalker#walk}} —— 用 `skip(2)` 加 `getDeclaringClass` 也能得到调用者
- {{Jref java.lang.StackWalker#getInstance}} —— 创建时记得传入 `Option.RETAIN_CLASS_REFERENCE`
- [`Option`](../Option/index.md) —— `RETAIN_CLASS_REFERENCE` 等选项的含义
- [`StackWalker`](../index.md) —— 这个类型的全部成员
