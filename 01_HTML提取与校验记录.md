# HTML 原文提取与校验记录

来源：`请帮我在云端把下面这段单文件.docx`（桌面附件）

提取方式：解析 `word/document.xml`，按 `<w:p>` 段落收集 `<w:t>` / `<w:tab>` / `<w:br>` 节点，从 `<!DOCTYPE html>` 截取至 `</html>`。

| 项目 | 值 |
| --- | --- |
| 文档总段落数 | 545 |
| HTML 行数 | 534 |
| HTML 字符数 | 18659 |
| SHA256 | `f670156438830150287fd304042e397e6897029152fc7b58df52c14d75fbf8c1` |
| assets 内副本 SHA256 | `f670156438830150287fd304042e397e6897029152fc7b58df52c14d75fbf8c1` |
| 字节级一致 | ✅ 是 |

## 四个固定费率校验

| 常量 | 原文存在 |
| --- | --- |
| `COMM_RATE = 0.0001` | ✅ |
| `MIN_COMM = 5.00` | ✅ |
| `TRANSFER_RATE = 0.00001` | ✅ |
| `STAMP_RATE = 0.0005` | ✅ |

## 完整性

CSS、DOM 结构、`onclick` 交互与 `calculate()` 等函数均未改动；工程内 `HtmlIntegrityTest` 会在每次构建时复验上述常量与核心函数。
