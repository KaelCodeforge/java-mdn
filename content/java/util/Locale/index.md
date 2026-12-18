---
title: Locale
compat: java.util.Locale
---

# Locale

**`Locale`** 表示一个特定的地理、政治或文化区域，用来告诉格式化、排序等“区域敏感”操作该按哪里的习惯来处理数据。

## 描述

一次需要 `Locale` 才能完成的操作称为*区域敏感（locale-sensitive）*操作，它会用 `Locale` 为用户定制信息。例如显示一个数字就是区域敏感操作：数字应当按用户所在国家、地区或文化的习俗与惯例来格式化。

```java
public final class Locale implements Cloneable, java.io.Serializable
```

`Locale` 实现了 IETF BCP 47，它由 RFC 4647（语言标签匹配）与 RFC 5646（语言标识标签）组成，并支持 LDML（UTS#35，Unicode Locale Data Markup Language）中与 BCP 47 兼容的扩展，用于交换区域数据。

### 字段构成

一个 `Locale` 对象在逻辑上由下面几个字段组成：

| 字段 | 取值规则 | 例子 |
|---|---|---|
| **language** | ISO 639 的 alpha-2 或 alpha-3 语言代码，或最长 8 个字母的已注册语言子标签；大小写不敏感，`Locale` 总是规范化为小写。合法形式为 `[a-zA-Z]{2,8}` | `en`（英语）、`ja`（日语）、`kok`（孔卡尼语） |
| **script** | ISO 15924 的 alpha-4 文字代码；大小写不敏感，总是规范化为首字母大写、其余小写。合法形式为 `[a-zA-Z]{4}` | `Latn`（拉丁文）、`Cyrl`（西里尔文） |
| **country（region）** | ISO 3166 的 alpha-2 国家代码或 UN M.49 的三位数字地区代码；大小写不敏感，总是规范化为大写。合法形式为 `[a-zA-Z]{2}` 或 `[0-9]{3}` | `US`（美国）、`FR`（法国）、`029`（加勒比地区） |
| **variant** | 任意值，用来表示区域变体；有多个变体时按重要性从高到低用下划线 `_` 连接；**区分大小写**。合法形式为 `SUBTAG (('_'\|'-') SUBTAG)*`，其中 `SUBTAG` 是 `[0-9][0-9a-zA-Z]{3}` 或 `[0-9a-zA-Z]{5,8}` | `polyton`（多调希腊语）、`POSIX` |
| **extensions** | 从单个字符键到字符串值的映射，表示语言标识之外的扩展；大小写不敏感，键和值规范化为小写，且值不能为空。合法键是 `[0-9a-zA-Z]`；合法值形如 `SUBTAG ('-' SUBTAG)*`，键 `x` 的子标签长度是 1 到 8，其他键是 2 到 8 | 键 `u` / 值 `ca-japanese`（日本历法），键 `x` / 值 `java-1-7` |

关于 `language` 的值还要注意：如果某种语言同时有 alpha-2 和 alpha-3 代码，必须使用 alpha-2；合法语言代码的完整清单可查 IANA Language Subtag Registry。`Locale` 不排除 BCP 47 中的 extlang，因为现代三位字母语言代码已经取代了它。

关于 `variant` 的历史用法：BCP 47 里的变体子标签只用来表示语言或方言层面的变化，但 `Locale` 的 `variant` 字段历史上被用于各种变化，例如某些运行时环境里用来表示日历类型或数字书写系统。在 BCP 47 里，这类不标识语言的信息由扩展子标签或私有使用子标签表达。BCP 47 要求变体子标签是 5 到 8 个字母数字，或以单个数字开头后跟 3 个字母数字；`Locale` 的规则更宽松，分隔符 `_` 和 `-` 都接受。

