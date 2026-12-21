---
title: getAllStackTraces()
compat: java.lang.Thread#getAllStackTraces
---

# getAllStackTraces()

```java
public static Map<Thread, StackTraceElement[]> getAllStackTraces()
```

## 描述

`Thread` 的静态方法 **`getAllStackTraces()`** 返回所有存活线程的调用栈快照映射：键是线程对象，值是对应线程的栈帧数组。

数组的格式与 `getStackTrace()` 规定的格式一致（第一个元素是栈顶、最近的方法调用）。

调用期间线程可能仍在执行，因此每个栈只是一份快照，而且各个线程的栈可能在略有不同的时刻取得。如果安装了安全管理器，取得所有线程栈之前会检查 `RuntimePermission("getStackTrace")` 与 `RuntimePermission("modifyThreadGroup")` 权限。

## 返回值

返回 `Map<Thread, StackTraceElement[]>`，从每个存活线程映射到表示其调用栈的 `StackTraceElement` 数组。如果没有存活线程，映射为空，方法不会返回 `null`。如果虚拟机没有某个线程的栈信息，映射里该线程对应的值会是长度为 0 的数组。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且其 `checkPermission` 不允许获取线程的栈 | `SecurityException` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob021Runtime.java#getAllStackTraces-basic -->
```java
java.util.Map<Thread, StackTraceElement[]> all = Thread.getAllStackTraces();
Thread currentThreadKey = Thread.currentThread();
System.out.println("映射非空 -> " + !all.isEmpty());
// => 映射非空 -> true
System.out.println("包含当前线程作为键 -> " + all.containsKey(currentThreadKey));
// => 包含当前线程作为键 -> true
StackTraceElement[] mine = all.get(currentThreadKey);
System.out.println("当前线程的栈非空 -> " + (mine != null && mine.length > 0));
// => 当前线程的栈非空 -> true
boolean hasMain = false;
for (StackTraceElement element : mine) {
    if ("main".equals(element.getMethodName())) {
        hasMain = true;
    }
}
System.out.println("当前线程栈顶 -> " + mine[0].getClassName() + "." + mine[0].getMethodName());
// => 当前线程栈顶 -> java.lang.Thread.dumpThreads
System.out.println("当前线程的栈包含 main 方法 -> " + hasMain);
// => 当前线程的栈包含 main 方法 -> true
boolean valuesAreArrays = true;
for (StackTraceElement[] stack : all.values()) {
    if (stack == null) {
        valuesAreArrays = false;
    }
}
System.out.println("每个值都是 StackTraceElement 数组 -> " + valuesAreArrays);
// => 每个值都是 StackTraceElement 数组 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#getAllStackTraces}}

## 参见

- {{Jref java.lang.Thread#getStackTrace}} —— 获取单个线程的调用栈
- {{Jref java.lang.Thread#enumerate}} —— 枚举线程组中的活动线程
- {{Jref java.lang.Thread#dumpStack}} —— 把当前线程的栈打印到标准错误
- [`Thread`](../index.md) —— 这个类型的全部成员
