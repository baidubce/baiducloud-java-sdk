package com.baidubce.bls.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProcessConfig {
    /**
     * 解析日志样例，主要用于console解析预览
     */
    private String sampleLog;

    /**
     * 处理类型是regex时必填；处理类型是kv时也必填
     */
    private String regex;

    /**
     * 处理类型是separator时必填，指定分隔符：空格blank、逗号comma、制表符tab、竖线longstring、自定义custom
     */
    private String separator;

    /**
     * 分隔符场景可指定引用符
     */
    private String quote;

    /**
     * kv解析时必填，用于指定key分组位置（从1开始）
     */
    private Integer kvKeyIndex;

    /**
     * kv解析时必填，用于指定value分组位置（从1开始）
     */
    private Integer kvValueIndex;

    /**
     * 字段重命名规则。`processType` 为 `rename` 时使用
     */
    private List<RenamePair> renames;

    /**
     * 保留规则。`processType` 为 `fieldRegexFilter` 时使用
     */
    private List<FieldRegexRule> collect;

    /**
     * 丢弃规则。`processType` 为 `fieldRegexFilter` 时使用
     */
    private List<FieldRegexRule> drop;

    /**
     * 待处理字段。`stringReplace`、`aesEncrypt`、`aesDecrypt` 时使用
     */
    private String field;

    /**
     * 字符串替换或 AES 模式
     */
    private String mode;

    /**
     * `stringReplace` 的匹配内容
     */
    private String match;

    /**
     * `stringReplace` 的替换内容
     */
    private String replacement;

    /**
     * `stringReplace` 的结果字段，不传则覆盖原字段
     */
    private String result;

    /**
     * AES 密钥
     */
    private String key;

    /**
     * AES 初始向量
     */
    private String iv;

    /**
     * AES 填充方式
     */
    private String padStyle;

    /**
     * AES 输入编码
     */
    private String inputFormat;

    /**
     * AES 输出编码
     */
    private String outputFormat;

    /**
     * 当separator为custom时必填
     */
    private String customSeparator;

    /**
     * 解析结果的列名
     */
    private String keys;

    /**
     * 解析结果每列对应的数据类型，支持string/int/float/bool；当填写keys时建议同时填写，数量需与keys一致
     */
    private String dataType;

    /**
     * 日志解析失败是否丢弃，true:丢弃 false:返回原值
     */
    private Boolean discardOnFailure;

    /**
     * 是否保留原日志，true:保留原日志到kafka中的@message字段，bls日志集中的@raw字段；false:解析成功则不保留原日志
     */
    private Boolean keepOriginal;

    public ProcessConfig setSampleLog(String sampleLog) {
        this.sampleLog = sampleLog;
        return this;
    }

    public String getSampleLog() {
        return this.sampleLog;
    }

    public ProcessConfig setRegex(String regex) {
        this.regex = regex;
        return this;
    }

    public String getRegex() {
        return this.regex;
    }

    public ProcessConfig setSeparator(String separator) {
        this.separator = separator;
        return this;
    }

    public String getSeparator() {
        return this.separator;
    }

    public ProcessConfig setQuote(String quote) {
        this.quote = quote;
        return this;
    }

    public String getQuote() {
        return this.quote;
    }

    public ProcessConfig setKvKeyIndex(Integer kvKeyIndex) {
        this.kvKeyIndex = kvKeyIndex;
        return this;
    }

    public Integer getKvKeyIndex() {
        return this.kvKeyIndex;
    }

    public ProcessConfig setKvValueIndex(Integer kvValueIndex) {
        this.kvValueIndex = kvValueIndex;
        return this;
    }

    public Integer getKvValueIndex() {
        return this.kvValueIndex;
    }

    public ProcessConfig setRenames(List<RenamePair> renames) {
        this.renames = renames;
        return this;
    }

    public List<RenamePair> getRenames() {
        return this.renames;
    }

    public ProcessConfig setCollect(List<FieldRegexRule> collect) {
        this.collect = collect;
        return this;
    }

    public List<FieldRegexRule> getCollect() {
        return this.collect;
    }

    public ProcessConfig setDrop(List<FieldRegexRule> drop) {
        this.drop = drop;
        return this;
    }

    public List<FieldRegexRule> getDrop() {
        return this.drop;
    }

    public ProcessConfig setField(String field) {
        this.field = field;
        return this;
    }

    public String getField() {
        return this.field;
    }

    public ProcessConfig setMode(String mode) {
        this.mode = mode;
        return this;
    }

    public String getMode() {
        return this.mode;
    }

    public ProcessConfig setMatch(String match) {
        this.match = match;
        return this;
    }

    public String getMatch() {
        return this.match;
    }

    public ProcessConfig setReplacement(String replacement) {
        this.replacement = replacement;
        return this;
    }

    public String getReplacement() {
        return this.replacement;
    }

    public ProcessConfig setResult(String result) {
        this.result = result;
        return this;
    }

    public String getResult() {
        return this.result;
    }

    public ProcessConfig setKey(String key) {
        this.key = key;
        return this;
    }

    public String getKey() {
        return this.key;
    }

    public ProcessConfig setIv(String iv) {
        this.iv = iv;
        return this;
    }

    public String getIv() {
        return this.iv;
    }

    public ProcessConfig setPadStyle(String padStyle) {
        this.padStyle = padStyle;
        return this;
    }

    public String getPadStyle() {
        return this.padStyle;
    }

    public ProcessConfig setInputFormat(String inputFormat) {
        this.inputFormat = inputFormat;
        return this;
    }

    public String getInputFormat() {
        return this.inputFormat;
    }

    public ProcessConfig setOutputFormat(String outputFormat) {
        this.outputFormat = outputFormat;
        return this;
    }

    public String getOutputFormat() {
        return this.outputFormat;
    }

    public ProcessConfig setCustomSeparator(String customSeparator) {
        this.customSeparator = customSeparator;
        return this;
    }

    public String getCustomSeparator() {
        return this.customSeparator;
    }

    public ProcessConfig setKeys(String keys) {
        this.keys = keys;
        return this;
    }

    public String getKeys() {
        return this.keys;
    }

    public ProcessConfig setDataType(String dataType) {
        this.dataType = dataType;
        return this;
    }

    public String getDataType() {
        return this.dataType;
    }

    public ProcessConfig setDiscardOnFailure(Boolean discardOnFailure) {
        this.discardOnFailure = discardOnFailure;
        return this;
    }

    public Boolean getDiscardOnFailure() {
        return this.discardOnFailure;
    }

    public ProcessConfig setKeepOriginal(Boolean keepOriginal) {
        this.keepOriginal = keepOriginal;
        return this;
    }

    public Boolean getKeepOriginal() {
        return this.keepOriginal;
    }

    @Override
    public String toString() {
        return "ProcessConfig{" + "sampleLog=" + sampleLog + "\n" + "regex=" + regex + "\n" + "separator=" + separator + "\n" + "quote=" + quote + "\n" + "kvKeyIndex="
                + kvKeyIndex + "\n" + "kvValueIndex=" + kvValueIndex + "\n" + "renames=" + renames + "\n" + "collect=" + collect + "\n" + "drop=" + drop + "\n" + "field=" + field
                + "\n" + "mode=" + mode + "\n" + "match=" + match + "\n" + "replacement=" + replacement + "\n" + "result=" + result + "\n" + "key=" + key + "\n" + "iv=" + iv
                + "\n" + "padStyle=" + padStyle + "\n" + "inputFormat=" + inputFormat + "\n" + "outputFormat=" + outputFormat + "\n" + "customSeparator=" + customSeparator + "\n"
                + "keys=" + keys + "\n" + "dataType=" + dataType + "\n" + "discardOnFailure=" + discardOnFailure + "\n" + "keepOriginal=" + keepOriginal + "\n" + "}";
    }

}