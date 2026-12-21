---
title: clone()
compat: java.lang.Thread#clone
---

# clone()

```java
protected Object clone()
```

## 描述

`Thread` 的 **`clone()`** 方法总是抛出 `CloneNotSupportedException`：线程无法被有意义地克隆，需要新线程时应直接构造一个新的 `Thread` 对象。

`Thread` 代表一条真实的执行流，复制它的字段无法复制正在运行的系统线程，因此 `clone` 被实现为直接拒绝。替代做法是 `new Thread(runnable, original.getName())`，新建一个线程；如果要复用原线程的执行目标，可以把原任务的 `Runnable` 传给新线程。

## 返回值

声明的返回类型是 `Object`，但本方法**总是抛出 `CloneNotSupportedException`**，不会正常返回任何对象。由于方法声明为 `protected`，只有 `Thread` 的子类才能在内部调用它。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 总是抛出 | `CloneNotSupportedException` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob021Runtime.java#clone-basic -->
```java
class CloneableThread extends Thread {
    Object copy() throws CloneNotSupportedException {
        return super.clone();
    }
}
CloneableThread original = new CloneableThread();
original.setName("original");
try {
    original.copy();
} catch (CloneNotSupportedException ex) {
    System.out.println("clone() -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => clone() -> java.lang.CloneNotSupportedException: null
}
Thread replacement = new Thread(() -> {}, original.getName());
System.out.println("替代做法是新建线程并沿用名称 -> " + replacement.getName());
// => 替代做法是新建线程并沿用名称 -> original
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#clone}}

## 参见

- {{Jref java.lang.Thread#setName}} —— 为新线程沿用原来的名称
- {{Jref java.lang.Thread#getName}} —— 读取原线程名称
- {{Jref java.lang.Object#clone}} —— 被覆写的父类方法
- [`Thread`](../index.md) —— 这个类型的全部成员
