package JPTest;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class GroupingSamp {

	@Test(groups= {"smoke"})
	public void t2() {
		System.out.println("T2 ");
	}
	@Test(groups= {"sanity"})
	public void t3() {
		System.out.println("T3 ");
	}
	@Test(groups= {"smoke"})
	public void t4() {
		System.out.println("T4 ");
	}
	@Test(groups= {"regression"})
	public void t5() {
		System.out.println("T5 ");
	}
	@Test(groups= {"sanity"})
	public void t6() {
		System.out.println("T6 ");
	}
	
	@Test(groups= {"regression,smoke"})
	public void t7() {
		System.out.println("T7 ");
	}
}
