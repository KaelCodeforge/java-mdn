---
title: equals()
compat: java.lang.ProcessHandle#equals
---

# equals()

```java
public abstract boolean equals(Object object)
```

## 描述

`ProcessHandle` 的 **`equals`** 判断另一个对象是否非空、属于同一实现，并且代表同一个系统进程。

具体实现是否把「相同 pid 的两个句柄」视为同一进程属于实现细节。实现应当携带额外信息（例如进程启动时间）来唯一标识进程，以识别 pid 是否被复用；除非有信息能区分它们，否则同 pid 的两个 `ProcessHandle` 的 `equals` 应返回 `true`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要比较的另一个对象；可以是 <code>null</code> 或其他任意类型。</dd>
</dl>

## 返回值

返回 `boolean`：当且仅当参数非 `null`、与当前句柄属于同一实现类，并且代表同一个系统进程时返回 `true`；否则返回 `false`（包括传入 `null` 或非 `ProcessHandle` 对象）。

## 示例

<!-- doctest java/lang/ProcessHandle/ProcessHandleJob059.java#equals -->
```java
ProcessHandle selfEquals = ProcessHandle.current();
ProcessHandle sameAsSelf = ProcessHandle.of(selfEquals.pid()).get();
System.out.println("equals(自己) -> " + selfEquals.equals(selfEquals));
// => equals(自己) -> true
System.out.println("equals(同 pid 句柄) -> " + selfEquals.equals(sameAsSelf));
// => equals(同 pid 句柄) -> true
System.out.println("equals(null) -> " + selfEquals.equals(null));
// => equals(null) -> false
System.out.println("equals(非 ProcessHandle) -> " + selfEquals.equals("not a handle"));
// => equals(非 ProcessHandle) -> false
```
<!-- /doctest -->

不要用 `==` 比较两个 `ProcessHandle`：通过 `current()`、`of(pid)` 等不同途径拿到的句柄可能是不同对象，但 `equals` 为 `true`。

## 版本兼容性

{{Compat java.lang.ProcessHandle#equals}}

## 参见

- {{Jref java.lang.ProcessHandle#hashCode}}：相等句柄的哈希值一致
- {{Jref java.lang.ProcessHandle#compareTo}}：与 `equals` 一致的排序比较
- {{Jref java.lang.ProcessHandle#pid}}：进程 ID 是身份的一部分，但 pid 可能被复用
- [`ProcessHandle`](../index.md) —— 这个接口的全部成员
