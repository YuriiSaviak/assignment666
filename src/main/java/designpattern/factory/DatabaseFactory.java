package designpattern.factory;


public final class DatabaseFactory {

    private DatabaseFactory() {

    }

    public static Database createDatabase(DatabaseType databaseType) {
        return switch (databaseType) {
            case SQL_SERVER -> new SqlServerDatabase();
            case ORACLE -> new OracleDatabase();
        };
    }
}
