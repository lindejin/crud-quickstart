package cn.wnhyang.generator.util;

import cn.wnhyang.generator.model.MbpGeneratorConfig;
import cn.wnhyang.generator.mybatis.BaseMapperX;
import cn.wnhyang.generator.pojo.BaseDO;
import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.TemplateConfig;
import com.baomidou.mybatisplus.generator.config.TemplateType;
import com.baomidou.mybatisplus.generator.config.builder.CustomFile;
import com.baomidou.mybatisplus.generator.config.rules.DateType;
import com.baomidou.mybatisplus.generator.config.rules.NamingStrategy;
import com.baomidou.mybatisplus.generator.engine.VelocityTemplateEngine;
import com.bizark.erp.common.core.domain.BaseInfoEntity;

import java.util.*;

/**
 * @author wnhyang
 * @date 2024/5/22
 **/
public class MbpGeneratorUtil2 {

    private static final String OUTPUT_PATH = System.getProperty("user.dir");

    private MbpGeneratorUtil2() {
    }


    public static void generate(MbpGeneratorConfig baseConfig,MyMbpGeneratorConfig config) {
        //1、配置数据源
        FastAutoGenerator.create(baseConfig.getFullJdbcUrl(), baseConfig.getUsername(), baseConfig.getPassword())
                //2、全局配置
                .globalConfig(builder -> {
                    builder.disableOpenDir() // 禁止打开输出目录 默认 true
                            .outputDir(OUTPUT_PATH + "/src/main/java")   // 设置输出路径：项目的 java 目录下
                            .author(baseConfig.getAuthor()) // 设置作者名p
                            // .enableKotlin() //开启 kotlin 模式 默认false
                             .enableSwagger()   // 开启 swagger 模式 默认false
                            .dateType(DateType.TIME_PACK)   // 定义生成的实体类中日期的类型 TIME_PACK=LocalDateTime;ONLY_DATE=Date;
                            .commentDate("yyyy/MM/dd"); // 注释日期 默认值 yyyy-MM-dd
                })
                //3、包配置
                .packageConfig(builder -> {
                    builder.parent(baseConfig.getParent()) // 父包名 默认值 com.baomidou
                            .moduleName(baseConfig.getModuleName());   // 父包模块名 默认值 无
                    Map<OutputFile, String> pathInfo = new HashMap<>();
                    if (config.isGenerateEntity()) {
                        builder.entity("entity");   // Entity 包名 默认值 entity
                    }else {
                        pathInfo.put(OutputFile.entity,null);
                    }
                    if (config.isGenerateService()) {
                        builder.service("service"); //Service 包名 默认值 service
                        builder.serviceImpl("service.impl"); // Service Impl 包名 默认值:service.impl
                    }else {
                        pathInfo.put(OutputFile.service,null);
                        pathInfo.put(OutputFile.serviceImpl,null);
                    }

                    if (config.isGenerateMapper()) {
                        builder.mapper("mapper") ;  // Mapper 包名 默认值 mapper
                        builder.xml("mapper") ; // Mapper XML 包名 默认值 mapper.xml
                        builder.pathInfo(Collections.singletonMap(OutputFile.xml, OUTPUT_PATH + "/src/main/resources/mapper"));    //配置 mapper.xml 路径信息：项目的 resources 目录下
                    }else {
                        pathInfo.put(OutputFile.mapper,null);
                        pathInfo.put(OutputFile.xml,null);
                    }
                    if (config.isGenerateController()) {
                        builder.controller("controller"); // Controller 包名 默认值 controller
                    }else {
                        pathInfo.put(OutputFile.controller,null);
                    }


                })
                //4、模版配置
                .templateConfig(builder -> {
//
//                    builder.entity("/templates/entity.java")
//                            .service("/templates/service.java")
//                            .serviceImpl("/templates/serviceImpl.java")
//                            .mapper("/templates/mapper.java")
//                            .xml("/templates/mapper.xml")
//                            .controller("/templates/controller.java");
                    TemplateConfig.Builder templateBuilder = builder;
                    // 保持您的原有模板配置风格，但添加条件判断
                    if (config.isGenerateEntity()) {
                        templateBuilder.entity("/templates/entity.java");
                    } else {
                        templateBuilder.disable(TemplateType.ENTITY);
                        templateBuilder.entity(null);
                    }

                    if (config.isGenerateService()) {
                        templateBuilder.service("/templates/service.java")
                                .serviceImpl("/templates/serviceImpl.java");
                    } else {
                        templateBuilder.disable(TemplateType.SERVICE)
                                .disable(TemplateType.SERVICE_IMPL);
                        templateBuilder.service(null);
                        templateBuilder.serviceImpl(null);
                    }

                    if (config.isGenerateMapper()) {
                        templateBuilder.mapper("/templates/mapper.java")
                                .xml("/templates/mapper.xml");
                    } else {
                        templateBuilder.disable(TemplateType.MAPPER)
                                .disable(TemplateType.XML);
                        templateBuilder.mapper(null);
                        templateBuilder.xml(null);
                    }

                    if (config.isGenerateController()) {
                        templateBuilder.controller("/templates/controller.java");
                    } else {
                        templateBuilder.disable(TemplateType.CONTROLLER);
                    }
                })
                //5、策略配置
                .strategyConfig(builder -> {
                    builder.addInclude(baseConfig.getTableNames()) // 设置需要生成的数据表名
                            .addTablePrefix(baseConfig.getTablePrefix().split(",")); // 设置过滤表前缀

                            //5.1、实体类策略配置
                    // ============== 实体类策略 ==============
                    if (config.isGenerateEntity()) {
                        builder.entityBuilder()
                                .enableFileOverride() // 覆盖entity
                                .superClass(BaseInfoEntity.class)
                                //.disableSerialVersionUID()  // 禁用生成 serialVersionUID 默认值 true
                                .enableLombok() // 开启 Lombok 默认值:false
                                .enableTableFieldAnnotation()       // 开启生成实体时生成字段注解 默认值 false
                                .logicDeleteColumnName("deleted")   // 逻辑删除字段名
                                .naming(NamingStrategy.underline_to_camel)  //数据库表映射到实体的命名策略：下划线转驼峰命
                                .columnNaming(NamingStrategy.underline_to_camel)    // 数据库表字段映射到实体的命名策略：下划线转驼峰命
                                // .addSuperEntityColumns("creator", "create_time", "updater", "update_time")
                                // .addTableFills(
                                //  new Column("creator", FieldFill.INSERT),
                                //  new Column("updater", FieldFill.INSERT_UPDATE)
                                // )   // 添加表字段填充，"create_time"字段自动填充为插入时间，"modify_time"字段自动填充为插入修改时间
                                .formatFileName("%s");
                    }else {
                        builder.entityBuilder().disable();
                    }


                            //5.2、Mapper策略配置
                    // ============== Mapper策略 ==============
                    if (config.isGenerateMapper()) {
                        builder.mapperBuilder()
                                .enableFileOverride() // 覆盖mapper
                                .superClass(BaseMapperX.class)   // 设置父类
                                .mapperAnnotation(org.apache.ibatis.annotations.Mapper.class)      // 开启 @Mapper 注解
                                // .enableBaseResultMap() //启用 BaseResultMap 生成
                                .formatMapperFileName("%sMapper")   // 格式化 mapper 文件名称
                                .formatXmlFileName("%sMapper"); // 格式化 Xml 文件名称
                    }else {
                        builder.mapperBuilder().disable();
                    }


                            //5.3、service 策略配置
                    // ============== Service策略 ==============
                    if (config.isGenerateService()) {
                        builder.serviceBuilder()
                                .enableFileOverride() // 覆盖service
                                .formatServiceFileName("%sService") // 格式化 service 接口文件名称，%s进行匹配表名，如 UserService
                                .formatServiceImplFileName("%sServiceImpl"); // 格式化 service 实现类文件名称，%s进行匹配表名，如 UserServiceImpl
                    }else {
                        builder.serviceBuilder().disable();
                    }

                            //5.4、Controller策略配置
                    // ============== Controller策略 ==============
                    if (config.isGenerateController()) {
                        builder.controllerBuilder()
                                .enableFileOverride() // 覆盖controller
                                .enableRestStyle()  // 开启生成 @RestController 控制器
                                //.enableHyphenStyle() //开启驼峰转连字符 默认false
                                .formatFileName("%sController"); // 格式化 Controller 类文件名称，%s进行匹配表名，如 UserController
                    }else {
                        builder.controllerBuilder().disable();
                    }
                })
                //6、自定义配置
                .injectionConfig(consumer -> {

//                    Map<String, Object> customMap = new HashMap<>();
//                    customMap.put("dto", baseConfig.getParent() + ".dto");
//                    customMap.put("create", baseConfig.getParent() + ".vo.create");
//                    customMap.put("update", baseConfig.getParent() + ".vo.update");
//                    customMap.put("vo", baseConfig.getParent() + ".vo");
//                    customMap.put("page", baseConfig.getParent() + ".vo.page");
//                    customMap.put("convert", baseConfig.getParent() + ".convert");

                    Map<String, Object> customMap = new HashMap<>();
                    // 条件添加包路径
                    if (config.isGenerateDto()) {
                        customMap.put("dto", baseConfig.getParent() + ".dto");
                    }
                    if (config.isGenerateCreateVo()) {
                        customMap.put("create", baseConfig.getParent() + ".vo.create");
                    }
                    if (config.isGenerateUpdateVo()) {
                        customMap.put("update", baseConfig.getParent() + ".vo.update");
                    }
                    if (config.isGenerateVo()) {
                        customMap.put("vo", baseConfig.getParent() + ".vo");
                    }
                    if (config.isGeneratePageVo()) {
                        customMap.put("page", baseConfig.getParent() + ".vo.page");
                    }
                    if (config.isGenerateConvert()) {
                        customMap.put("convert", baseConfig.getParent() + ".convert");
                    }

                    consumer.customMap(customMap);
                    // DTO
//                    List<CustomFile> customFiles = new ArrayList<>();
//                    customFiles.add(new CustomFile.Builder().packageName("dto").fileName("DTO.java")
//                            .templatePath("/templates/dto/DTO.java.vm").enableFileOverride().build());
//                    customFiles.add(new CustomFile.Builder().packageName("vo/create").fileName("CreateVO.java")
//                            .templatePath("/templates/vo/CreateVO.java.vm").enableFileOverride().build());
//                    customFiles.add(new CustomFile.Builder().packageName("vo/update").fileName("UpdateVO.java")
//                            .templatePath("/templates/vo/UpdateVO.java.vm").enableFileOverride().build());
//                    customFiles.add(new CustomFile.Builder().packageName("vo").fileName("VO.java")
//                            .templatePath("/templates/vo/VO.java.vm").enableFileOverride().build());
//                    customFiles.add(new CustomFile.Builder().packageName("vo/page").fileName("PageVO.java")
//                            .templatePath("/templates/vo/PageVO.java.vm").enableFileOverride().build());
//                    customFiles.add(new CustomFile.Builder().packageName("convert").fileName("Convert.java")
//                            .templatePath("/templates/convert/Convert.java.vm").enableFileOverride().build());
//                    consumer.customFile(customFiles);

                    // 条件添加自定义文件
                    List<CustomFile> customFiles = new ArrayList<>();

                    if (config.isGenerateDto()) {
                        customFiles.add(new CustomFile.Builder().packageName("dto").fileName("DTO.java")
                                .templatePath("/templates/dto/DTO.java.vm").enableFileOverride().build());
                    }

                    if (config.isGenerateCreateVo()) {
                        customFiles.add(new CustomFile.Builder().packageName("vo/create").fileName("CreateVO.java")
                                .templatePath("/templates/vo/CreateVO.java.vm").enableFileOverride().build());
                    }

                    if (config.isGenerateUpdateVo()) {
                        customFiles.add(new CustomFile.Builder().packageName("vo/update").fileName("UpdateVO.java")
                                .templatePath("/templates/vo/UpdateVO.java.vm").enableFileOverride().build());
                    }

                    if (config.isGenerateVo()) {
                        customFiles.add(new CustomFile.Builder().packageName("vo").fileName("VO.java")
                                .templatePath("/templates/vo/VO.java.vm").enableFileOverride().build());
                    }

                    if (config.isGeneratePageVo()) {
                        customFiles.add(new CustomFile.Builder().packageName("vo/page").fileName("PageVO.java")
                                .templatePath("/templates/vo/PageVO.java.vm").enableFileOverride().build());
                    }

                    if (config.isGenerateConvert()) {
                        customFiles.add(new CustomFile.Builder().packageName("convert").fileName("Convert.java")
                                .templatePath("/templates/convert/Convert.java.vm").enableFileOverride().build());
                    }
                    consumer.customFile(customFiles);
                })
                //7、模板
                .templateEngine(new VelocityTemplateEngine())

                /*
                    .templateEngine(new VelocityTemplateEngine())
                    .templateEngine(new FreemarkerTemplateEngine())
                    .templateEngine(new BeetlTemplateEngine())
                */

                //8、执行
                .execute();
    }

}
