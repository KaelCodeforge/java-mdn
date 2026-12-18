---
title: toString()
compat: java.util.Objects#toString
---

# toString()

```java
public static String toString(Object object)
public static String toString(Object object, String nullDefault)
```

## 描述

`Objects` 的 **`toString`** 是 `null` 安全的 `toString()`：`null` 时返回 `"null"` 或你指定的默认字符串，不会抛 `NullPointerException`。

- `toString(Object object)`：`null` 时返回字符串 `"null"`。
- `toString(Object object, String nullDefault)`：`null` 时返回指定的 `nullDefault`。

日志里到处都在拼对象描述，`"user=" + user.getName()` 这种写法一遇到 `null` 就是 `null` 字符串，遇到"没重写 `toString` 的对象"就是 `ClassName@1b6d3586`。这个方法把第一类问题解决掉。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要转成字符串的对象，可以为 <code>null</code>。</dd>
<dt><code>nullDefault</code></dt>
<dd><code>object</code> 为 <code>null</code> 时返回的替代文本，比如 <code>「(未知)」</code>、<code>"-"</code>、<code>""</code>。</dd>
</dl>

## 返回值

| 情况 | `toString(object)` | `toString(object, nullDefault)` |
|---|---|---|
| `object` 为 `null` | `"null"`（四字符字符串） | `nullDefault` |
| `object` 非 `null` | `object.toString()` | `object.toString()` |

注意第一个重载对 `null` 返回的是**字符串 `"null"`**，不是 `null` 引用——所以接住它的变量永远不为 `null`，可以放心 `.length()`。

## 示例

**给个默认值**

<!-- doctest java/util/Objects/Utility.java#to-string -->
```java
System.out.println("非 null 调 toString: " + Objects.toString(new Point(1, 2)));
// => 非 null 调 toString: Point(1, 2)
System.out.println("null 给 \"(空)\": " + Objects.toString(null, "(空)"));
// => null 给 "(空)": (空)
```
<!-- /doctest -->

非 `null` 时走的还是对象自己的 `toString()`（这里的 `Point` 重写过，输出 `Point(1, 2)`）；`null` 时给你指定的 `(空)`。

**两个重载的差别**

<!-- doctest java/util/Objects/Utility.java#to-string-default -->
```java
System.out.println("不给默认值: " + Objects.toString(null));
// => 不给默认值: null
System.out.println("本身是字符串 \"null\": " + Objects.toString("null", "(空)"));
// => 本身是字符串 "null": null
```
<!-- /doctest -->

不给默认值时 `null` 得到字符串 `"null"`；而 `Objects.toString("null", "(空)")` 返回 `null`——因为这里的参数是**内容为 "null" 的字符串**，它本身不是 `null`，所以不触发默认值。

**对数组没用**

<!-- doctest java/util/Objects/Utility.java#array-tostring -->
```java
System.out.println("toString 拿到的是 [I@… 这种地址串: " + Objects.toString(a1).startsWith("[I@"));
// => toString 拿到的是 [I@… 这种地址串: true
System.out.println("数组要用 Arrays.toString: " + Arrays.toString(a1));
// => 数组要用 Arrays.toString: [1, 2]
```
<!-- /doctest -->

数组不重写 `toString()`，`Objects.toString(new int[]{1, 2})` 拿到的仍是 `[I@…` 地址串。数组要用 {{Jref java.util.Arrays#toString}} 或 {{Jref java.util.Arrays#deepToString}}。

## 版本兼容性

{{Compat java.util.Objects#toString-Object, java.util.Objects#toString-Object-String}}

## 参见

- {{Jref java.util.Objects#requireNonNull}} —— 另一种思路：干脆不允许 `null` 进来
- {{Jref java.util.Objects#hash}} —— 写 `toString` 之外，`hashCode` 也常和它一起重写
- {{Jref java.util.Arrays#toString}} —— 数组要的是这个
