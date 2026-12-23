# java-mdn

MDN 风格的中文 Java 标准库 **API 参考站**，纯静态，部署在 GitHub Pages。

**定位是权威的标准库 API 参考，不是语言语法教程。** 版本基线是 **JDK 25 LTS**：每个成员逐版本列出 1.0–25 的可用性；类型宇宙以 `scripts/scope.py` 对真实 JDK 25 的盘点为准（`data/scope.json`），首页的 `{{Scope}}` 覆盖进度与它同源，CI 校验两者一致。已写完的页面以 JDK 8 的公开 API 为底，JDK 9 之后新增的类型与成员按包逐步补齐。

已完成的四个包：`java.lang`（109 个类型）、`java.util`（109 个）、`java.util.function`（43 个）与 `java.util.stream`（10 个），共 271 个类型 / 3594 个成员，覆盖 JDK 25 基线里这四个包的全部公开类型（0 缺口）。**每个 API 成员一页**，同名重载共用一页：手写成员页都有真实 doctest；`scripts/gen_members.py` 批量补上的成员页标了 `generated: true` 与 `<!-- 示例待补 -->`，示例等后续补写。`java.lang` 的清单维护在 `content/java/lang/index.md`（JDK 8 基线 97 个 + JDK 9 之后新增 12 个：`Module`、`ModuleLayer`、`LayerInstantiationException`、`ProcessHandle`、`StackWalker`、`IllegalCallerException`、`WrongThreadException`、`Record`、`MatchException`、`ScopedValue`、`IO`、`StableValue`）；`java.util` 补了 `HexFormat` 与 `SequencedCollection` / `SequencedMap` / `SequencedSet`，`java.util.stream` 补了 `Gatherer` / `Gatherers`。

站点权威性相关的约定：

- **定位口径**：界面、README、元描述统一叫「API 参考 / 成员」，不再用「语法」指代成员页；
- **关于本站**（`content/about.md`）：来源、方法、许可与纠错通道，顶部导航「关于本站」可进；
- **原文依据**：宏 `java_mdn_source_note` 给每个类型页 / 成员页末尾追加 OpenJDK 官方 javadoc 链接与「报告问题」入口（带页面路径预填 issue）；
- **覆盖进度**：`{{Scope}}` 只摆事实，不写「即将上线」之类的承诺；待补名单就是 JDK 25 基线与 `compat.json` 的差集。

## 快速开始

```bash
npm install
npm run dev          # http://localhost:5173 本地预览
```

写文档的完整循环：

```bash
npm run lang         # 用本机 JDK 反射出 java.lang 全部类型 -> data/lang-types.json，再生成 compat.json
npm run compat       # data/km-members.json + data/members-jdk12plus.json -> data/compat.json
npm run pages        # 给 data/lang-types.json 里还没有页面的类型补骨架页（不覆盖已写好的）
npm run doctest      # 用真实 JDK 编译运行 examples/**.java，输出注入 content/**.md
npm run flaws        # 质量检查：类页 / 成员页门槛、孤儿页、反射互校，产出 flaws.json
npm run scope        # 用 JDK 25 盘点 java.* 包的公开类型，生成 data/scope.json（JAVA25_HOME，或装在 ~/.jdks/ 等标准位置）
npm run verify       # flaws + doctest --check + build，提交前跑这个
npm run build        # 产出 .vitepress/dist
```

`scripts/split_pages.py`（`npm run split`）把类页里的成员小节拆成独立成员页，`scripts/merge_members.py` 是反方向的旧迁移工具。两者都是历史工具，日常写文档不需要重跑。

## 约定（照着 MDN 的思路）

| MDN 里的概念 | 本项目对应 |
|---|---|
| `mdn/content`（Markdown 仓库） | `content/`（VitePress srcDir，每个 API 成员一页） |
| `browser-compat-data`（JSON） | `data/compat.json`（JDK 反射 + javadoc `@since` 生成，唯一事实来源） |
| `{{Compat}}` 等页面宏 | `.vitepress/plugins/macros.ts`，构建时展开成静态 HTML |
| Yari 的 flaws（页面质量检查） | `scripts/flaws.py`，产出 `flaws.json` |
| live examples | `examples/**.java` + `scripts/doctest.py` 真实运行注入（输出注释落在**整条语句之后**，多行 `println` 不会被注释劈开） |

