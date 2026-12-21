---
title: toLowerCase()
compat: java.lang.String#toLowerCase
---

# toLowerCase()

```java
public String toLowerCase()
public String toLowerCase(Locale locale)
```

## 描述

`String` 的 **`toLowerCase()`** 方法按 locale 规则把字符映射成小写，返回新字符串。两个重载只差规则从哪儿来：无参版用默认 locale，另一个用你传进来的 `Locale`。

**两个重载只差 locale 的来源**

| 重载 | 规则来源 | 结果稳定吗 |
|---|---|---|
| `toLowerCase()` | `Locale.getDefault()`，JVM 全局设置 | 不稳定：跟着机器和用户偏好走 |
| `toLowerCase(Locale)` | 参数 | 稳定：参数固定结果就固定 |

两者都不改原字符串（`String` 不可变）；`locale` 传 `null` 抛 `NullPointerException`。

**无参版是环境依赖的坑**

`Locale.getDefault()` 来自操作系统的区域设置，也可被启动参数 `-Duser.language` / `-Duser.country` 覆盖。开发机、CI、容器里的 `root` 账户（常见 `POSIX` locale）可能各不相同，同一行代码两边跑出的字符串就可能不一样。

判断标准只有一个：这份小写结果是给机器看还是给人看。

- **机器消费**——协议字段、HTTP header 名、`Map` 键、URL 路径、文件名、缓存 key——一律写 `s.toLowerCase(Locale.ROOT)`，它是语言中立规则，任何机器上结果一致。
- **给人看的展示文本**可以用无参版，用户自己的 locale 正是他期望的。

**长度不保证不变**

大小写映射不是一一对应的，输出可能比输入长：

- `İ`（U+0130，带点大写 I）在 `Locale.ROOT` 下变成 `i`（U+0069）加结合上加点（U+0307）：1 个 `char` 变 2 个，`length()` 从 1 变 2。土耳其语 locale 下只变成一个 `i`。
- 希腊语 `Σ`（capital sigma）有两个小写形：词中是 `σ`（U+03C3），词尾是 `ς`（U+03C2）。长度不变，但**结果取决于字符在词里的位置**，所以映射也不是「逐字符查表」那么简单。

按 `charAt` 遍历、按 `length()` 预分配数组、定长字段存库的代码，都别假设转换前后长度相同。

**不是 case folding**

