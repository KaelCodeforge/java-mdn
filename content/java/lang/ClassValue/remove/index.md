---
title: remove()
compat: java.lang.ClassValue#remove
---

# remove()

```java
public void remove(Class<?> type)
```

## 描述

`ClassValue` 的 `remove` 移除给定类对应的关联值。如果之后再次为同一个类读取值，会通过调用 {{Jref java.lang.ClassValue#computeValue}} 重新初始化，可能导致该方法为这个类被额外调用一次。

为了说明 `get` 与 `remove` 的交互，需要把类值的状态转换模型化：从零开始依次给状态编号，未初始化（或已移除）状态用偶数编号，已初始化（或重新初始化）状态用奇数编号。

- 当线程 `T` 移除处于状态 `2N` 的类值时，什么也不发生，因为该类值本就未初始化；否则状态会被原子地推进，已初始化的值随之失效。
- 当线程 `T` 在状态 `2N` 查询类值时，线程先调用 `computeValue` 并尝试安装算出的值，把类值初始化为状态 `2N+1`。
- 当 `T` 尝试安装新计算的值时，如果状态仍是 `2N`，类值就用这个计算值初始化，并推进到状态 `2N+1`。
- 否则，无论新状态是偶数还是奇数，`T` 都会丢弃刚计算出的值并重试 `get` 操作。

丢弃并重试是一条重要保障，否则 `T` 可能安装一个严重过期的值。例如：

- `T` 调用 `CV.get(C)`，看到状态 `2N`；
- `T` 很快算出一个依赖时间的值 `V0`，准备安装；
- `T` 遭遇分页或调度事件，睡眠了很长时间；
- 与此同时 `T2` 也调用 `CV.get(C)`，看到状态 `2N`；
- `T2` 很快算出类似的依赖时间的值 `V1`，并安装到 `CV.get(C)` 上；
- `T2`（或第三个线程）随后调用 `CV.remove(C)`，撤销了 `T2` 的工作；
- 前述 `T2` 的动作重复若干次，相关计算值也随时间变化为 `V1`、`V2` 等；

- 与此同时 `T` 醒来并尝试安装 `V0`，**这次安装必须失败**。

可以假设上述场景里 `CV.computeValue` 会使用锁来正确观察计算 `V1` 等依赖时间的状态；但这并不能消除过期值的威胁，因为在 `T` 中 `computeValue` 返回到安装新值之间存在一个时间窗口，这段时间内无法做任何用户同步。

## 参数

<dl class="api-list">
<dt><code>type</code></dt>
<dd>要移除类值的类型。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `type` 为 `null` | `NullPointerException` |

## 示例

**移除后再次读取会重新计算**

<!-- doctest java/lang/ClassValue/ClassValueBasics.java#remove-basic -->
```java
NameLength removable = new NameLength();
System.out.println("首次 get: " + removable.get(String.class) + "，计算次数 " + removable.callsFor(String.class));
// => 首次 get: 16，计算次数 1
removable.remove(String.class);
System.out.println("remove 后再 get: " + removable.get(String.class) + "，计算次数 " + removable.callsFor(String.class));
// => remove 后再 get: 16，计算次数 2
System.out.println("再次 get 使用新缓存: " + removable.get(String.class) + "，计算次数 " + removable.callsFor(String.class));
// => 再次 get 使用新缓存: 16，计算次数 2
```
<!-- /doctest -->

**移除尚未计算过的类型不会触发 `computeValue`**

<!-- doctest java/lang/ClassValue/ClassValueBasics.java#remove-uninitialized -->
```java
NameLength untouched = new NameLength();
untouched.remove(String.class);
System.out.println("移除尚未计算的 Class 不触发 computeValue，计算次数: " + untouched.callsFor(String.class));
// => 移除尚未计算的 Class 不触发 computeValue，计算次数: 0
System.out.println("之后 get: " + untouched.get(String.class) + "，计算次数 " + untouched.callsFor(String.class));
// => 之后 get: 16，计算次数 1
```
<!-- /doctest -->

**参数为 null 抛异常**

<!-- doctest java/lang/ClassValue/ClassValueBasics.java#remove-null -->
```java
NameLength nonNullRemove = new NameLength();
try {
    nonNullRemove.remove(null);
} catch (NullPointerException e) {
    System.out.println("remove(null) 抛出: " + e.getClass().getSimpleName());
// => remove(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassValue#remove}}

## 参见

- {{Jref java.lang.ClassValue#get}} —— 读取或触发计算
- {{Jref java.lang.ClassValue#computeValue}} —— 重新计算时调用的方法
- [`ClassValue`](../index.md) —— 这个类型的全部成员
