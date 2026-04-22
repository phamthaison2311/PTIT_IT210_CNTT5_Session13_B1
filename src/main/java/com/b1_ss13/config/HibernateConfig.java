package com.b1_ss13.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.hibernate.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import java.util.Properties;
import javax.sql.DataSource;

/**
 * 1. Tại sao thiếu hibernate.dialect lại khiến Hibernate không khởi động?
 * Hibernate là một framework ORM (Object-Relational Mapping) hỗ trợ nhiều hệ quản trị cơ sở dữ liệu khác nhau
 * (MySQL, PostgreSQL, Oracle, SQL Server...). Mỗi cơ sở dữ liệu có một "ngôn ngữ" SQL riêng biệt
 * (cú pháp phân trang, kiểu dữ liệu, hàm hệ thống...).
 *
 * Vai trò của Dialect: Nó đóng vai trò như một "thông dịch viên".
 * Nếu không có hibernate.dialect, Hibernate sẽ không biết phải dịch các câu truy vấn HQL (Hibernate Query Language)
 * sang cú pháp SQL của hệ quản trị cơ sở dữ liệu nào, dẫn đến việc không thể thiết lập kết nối và báo lỗi.
 */

@Configuration
@EnableTransactionManagement
public class HibernateConfig {
    @Bean
    public LocalSessionFactoryBean sessionFactory(DataSource dataSource) {
        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();
        sessionFactory.setDataSource(dataSource);
        sessionFactory.setPackagesToScan("com.pharmacy.entity");
        Properties props = new Properties();
        props.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
        props.put("hibernate.hbm2ddl.auto", "update");
        props.put("hibernate.show_sql", "true");
        props.put("hibernate.format_sql", "true");

        sessionFactory.setHibernateProperties(props);
        return sessionFactory;
    }
}
