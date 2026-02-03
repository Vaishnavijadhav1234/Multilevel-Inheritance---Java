class Multilevel_base{

	public void show()
	{
		System.out.println("This is a multilevel inheritance base class or Parent class");
	}
	
}
class Multilevel_child1 extends Multilevel_base{

	public void put()
	{
		System.out.println("This is a multilevel inheritance child class 1");
	}
	
}
class Multilevel_child2 extends Multilevel_child1{

	public void putdata()
	{
		System.out.println("This is a multilevel inheritance child class 2");
	}
	
}
class Multilevel_inheritance 
{

	public static void main(String args[])
	{
		Multilevel_child2  s=new Multilevel_child2 ();
		s.show();
		s.put();
		s.putdata();
		
		
	}
}