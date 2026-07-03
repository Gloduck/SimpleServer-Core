package cn.gloduck.api.dao;

import cn.gloduck.api.ApplicationContext;
import cn.gloduck.api.entity.db.User;
import cn.gloduck.db.CsvDbFactory;
import cn.gloduck.db.converter.CsvJsonBasedConverter;

import java.util.Arrays;

public class CsvDbFactoryPool {
    public static final CsvDbFactory clipboard = new CsvDbFactory(
            ApplicationContext.resolveApplicationDirectory().resolve("db").resolve("clipboard").toString(),
            new CsvJsonBasedConverter()
    );

    public static void init() {
        clipboard.createDbIfNotExists(User.class.getSimpleName(), Arrays.asList(
                User.Fileds.ID,
                User.Fileds.PASSWORD,
                User.Fileds.USERNAME,
                User.Fileds.CREATE_DATE,
                User.Fileds.UPDATE_DATE
        ));
    }
}