### 页面骨架（对齐 MDN 参考页）

包页：`content/java/lang/index.md` → `# java.lang` → 一句定义 → `## 描述`（这个包收什么、和别的包怎么分）→ `## 类型清单`（按族**全量**列出，不做"挑几个代表"；类型名带链接 = 已有页面）→ `## 本包已收录` → `## 示例` → `## 参见`。它没有 `compat` 外键，`scripts/flaws.py` 只查带外键的类页。

**页面粒度：每个 API 成员一页。** 类页（`/java/lang/String/`）只装概述与索引：定义句 → `## 描述` → `{{Members}}` 成员一览 → `## 版本兼容性`。每个成员各占一个路由（`/java/lang/String/charAt/`，文件是 `content/java/lang/String/charAt/index.md`），页面里就是这一个成员：签名 → `## 描述` → `## 参数` / `## 返回值` → `## 异常` → `## 示例` → `## 参见`。同名重载共用一页（目录名是 `indexOf`、`constructors` 这样的组名）。MDN 的 `Array` 页 + `Array.prototype.sort()` 页就是这个形状。

类页统一为成品结构：`# String` → 一句定义 → 声明 → `## 描述`（按官方 javadoc 分段翻译，可选 doctest）→ `{{Members}}` 成员一览，链接指向各个成员页 → `## 版本兼容性` → `## 参见`。类页里**不再有成员小节**，`npm run flaws` 会把又长出来的 `### xxx {#slug}` 报成错。历史上生成的 `stub: true` 骨架页已全部改写为成品（`scripts/gen_pages.py` 只补缺失的页，不覆盖已有正文）。

**`## 描述` 必须对着 javadoc 原文写，不是自己总结。** 原文就在本地：

```bash
unzip -p "$JAVA8_HOME/src.zip" java/lang/Comparable.java | sed -n '/^\/\*\*/,/^public/p'
```

规矩：官方 javadoc 的**每一段定义都要在页面上有对应小节**，逐段翻译，再补“怎么写”的示例。容易漏的是这些不定睛在正文里、但官方明写的内容：`@throws` 列表（`Comparable#compareTo` 的 `ClassCastException` 就漏过）、`@param <T>` 的类型参数含义、官方举的**唯一例外**（`BigDecimal` 的 `4.0` vs `4.00`）、以及“推荐措辞”这类具体指令（`Note: this class has a natural ordering that is inconsistent with equals.`）。判断标准很简单：**读者看这一页，应该不需要再去翻英文 javadoc。**

**成员页的内部结构**：`title` / `compat` frontmatter → `# 名字()` → 签名代码块 → `## 描述`（定义、行为说明、实现细节、注意事项等）→ `## 参数` → `## 返回值`（字段页用 `## 字段值`）→ `## 异常` → `## 示例`（doctest）→ `## 版本兼容性`（`{{Compat 类#成员}}`，合并页把该页覆盖的每个重载都列一行）→ `## 参见`。旧类页里挤在一行的写法（`**参数**：… **返回**：…`）会被脚本摊成两个 `##`；示例前面漏写标题的，脚本会在 `<!-- doctest` 前补一个 `## 示例`——所以现在 111 个成员页每页都有可点的目录，一行 h2 都没有的页数为 0。

