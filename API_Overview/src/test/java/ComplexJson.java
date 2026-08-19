import files.payload;
import io.restassured.path.json.JsonPath;

public class ComplexJson {
   public static void main(String[] args) {
	   JsonPath js=new JsonPath(payload.CoursePrice());
	   int count=js.get("courses.size()");
	   int amount=js.getInt("dashboard.purchaseAmount");
	   //System.out.println(amount);
	   String course=js.getString("courses.title[2]");
	   System.out.println(course);
	   int sum=0;
	   for(int i=0;i<count;i++) {
		   String courses=js.getString("courses.title["+i+"]");
		   System.out.println(courses);
		   if(courses.equalsIgnoreCase("Cypress")) {
			   int specificvalue=js.getInt("courses.price["+i+"]");
			   System.out.println(specificvalue);
			   break;
		   }
//		   int pricevalue=js.getInt("courses.price["+i+"]");
//		   int copies=js.getInt("courses.copies["+i+"]");
//		   int totalAmount=pricevalue * copies;
//		   sum=sum+totalAmount;
//		   System.out.println(sum);
	   }
   }
}
