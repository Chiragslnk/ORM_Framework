import kalia.balia.*;
import com.orm.framework.*;
import com.orm.exceptions.*;
class TestUpdate
{
public static void main(String gg[])
{
try
{
Department d=new Department(Integer.parseInt(gg[0]),gg[1]);
ORMFramework ormFramework;
ormFramework=ORMFramework.getInstance();
System.out.println(ormFramework);
ormFramework.update(d);
System.out.println("Department updated");
}catch(ORMException ormException)
{
ormException.printStackTrace();
//System.out.println(ormException);
}
}
}