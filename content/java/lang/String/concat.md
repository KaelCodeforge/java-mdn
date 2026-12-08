---
title: String.concat()
compat: java.lang.String#concat
---

# String.concat()

`String` 的 **`concat(String str)`** 方法把参数字符串接到本字符串末尾，返回结果。原字符串不变，返回值是拼接后的新串（少数情况返回原对象，见下）。

## 语法

```java
public String concat(String str)
```

### 参数

<dl class="api-list">
<dt><code>str</code></dt>
<dd>要接到末尾的字符串。不能为 <code>null</code>，传 <code>null</code> 抛 <code>NullPointerException</code>；类型必须是 <code>String</code>，<code>StringBuilder</code> 之类得先 <code>toString()</code>。</dd>
</dl>

### 返回值

`this + str` 的内容。参数是空串时**返回原对象本身**（`s.concat("") == s` 为 `true`），不新建对象；否则一定是一个新对象。

## 描述

`concat` 只做一件事：把两段字符拼起来。新串长度是 `length() + str.length()`，内部新开一个字符数组装两份内容。

和 `+` 的关系值得单独记，因为两者的**引用关系**不同：

| 表达式 | 结果内容 | 与新对象的关系 |
|---|---|---|
| `s.concat(t)` | `st` | 每次调用产生新对象（除非 `t` 为空串） |
| `s + t` | `st` | 编译成 `StringBuilder` 拼接，也是新对象 |
| `s + t` 且两者都是编译期常量 | `st` | 常量折叠，直接取字符串池里的对象 |

所以 `s.concat(t) == s + t` 是 `false`——内容一样，对象不同。要比内容永远用 `equals`。想理解 `==` 的结果，看的是「有没有走字符串池」，不是「内容是否相同」。

几个实用结论：

- **`null` 的处理不一样**。`s.concat(null)` 抛 `NullPointerException`，而 `s + null` 得到 `"snull"`（`+` 会把 `null` 转成字符串 `"null"`）。参数可能为空时，`+` 更省事。
- **循环里不要用**。每次调用都要分配「当前长度 + 新长度」的数组并复制，n 次拼接累计是 O(n²) 的复制量。拼多段用 `StringBuilder`，或者一次性的 {{Jref java.lang.String#join-CharSequence-CharSequence}}。
- **只接受 `String`**。想要"拼任意对象"的效果，先 `String.valueOf(obj)`，注意 `null` 会变成 `"null"`。

## 示例

### 拼接与引用关系

<!-- doctest java/lang/String/SliceReplace.java#concat-basic -->
```java
String a = "ab";
String b = "cd";
System.out.println("a.concat(b) -> " + a.concat(b));
// => a.concat(b) -> abcd
System.out.println("a.concat(b) == (a + b) -> " + (a.concat(b) == (a + b)));
// => a.concat(b) == (a + b) -> false
System.out.println("a.concat(b).equals(a + b) -> " + a.concat(b).equals(a + b));
// => a.concat(b).equals(a + b) -> true
System.out.println("a.concat(\"\") == a -> " + (a.concat("") == a));
// => a.concat("") == a -> true
System.out.println("a -> " + a + "（原字符串不变）");
// => a -> ab（原字符串不变）
```
<!-- /doctest -->

### 参数为 null

<!-- doctest java/lang/String/SliceReplace.java#concat-null -->
```java
String p = "ab";
try {
    p.concat(null);
} catch (NullPointerException e) {
    System.out.println("p.concat(null) -> NullPointerException");
// => p.concat(null) -> NullPointerException
}
System.out.println("p + null -> " + (p + null));
// => p + null -> abnull
System.out.println("p.concat(new StringBuilder(\"cd\").toString()) -> " + p.concat(new StringBuilder("cd").toString()));
// => p.concat(new StringBuilder("cd").toString()) -> abcd
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#concat}}

## 参见

- {{Jref java.lang.String#join-CharSequence-CharSequence}} —— 用分隔符拼多个元素
- {{Jref java.lang.String#equals}} —— 比较内容，而不是 `==`
- {{Jref java.lang.String#substring-int}} —— 反方向：从串里切一段
