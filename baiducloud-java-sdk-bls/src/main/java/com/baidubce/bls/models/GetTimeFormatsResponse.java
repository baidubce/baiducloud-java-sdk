package com.baidubce.bls.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetTimeFormatsResponse extends BaseBceResponse {

    /**
    * 支持的文件名时间格式，按字符串升序返回。格式清单由服务端配置文件决定
    */
    private List<String> timeFormats;

    public List<String> getTimeFormats() {
        return timeFormats;
    }

    public GetTimeFormatsResponse setTimeFormats(List<String> timeFormats) {
        this.timeFormats = timeFormats;
        return this;
    }

    @Override
    public String toString() {
        return "GetTimeFormatsResponse{" + "timeFormats=" + timeFormats + "\n" + "}";
    }

}
