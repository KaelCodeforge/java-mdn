---
title: hashCode()
compat: java.lang.ProcessHandle#hashCode
---

# hashCode()

```java
public abstract int hashCode()
```

## 描述

`ProcessHandle` 的 **`hashCode`** 返回该句柄的哈希码，遵循 `Object.hashCode()` 的一般约定。官方 javadoc 表述为：返回此对象的哈希码值（the hash code value for this object）。

哈希码一般是 {{Jref java.lang.ProcessHandle#pid}} 的函数，也可能结合额外信息来唯一标识进程。哈希值取决于运行时 pid 等实现信息，是不确定的，不要把它当作持久化标识。

## 返回值

返回 `int` 哈希码（此对象的哈希码值）。若两个 `ProcessHandle` 按 {{Jref java.lang.ProcessHandle#equals}} 判断相等，它们调用 `hashCode()` 必须得到相同的整数结果。

## 示例

<!-- doctest java/lang/ProcessHandle/ProcessHandleJob059.java#hashCode -->
```java
ProcessHandle selfHash = ProcessHandle.current();
ProcessHandle sameHash = ProcessHandle.of(selfHash.pid()).get();
System.out.println("equals 相同的句柄 hashCode 相同 -> " + (selfHash.equals(sameHash) && selfHash.hashCode() == sameHash.hashCode()));
// => equals 相同的句柄 hashCode 相同 -> true
System.out.println("同一对象两次 hashCode 相同 -> " + (selfHash.hashCode() == selfHash.hashCode()));
// => 同一对象两次 hashCode 相同 -> true
```
<!-- /doctest -->

相等的两个句柄哈希值相同，所以可以安全地把 `ProcessHandle` 放进 `HashSet`、`HashMap` 等基于哈希的集合。

## 版本兼容性

{{Compat java.lang.ProcessHandle#hashCode}}

## 参见

- {{Jref java.lang.ProcessHandle#equals}}：与之配套的相等判断
- {{Jref java.lang.ProcessHandle#pid}}：哈希值所依赖的进程 ID
- {{Jref java.lang.ProcessHandle#compareTo}}：另一种比较方式
- [`ProcessHandle`](../index.md) —— 这个接口的全部成员
