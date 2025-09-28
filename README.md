# WPS 回调 API 对接手册

本文档整理了 WPS WebOffice 回调 API，用于微应用服务接入在线编辑、预览、版本管理等功能。

* * *

## 目录

1. [获取在线编辑链接](#获取在线编辑链接)
2. [获取文件信息](#获取文件信息)
3. [获取用户信息](#获取用户信息)
4. [上传文件新版本](#上传文件新版本)
5. [文件重命名](#文件重命名)
6. [通知协作用户上下线](#通知协作用户上下线)
7. [回调通知](#回调通知)
8. [获取特定版本的文件信息](#获取特定版本的文件信息)

* * *

## 获取在线编辑链接

**接口地址**：`/open + /api/edit/v1/files/{file_id}/link`**请求方法**：`GET`**签名方式**：WPS-4 签名

### Header

| 名称  | 是否必填 | 说明  |
| --- | --- | --- |
| Content-Type | 是   | application/json |
| Wps-Docs-Date | 是   | 当前时间 |
| Wps-Docs-Authorization | 是   | 鉴权签名 |

### Path

| 名称  | 类型  | 必填  | 说明  |
| --- | --- | --- | --- |
| file_id | string | 是   | 文件 id |

### Query

| 名称  | 类型  | 必填  | 说明  |
| --- | --- | --- | --- |
| type | string | 是   | 文件格式: w=文字, s=表格, p=演示, f=PDF |
| _w_tokentype | int | 否   | 是否透传 token |

### Response

    {
      "data": {
        "link": "https://wwo.wps.cn/weboffice/office/w/471eba5030?..."
      },
      "code": 200,
      "msg": "success"
    }

* * *

## 获取文件信息

**接口地址**：`/v1/3rd/file/info`**请求方法**：`GET`

### Header

| 名称  | 是否必填 | 说明  |
| --- | --- | --- |
| X-Weboffice-File-Id | 是   | 文件 id |
| X-Wps-Weboffice-Token | 否   | 用户鉴权 token |

### Response

包含 `file` 对象，带有 `id/name/version/size/creator/create_time/...` 等字段。

* * *

## 获取用户信息

**接口地址**：`/v1/3rd/user/info`**请求方法**：`POST`

### Body

    {
      "ids": ["id1000", "id2000"]
    }

### Response

返回用户数组：`id/name/avatar_url`。

* * *

## 上传文件新版本

**接口地址**：`/v1/3rd/file/save`**请求方法**：`POST`

### Header

| 名称  | 是否必填 | 说明  |
| --- | --- | --- |
| X-Weboffice-File-Id | 是   | 文件 id |
| X-Weboffice-Save-Type | 是   | auto/manual |

### Body

| 名称  | 类型  | 说明  |
| --- | --- | --- |
| file | file | 新版本文件流 |

### Response

返回文件对象（id, name, version, size, download_url）。

* * *

## 文件重命名

**接口地址**：`/v1/3rd/file/rename`**请求方法**：`PUT`

### Body

    {
      "name": "新文件名.docx"
    }

* * *

## 通知协作用户上下线

**接口地址**：`/v1/3rd/file/online`**请求方法**：`POST`

### Body

    {
      "ids": ["id1000", "id2000"]
    }

* * *

## 回调通知

**接口地址**：`/v1/3rd/onnotify`**请求方法**：`POST`

### 支持的 cmd

* OnlineFileCountCmd
* OperateRecordExport
* OpenPageCmd
* UserJoin
* UserQuit
* FileDirty / FileClear
* CommentAdd

### 示例

    {
      "cmd": "UserJoin",
      "body": {
        "userid": "100",
        "permission": "write",
        "operated_time": "1597127230"
      }
    }

* * *

## 获取特定版本的文件信息

**接口地址**：`/v1/3rd/file/version/{version}`**请求方法**：`GET`

### Path

| 名称  | 类型  | 必填  | 说明  |
| --- | --- | --- | --- |
| version | int | 是   | 版本号 |

### Response

    {
      "file": {
        "id": "f132aa30a87064",
        "name": "example.doc",
        "version": 6,
        "size": 200,
        "creator": "id0",
        "modifier": "id1000",
        "download_url": "http://www.xxx.cn/v1/file?..."
      }
    }

* * *

## 错误返回通用格式

    {
      "code": 40005,
      "message": "InvalidArgument",
      "details": "参数错误",
      "hint": "自定义错误提示"
    }
