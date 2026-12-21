---
title: toUpperCase()
compat: java.lang.String#toUpperCase
---

# toUpperCase()

```java
public String toUpperCase()
public String toUpperCase(Locale locale)
```

## 描述

`String` 的 **`toUpperCase()`** 方法按 locale 规则把字符映射成大写，返回新字符串。两个重载只差规则从哪儿来：无参版用默认 locale，另一个用你传进来的 `Locale`。

**两个重载只差 locale 的来源**

| 重载 | 规则来源 | 结果稳定吗 |
|---|---|---|
| `toUpperCase()` | `Locale.getDefault()`，JVM 全局设置 | 不稳定：跟着机器和用户偏好走 |
| `toUpperCase(Locale)` | 参数 | 稳定：参数固定结果就固定 |

两者都不改原字符串（`String` 不可变）；`locale` 传 `null` 抛 `NullPointerException`。

**无参版是环境依赖的坑**

`Locale.getDefault()` 来自操作系统的区域设置，也可被启动参数 `-Duser.language` / `-Duser.country` 覆盖。开发机、CI、容器里的 `root` 账户（常见 `POSIX` locale）可能各不相同，同一行代码两边跑出的结果就可能不一样。

判断标准只有一个：这份大写结果是给机器看还是给人看。

- **机器消费**——协议字段、HTTP header 名、`Map` 键、URL 路径、文件名、缓存 key——一律写 `s.toUpperCase(Locale.ROOT)`，它是语言中立规则，任何机器上结果一致。
- **给人看的展示文本**可以用无参版（标题、提示语），用户自己的 locale 正是他期望的。

**长度可能变长**

大写映射不是一一对应的，`ß` 这类字符会变成两个：

- `ß`（U+00DF，德语 sharp s）大写是 `SS`，`"Straße".toUpperCase(Locale.ROOT)` 是 `"STRASSE"`，`length()` 从 6 变 7。这条规则在 `Locale.ROOT`、`tr`、无参版下都一样，属于 Unicode 标准映射而不是 locale 特例。
- `ﬀ`（U+FB00，ff 连字）也变成 `FF`。
- 希腊语 `ς`（词尾 sigma）大写是 `Σ`，长度不变。

`Character.toUpperCase(char)` 只做一对一映射，`Character.toUpperCase('ß')` 原样返回 `'ß'`。需要完整映射就必须走 `String`。

**不是 case folding**

