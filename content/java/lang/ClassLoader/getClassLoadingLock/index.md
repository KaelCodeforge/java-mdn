---
title: getClassLoadingLock()
compat: java.lang.ClassLoader#getClassLoadingLock
---

# getClassLoadingLock()

```java
protected Object getClassLoadingLock(String className)
```

## 描述

`ClassLoader` 的 **`getClassLoadingLock`** 返回类加载操作所用的锁对象，供 `loadClass` 在加载过程中同步使用。

为了向后兼容，默认实现的行为是：

- 如果这个类加载器**已注册为并行可加载**（parallel capable，`registerAsParallelCapable` 注册成功），返回一个与指定类名绑定的专用对象：同一个类名每次拿到同一个锁，不同类名拿到不同锁；
- 否则返回**这个类加载器对象自身**（即 `this`），也就是整个加载器共用一把锁。

并行可加载的加载器可以在不同类名上并行加载；没有注册的加载器因为一直持有加载器锁，加载过程重叠时可能死锁。

## 参数

<dl class="api-list">
<dt><code>className</code></dt>
<dd>即将加载的类名。</dd>
</dl>

## 返回值

返回类加载操作用的锁对象：未注册并行能力时是当前 `ClassLoader` 实例本身；已注册且传入非 `null` 类名时是按类名区分的专用锁对象。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 已注册为并行可加载且 `className` 为 `null` | `NullPointerException` |

## 示例

**普通加载器与并行可加载加载器的锁**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#getClassLoadingLock-basic -->
```java
DemoLoader plain = new DemoLoader(null);
Object plainLock = plain.getClassLoadingLockPublic("demo.Foo");
System.out.println("未注册并行能力时锁就是加载器本身：" + (plainLock == plain));
// => 未注册并行能力时锁就是加载器本身：true
ParallelLoader parallel = new ParallelLoader();
Object lockA1 = parallel.lockOf("demo.Foo");
Object lockA2 = parallel.lockOf("demo.Foo");
Object lockB = parallel.lockOf("demo.Bar");
System.out.println("并行加载器按类名分配锁：同类名相同 " + (lockA1 == lockA2)
        + "，不同类名不同 " + (lockA1 != lockB) + "，不是加载器本身 " + (lockA1 != parallel));
// => 并行加载器按类名分配锁：同类名相同 true，不同类名不同 true，不是加载器本身 true
try {
    parallel.lockOf(null);
} catch (NullPointerException e) {
    System.out.println("并行加载器传 null 抛：" + e.getClass().getSimpleName());
// => 并行加载器传 null 抛：NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#getClassLoadingLock}}

## 参见

- {{Jref java.lang.ClassLoader#loadClass}} —— 默认实现会同步在本方法返回的锁上
- {{Jref java.lang.ClassLoader#registerAsParallelCapable}} —— 注册并行可加载能力
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
