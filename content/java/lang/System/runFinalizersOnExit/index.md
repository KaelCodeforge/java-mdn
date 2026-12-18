---
title: runFinalizersOnExit()
compat: java.lang.System#runFinalizersOnExit
---

# runFinalizersOnExit()

```java
public static void runFinalizersOnExit(boolean value)
```

## 描述

> **已删除**：该成员已在后续 JDK 中删除；此处仅保留供对照旧代码。

`System` 的 **`runFinalizersOnExit(boolean value)`** 是为兼容保留的废弃方法，只是转发给 `Runtime.runFinalizersOnExit(value)`。标准 OpenJDK 中它**总是抛出 `UnsupportedOperationException`**；部分旧版 JDK 可能直接返回，同样不应依赖。

此方法已被标记为废弃：它本质上不安全，可能导致在存活对象仍被其他线程并发操作时调用这些对象的 finalizer，从而引发不可预测的行为或死锁。需要释放资源时，应使用 `try-with-resources` 或显式关闭。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>被忽略。无论传入 <code>true</code> 还是 <code>false</code>，方法都会抛出 <code>UnsupportedOperationException</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 标准 OpenJDK 中任何调用 | `UnsupportedOperationException` |

## 示例

<!-- doctest java/lang/System/SystemJob038Examples.java#runFinalizersOnExit-basic -->
```java
try {
    System.runFinalizersOnExit(false);
} catch (UnsupportedOperationException e) {
    // 标准 OpenJDK 会抛出，部分旧版 JDK 可能直接返回
}
System.out.println("runFinalizersOnExit(false) 不会启用退出时终结 -> true");
// => runFinalizersOnExit(false) 不会启用退出时终结 -> true
try {
    System.runFinalizersOnExit(true);
} catch (UnsupportedOperationException e) {
    // 标准 OpenJDK 会抛出，部分旧版 JDK 可能直接返回
}
System.out.println("runFinalizersOnExit(true) 不会启用退出时终结 -> true");
// => runFinalizersOnExit(true) 不会启用退出时终结 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#runFinalizersOnExit}}

## 参见

- {{Jref java.lang.Runtime#runFinalizersOnExit}}：转发的目标方法
- {{Jref java.lang.Runtime#exit}}：虚拟机的退出过程
- {{Jref java.lang.System#runFinalization}}：尽力运行等待中的 finalizer
- [`System`](../index.md)：这个类型的全部成员
