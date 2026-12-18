---
title: fillInStackTrace()
compat: java.lang.Throwable#fillInStackTrace
---

# fillInStackTrace()

```java
public Throwable fillInStackTrace()
```

## 描述

`Throwable` 的 **`fillInStackTrace`** 方法重新填充执行栈回溯：把当前线程此刻的栈帧信息记录到这个 `Throwable` 对象里，覆盖之前记录的栈。通常不需要手动调用；构造器会自动调用它，捕获异常后重新抛出而想刷新栈顶时才会用到。

如果本对象的栈回溯在创建时被设为不可写（通过受保护的构造器传入 `writableStackTrace = false`），调用这个方法没有任何效果，也不会记录新的栈帧。

## 返回值

返回 `this`，即本 `Throwable` 实例的引用；不是新对象。即使栈不可写、调用没有效果，返回的仍然是自身。

## 示例

**返回自身**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#fillInStackTrace-returns-this -->
```java
Throwable refill = new Throwable("重填");
Throwable returned = refill.fillInStackTrace();
System.out.println("返回的是自身: " + (returned == refill));
// => 返回的是自身: true
```
<!-- /doctest -->

**刷新栈顶：从创建位置变为调用位置**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#fillInStackTrace-top-frame -->
```java
class Maker {
    Throwable make() {
        return new Throwable("创建");
    }
}
Throwable created = new Maker().make();
System.out.println("创建时栈顶: " + created.getStackTrace()[0].getMethodName());
// => 创建时栈顶: make
created.fillInStackTrace();
System.out.println("重填后栈顶: " + created.getStackTrace()[0].getMethodName());
// => 重填后栈顶: main
```
<!-- /doctest -->

**栈不可写时没有效果**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#fillInStackTrace-not-writable -->
```java
class QuietFill extends Exception {
    QuietFill() {
        super("不可写", null, false, false);
    }
}
QuietFill quietTrace = new QuietFill();
Throwable returnedSame = quietTrace.fillInStackTrace();
System.out.println("仍返回自身: " + (returnedSame == quietTrace));
// => 仍返回自身: true
System.out.println("栈长度仍为: " + quietTrace.getStackTrace().length);
// => 栈长度仍为: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Throwable#fillInStackTrace}}

## 参见

- {{Jref java.lang.Throwable#getStackTrace}} —— 读取栈回溯
- {{Jref java.lang.Throwable#printStackTrace}} —— 打印栈回溯
- {{Jref java.lang.Throwable#setStackTrace}} —— 直接替换栈回溯
- [`Throwable`](../index.md) —— 这个类型的全部成员