大小写转换不等于「忽略大小写比较」：真正意义上的 case folding（`ß` ↔ `ss` 双向等价）这里没有实现，映射也不保证可逆：`İ` 转小写是 `i` 加结合上加点，再转大写得到 `I` 加结合上加点，已经不是原来的单个 `İ`。要判断两个字符串忽略大小写是否相等，用 {{Jref java.lang.String#equalsIgnoreCase}} / {{Jref java.lang.String#compareToIgnoreCase}}，别拿 `s.toUpperCase().equals(t.toUpperCase())` 代替——映射规则不同，结论就可能不同。

**无变化时返回原对象（实现细节）**

实测 `"ABC".toUpperCase() == "ABC"` 为 `true`，本页示例也基于这个观察；但 Javadoc 没有承诺这一点，别用 `==` 判断有没有变化，要判断就写 `s.equals(s.toUpperCase(Locale.ROOT))`。

### 默认 locale：String.toUpperCase()

<span id="toUpperCase"></span>

```java
public String toUpperCase()
```

等价于 `toUpperCase(Locale.getDefault())`。风险就是上一条：同一行代码在不同环境算出不同字符串。

实测：默认 locale 为 `tr` 时，`"i".toUpperCase()` 是 `İ`（U+0130，带点大写 I），`"id"` 变成 `"İD"`，拿去当键名就和 `"ID"` 对不上；同一时刻 `toUpperCase(Locale.ROOT)` 仍给出 `"I"`。德语 `ß` 变 `SS` 则与 locale 无关，无参版一样会变长。

### 显式 Locale：String.toUpperCase(Locale)

<span id="toUpperCase-Locale"></span>

```java
public String toUpperCase(Locale locale)
```

locale 决定用哪套规则，怎么选：

| 传什么 | 什么时候用 |
|---|---|
| `Locale.ROOT` | **默认答案**。语言中立，任何机器结果一致；机器消费场景一律用它 |
| `Locale.US` | 数据明确属于美式英语时。对 ASCII 字母结果与 `ROOT` 相同，把它当「更具体的 ROOT」没有额外好处 |
| `Locale.forLanguageTag("tr-TR")` | 语言/地区来自配置、`Accept-Language`、BCP 47 标签时，它直接接受 `tr-TR` 这种写法 |
| `new Locale("tr", "TR")` | 老写法，与上一行等价；新代码用 `forLanguageTag` 更省事 |

土耳其语、立陶宛语的规则由**语言部分**触发（`tr`、`az`、`lt`），`Locale.US` 不会触发它们——`"i".toUpperCase(Locale.US)` 仍是 `I`。

## 参数

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>仅 <code>toUpperCase(Locale)</code> 有：决定用哪套大写映射规则，如 <code>Locale.ROOT</code>（语言中立）、<code>Locale.US</code>；不能为 <code>null</code>，否则抛 <code>NullPointerException</code>。无参重载没有参数，等价于传 <code>Locale.getDefault()</code>。</dd>
</dl>

## 返回值

大写后的字符串；**没有字符需要改时返回原对象本身**（`==` 为 `true`）。个别字符映射后长度会变（`ß` → `SS`）。

## 示例

**基本转换与无变化返回原对象**

<!-- doctest java/lang/String/CaseWhitespace.java#upper-basic -->
```java
System.out.println("\"Hello World\".toUpperCase() -> " + "Hello World".toUpperCase());
// => "Hello World".toUpperCase() -> HELLO WORLD
System.out.println("无变化时返回原对象 -> " + ("ABC123".toUpperCase() == "ABC123"));
// => 无变化时返回原对象 -> true
```
<!-- /doctest -->

**默认 locale 为土耳其语**

<!-- doctest java/lang/String/CaseWhitespace.java#upper-turkish -->
```java
java.util.Locale tr3 = new java.util.Locale("tr", "TR");
System.out.println("\"i\".toUpperCase()          -> " + "i".toUpperCase());
// => "i".toUpperCase()          -> I
System.out.println("\"i\".toUpperCase(Locale.ROOT) -> " + "i".toUpperCase(java.util.Locale.ROOT));
// => "i".toUpperCase(Locale.ROOT) -> I
System.out.println("\"i\".toUpperCase(tr)         -> " + "i".toUpperCase(tr3)
        + "（\\u0130，带点 İ）");
// => "i".toUpperCase(tr)         -> İ（\u0130，带点 İ）
java.util.Locale old3 = java.util.Locale.getDefault();
java.util.Locale.setDefault(tr3);
System.out.println("默认 Locale 为 tr 时 \"i\".toUpperCase() -> " + "i".toUpperCase()
        + "，toUpperCase(Locale.ROOT) -> " + "i".toUpperCase(java.util.Locale.ROOT));
// => 默认 Locale 为 tr 时 "i".toUpperCase() -> İ，toUpperCase(Locale.ROOT) -> I
java.util.Locale.setDefault(old3);

// ---------- toUpperCase(Locale) ----------
```
<!-- /doctest -->

**显式 Locale：ß 变 SS**

<!-- doctest java/lang/String/CaseWhitespace.java#upper-locale-ssharp -->
```java
String str = "Stra\u00DFe";
String up = str.toUpperCase(java.util.Locale.ROOT);
System.out.println("\"Straße\".toUpperCase(ROOT) -> [" + up + "] 长度 " + str.length()
        + " -> " + up.length() + "（ß 变 SS，变长）");
// => "Straße".toUpperCase(ROOT) -> [STRASSE] 长度 6 -> 7（ß 变 SS，变长）
```
<!-- /doctest -->

**Locale 的选择与 null**

<!-- doctest java/lang/String/CaseWhitespace.java#upper-locale-choice -->
```java
java.util.Locale trTagUpper = java.util.Locale.forLanguageTag("tr-TR");
String smallI = "i";
System.out.println("\"i\".toUpperCase(ROOT)  -> " + smallI.toUpperCase(java.util.Locale.ROOT));
// => "i".toUpperCase(ROOT)  -> I
System.out.println("\"i\".toUpperCase(US)    -> " + smallI.toUpperCase(java.util.Locale.US));
// => "i".toUpperCase(US)    -> I
System.out.println("\"i\".toUpperCase(tr-TR) -> U+"
        + Integer.toHexString(smallI.toUpperCase(trTagUpper).charAt(0)) + "（不是 I）");
// => "i".toUpperCase(tr-TR) -> U+130（不是 I）
try {
    smallI.toUpperCase((java.util.Locale) null);
} catch (NullPointerException e) {
    System.out.println("locale 传 null -> " + e.getClass().getSimpleName());
// => locale 传 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#toUpperCase, java.lang.String#toUpperCase-Locale}}

## 参见

- {{Jref java.lang.String#toLowerCase}} —— 对称的小写转换，`İ` 变 `i` 加结合上加点同样会变长
- {{Jref java.lang.String#equalsIgnoreCase}} —— 逐字符的大小写不敏感比较，不做多对一映射
- {{Jref java.lang.String#compareToIgnoreCase}} —— 忽略大小写排序
