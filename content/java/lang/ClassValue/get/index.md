---
title: get()
compat: java.lang.ClassValue#get
---

# get()

```java
public T get(Class<?> type)
```

## 描述

`ClassValue` 的 `get` 返回给定类型对应的值：如果还没有计算过，就调用 {{Jref java.lang.ClassValue#computeValue}} 得到值。

值的安装是**原子**的：如果多个竞争线程都算出了值，会选出其中一个安装，并把同一个值返回给所有竞争线程。`type` 通常是一个类，但也可以是接口、基本类型（如 `int.class`）或 `void.class`。在没有 `remove` 调用的情况下，类值只有「未初始化」与「已初始化」两种状态；存在 `remove` 交错时观察规则更复杂，见 {{Jref java.lang.ClassValue#remove}}。

## 参数

<dl class="api-list">
<dt><code>type</code></dt>
<dd>需要计算或取回类值的类型。</dd>
</dl>

## 返回值

返回此 `ClassValue` 当前与给定类或接口关联的值，类型为 `T`。首次访问某个类型时，返回值来自 `computeValue(type)` 的计算结果并被缓存；之后的访问直接返回缓存值，不再重复计算。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `type` 为 `null` | `NullPointerException` |
| `computeValue(type)` 抛出异常 | 该异常原样传出，`get` 异常终止且不记录值 |

## 示例

**首次计算，之后命中缓存**

<!-- doctest java/lang/ClassValue/ClassValueBasics.java#get-basic -->
```java
NameLength cache = new NameLength();
int first = cache.get(String.class);
int second = cache.get(String.class);
System.out.println("第一次 get: " + first + "，第二次 get: " + second + "，计算次数: " + cache.callsFor(String.class));
// => 第一次 get: 16，第二次 get: 16，计算次数: 1
```
<!-- /doctest -->

**类、接口、基本类型、`void` 与数组类型都可用作键**

<!-- doctest java/lang/ClassValue/ClassValueBasics.java#get-types -->
```java
NameLength types = new NameLength();
System.out.println("类 String.class: " + types.get(String.class));
// => 类 String.class: 16
System.out.println("接口 Runnable.class: " + types.get(Runnable.class));
// => 接口 Runnable.class: 18
System.out.println("基本类型 int.class: " + types.get(int.class));
// => 基本类型 int.class: 3
System.out.println("void.class: " + types.get(void.class));
// => void.class: 4
System.out.println("数组类型 String[].class: " + types.get(String[].class));
// => 数组类型 String[].class: 19
System.out.println("getName 对照: Runnable=" + Runnable.class.getName().length()
        + ", String[]=" + String[].class.getName().length());
// => getName 对照: Runnable=18, String[]=19
```
<!-- /doctest -->

**参数为 null 抛异常**

<!-- doctest java/lang/ClassValue/ClassValueBasics.java#get-null -->
```java
NameLength nonNull = new NameLength();
try {
    nonNull.get(null);
} catch (NullPointerException e) {
    System.out.println("get(null) 抛出: " + e.getClass().getSimpleName());
// => get(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassValue#get}}

## 参见

- {{Jref java.lang.ClassValue#computeValue}} —— 未计算时调用的计算方法
- {{Jref java.lang.ClassValue#remove}} —— 移除缓存值及 `get`/`remove` 交错规则
- [`ClassValue`](../index.md) —— 这个类型的全部成员