**版本事实只有一个出口：`compat.json` → 兼容表。** 每个成员页页尾都有自己的兼容表（多项重载共页时逐行列出，单成员时表下再加一句「首次提供：JDK x」），类页底部另有一张 `{{MemberCompat}}` 总览。正文里**一个版本号都不写**——「Java 11 起才有」「JDK 9 起已废弃」「Java 8 上写 `s.trim().isEmpty()`」这类话术全部不要，也不单独介绍「JDK 8 之后新增了什么」：读者要看版本就去看表，正文只讲这个方法本身怎么用。历史上为此写过 `content/java8.md` 速记页和「JDK 8 之后的变化」小节，已经删掉。这条由 `npm run flaws` 强制：成员页缺 `## 版本兼容性` 报错，**任何页面的正文（代码块以外）出现 `Java N` / `JDK N` 形式的版本话术都报错**（`check_version_prose`）；`java.util.Arrays` 的那几处实现细节（sort 的稳定性表里原有「JDK 8 的实现」一列）也一并删了。

**成员页只讲本成员，不混介绍邻居。** 一页一个成员，读者的注意力在这一个方法/字段上。别的方法可以出现，但只允许两种形态：① 一句指路——「要按字符访问，见 `codePointAt`」配 `{{Jref}}`；② 为说清本方法边界必需的单点对照——「越界只是 `-1`，不抛异常」。**不允许**展开邻居的参数、返回值、实现或使用示例（`charAt` 页曾写过「另外两个常见混淆：`indexOf` 找不到返回 `-1`；`substring(i, i+1)` 得到 `String`，`charAt` 得到 `char`」——那是把另外两页的内容搬过来，已删）。同名重载共处一页时互相比对不受此限，那是同一个成员。类页例外：类页是总览，讨论 `equals` / `Comparator` / `String.compareTo` 这类邻居是它存在的意义。

**描述和返回值的口径不能混**：所有描述性内容（定义、行为解释、实现细节、使用建议、与其它方法对比）写在 `## 描述`；方法页的 `## 返回值` 只回答“返回什么”——返回类型、取值/条件、边界、空值，以及“是不是返回原对象本身”（`s.trim() == s` 这类身份断言要明说）。字段没有返回值，写 `## 字段值` 或直接描述，绝不能挂 `## 返回值` 标题（`CASE_INSENSITIVE_ORDER` 就踩过这个坑）。`void` 方法与构造器的 `## 返回值` 只写「没有返回值。」。同名重载共页时：行为和返回值有差异的重载在 `## 描述` 与 `## 返回值` 里分开介绍，语义一致、可以合并的就合并介绍。状态徽标只在整组状态一致时显示（「已废弃」/「已删除」）；部分重载已废弃或已删除时不显示模糊的「含已废弃」「含已删除」，而是在成员页正文中逐项写明；类或成员已废弃/已删除时正文也必须明确说明。`npm run flaws` 强制：方法页缺 `## 返回值` 报错，字段页出现「## 返回值」报错，成员页缺 `## 描述` 报错，没有返回值时 `## 返回值` 只写「没有返回值。」。

`scripts/flaws.py` 的门槛：类页要有 `## 描述` / `{{Members` / `{{Compat`；成员页要有 h1、`## 描述`、定义段和一个非空 doctest，方法还要有返回值说明；骨架页反过来不允许出现 doctest。流水线生成的页面（`generated: true`）还没有手写示例，门槛换成「必须有 `<!-- 示例待补 -->`」，其余要求不变——`audit.py` 同一口径。四条结构守卫都会真的报错（都实测过）：对不上 `compat.json` 的**孤儿成员页**、类页里又长出来的**成员小节**、JDK 8 反射有而人工清单缺的**成员缺口**、人工标了 `java8: true` 但 JDK 8 里看不见的**版本标注错**（`String.chars()` 这类接口 default 方法靠 `DumpLang` 的 `visible` 清单校验），另有**返回值口径错**（方法漏写返回值，或字段挂上了「返回值」）和**正文版本话术**（正文出现 `Java N` / `JDK N`）。另有 `scripts/audit.py` 专门把页面里的事实跟数据对一遍（签名结构、参数名、兼容表 slug 是否列全、`{{Jref}}` 能否解析、doctest 是否成对、正文有没有版本话术），`--drafts` 时查草稿。`flaws.py` 只对「已完成包」（`COMPLETE_PACKAGES`，现在是 java.lang / java.util / java.util.function / java.util.stream）要求每个类型都有页面，其余包的数据齐了、页面在排队，只报一条汇总。

