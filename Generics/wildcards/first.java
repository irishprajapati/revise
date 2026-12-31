package Generics.wildcards;

import java.util.ArrayList;
import java.util.List;

public class first {

    void main() {
        List<PostgreSQL> postgreSQLs = new ArrayList<>();
        postgreSQLs.add(new PostgreSQL());
        // postgreSQLs.add(new PostgreSQL());
        List<Data> datas = new ArrayList<>();
        datas.add(new Data());
        // datas.add(new Data());
        // datas.add(new Data());
        //fun(datas);
        //call(PostgreSQL);

    }

    //public <T> void printArrayList(ArrayList<?> `1List)
    void fun(List<Data> datas) {
        for (Data data : datas) {
            data.ConnectionBuild();
        }

    }

    static void call(List<?> values) {
        for (Object obj : values) {
            System.out.println(obj.getClass().getName());
        }
    }
}

class Data {

    void ConnectionBuild() {
        System.out.println("Connection build successful");
    }

    void ConnectionFailed() {
        System.out.println("Connection failed");
    }

}

class PostgreSQL extends Data {

    public void Connect() {
        System.out.println("Connected to PostgreSQL");
    }

    void buildFailed() {
        System.out.println("Build failed");
    }
}
