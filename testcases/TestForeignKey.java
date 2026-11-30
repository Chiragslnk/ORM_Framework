import com.orm.db.*;
import java.util.*;
import java.sql.*;
class ForeignKeyMapping
{
private String parentTableName; 
private Map<String, ForeignKeyColumnMapping> columnMappingsMap;
}
class TestForeignKey
{
public static void main(String gg[])
{
try
{
 Map<String, String> columnsMap = new HashMap<>(); 
 Map<String, ForeignKeyMapping> foreignKeysMap = new HashMap<>();
Connection connection = DBConnector.connect(); 
DatabaseMetaData databaseMetaData = connection.getMetaData();
ResultSet foreignKeysResultSet; 
foreignKeysResultSet = databaseMetaData.getImportedKeys(connection.getCatalog(), null, "bill");
int keySequence;
String foreignKeyName;
String foreignKeyColumnName;
String foreignKeyTableName;
String parentTableName;
String parentTableColumnName;
if(foreignKeysResultSet != null)
{
while(foreignKeysResultSet.next())
{
parentTableName = foreignKeysResultSet.getString("PKTABLE_NAME"); 
parentTableColumnName = foreignKeysResultSet.getString("PKCOLUMN_NAME"); 
foreignKeyTableName = foreignKeysResultSet.getString("FKTABLE_NAME"); 
foreignKeyColumnName = foreignKeysResultSet.getString("FKCOLUMN_NAME"); 
keySequence = foreignKeysResultSet.getInt("KEY_SEQ"); 
foreignKeyName = foreignKeysResultSet.getString("FK_NAME"); 
columnsMap.put(foreignKeyColumnName, foreignKeyName); 
System.out.println(foreignKeyName + "," + keySequence + "," + foreignKeyTableName + "," + foreignKeyColumnName + "," + parentTableName + "," + parentTableColumnName);
}
foreignKeysResultSet.close();
}
connection.close();
System.out.println("Connection test successful");
}
catch(SQLException sqlException)
{
System.out.println("SQL Exception: " + sqlException.getMessage());
}
}
}