**地址就是成员页本身**：`/java/lang/String/isBlank/` 是一个真实路由，不再靠 `data/redirects.json` 做重定向（拆页后这个文件已经删了）。目录统一用 `<目录>/index.md`，URL 才带尾斜杠，`cleanUrls` 也不会跟 `#锚点` 撞车。

**面包屑就是目录层级，一级目录一格**：`参考 / java / lang / String / charAt`，对应 `/`、`/java/`、`/java/lang/`、`/java/lang/String/`、`/java/lang/String/charAt/` 五个真实页面，最后一项是当前页。宏按 `content/` 的相对路径逐段生成，**父级目录下有 `index.md` 才做成链接**，没有就退化成纯文本，不会点出 404。

**左栏是「当前这一层的目录」，不是全站树**：`.vitepress/config.ts` 按路径给每页生成自己的目录——包页（`/java/lang/`、`/java/util/`）列这个包的类型（按 类 / 接口 / 注解 分组），类页与它下面的成员页（`/java/lang/String/`、`/java/lang/String/charAt/`）共用同一份「概述 + 成员分组」，跨类跳转走面包屑。首页本身就是入口，**不给菜单**（VitePress 的 `sidebar` 是一张路径前缀表，没有匹配项就什么都不渲染）；`/java/` 包索引页的左栏由 `packageDomains()` 直接从页面「## 包清单」的表格里抽：**每个三级小节（功能域）一组，组里是这个域的包**，包名掐掉 `java.` 前缀（「IO 与文件」下面是 `io`、`nio`、`nio.file`…）；表格第一列已经有页面链接的包做成链接，还没写页面的只显示名字，样式里把这类非链接项压暗一档（`.VPSidebarItem.level-1:not(.is-link)`）。「描述」「参见」这类收尾小节不进菜单。成员页已经写了的逐个列出（链接到各自的页）**且分组默认展开**，当前页在左栏里高亮；一个都没写的分组降级成带计数的锚点（如 `实例方法（43）` → `#api-methods`），跳到类页的「成员一览」。包页的类型分组则默认折叠（109 个类型展开太长）。加新包时只需在 `sidebar` 里再加一行 `packageDirectory('java.util')`。**显示名只有一处定义**：`.vitepress/lib/compat.ts` 导出 `label()` / `groupsOf()` / `hasPage()` / `memberUrl()` / `KIND_GROUPS`，左栏（config.ts）与页内宏（macros.ts）共用同一套函数——同一个成员在两边不可能出现「左栏叫 A、页内叫 B」的漂移。

**重载合并**：同名重载共用一个成员页（标题是 `indexOf()`，目录 `indexOf`），构造器全部归到 `constructors`。`scripts/gen_compat.py` 的 `merge_overloads()` 对同名且有多个重载的成员**自动**生成 `page` / `pageTitle` / `pageSummary`，**人工词条与反射生成的成员走同一套规则**——骨架页里 `toString` / `toString-int` / `toString-int-int` 也是同一个目录 `toString`，写一页就覆盖三个重载。`anchorOf()` 优先取 `page`——所以 `{{Members}}`、`{{Jref}}`、左栏三者链到同一个页面，一个方法名只占一条。要逐行看每个重载的版本，用类页底部的 `{{MemberCompat}}`。

**全静态的类分组标题叫「静态方法」**：`java.util.Arrays` 的 155 个成员全是 `public static`，`kindLabel()` 检查一个类某分组的全部成员都带 `static` 标记时把「实例方法」改叫「静态方法」——kind 与锚点不变（仍是 `method` / `#api-methods`），只改显示文字，左栏与 `{{Members}}` 自动一致。`static` 字段由 `gen_pkg.py` 从 JDK 8 反射写入，`gen_compat.py` 对人工词条按反射清单回填。另外取成员时必须 `Object.hasOwn(members, key)`：成员名叫 `toString` 时普通下标会命中 `Object.prototype.toString`（函数、真值），spread 之后 slug / page 全空。

