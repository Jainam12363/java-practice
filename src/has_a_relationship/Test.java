package has_a_relationship;

public class Test {

	public static void main(String[] args) {
		
		Student stu = new Student();
		stu.setRollno(101);
		stu.setName("Jainam");
		stu.setMobno(12345);
		stu.setGender("male");
		
		Address ad = new Address();
		ad.setCityname("pune");
		ad.setAreaname("Nigdi");
		ad.setPincode(411052);
		
		LocalAddress localAddress=new LocalAddress();
		localAddress.setHouseNumber(1001);
		
		PermanentAddress permanentAddress=new PermanentAddress();
		permanentAddress.setLandmark("ABC");
		
		stu.setAdr(ad);
		ad.setLocaladdress(localAddress);
		ad.setPermanentAddress(permanentAddress);
		
		System.out.println(stu.getRollno());
		System.out.println(stu.getName());
		System.out.println(stu.getMobno());
		System.out.println(stu.getGender());
		System.out.println("============");
		System.out.println(stu.getAdr().getAreaname());
		System.out.println(stu.getAdr().getCityname());
		System.out.println(stu.getAdr().getPincode());
		
		int houseNumber= stu.getAdr().getLocaladdress().getHouseNumber();
		String landmark = stu.getAdr().getPermanentAddress().getLandmark();
		
		System.out.println("========");
		System.out.println(houseNumber);
		System.out.println(landmark);
		
	}

}
