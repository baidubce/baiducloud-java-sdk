[English](README.md) | 简体中文

## Baidu Cloud KMS SDK for Java

## 安装

```xml
<dependency>
    <groupId>com.baidubce</groupId>
    <artifactId>baiducloud-java-sdk-kms</artifactId>
   <version>使用maven标签所示版本</version>
</dependency>
```

## 问题

[提交 Issue](https://github.com/baidubce/baiducloud-java-sdk/issues/new)，不符合指南的问题可能会立即关闭。

## 使用说明

[快速使用](https://github.com/baidubce/baiducloud-java-sdk/blob/master/docs/Usage-CN.md)

## 运行示例

[示例程序](src/main/java/com/baidubce/kms/sample)从环境变量读取 `KMS_ENDPOINT`（HTTPS 服务地址）、`BCE_ACCESS_KEY_ID` 和 `BCE_SECRET_ACCESS_KEY`。
可先运行只读的 [ExampleListSecrets](src/main/java/com/baidubce/kms/sample/ExampleListSecrets.java)。
客户端根据方法自动选择 action。写操作会影响真实资源，请使用测试账号。请勿打印包含凭据或明文密钥的响应 JSON。

运行 `mvn test` 即可执行本地 HTTP 测试。测试使用模拟凭证，无需云账号。

## 发行说明

每个版本的详细更改记录在[发行说明](./ChangeLog.md)中。

## 相关

- [最新源码](https://github.com/baidubce/baiducloud-java-sdk)

## 许可证

[Apache-2.0](http://www.apache.org/licenses/LICENSE-2.0)