**显示名一律不带参数**：左栏、成员一览、`{{Jref}}` 里方法只显示 `name()`、字段只显示 `name`、构造器显示 `String(...)`——完整签名只出现在成员页开头的签名代码块和兼容表里，用来区分重载。

正文可用的宏：

| 宏 | 作用 |
|---|---|
| `{{Compat java.lang.String#strip}}` | 兼容性表格，逐列列出 JDK 每个发行版（1.0–25）可用 / 不可用；逗号分隔多个外键可一行一个重载 |
| `{{MemberCompat java.lang.String}}` | 整个类的全部成员一行一条的版本总表（类页底部，替成员页省掉重复的版本表） |
| `{{Members java.lang.Integer}}` | 成员一览：构造函数 / 字段 / 实例方法 / 嵌套类型，按字母序，已有正文的成员链到各自的成员页 |
| `{{Jref java.lang.String#trim}}` | 行内跳转，该成员还没写时显示「待写」 |

宏产出的是原始 HTML，VitePress 只会给 markdown 链接补 `base`，所以宏里自己拼的链接一律走 `href()` 包一层。

### 示例输出写在代码块里

`scripts/doctest.py` 把每段代码的真实运行结果直接写成代码块中的注释，紧跟对应的打印语句，不另开输出块：

```java
System.out.println("strip -> [" + s.strip() + "]");
// => strip -> [Hello]
```

一次打印多行的（循环、`Stream`）就连续排成多行 `// =>`。这样示例与结果永远在一起，也不会出现「输出块」和代码块对不上的情况，`npm run doctest --check` 在 CI 里逐字比对。

### 写一个新成员页

1. 示例代码放 `examples/java/lang/String/Xxx.java`，用 `section("名字");` 切分小节；
   需要 Java 9+ 的文件首行写 `// @require-jdk 11`（21 等），
   脚本会自动选**满足要求的最低版本** JDK（本机找得到的 8/17/21 中挑一个），保证输出稳定。
2. 新建 `content/java/lang/String/<slug>/index.md`，`<slug>` 就是 `compat.json` 的目录名（合并页用组名）：

   ````markdown
   ---
   title: strip()
   compat: java.lang.String#strip
   ---

   # strip()

   ```java
   public String strip()
   ```

   ## 描述

   方法做什么、边界规则、使用建议等；重载页在这里按需分开或合并介绍各重载。

   ## 返回值

   只写返回值本身（类型、取值、边界、是否返回原对象）；构造器/void 写「没有返回值。」。

   ## 示例
   ````

   frontmatter 一写，左栏、`{{Members}}`、`{{Jref}}` 全部自动亮起来（它们只认 compat 外键，不认正文结构）。
   dev 下这一步也是自动的：新文件会清掉这个类的成员页缓存（页内「待写」立刻消失）；
   如果左栏形状也变了（分组从「实例方法（47）」变成逐个列成员），插件会碰一下 `config.ts` 的
   mtime，让 VitePress 走自己的配置重启路径重建左栏——`server.restart()` 在 VitePress 下会失败，别用。
3. 示例处只写标记，脚本会填充：

   ```markdown
   <!-- doctest java/lang/String/Xxx.java#section-name -->
   <!-- /doctest -->
   ```

4. 跑 `npm run doctest && npm run flaws`，没有 error 再提交。

> 已经写成「一个类一页」的旧页：`npm run split` 会把类页里的成员小节搬成独立页，类页只留概述 + 成员一览 + 版本兼容表；已经拆过的类页再跑是空操作。

## 目录结构

