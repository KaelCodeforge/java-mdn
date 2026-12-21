---
title: 关于本站
---

# 关于本站

**Java API 中文文档**是一份面向中文开发者的 Java 标准库 API 参考：每个类型一页，每个成员（方法、字段、构造器、嵌套类型）各占一页，同名重载共处一页，版式对齐 MDN 的参考页。

## 定位

- **是 API 参考，不是语法教程。** 这里查的是「`String.trim()` 返回什么」「`ArrayList` 从哪个版本开始有 `removeIf`」，不是「Java 怎么写循环」。
- **只收标准库。** 范围是 JDK 自带的 `java.*` 包；`javax.*`、`jdk.*`、`sun.*`、`com.sun.*` 以及第三方库不收。
- **版本基线是 JDK 25 LTS。** 每个成员都有逐版本的兼容表（1.0 到 25），从哪个版本开始可用、是否已废弃或被移除一眼能认出。已写完的页面以 JDK 8 的公开 API 为底，JDK 9 之后新增的类型与成员持续补齐，进度见[首页](/)。

## 事实从哪里来

本站的每一条事实都能追到源头，不靠记忆或推测：

| 事实 | 来源 | 机器校验 |
|---|---|---|
| 类型与成员清单、修饰符、继承关系、签名 | 真实 JDK 反射（JDK 8 的 `rt.jar` 与 JDK 25 的 `jrt` 文件系统） | `scripts/audit.py` 反射互校 |
| 行为描述、参数、返回值、异常 | OpenJDK 源码中 javadoc 的原文，逐段翻译 | `scripts/flaws.py` 结构与门槛检查 |
| 起始版本与各版本可用性 | javadoc 的 `@since` 标签，配合反射核对 | 兼容表由 `data/compat.json` 单一数据源生成 |
| 示例与运行输出 | `examples/**.java` 用对应版本的真实 JDK 编译运行，输出原样注入 | `scripts/doctest.py --check`，CI 里逐块校验 |

兼容数据类似 MDN 的 browser-compat-data：`data/compat.json` 是唯一事实来源，页面正文不写版本号，版本信息只出现在兼容表里。

## 许可与署名

本站正文译自 OpenJDK 源码中的 javadoc 注释。OpenJDK 以 [GPL v2 with Classpath Exception](https://openjdk.org/legal/gplv2+ce.html) 授权；译文与整理内容同样按该许可提供。OpenJDK 与 Java 是 Oracle 的商标，本站是社区项目，**不是 Oracle 官方中文文档**，也与 Oracle 没有关联。

每页末尾都有「原文依据」链接，可以直接打开对应的 OpenJDK 官方 javadoc 回查。

## 发现错误

权威参考站靠的是可纠错。发现翻译不准确、示例过时或事实有误时：

- 点击页面末尾的「发现错误？报告问题」，会自动带上页面路径在 GitHub 上开 issue；
- 或者点击「在 GitHub 上编辑此页」直接提交修正。

本站欢迎勘误、术语建议和补充示例。
