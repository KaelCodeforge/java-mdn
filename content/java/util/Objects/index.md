---
title: Objects
compat: java.util.Objects
---

# Objects

**`Objects`** 是对象操作的静态工具箱，专治 `null`：比较、算哈希、判空、取字符串，这些动作以前每个都要先写一句 `if (x != null)`，现在一行就够。

## 描述

官方说明：本类由一组用于操作对象的 `static` 工具方法组成。这些工具包括计算对象的哈希码、返回对象的字符串表示以及比较两个对象时使用的 **null 安全**（null-safe）或 **容忍 null**（null-tolerant）的方法。

`Object` 上的 `equals`、`hashCode`、`toString` 都是**实例方法**，调用前必须先有对象——而这恰恰是 `null` 做不到的事。`Objects` 把它们改写成静态方法、把两端都当参数传进来，于是"任意一边是 `null`"从崩溃变成了可定义的合法输入。

```java
public final class Objects
```

它是 `final` 且构造器私有，全是静态方法，不能 `new`。九个成员正好对应三类场景：

| 场景 | 成员 | 一句话 |
|---|---|---|
| 判断两个对象是否相等 | {{Jref java.util.Objects#equals}} | 两端都可能为 `null` 的 `equals` |
| | {{Jref java.util.Objects#deepEquals}} | 参数是数组时逐层比内容 |
| | {{Jref java.util.Objects#compare}} | 用比较器比大小，顺带容忍 `null` |
| 算哈希 | {{Jref java.util.Objects#hashCode}} | `null` 得 `0`，其余转发给对象自己 |
| | {{Jref java.util.Objects#hash}} | 多个字段合成一个哈希，写 `hashCode` 专用 |
| 判空与防空 | {{Jref java.util.Objects#isNull}} | 是 `null` 吗 |
| | {{Jref java.util.Objects#nonNull}} | 不是 `null` 吗 |
| | {{Jref java.util.Objects#requireNonNull}} | 是 `null` 就抛异常，否则原样返回 |
| 转字符串 | {{Jref java.util.Objects#toString}} | `null` 时给你一个默认字符串 |

`Objects.equals(a, b)` 和 `a.equals(b)` 的差别值得单独记一笔：

| 写法 | `a` 为 `null` 时 | 等价于 |
|---|---|---|
| `a.equals(b)` | `NullPointerException` | —— |
| `a != null && a.equals(b)` | `false` | `Objects.equals(a, b)` |
| `Objects.equals(a, b)` | `false` | 上一条，但只写一次 |

`requireNonNull` 是写公开 API 时最该用的一个：参数校验放在方法第一行，错误在**进来的时候**就暴露，而不是等到十层调用之后变成一句莫名其妙的 `NullPointerException`。它还返回原对象，所以能写成 `this.name = Objects.requireNonNull(name)`。

一个容易误会的点：{{Jref java.util.Objects#toString}} 对**数组**没用。数组不重写 `toString()`，`Objects.toString(new int[]{1, 2})` 拿到的还是 `[I@…` 这种地址串，数组要用 `Arrays.toString`。

{{Members java.util.Objects}}

## 版本兼容性

下表逐行列出全部 12 个重载的兼容情况：

{{Compat java.util.Objects}}

{{MemberCompat java.util.Objects}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [Arrays](../Arrays/index.md) —— 数组的内容比较、内容哈希与打印，`Objects` 的 `deepEquals` 背后就是它
- [`java.lang.Object`](../../lang/Object/index.md) —— `equals` / `hashCode` / `toString` 的原始约定