```
content/               文档源码（VitePress srcDir）
  java/index.md        java 包的索引页：java.* 的 63 个包分组列全
  java/lang/index.md   包概述页：java.lang 里有什么（109 个类型全量）
  java/lang/String/    String 类页 index.md：概述 + 成员一览 + 版本兼容表
  java/lang/String/charAt/  成员页：一个成员一页（共 57 页，重载合并）
  java/lang/Object/    Object 类页：12 个成员（含 protected 的 clone / finalize）
  java/lang/Integer/   Integer 类页：54 个成员（重载合并后 43 页）
  java/lang/<Type>/    其余 106 个类型各一篇 index.md（成品类页，结构同 String）
data/
  km-members.json      96 个 String 成员清单（从学城文档整理）
  members-jdk12plus.json  JDK 12/15/21 新增的 10 个 String 方法（对照 JDK 25 源码补齐）
  lang-types.json      java.lang 全 107 个类型 / 1396 个成员（JDK 8 反射 + 后期类型用最高版本反射）
  integer-members.json 54 条 Integer 成员词条（since 逐条核对 javadoc，构造器标 deprecated）
  object-members.json  12 条 Object 成员词条（含 protected 的 clone / finalize）
  util-members.json    java.util 105 个类型 / 1775 个成员族的结构 + javadoc 事实（gen_pkg.py）
  function-members.json java.util.function 43 个函数式接口（同上）
  stream-members.json  java.util.stream 8 个类型（同上）
  lang-members.json    java.lang JDK 8 的 97 个类型 / 1307 个成员族的结构 + javadoc 事实（gen_pkg.py）；
  lang-later-members.json  JDK 9+ 的 12 个 java.lang 类型（gen_later.py）；
  util-later-members.json  JDK 9+ 的 4 个 java.util 类型（HexFormat、Sequenced*，gen_later.py）；
  stream-later-members.json JDK 9+ 的 2 个 java.util.stream 类型（Gatherer、Gatherers，gen_later.py）；
                       String / Object / Integer / Comparable 仍走上面的人工词条，不覆盖
  util-zh.json         类与成员的中文说明："全限定类名" / "全限定类名#方法名" -> 一句话（人手写，可缺）；
                       lang-zh.json / stream-zh.json 同格式，分别补 java.lang 与 java.util.stream
  compat.json          生成的版本兼容数据（BCD 对应物，271 类 / 3594 成员）
examples/              可编译运行的示例源码
scripts/
  java/DumpLang.java   JDK 反射导出器：类型声明 + 公开成员 + visible（含继承 default 方法的可用性清单）
  gen_lang.py          跑 DumpLang + 从 src.zip 读 javadoc @since -> lang-types.json
  gen_pkg.py           按包导出成员结构 + javadoc：python3 scripts/gen_pkg.py java.util -> data/util-members.json
  lib/javadoc.py       gen_pkg.py 的底座：读 src.zip 抽 @param/@return/@throws/@since，签名归一；
                       重写方法没有 @since 时按 declaredIn 去父类型找（forEach 在 Iterable 上）；
                       含抽象/接口方法（以 `;` 结尾的声明）的 javadoc 抽取
  official_doc.py      按 compat 键打印对应页面的官方 javadoc 原文（含通过 declared_in 继承的文档），
                       写页/校对时用：python3 scripts/official_doc.py java.util.HashMap#compute
  java/ListTypes.java  扫 rt.jar 列出包内 public 顶层类型（gen_pkg.py 的入口）
  gen_compat.py        生成 compat.json（String / Object / Integer / Comparable 用人工词条，
                       data/*-members.json 直接从反射+javadoc 生成，其余从 lang-types.json 合并）
  gen_pages.py         给一个包里缺页面的类型补骨架页：python3 scripts/gen_pages.py java.util（只补不覆盖）
  draft_members.py     按成员族生成成员页草稿（签名/参数名/@return/@throws/版本表都是数据生成的） -> drafts/
  gen_members.py       把 compat 里缺页的成员族批量生成成可发布页面（事实全由数据生成，标 generated: true）；
                       已有页面一律跳过，--force 只重写 generated 页，手写页永不被覆盖
  audit.py             把页面里的事实跟数据对一遍：签名、参数名、兼容表 slug、Jref 可解、doctest、版本话术
  split_pages.py       把类页里的成员小节拆成独立成员页（--dry-run 只打印）
  merge_members.py     反方向的旧迁移工具：把独立成员页合并进类页（历史遗留，日常不用）
  doctest.py            编译运行示例并注入 / --check 校验
  flaws.py             页面质量检查（类页 / 成员页门槛 + 孤儿页 / 成员小节 / 成员缺口 / 版本标注 / 返回值口径）
.vitepress/
  config.ts            左栏目录：packageDirectory(包) / classDirectory(类)，按面包屑只给当前一层
  lib/compat.ts        数据与显示名的唯一入口，config.ts 与 macros.ts 共用
  plugins/macros.ts    {{Compat}} {{MemberCompat}} {{Members}} {{Jref}} {{Stats}}（首页四个数字，构建时数出来）
.github/workflows/     ci.yml（检查）、deploy.yml（发布到 Pages）
```

