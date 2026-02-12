package web.config;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

@Configuration
@EnableTransactionManagement
public class JpaConfig {

    // Лучше вынести в properties, но для учебного проекта можно так
    private static final String DB_URL =
            "jdbc:mysql://localhost:3306/testdb"
                    + "?useSSL=false"
                    + "&allowPublicKeyRetrieval=true"
                    + "&serverTimezone=UTC"
                    + "&characterEncoding=" + StandardCharsets.UTF_8.name()
                    + "&useUnicode=true";

    private static final String DB_USER = "app";
    private static final String DB_PASS = "app";

    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        ds.setUrl(DB_URL);
        ds.setUsername(DB_USER);
        ds.setPassword(DB_PASS);
        return ds;
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(DataSource dataSource) {
        LocalContainerEntityManagerFactoryBean emf = new LocalContainerEntityManagerFactoryBean();
        emf.setDataSource(dataSource);

        // твои сущности
        emf.setPackagesToScan("web.model");

        HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
        // можно оставить, можно убрать — ниже всё равно задаём свойства
        vendorAdapter.setShowSql(true);
        // vendorAdapter.setGenerateDdl(true); // опционально
        emf.setJpaVendorAdapter(vendorAdapter);

        Properties props = getProperties();

        emf.setJpaProperties(props);
        return emf;
    }

    private static Properties getProperties() {
        Properties props = new Properties();

        // Hibernate 6 сам обычно определяет диалект по метаданным,
        // но оставим явно, чтобы было предсказуемо.
        props.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");

        // update для учебного проекта ок
        props.put("hibernate.hbm2ddl.auto", "update");

        // Логи SQL
        props.put("hibernate.show_sql", "true");
        props.put("hibernate.format_sql", "true");

        // Чтобы точно корректно работало с транзакциями в Spring
        props.put("hibernate.current_session_context_class",
                "org.springframework.orm.hibernate5.SpringSessionContext");
        return props;
    }

    @Bean
    public JpaTransactionManager transactionManager(EntityManagerFactory emf) {
        return new JpaTransactionManager(emf);
    }
}
