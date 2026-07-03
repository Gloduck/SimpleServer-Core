package cn.gloduck.api.entity.db;

import lombok.Data;

import java.util.Date;

@Data
public class User {
    private String id;

    private String username;

    private String password;

    private Date createDate;

    private Date updateDate;

    public static class Fileds {
        public static final String ID = "id";

        public static final String USERNAME = "username";

        public static final String PASSWORD = "password";

        public static final String CREATE_DATE = "createDate";

        public static final String UPDATE_DATE = "updateDate";
    }
}
