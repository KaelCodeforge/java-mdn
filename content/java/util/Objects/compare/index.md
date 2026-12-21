---
title: compare()
compat: java.util.Objects#compare
---

# compare()

```java
public static int compare(T value, T other, java.util.Comparator<? super T> comparator)
```

## 描述

`Objects` 的 **`compare`** 用给定比较器比较两个对象，一个方法搞定「比较器复用 + `null` 检查」。

它就是 `comparator.compare(value, other)` 的包装，唯一多做的事是：**两个参数是同一个引用时直接返回 0**，连比较器都不调。这也是它叫「空指针安全」的地方——`null` 和 `null` 相比得 `0`，不会崩；但一边有值一边是 `null` 时，崩不崩取决于你给的比较器。

**返回 `0` 不代表 `equals` 为 `true`**——比较器可以只比某个字段，两个不同对象完全可能比较结果为 0。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个对象。</dd>
<dt><code>other</code></dt>
<dd>第二个对象。</dd>
<dt><code>comparator</code></dt>
<dd>比较器。它<strong>决定 value 和 other 谁在前</strong>，也决定 <code>null</code> 该怎么排（比如 <code>Comparator.nullsFirst(...)</code>）。</dd>
</dl>

## 返回值

返回比较器给出的 `int`：

| 返回值 | 含义 |
|---|---|
| 负数 | `value` 排在 `other` 前面 |
| `0` | 二者相等（按比较器的标准） |
| 正数 | `value` 排在 `other` 后面 |

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 只有一个参数为 `null` | `NullPointerException`（比较器接受不了 `null` 时） |
| `comparator` 为 `null` | `NullPointerException` |

两个参数**是同一个引用**（包括都为 `null`）时它直接返回 `0`，连比较器都不调。想支持 `null` 元素，就得用能处理 `null` 的比较器，比如 `Comparator.nullsFirst(Comparator.naturalOrder())`。

## 示例

**按长度比**

<!-- doctest java/util/Objects/Utility.java#compare -->
```java
Comparator<String> byLength = Comparator.comparingInt(String::length);
System.out.println("短的在前: " + Objects.compare("aa", "b", byLength));
// => 短的在前: 1
System.out.println("反过来: " + Objects.compare("b", "aa", byLength));
// => 反过来: -1
System.out.println("一样: " + Objects.compare("a", "b", byLength));
// => 一样: 0
try {
    Objects.compare("a", null, byLength);
} catch (NullPointerException e) {
    System.out.println("任一参数为 null 就抛: " + e.getClass().getSimpleName());
// => 任一参数为 null 就抛: NullPointerException
}
```
<!-- /doctest -->

`"aa"` 有 2 个字符、`"b"` 只有 1 个，所以第一个调用给 `1`（`aa` 排在后面），参数反过来给 `-1`，长度相同给 `0`。最后一个调用传了 `null`，直接抛 `NullPointerException`；`Objects.compare` 不会替你跳过 `null`。

**在 lambda 里复用比较器**

```java
Comparator<String> byLength = Comparator.comparingInt(String::length);
list.sort((x, y) -> Objects.compare(x, y, byLength));
```

## 版本兼容性

{{Compat java.util.Objects#compare}}

## 参见

- {{Jref java.util.Objects#requireNonNull}} —— 想在更早的地方就拦住 `null`
- {{Jref java.util.ArrayList#sort}} —— 比较器最常见的用处
- {{Jref java.util.Arrays#sort}} —— 数组版的同一件事
