English | [简体中文](README-CN.md)

## Baidu Cloud KMS SDK for Java

## Installation

```xml
<dependency>
   <groupId>com.baidubce</groupId>
   <artifactId>baiducloud-java-sdk-kms</artifactId>
   <version>Use the version shown in the maven badge</version>
</dependency>
```

## Issues
[Opening an Issue](https://github.com/baidubce/baiducloud-java-sdk/issues/new), Issues not conforming to the guidelines may be closed immediately.

## Usage
[Quick Examples](https://github.com/baidubce/baiducloud-java-sdk/blob/master/docs/Usage-EN.md)

## Running the examples

The [examples](src/main/java/com/baidubce/kms/sample) read `KMS_ENDPOINT` (an HTTPS service endpoint),
`BCE_ACCESS_KEY_ID` and `BCE_SECRET_ACCESS_KEY` from the environment. Start with
[ExampleListSecrets](src/main/java/com/baidubce/kms/sample/ExampleListSecrets.java).
The client selects the action for each API. Write examples operate on real resources, so use a test account.
Avoid logging response JSON containing secrets or plaintext keys.

Run `mvn test` for the loopback HTTP tests. They use synthetic credentials and require no cloud account.

## Changelog
Detailed changes for each release are documented in the [release notes](./ChangeLog.md).

## References
* [Latest Release](https://github.com/baidubce/baiducloud-java-sdk)

## License
[Apache-2.0](http://www.apache.org/licenses/LICENSE-2.0)