大小写转换不等于「忽略大小写比较」：真正意义上的 case folding（`ß` ↔ `ss` 双向等价）这里没有实现，映射也不保证可逆。要判断两个字符串忽略大小写是否相等，用 {{Jref java.lang.String#equalsIgnoreCase}} / {{Jref java.lang.String#compareToIgnoreCase}}，别拿 `s.toLowerCase().equals(t.toLowerCase())` 代替——映射规则不同，结论就可能不同。

**无变化时返回原对象（实现细节）**

实测 `"abc".toLowerCase() == "abc"` 为 `true`，本页示例也基于这个观察；但 Javadoc 没有承诺这一点，别用 `==` 判断有没有变化，要判断就写 `s.equals(s.toLowerCase(Locale.ROOT))`。

### 默认 locale：String.toLowerCase()

<span id="toLowerCase"></span>

```java
public String toLowerCase()
```

等价于 `toLowerCase(Locale.getDefault())`。风险就是上一条：同一行代码在不同环境算出不同字符串。

两个实测过的例子：

- 默认 locale 为 `tr` 时，`"I".toLowerCase()` 是 `ı`（U+0131，无点 i），`"ID"` 变成 `"ıd"`，拿去当键名就和 `"id"` 对不上。
- 希腊语 `"ΣΣ".toLowerCase()` 在 `Locale.ROOT` 下也得到 `σς`——词尾形 `ς` 属于希腊语正字法，不是土耳其语那样的 locale 特例。

### 显式 Locale：String.toLowerCase(Locale)

<span id="toLowerCase-Locale"></span>

```java
public String toLowerCase(Locale locale)
```

locale 决定用哪套规则，怎么选：

| 传什么 | 什么时候用 |
|---|---|
| `Locale.ROOT` | **默认答案**。语言中立，任何机器结果一致；机器消费场景一律用它 |
| `Locale.US` | 数据明确属于美式英语时。对 ASCII 字母结果与 `ROOT` 相同，把它当「更具体的 ROOT」没有额外好处 |
| `Locale.forLanguageTag("tr-TR")` | 语言/地区来自配置、`Accept-Language`、BCP 47 标签时，它直接接受 `tr-TR` 这种写法 |
| `new Locale("tr", "TR")` | 老写法，与上一行等价；新代码用 `forLanguageTag` 更省事 |

土耳其语、立陶宛语的规则由**语言部分**触发（`tr`、`az`、`lt`），`Locale.US` 不会触发它们——`"I".toLowerCase(Locale.US)` 仍是 `i`。

## 参数

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>仅 <code>toLowerCase(Locale)</code> 有：决定用哪套小写映射规则，如 <code>Locale.ROOT</code>（语言中立）、<code>Locale.US</code>；不能为 <code>null</code>，否则抛 <code>NullPointerException</code>。无参重载没有参数，等价于传 <code>Locale.getDefault()</code>。</dd>
</dl>

## 返回值

小写后的字符串；**没有字符需要改时返回原对象本身**（`==` 为 `true`）。个别字符映射后长度会变（`İ` → 两个 `char`）。

## 示例

**基本转换与无变化返回原对象**

<!-- doctest java/lang/String/CaseWhitespace.java#lower-basic -->
```java
System.out.println("\"Hello World\".toLowerCase() -> " + "Hello World".toLowerCase());
// => "Hello World".toLowerCase() -> hello world
System.out.println("无变化时返回原对象 -> " + ("abc123".toLowerCase() == "abc123"));
// => 无变化时返回原对象 -> true
```
<!-- /doctest -->

**默认 locale 为土耳其语**

<!-- doctest java/lang/String/CaseWhitespace.java#lower-turkish -->
```java
java.util.Locale tr = new java.util.Locale("tr", "TR");
System.out.println("\"I\".toLowerCase()          -> " + "I".toLowerCase());
// => "I".toLowerCase()          -> i
System.out.println("\"I\".toLowerCase(Locale.ROOT) -> " + "I".toLowerCase(java.util.Locale.ROOT));
// => "I".toLowerCase(Locale.ROOT) -> i
java.util.Locale old = java.util.Locale.getDefault();
java.util.Locale.setDefault(tr);
System.out.println("默认 Locale 为 tr 时 \"I\".toLowerCase() -> " + "I".toLowerCase()
        + "（\\u0131，无点 ı）");
// => 默认 Locale 为 tr 时 "I".toLowerCase() -> ı（\u0131，无点 ı）
System.out.println("此时 \"I\".toLowerCase(Locale.ROOT) -> " + "I".toLowerCase(java.util.Locale.ROOT));
// => 此时 "I".toLowerCase(Locale.ROOT) -> i
java.util.Locale.setDefault(old);
```
<!-- /doctest -->

**希腊语词尾 sigma**

<!-- doctest java/lang/String/CaseWhitespace.java#lower-greek -->
```java
String sigmas = "\u03A3\u03A3";
String lower = sigmas.toLowerCase();
System.out.println("\"ΣΣ\".toLowerCase() -> 第一个 \\u" + Integer.toHexString(lower.charAt(0))
        + "（σ），第二个 \\u" + Integer.toHexString(lower.charAt(1)) + "（ς，词尾形）");
// => "ΣΣ".toLowerCase() -> 第一个 \u3c3（σ），第二个 \u3c2（ς，词尾形）
String word = "\u039F\u03A3 \u0391\u03A3"; // ΟΣ ΑΣ
System.out.println("\"ΟΣ ΑΣ\".toLowerCase() -> " + word.toLowerCase());
// => "ΟΣ ΑΣ".toLowerCase() -> ος ας

// ---------- toLowerCase(Locale) ----------
```
<!-- /doctest -->

**显式 Locale：ROOT 与 tr**

<!-- doctest java/lang/String/CaseWhitespace.java#lower-locale-root -->
```java
String key = "ID";
System.out.println("\"ID\".toLowerCase(tr)    -> [" + key.toLowerCase(tr) + "] 不等于 \"id\"："
        + !key.toLowerCase(tr).equals("id"));
// => "ID".toLowerCase(tr)    -> [ıd] 不等于 "id"：true
System.out.println("\"ID\".toLowerCase(Locale.ROOT) -> [" + key.toLowerCase(java.util.Locale.ROOT) + "]");
// => "ID".toLowerCase(Locale.ROOT) -> [id]
```
<!-- /doctest -->

**Locale 的选择与 null**

<!-- doctest java/lang/String/CaseWhitespace.java#lower-locale-choice -->
```java
java.util.Locale trTag = java.util.Locale.forLanguageTag("tr-TR");
String boxedI = "I";
System.out.println("\"I\".toLowerCase(ROOT)  -> " + boxedI.toLowerCase(java.util.Locale.ROOT));
// => "I".toLowerCase(ROOT)  -> i
System.out.println("\"I\".toLowerCase(US)    -> " + boxedI.toLowerCase(java.util.Locale.US));
// => "I".toLowerCase(US)    -> i
System.out.println("\"I\".toLowerCase(tr-TR) -> U+"
        + Integer.toHexString(boxedI.toLowerCase(trTag).charAt(0)) + "（不是 i）");
// => "I".toLowerCase(tr-TR) -> U+131（不是 i）
try {
    boxedI.toLowerCase((java.util.Locale) null);
} catch (NullPointerException e) {
    System.out.println("locale 传 null -> " + e.getClass().getSimpleName());
// => locale 传 null -> NullPointerException
}
```
<!-- /doctest -->

**İ 的长度变化**

<!-- doctest java/lang/String/CaseWhitespace.java#lower-locale-tr-dotted-i -->
```java
String capDottedI = "\u0130"; // İ
String rootLower = capDottedI.toLowerCase(java.util.Locale.ROOT);
String trLower = capDottedI.toLowerCase(java.util.Locale.forLanguageTag("tr-TR"));
System.out.println("'İ'.toLowerCase(ROOT)  -> 长度 " + rootLower.length() + "，码点 U+"
        + Integer.toHexString(rootLower.charAt(0)) + " U+" + Integer.toHexString(rootLower.charAt(1)));
// => 'İ'.toLowerCase(ROOT)  -> 长度 2，码点 U+69 U+307
System.out.println("'İ'.toLowerCase(tr-TR) -> 长度 " + trLower.length() + "，码点 U+"
        + Integer.toHexString(trLower.charAt(0)));
// => 'İ'.toLowerCase(tr-TR) -> 长度 1，码点 U+69

// ---------- toUpperCase ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#toLowerCase, java.lang.String#toLowerCase-Locale}}

## 参见

- {{Jref java.lang.String#toUpperCase}} —— 对称的大写转换，`ß` 变 `SS` 同样会变长
- {{Jref java.lang.String#equalsIgnoreCase}} —— 逐字符的大小写不敏感比较，不做多对一映射
- {{Jref java.lang.String#compareToIgnoreCase}} —— 忽略大小写排序
