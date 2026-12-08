---
title: String.repeat()
compat: java.lang.String#repeat
---

# String.repeat()

`String` 的 **`repeat(int)`** 方法把本字符串重复 `count` 次，拼成一个新字符串返回。

## 语法

```java
public String repeat(int count)
```

### 参数

<dl class="api-list">
<dt><code>count</code></dt>
<dd>重复次数，必须大于等于 <code>0</code>。传负数抛 <code>IllegalArgumentException</code>。</dd>
</dl>

### 返回值

重复 `count` 次的新字符串，长度是 `length() * count`。`count == 0` 返回 `""`；本字符串本来就是空串时，任何 `count` 都返回 `""`。

## 描述

Java 11 起才有这个方法，Java 8 里没有它；那时一般写 `String.join("", Collections.nCopies(n, s))` 或用 `StringBuilder` 循环追加，效果一样。

三个边界：

- **`count == 0` 返回 `""`**，不是返回原串。`"".repeat(5)` 也是 `""`，因为长度 0 乘任何数都是 0。
- **`count < 0` 抛 `IllegalArgumentException`**，消息形如 `count is negative: -1`。这是运行期检查，编译期看不出来。
- **长度溢出抛 `OutOfMemoryError`**：`length() * count` 超过 `Integer.MAX_VALUE`，或申请到的数组撑爆内存时抛。注意它是 `Error` 不是 `Exception`，`catch (Exception e)` 接不住。

字符串不可变，原字符串不受影响。实测 `count == 1` 时返回的就是原对象——这是实现细节，别把它写成依赖。

相邻方法对照：{{Jref java.lang.String#concat}} 只追加一次；{{Jref java.lang.String#join-CharSequence-CharSequence}} 是把多个元素用分隔符连起来；做定宽填充时 `" ".repeat(n)` 比手写循环清楚。

## 示例

### 基本用法、count=0、空串

<!-- doctest java/lang/String/NewTextApi.java#repeat-basic -->
```java
System.out.println("\"ab\".repeat(3) -> " + "ab".repeat(3));
// => "ab".repeat(3) -> ababab
System.out.println("\"ab\".repeat(0) -> [" + "ab".repeat(0) + "] 长度 " + "ab".repeat(0).length());
// => "ab".repeat(0) -> [] 长度 0
System.out.println("\"\".repeat(5)   -> [" + "".repeat(5) + "] 长度 " + "".repeat(5).length());
// => "".repeat(5)   -> [] 长度 0
System.out.println("\"ab\".repeat(1) -> " + "ab".repeat(1));
// => "ab".repeat(1) -> ab
System.out.println("repeat(2) 的 length -> " + "ab".repeat(2).length());
// => repeat(2) 的 length -> 4
```
<!-- /doctest -->

### 负数抛 IllegalArgumentException

<!-- doctest java/lang/String/NewTextApi.java#repeat-negative -->
```java
String boom;
try {
    boom = "ab".repeat(-1);
} catch (IllegalArgumentException e) {
    boom = e.getClass().getSimpleName() + ": " + e.getMessage();
}
System.out.println("repeat(-1) -> " + boom);
// => repeat(-1) -> IllegalArgumentException: count is negative: -1
System.out.println("只有 0 才是空串 -> [" + "ab".repeat(0) + "]");
// => 只有 0 才是空串 -> []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#repeat}}

## 参见

- {{Jref java.lang.String#concat}} —— 只拼一次
- {{Jref java.lang.String#join-CharSequence-CharSequence}} —— 多个元素用分隔符连接
- {{Jref java.lang.String#formatted}} —— 同为后期加入的便利方法
