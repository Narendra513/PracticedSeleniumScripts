package JPTest;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ExampleOnDataProvider {

	@Test(dataProvider = "dp",enabled=false)
	public void method1(String fname, String lname) {
		System.out.println(fname);
		System.out.println(lname);
	}
	
	@Test(dataProvider = "stringDP")
	public void method2(String fname) {
		System.out.println(fname);
	}

	@DataProvider(name = "dp")
	public Object[][] dd() {
		Object[][] data = new Object[2][2];
		data[0][0] = "Narendra";
		data[0][1] = "Bonela";
		return data;
	}
	
	@DataProvider(name="stringDP")
	public String[] dd1() {
		String[] names= {"abc","xyz","qwerrty"};
		return names;
		
	}
}