**注意**：BCP 47 要求字段值在 IANA 注册，但 `Locale` 类本身**不做任何校验**。{{Jref java.util.Locale#Builder}} 也只检查单个字段是否满足语法要求（是否 well-formed），并不验证值是否真实存在。

### Unicode locale 扩展

UTS#35 定义了可选的属性和关键字，用来覆盖或细化与某个区域关联的默认行为。一个关键字由键和类型组成：例如 `nu-thai` 表示格式化数字时使用泰语本地数字（值 `thai`，键 `nu`）。

关键字会映射到 BCP 47 扩展键 `u`（{{Jref java.util.Locale#UNICODE_LOCALE_EXTENSION}}）下，上面的 `nu-thai` 就变成扩展 `u-nu-thai`。因此，当 `Locale` 含有 Unicode locale 属性和关键字时，`getExtension(UNICODE_LOCALE_EXTENSION)` 会返回形如 `nu-thai` 的字符串；也可以通过 {{Jref java.util.Locale#getUnicodeLocaleAttributes}}、{{Jref java.util.Locale#getUnicodeLocaleKeys}} 和 {{Jref java.util.Locale#getUnicodeLocaleType}} 直接访问属性与键／类型对。以字符串形式表示时，Unicode locale 扩展先按字母序列出属性，再按字母序列出键／类型序列（一个类型内部各子标签的顺序在定义该类型时固定）。

格式要求：合法的 locale 键是 `[0-9a-zA-Z]{2}`；合法的 locale 类型是 `""` 或 `[0-9a-zA-Z]{3,8} ('-' [0-9a-zA-Z]{3,8})*`；合法的 locale 属性是 `[0-9a-zA-Z]{3,8}`。Unicode locale 扩展只是为区域敏感服务指定可选行为，实际运行时环境的服务实现未必支持某个特定的属性或键／类型对。

### 创建 Locale

有几种方式创建 `Locale` 对象：

- **`Builder`**：使用 {{Jref java.util.Locale#Builder}} 可以构造符合 BCP 47 语法的 `Locale`，能指定语言、文字、地区、变体和扩展。
- **构造器**：`Locale` 提供三个构造器（`Locale(String language)`、`Locale(String language, String country)`、`Locale(String language, String country, String variant)`），可以指定语言、国家和变体，但**不能**指定 script 或 extensions。
- **工厂方法**：{{Jref java.util.Locale#forLanguageTag}} 根据一个格式良好的 BCP 47 语言标签创建 `Locale`。
- **常量**：`Locale` 为常用区域提供了一组常量，例如 `Locale.US`、`Locale.CHINA`、`Locale.FRANCE` 等。

### 区域匹配

当应用或系统面向多区域用户提供本地化资源时，需要从一组候选区域（或语言标签）中找出符合用户偏好的那些。语言匹配文档里“语言标签”和“区域”可以互换使用。

RFC 4647 定义了两种把用户偏好匹配到语言标签的机制：**过滤（filtering）**得到所有匹配的区域，**查找（lookup）**选出最佳匹配的区域。匹配不区分大小写。用户偏好称为*语言优先级列表（Language Priority List）*，由语言范围（language range）组成；语言范围分基本（basic）和扩展（extended）两种，详见 {{Jref java.util.Locale#LanguageRange}}。

**过滤**返回所有匹配的语言标签。RFC 4647 的定义是：每个语言范围代表可接受匹配中*最不具体*（子标签最少）的语言标签，匹配集中的每个语言标签的子标签数不少于语言范围，且语言范围里每个非通配子标签都必须出现在每个匹配的语言标签中。过滤分基本过滤和扩展过滤两种；传入的 Language Priority List 包含不同类型的语言范围时结果可能不同，用 `Locale.FilteringMode` 参数指定采用哪种过滤方式。

**查找**返回最佳匹配的语言标签。RFC 4647 的定义是：与过滤相反，每个语言范围代表可接受匹配中*最具体*的标签；按用户优先级找到的第一个匹配标签被视为最接近的匹配并返回。例如 Language Priority List 按优先级依次是 `zh-Hant-TW` 和 `en-US`，查找方法会按下面的顺序逐步尝试：

1. `zh-Hant-TW`
2. `zh-Hant`
3. `zh`
4. `en-US`
5. `en`

上面的列表中一旦有完全匹配的语言范围，就返回该语言标签。`*` 是特殊的语言范围，在查找时会被忽略。如果语言范围里包含 `*` 子标签导致多个语言标签匹配，则对语言标签集合的迭代器返回的第一个匹配标签被视为最佳匹配。

### 使用 Locale

创建 `Locale` 之后可以查询它自身的信息：用 {{Jref java.util.Locale#getCountry}} 取国家（或地区）代码，用 {{Jref java.util.Locale#getLanguage}} 取语言代码；用 {{Jref java.util.Locale#getDisplayCountry}} 取适合展示给用户的国家名称，用 {{Jref java.util.Locale#getDisplayLanguage}} 取适合展示的语言名称。值得注意的是，这些 `getDisplayXXX` 方法本身也是区域敏感的，都有两个版本：一个使用默认的 `DISPLAY` 区域（{{Jref java.util.Locale#Category}}），另一个使用参数指定的区域。

Java 平台提供了许多执行区域敏感操作的类。例如 `NumberFormat` 按区域习惯格式化数字、货币和百分比。这类类还提供创建默认对象的便捷方法，比如 `NumberFormat.getInstance()`、`getCurrencyInstance()`、`getPercentInstance()`；每个方法又有带显式 `Locale` 参数的重载和不带的版本，不带的版本使用默认的 `FORMAT` 区域。`Locale` 只是用来标识想要哪种对象（例如 `NumberFormat`）的机制，**不是**存放这些对象本身的容器。

### 兼容性

为了与既有用法保持兼容，`Locale` 的构造器保留了引入 BCP 47 支持之前的行为，`toString` 也大体如此。因此旧的 `Locale` 对象仍可继续使用：把 `toString` 输出解析成语言、国家、变体字段的旧代码仍能工作（虽然强烈不建议这样做），只是当存在 script 或扩展时，变体字段会带上额外信息。

另外，BCP 47 施加的语法限制是 `Locale` 构造器没有的，所以某些 `Locale` 与 BCP 47 语言标签之间转换时会丢失信息，`toLanguageTag` 无法表示语言、国家或变体不符合 BCP 47 的区域。因此建议新代码改用 `forLanguageTag` 和 `Locale.Builder` 构造符合规范的区域；需要完整区域的字符串表示时，总是可以依赖 `toLanguageTag`。

**特殊情况**：为了兼容，有两个不符合 BCP 47 的区域被特殊处理：`ja_JP_JP` 和 `th_TH_TH`（它们的变体太短，在 BCP 47 中不合法）。构造时只有这两种情况会自动生成扩展：`ja`/`JP`/`JP` 会自动添加 `u-ca-japanese`（日本历法），`th`/`TH`/`TH` 会自动添加 `u-nu-thai`（泰语数字）；其他值的行为与历史上完全一致。

**序列化**：序列化时 `writeObject` 会写出包括扩展在内的所有字段；反序列化时 `readResolve` 只对 `th_TH_TH` 和 `ja_JP_JP` 两种情况按上面的特殊情况规则补上扩展。

**遗留语言代码**：`Locale` 构造器一直把三个语言代码转换成更早的废弃形式：`he` 映射为 `iw`，`yi` 映射为 `ji`，`id` 映射为 `in`，为了向后兼容至今仍然如此。BCP 47 相关的 API 在旧代码和新代码之间做映射：`Locale` 内部保留旧代码（所以 `getLanguage` 和 `toString` 反映旧代码），而 BCP 47 标签 API 使用新代码（所以 `toLanguageTag` 反映新代码）。这样无论用哪种代码或 API 构造，得到的 `Locale` 都是等价的。Java 默认的 `ResourceBundle` 查找机制也实现了这种映射，资源可以用任一种命名约定，详见 `ResourceBundle.Control`。

**三字母语言／国家（地区）代码**：`Locale` 构造器的规范一直写着语言和国家参数长度为两个字符，但实现上其实接受任意长度；现在规范已放宽为语言代码 2 到 8 个字符、国家（地区）代码 2 到 3 个字符，特别允许 IANA 注册表中的三字母语言代码和三位数字地区代码。为了兼容，实现仍然不强制长度约束。

## 示例

**常量与区域代码**

<!-- doctest java/util/Locale/LocaleJob013.java#fields-country -->
```java
System.out.println("FRANCE        -> " + Locale.FRANCE + " / " + Locale.FRANCE.toLanguageTag());
// => FRANCE        -> fr_FR / fr-FR
System.out.println("GERMANY       -> " + Locale.GERMANY + " / " + Locale.GERMANY.toLanguageTag());
// => GERMANY       -> de_DE / de-DE
System.out.println("ITALY         -> " + Locale.ITALY + " / " + Locale.ITALY.toLanguageTag());
// => ITALY         -> it_IT / it-IT
System.out.println("JAPAN         -> " + Locale.JAPAN + " / " + Locale.JAPAN.toLanguageTag());
// => JAPAN         -> ja_JP / ja-JP
System.out.println("KOREA         -> " + Locale.KOREA + " / " + Locale.KOREA.toLanguageTag());
// => KOREA         -> ko_KR / ko-KR
System.out.println("CHINA         -> " + Locale.CHINA + " / " + Locale.CHINA.toLanguageTag());
// => CHINA         -> zh_CN / zh-CN
System.out.println("PRC           -> " + Locale.PRC + " / " + Locale.PRC.toLanguageTag());
// => PRC           -> zh_CN / zh-CN
System.out.println("CANADA        -> " + Locale.CANADA + " / " + Locale.CANADA.toLanguageTag());
// => CANADA        -> en_CA / en-CA
System.out.println("CANADA_FRENCH -> " + Locale.CANADA_FRENCH + " / " + Locale.CANADA_FRENCH.toLanguageTag());
// => CANADA_FRENCH -> fr_CA / fr-CA
System.out.println("CHINA 与 PRC 语言国家相同 = "
        + (Locale.CHINA.getLanguage().equals(Locale.PRC.getLanguage())
        && Locale.CHINA.getCountry().equals(Locale.PRC.getCountry())));
// => CHINA 与 PRC 语言国家相同 = true
```
<!-- /doctest -->

**用 Builder 构造符合 BCP 47 的区域**

<!-- doctest java/util/Locale/LocaleJob013.java#Builder-basic -->
```java
Locale sr = new Locale.Builder().setLanguage("sr").setScript("Latn").setRegion("RS").build();
System.out.println("build -> " + sr);
// => build -> sr_RS_#Latn
System.out.println("language=" + sr.getLanguage() + ", script=" + sr.getScript() + ", country=" + sr.getCountry());
// => language=sr, script=Latn, country=RS
System.out.println("toLanguageTag = " + sr.toLanguageTag());
// => toLanguageTag = sr-Latn-RS
Locale fromTag = new Locale.Builder().setLanguageTag("zh-Hant-TW").build();
System.out.println("setLanguageTag 后 build = " + fromTag + "，tag=" + fromTag.toLanguageTag());
// => setLanguageTag 后 build = zh_TW_#Hant，tag=zh-Hant-TW
```
<!-- /doctest -->

{{Members java.util.Locale}}

## 版本兼容性

下表逐行列出全部成员的兼容情况：

{{Compat java.util.Locale}}

{{MemberCompat java.util.Locale}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [constructors](constructors/)：用语言、国家、变体构造 `Locale`
- [Builder](Builder/)：按 BCP 47 语法构造 `Locale`
- [forLanguageTag()](forLanguageTag/)：从 BCP 47 语言标签创建 `Locale`
- [LanguageRange](LanguageRange/)：语言优先级列表中的语言范围
- [FilteringMode](FilteringMode/)：区域过滤的模式
- [Category](Category/)：`DISPLAY` 与 `FORMAT` 两类默认区域
- [`ResourceBundle`](../ResourceBundle/index.md)：按区域加载本地化资源
