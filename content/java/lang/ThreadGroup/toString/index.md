---
title: toString()
compat: java.lang.ThreadGroup#toString
---

# toString()

```java
public String toString()
```

## 描述

`toString()` 返回本线程组的字符串表示，格式为 `类名[name=名称,maxpri=最大优先级]`，例如 `java.lang.ThreadGroup[name=main,maxpri=10]`。

字符串里包含组名和最大优先级，不包含组内的线程或子组列表；要打印整棵线程组树，见 {{Jref java.lang.ThreadGroup#list}}。

## 返回值

`String`：由运行时类名、`name=` 后的组名和 `maxpri=` 后的最大优先级拼成的字符串。每次调用都会重新拼接，内容随组名和最大优先级变化。

## 示例

<!-- doctest java/lang/ThreadGroup/ThreadGroupBasics.java#toString-basic -->
```java
ThreadGroup toStr = new ThreadGroup("demo");
toStr.setMaxPriority(Thread.MIN_PRIORITY);
System.out.println(toStr.toString());
// => java.lang.ThreadGroup[name=demo,maxpri=1]
System.out.println("包含名字 -> " + toStr.toString().contains("name=demo"));
// => 包含名字 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#toString}}

## 参见

- {{Jref java.lang.ThreadGroup#getName}}：只取组名
- {{Jref java.lang.ThreadGroup#getMaxPriority}}：只取最大优先级
- {{Jref java.lang.ThreadGroup#list}}：打印线程组树
- [`ThreadGroup`](../index.md)：这个类型的全部成员
