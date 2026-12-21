---
title: compareTo()
compat: java.lang.ProcessHandle#compareTo
---

# compareTo()

```java
public abstract int compareTo(ProcessHandle value)
```

## 描述

`ProcessHandle` 的 **`compareTo`** 将该句柄与另一个 `ProcessHandle` 比较顺序。

顺序本身没有规定，但必须与 {{Jref java.lang.ProcessHandle#equals}} 一致：只有当两个句柄属于同一实现且代表同一个系统进程时，`compareTo` 才返回 `0`。比较只支持同一实现的 `ProcessHandle` 之间进行。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要比较的另一个 <code>ProcessHandle</code>。</dd>
</dl>

## 返回值

返回 `int`：当前对象小于、等于或大于指定对象时分别返回负数、零或正数。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的对象为 `null` | `NullPointerException` |
| 指定的对象与本对象不是同一个实现类 | `ClassCastException` |

## 示例

<!-- doctest java/lang/ProcessHandle/ProcessHandleJob059.java#compareTo -->
```java
ProcessHandle selfCompare = ProcessHandle.current();
ProcessHandle sameCompare = ProcessHandle.of(selfCompare.pid()).get();
System.out.println("compareTo(自己) -> " + selfCompare.compareTo(selfCompare));
// => compareTo(自己) -> 0
System.out.println("compareTo(同 pid 句柄) -> " + selfCompare.compareTo(sameCompare));
// => compareTo(同 pid 句柄) -> 0
try {
    selfCompare.compareTo(null);
} catch (NullPointerException ex) {
    System.out.println("compareTo(null) -> " + ex.getClass().getSimpleName());
// => compareTo(null) -> NullPointerException
}
```
<!-- /doctest -->

比较顺序未规定，只保证与 `equals` 一致；不要根据返回值正负推断「哪个进程更早/更晚」。

## 版本兼容性

{{Compat java.lang.ProcessHandle#compareTo}}

## 参见

- {{Jref java.lang.ProcessHandle#equals}}：与之保持一致的相等判断
- {{Jref java.lang.ProcessHandle#hashCode}}：相等句柄的哈希码相同
- {{Jref java.lang.ProcessHandle#pid}}：进程 ID
- [`ProcessHandle`](../index.md) —— 这个接口的全部成员
