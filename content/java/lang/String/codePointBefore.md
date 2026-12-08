---
title: String.codePointBefore()
compat: java.lang.String#codePointBefore
---

# String.codePointBefore()

`String` 的 **`codePointBefore(int)`** 方法返回指定下标**之前**那个字符的 Unicode 码点。下标指向字符的"后面"，所以最小合法值是 `1` 而不是 `0`。

## 语法

```java
public int codePointBefore(int index)
```

### 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>代码单元下标，合法范围 <code>1</code> 到 <code>length()</code>。它表示"光标位置"，返回的是光标左边那个字符。传 <code>0</code> 或大于 <code>length()</code> 抛 <code>StringIndexOutOfBoundsException</code>。</dd>
</dl>

### 返回值

`index - 1` 处字符的码点。若 `index - 1` 是低代理、`index - 2` 是高代理，返回合并后的完整码点；否则返回该 `char` 的数值。

## 描述

`codePointBefore` 是 {{Jref java.lang.String#codePointAt}} 的反向版本：`codePointAt` 从下标往后看，`codePointBefore` 从下标往前看。区别不只是方向，**合法范围也不同**：

| 方法 | 合法下标 | 边界含义 |
|---|---|---|
| `codePointAt(i)` | `0 .. length() - 1` | 下标指向字符本身 |
| `codePointBefore(i)` | `1 .. length()` | 下标指向字符之后 |

所以 `s.codePointBefore(s.length())` 是取最后一个字符，这种方式很常用；而 `s.codePointBefore(0)` 一定抛异常，因为 `0` 之前没有字符。

代理对的判定是"回头看"：如果 `index - 1` 是低代理并且 `index - 2` 是高代理，两个代码单元合成一个码点返回；否则只返回 `index - 1` 那一个 `char`。于是 `"a😀"` 上 `codePointBefore(3)` 得到完整的 U+1F600，而 `codePointBefore(2)` 只得到高代理 `0xD83D`——半截不是合法码点。

逆序遍历整个字符串就是 `for (int i = s.length(); i > 0; i -= Character.charCount(s.codePointBefore(i)))`。

顺带提醒：`String` 没有 `codePointBefore` 对应的"从末尾数第 n 个"方法，要拿某个码点下标用 {{Jref java.lang.String#offsetByCodePoints}}。

## 示例

### 取下标之前的字符

<!-- doctest java/lang/String/CharAccess.java#cp-before-basic -->
```java
String word = "abc";
System.out.println("word.codePointBefore(1) -> " + word.codePointBefore(1) + "（下标 1 之前是 'a'）");
// => word.codePointBefore(1) -> 97（下标 1 之前是 'a'）
System.out.println("word.codePointBefore(3) -> " + word.codePointBefore(3) + "（下标 3 之前是 'c'）");
// => word.codePointBefore(3) -> 99（下标 3 之前是 'c'）
try {
    word.codePointBefore(0);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("codePointBefore(0)      -> " + ex.getClass().getName());
// => codePointBefore(0)      -> java.lang.StringIndexOutOfBoundsException
}
```
<!-- /doctest -->

### 代理对：从右往左看也能合并

<!-- doctest java/lang/String/CharAccess.java#cp-before-surrogate -->
```java
String pair = "a\uD83D\uDE00";
int before3 = pair.codePointBefore(3);
int before2 = pair.codePointBefore(2);
System.out.println("pair = " + pair + "，length() -> " + pair.length());
// => pair = a😀，length() -> 3
System.out.println("codePointBefore(3) -> " + before3 + " (U+" + Integer.toHexString(before3).toUpperCase() + ")，完整 emoji");
// => codePointBefore(3) -> 128512 (U+1F600)，完整 emoji
System.out.println("codePointBefore(2) -> " + before2 + " (U+" + Integer.toHexString(before2).toUpperCase() + ")，只有高代理");
// => codePointBefore(2) -> 55357 (U+D83D)，只有高代理
System.out.println("codePointBefore(1) -> " + pair.codePointBefore(1) + "（'a'）");
// => codePointBefore(1) -> 97（'a'）
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#codePointBefore}}

## 参见

- {{Jref java.lang.String#codePointAt}} —— 正向取码点，合法范围是 `0 .. length() - 1`
- {{Jref java.lang.String#codePointCount}} —— 一段文本里有几个码点
- {{Jref java.lang.String#offsetByCodePoints}} —— 按码点偏移换算下标
- {{Jref java.lang.String#charAt}} —— 按代码单元取，`charAt(length() - 1)` 是最后一个代码单元
