package cn.wnhyang.generator.util;

@lombok.Getter
@lombok.Setter
public class MyMbpGeneratorConfig {
    // ============== 新增：代码生成范围控制 ==============
    // 基础模块
    private boolean generateEntity = true;
    private boolean generateMapper = true;
    private boolean generateService = true;
    private boolean generateController = true;

    // 扩展模块
    private boolean generateDto = true;
    private boolean generateCreateVo = true;
    private boolean generateUpdateVo = true;
    private boolean generateVo = true;
    private boolean generatePageVo = true;
    private boolean generateConvert = true;


    // 快捷方法
    public MyMbpGeneratorConfig disableAllExtensions() {
        this.generateMapper = false;
        this.generateService = false;
        this.generateController = false;
        this.generateDto = false;
        this.generateCreateVo = false;
        this.generateUpdateVo = false;
        this.generateVo = false;
        this.generatePageVo = false;
        this.generateConvert = false;
        return this;
    }
}