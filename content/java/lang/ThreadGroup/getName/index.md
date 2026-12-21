---
title: getName()
compat: java.lang.ThreadGroup#getName
---

# getName()

```java
public final String getName()
```

## 描述

`getName()` 返回本线程组的名称，也就是构造时传入的 `name`。

名称在构造后不会改变，同一个组内可以有任意多个同名线程组，名称不要求唯一。

## 返回值

`String`：构造本线程组时给定的名称。返回的是保存的名称字符串本身，不会拷贝或格式化。

## 示例

<!-- doctest java/lang/ThreadGroup/ThreadGroupBasics.java#getName-basic -->
```java
ThreadGroup named = new ThreadGroup("worker-group");
System.out.println("getName() -> " + named.getName());
// => getName() -> worker-group
ThreadGroup other = new ThreadGroup("另一组");
System.out.println("不同组返回各自名字 -> " + other.getName());
// => 不同组返回各自名字 -> 另一组
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#getName}}

## 参见

- {{Jref java.lang.ThreadGroup#toString}}：包含名称和最大优先级的字符串表示
- {{Jref java.lang.ThreadGroup#getParent}}：查看本组的父组
- [`ThreadGroup`](../index.md)：这个类型的全部成员
