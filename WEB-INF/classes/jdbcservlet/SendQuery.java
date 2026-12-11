package jdbcservlet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SendQuery {
        //使用するSQL、ユーザー名、パスワードを定数として定義
    
    public static final String user = "info";
    public static final String pass = "pro";

    
    public static List<?> getQueryResultList(String sql){
        //取得結果を格納するListを用意
        List<List<String>> queryResultList = new ArrayList<>();
        //JDBC関連の変数を宣言
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        //JDBCドライバのロード
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            //データベースへ接続し、SQLを実行   
            conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl",user,pass);
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            //取得したデータをListに格納
            while (rs.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    ArrayList<String> record = new ArrayList<>();
                    record.add(rs.getString(i));
                    //recordをListに追加
                    queryResultList.add(record);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("DB接続に失敗しました。");   
        
        } catch (ClassNotFoundException e) {
            e.printStackTrace(); 
            System.out.println("JDBCドライバのロードに失敗しました。");
        }finally {
            try {
                rs.close();
                stmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return queryResultList;
    }


}
