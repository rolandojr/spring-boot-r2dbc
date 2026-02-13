package org.example.springbootr2dbc.models;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Setter
@Table("user_tetis")
public class UserTetis {

    @Id
    private Integer id;

    @Column("user") // word reserved in sql, so we need to specify the column name
    private String user;

    private String tetis;

    private Boolean available;
}