## 视觉与主题

科技感方向：网格 + 光晕背景、渐变强调色、玻璃拟态导航。

- **深/浅双模式**：`appearance: true`，默认跟随系统，右上角开关切换，选择记在 localStorage；
  两套令牌分别在 `:root`（浅色）与 `.dark`（深色）。
- **设计令牌**在 `.vitepress/theme/custom.css` 顶部：`:root` 的 `--jr-*` 映射到 VitePress 的 `--vp-c-*`，
  组件与代码复制按钮会自动跟随。
- **代码高亮**：shiki 双主题 `vitesse-light` / `vitesse-dark`（当前只用 light）。
- **导航**：顶部只在 logo 右侧放知识域入口：`JAVA` → `/java/`，以及规划中的 `AI` 专题下拉（`/ai/` 专题页 + 工具链 / 概念 / 实践三组题目）。还没写的菜单项由 `plannedNavItem()` 拼上「待写」徽标并留空 `link`，VitePress 渲染成 `<span>`，天然不可点击；灰色禁用样式在 `custom.css` 的 `.VPMenu .VPLink:not(.link)`。后续 Python 等平行扩展同理；站内搜索用 VitePress 本地索引（`themeConfig.search`）。
- **页面粒度影响性能**：拆页后每个成员页的客户端 chunk 都很小，但左栏一屏就有几十个成员链接，
  所以仍然关掉全站 `router.prefetchLinks`（不让每个访客在空闲时被动下载几十个页）。
- **动效**：`.vitepress/theme/index.ts` 用 `IntersectionObserver` 给正文块做交错入场（首屏元素不动画）；
  系统开启「减少动态效果」时全部关闭（`prefers-reduced-motion`），首页插画里的动画同理。
- **静态资源**：`content/public/logo.svg`（导航图标 + favicon）、`hero-code.svg`（首页右侧插画，自带
  CSS 动画，纯 SVG 无外部依赖）。
- CSS 类契约：正文宏产出的 `.crumbs` / `.api-list` / `.compat-table`（灯带用 `td.on` / `.fst` / `.unk`） / `.cbt-key` / `.badge--*` 都在
  `custom.css` 里有对应规则，改样式时别只改宏不改 CSS。

## 发布到 GitHub Pages

仓库已配置好 **Deploy from a branch → `gh-pages` 分支**：`deploy.yml` 在每次 push 到 `main`
后构建（带 `BASE_PATH=/<仓库名>/`），并把 `.vitepress/dist` 推到 `gh-pages` 分支，Pages 从该分支发布到
`https://<用户名>.github.io/<仓库名>/`。

> 为什么不用 Actions 直接部署（Source = GitHub Actions）？REST API 无法把 Pages 源切到
> GitHub Actions（网页端专属），而 `GITHUB_TOKEN` 首次创建 Pages 站点会报
> "Resource not accessible by integration"，所以走最稳的分支发布模式。若换仓库名，
> 只需重新指向新仓库即可，`gh-pages` 分支由工作流自动维护。

注意 `package-lock.json` 里的下载地址必须是公网 `registry.npmjs.org`（内网 mirror 的地址
CI 无法访问），本地重新生成 lock 时留意 `npm config get registry`。
