# java-mdn

MDN 风格的中文 Java 标准库参考站，**以 Java 8 为基线**，纯静态，部署在 GitHub Pages。

## 快速开始

```bash
npm install
npm run dev          # http://localhost:5173 本地预览
```

写文档的完整循环：

```bash
npm run compat       # data/km-members.json + data/members-jdk12plus.json -> data/compat.json
npm run doctest      # 用真实 JDK 编译运行 examples/**.java，输出注入 content/**.md
npm run flaws        # 质量检查：缺小节、缺等价写法、空 doctest，产出 flaws.json
npm run verify       # flaws + doctest --check + build，提交前跑这个
npm run build        # 产出 .vitepress/dist
```

## 约定（照着 MDN 的思路）

| MDN 里的概念 | 本项目对应 |
|---|---|
| `mdn/content`（Markdown 仓库） | `content/`（VitePress srcDir，每语法一页） |
| `browser-compat-data`（JSON） | `data/compat.json`（由学城清单 + JDK 25 源码清单生成，唯一事实来源） |
| `{{Compat}}` 等页面宏 | `.vitepress/plugins/macros.ts`，构建时展开成静态 HTML |
| Yari 的 flaws（页面质量检查） | `scripts/flaws.py`，产出 `flaws.json` |
| live examples | `examples/**.java` + `scripts/doctest.py` 真实运行注入 |

### 页面骨架（对齐 MDN 参考页）

类页：`# String` → 一句定义 → `## 描述`（含 `### 创建字符串` 等小节，每节一段 doctest）→ `{{Members}}` → `## 版本兼容性` → `## 参见`。

成员页：`# String.equals()` → 一句定义 → `## 语法`（含 `### 参数` / `### 返回值`）→ `## 描述` → `## 示例` → `## 版本兼容性` → `## 参见`。`scripts/flaws.py` 会逐页检查这套骨架。

**合并页**：同名重载共用一个页面，标题就是 `String.xxx()`（构造器是 `constructors.md`）。`scripts/gen_compat.py` 对同名且有多个重载的成员**自动**生成 `page` / `pageTitle` 字段，`{{Members}}`、`{{Jref}}` 会链到页面内的 `#slug` 锚点，左栏一个方法名只占一条；`{{Compat}}` 用逗号并列多个外键，一行一个重载。

**显示名一律不带参数**：左栏、类页成员列表、`{{Jref}}` 里方法只显示 `name()`、字段只显示 `name`、构造器显示 `String(...)`——完整签名只保留在页内 `###` 小节和 `{{Compat}}` 表格里，用来区分重载。

正文可用的宏：

| 宏 | 作用 |
|---|---|
| `{{Compat java.lang.String#strip}}` | 兼容性表格，逐列列出 JDK 每个发行版（1.0–25）可用 / 不可用；逗号分隔多个外键可一行一个重载 |
| `{{Members java.lang.String}}` | 类页成员列表（构造函数 / 字段 / 实例方法，按字母序） |
| `{{Jref java.lang.String#trim}}` | 行内跳转，页面未写时显示「待写」 |
| `{{Java8Gaps}}` | Java 8 项目写不了的语法总表 |

### 示例输出写在代码块里

`scripts/doctest.py` 把每段代码的真实运行结果直接写成代码块中的注释，紧跟对应的打印语句，不另开输出块：

```java
System.out.println("strip -> [" + s.strip() + "]");
// => strip -> [Hello]
```

一次打印多行的（循环、`Stream`）就连续排成多行 `// =>`。这样示例与结果永远在一起，也不会出现「输出块」和代码块对不上的情况，`npm run doctest --check` 在 CI 里逐字比对。

### 写一篇新成员页

1. 示例代码放 `examples/java/lang/String/Xxx.java`，用 `section("名字");` 切分小节；
   需要 Java 9+ 的文件首行写 `// @require-jdk 11`（21 等），
   脚本会自动选**满足要求的最低版本** JDK（本机找得到的 8/17/21 中挑一个），保证输出稳定。
2. 页面放 `content/java/lang/String/slug.md`，frontmatter 的 `compat` 指向 `data/compat.json`
   里的键（如 `java.lang.String#strip`）。
3. 示例处只写标记，脚本会填充：

   ```markdown
   <!-- doctest java/lang/String/Xxx.java#section-name -->
   <!-- /doctest -->
   ```

4. 跑 `npm run doctest && npm run flaws`，没有 error 再提交。

## 目录结构

```
content/               文档源码（VitePress srcDir）
  java/lang/String/    58 个页面：96 个成员按「一个方法名一页」组织（同名重载合并，
                      15 个构造器 → constructors.md，indexOf/lastIndexOf/valueOf 等 14 组 → 一组一页）
                      + index.md（类概述）
  java8.md             Java 8 里没有的 String 语法速记
data/
  km-members.json      86 个 String 成员清单（从学城文档整理）
  members-jdk12plus.json  JDK 12/15/21 新增的 10 个 String 方法（对照 JDK 25 源码补齐）
  compat.json          生成的版本兼容数据（BCD 对应物）
examples/              可编译运行的示例源码
scripts/
  gen_compat.py        生成 compat.json
  doctest.py            编译运行示例并注入 / --check 校验
  flaws.py             页面质量检查
.vitepress/
  plugins/macros.ts    {{Compat}} {{Members}} {{Jref}} {{Java8Gaps}}
.github/workflows/     ci.yml（检查）、deploy.yml（发布到 Pages）
```

## 视觉与主题

科技感方向：网格 + 光晕背景、渐变强调色、玻璃拟态导航。

- **深/浅双模式**：`appearance: true`，默认跟随系统，右上角开关切换，选择记在 localStorage；
  两套令牌分别在 `:root`（浅色）与 `.dark`（深色）。
- **设计令牌**在 `.vitepress/theme/custom.css` 顶部：`:root` 的 `--jr-*` 映射到 VitePress 的 `--vp-c-*`，
  组件与代码复制按钮会自动跟随。
- **代码高亮**：shiki 双主题 `vitesse-light` / `vitesse-dark`（当前只用 light）。
- **导航**：只保留 logo 与站点名，没有 nav 项；站内搜索用 VitePress 本地索引（`themeConfig.search`）。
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
