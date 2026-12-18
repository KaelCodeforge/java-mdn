---
title: enumerate()
compat: java.lang.Thread#enumerate
---

# enumerate()

```java
public static int enumerate(Thread[] threadArray)
```

## 描述

`Thread` 的静态方法 **`enumerate(Thread[])`** 把当前线程所在线程组及其全部子组中的每个活动线程复制到指定数组里。它直接委托给当前线程所属线程组的 `enumerate(Thread[])` 方法。

## 参数

<dl class="api-list">
<dt><code>threadArray</code></dt>
<dd>用来接收线程列表的数组；方法把找到的活动线程依次放入其中，未填满的位置保持不变。</dd>
</dl>

## 返回值

返回 `int`，实际放入数组的线程数量。可以先调用 `activeCount()` 估算数组应该开多大；但如果数组太短放不下所有线程，**多余的线程会被静默忽略**。如果必须拿到全部活动线程，调用方应检查返回值是否严格小于数组长度。由于方法本身存在固有的竞态条件，建议只在调试和监控时使用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 线程组的 `checkAccess()` 判定当前线程无权访问该线程组 | `SecurityException` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob021Runtime.java#enumerate-basic -->
```java
Thread[] array = new Thread[16];
int count = Thread.enumerate(array);
boolean foundCurrent = false;
for (int i = 0; i < count; i++) {
    if (array[i] == Thread.currentThread()) {
        foundCurrent = true;
    }
}
System.out.println("复制到数组的线程数不超过数组长度 -> " + (count <= array.length));
// => 复制到数组的线程数不超过数组长度 -> true
System.out.println("数组里包含当前线程 -> " + foundCurrent);
// => 数组里包含当前线程 -> true
Thread[] tiny = new Thread[0];
System.out.println("长度 0 的数组返回 0 -> " + Thread.enumerate(tiny));
// => 长度 0 的数组返回 0 -> 0
Thread[] one = new Thread[1];
int filled = Thread.enumerate(one);
System.out.println("长度 1 的数组最多填入 1 个 -> " + (filled <= 1));
// => 长度 1 的数组最多填入 1 个 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#enumerate}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 估算活动线程数量，决定数组长度
- {{Jref java.lang.ThreadGroup#enumerate-Thread}} —— 本方法实际委托的方法
- [`Thread`](../index.md) —— 这个类型的全部成员
