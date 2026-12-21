---
title: enumerate()
compat: java.lang.ThreadGroup#enumerate
---

# enumerate()

```java
public int enumerate(Thread[] list)
public int enumerate(Thread[] list, boolean recurse)
public int enumerate(ThreadGroup[] list)
public int enumerate(ThreadGroup[] list, boolean recurse)
```

## 描述

`enumerate` 有 4 个重载，把本线程组中的活动线程或活动子组的引用复制到调用方提供的数组里，并返回实际写入的元素个数。

四个重载分成两组：

- `Thread[]` 重载枚举**活动线程**：把本组（以及递归范围内的子组）里仍在运行的线程引用放进数组。
- `ThreadGroup[]` 重载枚举**活动子组**：把本组（以及递归范围内的后代）里的线程组引用放进数组，不包含本组自身。

不带 `recurse` 的两个重载等价于 `enumerate(list, true)`，会递归枚举所有子组。`recurse` 为 `false` 时只枚举本组自己的线程或直接子组。

数组太短、装不下全部元素时，多出来的元素会被**静默忽略**，数组也不会扩容。可以先用 `activeCount()` / `activeGroupCount()` 估计数组大小，但这两个数同样只是估计；如果必须拿到全部结果，应检查返回值是否**严格小于**数组长度（返回值等于数组长度时，无法确定是否还有未装入的元素）。返回值之后的数组槽位不会被写入。

由于枚举过程中线程组的状态仍在动态变化，这个方法存在固有的竞态条件，建议只用于调试和监控。

## 参数

<dl class="api-list">
<dt><code>list</code></dt>
<dd>接收结果的数组。<code>Thread[]</code> 重载用它存放活动线程，<code>ThreadGroup[]</code> 重载用它存放活动子组。容量不足时只填入前面的元素。</dd>
<dt><code>recurse</code></dt>
<dd>是否递归枚举子组：<code>true</code> 会包含所有后代子组中的线程或子组，<code>false</code> 只看本组这一层。</dd>
</dl>

## 返回值

`int`：实际放进取数组的元素个数（线程数或线程组数）。没有可枚举元素时返回 `0`；线程组已销毁也返回 `0`；数组长度不足时最多返回数组长度，多余元素被忽略。返回值是计数，不是元素集合，拷贝出的引用位于数组下标 `0` 到返回值减一的位置。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `checkAccess()` 判定当前线程不能访问本线程组 | `SecurityException` |

## 示例

**枚举活动线程：递归与不递归、数组太短**

<!-- doctest java/lang/ThreadGroup/ThreadGroupThreads.java#enumerate-threads -->
```java
ThreadGroup enumRoot = new ThreadGroup("enum-root");
ThreadGroup enumChild = new ThreadGroup(enumRoot, "enum-child");
CountDownLatch enumGate = new CountDownLatch(1);
Thread rootThread = new Thread(enumRoot, () -> {
    try {
        enumGate.await();
    } catch (InterruptedException e) {
        // 结束
    }
}, "root-thread");
Thread childThread = new Thread(enumChild, () -> {
    try {
        enumGate.await();
    } catch (InterruptedException e) {
        // 结束
    }
}, "child-thread");
rootThread.start();
childThread.start();
Thread[] allThreads = new Thread[4];
int allCount = enumRoot.enumerate(allThreads);
List<String> allNames = new ArrayList<>();
for (int i = 0; i < allCount; i++) {
    allNames.add(allThreads[i].getName());
}
Collections.sort(allNames);
System.out.println("enumerate(Thread[]) 返回 -> " + allCount + "，包含 " + allNames);
// => enumerate(Thread[]) 返回 -> 2，包含 [child-thread, root-thread]
System.out.println("超出返回值的槽位仍为 null -> " + (allThreads[allCount] == null));
// => 超出返回值的槽位仍为 null -> true
Thread[] directThreads = new Thread[4];
int directCount = enumRoot.enumerate(directThreads, false);
List<String> directNames = new ArrayList<>();
for (int i = 0; i < directCount; i++) {
    directNames.add(directThreads[i].getName());
}
System.out.println("enumerate(Thread[], false) 返回 -> " + directCount + "，只含本组 " + directNames);
// => enumerate(Thread[], false) 返回 -> 1，只含本组 [root-thread]
Thread[] shortThreads = new Thread[1];
System.out.println("数组长度 1 时返回 -> " + enumRoot.enumerate(shortThreads, true)
        + "，多出的线程被静默忽略");
// => 数组长度 1 时返回 -> 1，多出的线程被静默忽略
enumGate.countDown();
rootThread.join();
childThread.join();
```
<!-- /doctest -->

**枚举活动子组：递归与不递归、数组太短**

<!-- doctest java/lang/ThreadGroup/ThreadGroupThreads.java#enumerate-groups -->
```java
ThreadGroup groupsRoot = new ThreadGroup("enum-groups");
ThreadGroup groupsChild = new ThreadGroup(groupsRoot, "child");
new ThreadGroup(groupsChild, "grandchild");
ThreadGroup[] allGroups = new ThreadGroup[4];
int groupsCount = groupsRoot.enumerate(allGroups);
List<String> groupNames = new ArrayList<>();
for (int i = 0; i < groupsCount; i++) {
    groupNames.add(allGroups[i].getName());
}
Collections.sort(groupNames);
System.out.println("enumerate(ThreadGroup[]) 返回 -> " + groupsCount + "，包含 " + groupNames);
// => enumerate(ThreadGroup[]) 返回 -> 2，包含 [child, grandchild]
ThreadGroup[] directGroups = new ThreadGroup[4];
int directGroupsCount = groupsRoot.enumerate(directGroups, false);
System.out.println("enumerate(ThreadGroup[], false) 返回 -> " + directGroupsCount
        + "，只含直接子组 " + directGroups[0].getName());
// => enumerate(ThreadGroup[], false) 返回 -> 1，只含直接子组 child
ThreadGroup[] shortGroups = new ThreadGroup[1];
System.out.println("数组长度 1 时返回 -> " + groupsRoot.enumerate(shortGroups, true)
        + "，多出的子组被静默忽略");
// => 数组长度 1 时返回 -> 1，多出的子组被静默忽略
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#enumerate-Thread, java.lang.ThreadGroup#enumerate-Thread-boolean, java.lang.ThreadGroup#enumerate-ThreadGroup, java.lang.ThreadGroup#enumerate-ThreadGroup-boolean}}

## 参见

- {{Jref java.lang.ThreadGroup#activeCount}}：估计活动线程数量，用来决定数组大小
- {{Jref java.lang.ThreadGroup#activeGroupCount}}：估计活动线程组数量
- {{Jref java.lang.ThreadGroup#checkAccess}}：枚举前执行的权限检查
- [`ThreadGroup`](../index.md)：这个类型的全部成员
