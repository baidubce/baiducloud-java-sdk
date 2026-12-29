package com.baidubce.cce.models;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstanceSpec {
    /**
     * 用于 CCE 唯一标识 Instance 如果用户不指定: CCE 默认生成；如果用户指定: CCE 按照规则生成
     */
    private String cceInstanceID;

    /**
     * 节点名称
     */
    private String instanceName;

    /**
     * 
     */
    private String runtimeType;

    /**
     * 容器运行时的版本，默认推荐次新版本
     */
    private String runtimeVersion;

    /**
     * 集群 ID. 在创建集群时无需填写
     */
    private String clusterID;

    /**
     * 节点在集群中的角色，可选 [ master, node ]. 创建集群时无需填写.
     */
    private String clusterRole;

    /**
     * 节点所属节点组 ID
     */
    private String instanceGroupID;

    /**
     * 节点所属节点组名称
     */
    private String instanceGroupName;

    /**
     * 
     */
    private String masterType;

    /**
     * 是否为已有节点. 仅在节点类型为已有节点时需要设置
     */
    private Boolean existed;

    /**
     * existedOption
     */
    private ExistedOption existedOption;

    /**
     * 
     */
    private String machineType;

    /**
     * 
     */
    private String instanceType;

    /**
     * 部署集 ID
     */
    private String deploySetID;

    /**
     * 多部署集 ID 列表
     */
    private List<String> deploySetIDs;

    /**
     * 自动快照策略ID
     */
    private String autoSnapshotID;

    /**
     * bbcOption
     */
    private BBCOption bbcOption;

    /**
     * hpasOption
     */
    private HPASOption hpasOption;

    /**
     * becOption
     */
    private BECOption becOption;

    /**
     * aiInfraOption
     */
    private AIInfraOption aiInfraOption;

    /**
     * ultraServerOption
     */
    private UltraServerOption ultraServerOption;

    /**
     * vpcConfig
     */
    private VPCConfig vpcConfig;

    /**
     * instanceResource
     */
    private InstanceResource instanceResource;

    /**
     * 新建BCC节点和已有节点需要重装系统时时需要设置 imageID 和 InstanceOS 二者中的其中一个. 优先使用 ImageID, 如果用户传入 InstanceOS 信息, 由后台计算 ImageID.
     */
    private String imageID;

    /**
     * instanceOS
     */
    private InstanceOS instanceOS;

    /**
     * 机器是否需要EIP
     */
    private Boolean needEIP;

    /**
     * 是否将该节点上的tag应用到与该节点绑定的其他资源上，例如cds盘，默认为false
     */
    private Boolean relationTag;

    /**
     * 
     */
    private String userData;

    /**
     * eipOption
     */
    private EIPOption eipOption;

    /**
     * 管理员密码. 不设置时将由系统自动生成. 已有BCC节点在不重装系统时必须设置. 密码要求8～32位字符, 仅限且必须包含字母、数字和指定符号 !@#$%^*()
     */
    private String adminPassword;

    /**
     * SSH Key ID
     */
    private String sshKeyID;

    /**
     * 节点计费方式，可选 [ Prepaid, Postpaid, bidding ]. 新建节点、托管型集群Master节点、Serverless节点默认且仅限为后付费. 已有节点支持预付费或后付费
     */
    private String instanceChargingType;

    /**
     * instancePreChargingOption
     */
    private InstancePreChargingOption instancePreChargingOption;

    /**
     * deleteOption
     */
    private DeleteOption deleteOption;

    /**
     * deployCustomConfig
     */
    private DeployCustomConfig deployCustomConfig;

    /**
     * 节点 Tag 列表.
     */
    private List<Tag> tags;

    /**
     * 节点 Label 列表. 后台会节点自动添加cluster-id和cluster-role两个label
     */
    private Map<String, String> labels;

    /**
     * 节点 Taint 列表
     */
    private List<Taint> taints;

    /**
     * 节点 annotations 列表
     */
    private Map<String, String> annotations;

    /**
     * 是否开启竞价，默认为 false
     */
    private Boolean bid;

    /**
     * bidOption
     */
    private BidOption bidOption;

    /**
     * 是否自动生成hostname domain
     */
    private Boolean isOpenHostnameDomain;

    /**
     * ehc集群ID
     */
    private String ehcClusterId;

    /**
     * iamRole
     */
    private IAMRole iamRole;

    /**
     * Kata 容器类型
     */
    private String kataType;

    /**
     * Kata 容器版本
     */
    private String kataVersion;

    /**
     * 是否开启 GPU 驱动检查
     */
    private Boolean checkGPUDriver;

    /**
     * NVIDIA Container Toolkit 组件版本
     */
    private String nvidiaContainerToolkitVersion;

    /**
     * XPU Container Toolkit 组件版本
     */
    private String xpuContainerToolkitVersion;

    /**
     * 节点缩容保护。设为 true 时在自动伸缩过程中被跳过
     */
    private Boolean scaleDownDisabled;

    public InstanceSpec setCceInstanceID(String cceInstanceID) {
        this.cceInstanceID = cceInstanceID;
        return this;
    }

    public String getCceInstanceID() {
        return this.cceInstanceID;
    }

    public InstanceSpec setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }

    public String getInstanceName() {
        return this.instanceName;
    }

    public InstanceSpec setRuntimeType(String runtimeType) {
        this.runtimeType = runtimeType;
        return this;
    }

    public String getRuntimeType() {
        return this.runtimeType;
    }

    public InstanceSpec setRuntimeVersion(String runtimeVersion) {
        this.runtimeVersion = runtimeVersion;
        return this;
    }

    public String getRuntimeVersion() {
        return this.runtimeVersion;
    }

    public InstanceSpec setClusterID(String clusterID) {
        this.clusterID = clusterID;
        return this;
    }

    public String getClusterID() {
        return this.clusterID;
    }

    public InstanceSpec setClusterRole(String clusterRole) {
        this.clusterRole = clusterRole;
        return this;
    }

    public String getClusterRole() {
        return this.clusterRole;
    }

    public InstanceSpec setInstanceGroupID(String instanceGroupID) {
        this.instanceGroupID = instanceGroupID;
        return this;
    }

    public String getInstanceGroupID() {
        return this.instanceGroupID;
    }

    public InstanceSpec setInstanceGroupName(String instanceGroupName) {
        this.instanceGroupName = instanceGroupName;
        return this;
    }

    public String getInstanceGroupName() {
        return this.instanceGroupName;
    }

    public InstanceSpec setMasterType(String masterType) {
        this.masterType = masterType;
        return this;
    }

    public String getMasterType() {
        return this.masterType;
    }

    public InstanceSpec setExisted(Boolean existed) {
        this.existed = existed;
        return this;
    }

    public Boolean getExisted() {
        return this.existed;
    }

    public InstanceSpec setExistedOption(ExistedOption existedOption) {
        this.existedOption = existedOption;
        return this;
    }

    public ExistedOption getExistedOption() {
        return this.existedOption;
    }

    public InstanceSpec setMachineType(String machineType) {
        this.machineType = machineType;
        return this;
    }

    public String getMachineType() {
        return this.machineType;
    }

    public InstanceSpec setInstanceType(String instanceType) {
        this.instanceType = instanceType;
        return this;
    }

    public String getInstanceType() {
        return this.instanceType;
    }

    public InstanceSpec setDeploySetID(String deploySetID) {
        this.deploySetID = deploySetID;
        return this;
    }

    public String getDeploySetID() {
        return this.deploySetID;
    }

    public InstanceSpec setDeploySetIDs(List<String> deploySetIDs) {
        this.deploySetIDs = deploySetIDs;
        return this;
    }

    public List<String> getDeploySetIDs() {
        return this.deploySetIDs;
    }

    public InstanceSpec setAutoSnapshotID(String autoSnapshotID) {
        this.autoSnapshotID = autoSnapshotID;
        return this;
    }

    public String getAutoSnapshotID() {
        return this.autoSnapshotID;
    }

    public InstanceSpec setBbcOption(BBCOption bbcOption) {
        this.bbcOption = bbcOption;
        return this;
    }

    public BBCOption getBbcOption() {
        return this.bbcOption;
    }

    public InstanceSpec setHpasOption(HPASOption hpasOption) {
        this.hpasOption = hpasOption;
        return this;
    }

    public HPASOption getHpasOption() {
        return this.hpasOption;
    }

    public InstanceSpec setBecOption(BECOption becOption) {
        this.becOption = becOption;
        return this;
    }

    public BECOption getBecOption() {
        return this.becOption;
    }

    public InstanceSpec setAiInfraOption(AIInfraOption aiInfraOption) {
        this.aiInfraOption = aiInfraOption;
        return this;
    }

    public AIInfraOption getAiInfraOption() {
        return this.aiInfraOption;
    }

    public InstanceSpec setUltraServerOption(UltraServerOption ultraServerOption) {
        this.ultraServerOption = ultraServerOption;
        return this;
    }

    public UltraServerOption getUltraServerOption() {
        return this.ultraServerOption;
    }

    public InstanceSpec setVpcConfig(VPCConfig vpcConfig) {
        this.vpcConfig = vpcConfig;
        return this;
    }

    public VPCConfig getVpcConfig() {
        return this.vpcConfig;
    }

    public InstanceSpec setInstanceResource(InstanceResource instanceResource) {
        this.instanceResource = instanceResource;
        return this;
    }

    public InstanceResource getInstanceResource() {
        return this.instanceResource;
    }

    public InstanceSpec setImageID(String imageID) {
        this.imageID = imageID;
        return this;
    }

    public String getImageID() {
        return this.imageID;
    }

    public InstanceSpec setInstanceOS(InstanceOS instanceOS) {
        this.instanceOS = instanceOS;
        return this;
    }

    public InstanceOS getInstanceOS() {
        return this.instanceOS;
    }

    public InstanceSpec setNeedEIP(Boolean needEIP) {
        this.needEIP = needEIP;
        return this;
    }

    public Boolean getNeedEIP() {
        return this.needEIP;
    }

    public InstanceSpec setRelationTag(Boolean relationTag) {
        this.relationTag = relationTag;
        return this;
    }

    public Boolean getRelationTag() {
        return this.relationTag;
    }

    public InstanceSpec setUserData(String userData) {
        this.userData = userData;
        return this;
    }

    public String getUserData() {
        return this.userData;
    }

    public InstanceSpec setEipOption(EIPOption eipOption) {
        this.eipOption = eipOption;
        return this;
    }

    public EIPOption getEipOption() {
        return this.eipOption;
    }

    public InstanceSpec setAdminPassword(String adminPassword) {
        this.adminPassword = adminPassword;
        return this;
    }

    public String getAdminPassword() {
        return this.adminPassword;
    }

    public InstanceSpec setSshKeyID(String sshKeyID) {
        this.sshKeyID = sshKeyID;
        return this;
    }

    public String getSshKeyID() {
        return this.sshKeyID;
    }

    public InstanceSpec setInstanceChargingType(String instanceChargingType) {
        this.instanceChargingType = instanceChargingType;
        return this;
    }

    public String getInstanceChargingType() {
        return this.instanceChargingType;
    }

    public InstanceSpec setInstancePreChargingOption(InstancePreChargingOption instancePreChargingOption) {
        this.instancePreChargingOption = instancePreChargingOption;
        return this;
    }

    public InstancePreChargingOption getInstancePreChargingOption() {
        return this.instancePreChargingOption;
    }

    public InstanceSpec setDeleteOption(DeleteOption deleteOption) {
        this.deleteOption = deleteOption;
        return this;
    }

    public DeleteOption getDeleteOption() {
        return this.deleteOption;
    }

    public InstanceSpec setDeployCustomConfig(DeployCustomConfig deployCustomConfig) {
        this.deployCustomConfig = deployCustomConfig;
        return this;
    }

    public DeployCustomConfig getDeployCustomConfig() {
        return this.deployCustomConfig;
    }

    public InstanceSpec setTags(List<Tag> tags) {
        this.tags = tags;
        return this;
    }

    public List<Tag> getTags() {
        return this.tags;
    }

    public InstanceSpec setLabels(Map<String, String> labels) {
        this.labels = labels;
        return this;
    }

    public Map<String, String> getLabels() {
        return this.labels;
    }

    public InstanceSpec setTaints(List<Taint> taints) {
        this.taints = taints;
        return this;
    }

    public List<Taint> getTaints() {
        return this.taints;
    }

    public InstanceSpec setAnnotations(Map<String, String> annotations) {
        this.annotations = annotations;
        return this;
    }

    public Map<String, String> getAnnotations() {
        return this.annotations;
    }

    public InstanceSpec setBid(Boolean bid) {
        this.bid = bid;
        return this;
    }

    public Boolean getBid() {
        return this.bid;
    }

    public InstanceSpec setBidOption(BidOption bidOption) {
        this.bidOption = bidOption;
        return this;
    }

    public BidOption getBidOption() {
        return this.bidOption;
    }

    public InstanceSpec setIsOpenHostnameDomain(Boolean isOpenHostnameDomain) {
        this.isOpenHostnameDomain = isOpenHostnameDomain;
        return this;
    }

    public Boolean getIsOpenHostnameDomain() {
        return this.isOpenHostnameDomain;
    }

    public InstanceSpec setEhcClusterId(String ehcClusterId) {
        this.ehcClusterId = ehcClusterId;
        return this;
    }

    public String getEhcClusterId() {
        return this.ehcClusterId;
    }

    public InstanceSpec setIamRole(IAMRole iamRole) {
        this.iamRole = iamRole;
        return this;
    }

    public IAMRole getIamRole() {
        return this.iamRole;
    }

    public InstanceSpec setKataType(String kataType) {
        this.kataType = kataType;
        return this;
    }

    public String getKataType() {
        return this.kataType;
    }

    public InstanceSpec setKataVersion(String kataVersion) {
        this.kataVersion = kataVersion;
        return this;
    }

    public String getKataVersion() {
        return this.kataVersion;
    }

    public InstanceSpec setCheckGPUDriver(Boolean checkGPUDriver) {
        this.checkGPUDriver = checkGPUDriver;
        return this;
    }

    public Boolean getCheckGPUDriver() {
        return this.checkGPUDriver;
    }

    public InstanceSpec setNvidiaContainerToolkitVersion(String nvidiaContainerToolkitVersion) {
        this.nvidiaContainerToolkitVersion = nvidiaContainerToolkitVersion;
        return this;
    }

    public String getNvidiaContainerToolkitVersion() {
        return this.nvidiaContainerToolkitVersion;
    }

    public InstanceSpec setXpuContainerToolkitVersion(String xpuContainerToolkitVersion) {
        this.xpuContainerToolkitVersion = xpuContainerToolkitVersion;
        return this;
    }

    public String getXpuContainerToolkitVersion() {
        return this.xpuContainerToolkitVersion;
    }

    public InstanceSpec setScaleDownDisabled(Boolean scaleDownDisabled) {
        this.scaleDownDisabled = scaleDownDisabled;
        return this;
    }

    public Boolean getScaleDownDisabled() {
        return this.scaleDownDisabled;
    }

    @Override
    public String toString() {
        return "InstanceSpec{" + "cceInstanceID=" + cceInstanceID + "\n" + "instanceName=" + instanceName + "\n" + "runtimeType=" + runtimeType + "\n" + "runtimeVersion="
                + runtimeVersion + "\n" + "clusterID=" + clusterID + "\n" + "clusterRole=" + clusterRole + "\n" + "instanceGroupID=" + instanceGroupID + "\n"
                + "instanceGroupName=" + instanceGroupName + "\n" + "masterType=" + masterType + "\n" + "existed=" + existed + "\n" + "existedOption=" + existedOption + "\n"
                + "machineType=" + machineType + "\n" + "instanceType=" + instanceType + "\n" + "deploySetID=" + deploySetID + "\n" + "deploySetIDs=" + deploySetIDs + "\n"
                + "autoSnapshotID=" + autoSnapshotID + "\n" + "bbcOption=" + bbcOption + "\n" + "hpasOption=" + hpasOption + "\n" + "becOption=" + becOption + "\n"
                + "aiInfraOption=" + aiInfraOption + "\n" + "ultraServerOption=" + ultraServerOption + "\n" + "vpcConfig=" + vpcConfig + "\n" + "instanceResource="
                + instanceResource + "\n" + "imageID=" + imageID + "\n" + "instanceOS=" + instanceOS + "\n" + "needEIP=" + needEIP + "\n" + "relationTag=" + relationTag + "\n"
                + "userData=" + userData + "\n" + "eipOption=" + eipOption + "\n" + "adminPassword=" + adminPassword + "\n" + "sshKeyID=" + sshKeyID + "\n"
                + "instanceChargingType=" + instanceChargingType + "\n" + "instancePreChargingOption=" + instancePreChargingOption + "\n" + "deleteOption=" + deleteOption + "\n"
                + "deployCustomConfig=" + deployCustomConfig + "\n" + "tags=" + tags + "\n" + "labels=" + labels + "\n" + "taints=" + taints + "\n" + "annotations=" + annotations
                + "\n" + "bid=" + bid + "\n" + "bidOption=" + bidOption + "\n" + "isOpenHostnameDomain=" + isOpenHostnameDomain + "\n" + "ehcClusterId=" + ehcClusterId + "\n"
                + "iamRole=" + iamRole + "\n" + "kataType=" + kataType + "\n" + "kataVersion=" + kataVersion + "\n" + "checkGPUDriver=" + checkGPUDriver + "\n"
                + "nvidiaContainerToolkitVersion=" + nvidiaContainerToolkitVersion + "\n" + "xpuContainerToolkitVersion=" + xpuContainerToolkitVersion + "\n"
                + "scaleDownDisabled=" + scaleDownDisabled + "\n" + "}";
    }

}