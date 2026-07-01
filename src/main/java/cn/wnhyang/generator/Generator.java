package cn.wnhyang.generator;

import cn.wnhyang.generator.model.MbpGeneratorConfig;
import cn.wnhyang.generator.util.MbpGeneratorUtil;
import cn.wnhyang.generator.util.MbpGeneratorUtil2;
import cn.wnhyang.generator.util.MyMbpGeneratorConfig;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author wnhyang
 * @date 2024/3/15
 **/
public class Generator {

    /**
     * 数据源
     */
    private static final String JDBC_URL = "jdbc:mysql://192.168.1.98:3306";

    /**
     * 数据库名
     */
    private static final String DATABASE = "erp";

    /**
     * 驱动类名
     */
    private static final String DRIVER_CLASS_NAME = "com.mysql.cj.jdbc.Driver";

    /**
     * 用户名
     */
    private static final String USERNAME = "root";

    /**
     * 密码
     */
    private static final String PASSWORD = "!Q>sL5KWq(_X";

    /**
     * 父包名
     */
    private static final String PARENT = "com.bizark.erp.api.entity.erp.scp.replenishment.plan";

    /**
     * 模块名
     */
    private static final String MODULE_NAME = "";

    /**
     * 表名
     */
    private static final List<String> TABLES = new ArrayList<>(
            Arrays.asList("scp_shipping_plan_logistics_base_config"));

    /**
     * 表前缀
     */
    private static final String TABLE_PREFIX = "scp_";

    /**
     * 作者
     */
    private static final String AUTHOR = "lindz";


    public static void main(String[] args) {
        MbpGeneratorConfig myConfig = new MbpGeneratorConfig()
                .setJdbcUrl(JDBC_URL).setDriverClassName(DRIVER_CLASS_NAME)
                .setUsername(USERNAME).setPassword(PASSWORD)
                .setDatabase(DATABASE).setTableNames(TABLES)
                .setTablePrefix(TABLE_PREFIX).setParent(PARENT)
                .setModuleName(MODULE_NAME).setAuthor(AUTHOR); // 只生成这三个模块

        MyMbpGeneratorConfig config = new MyMbpGeneratorConfig();
        config.setGenerateController(false);
        config.setGenerateConvert(false);
        config = config.disableAllExtensions();
        MbpGeneratorUtil2.generate(myConfig, config);
    }
}
