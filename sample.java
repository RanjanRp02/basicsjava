import java.util.*;
class sample
{
	public static void main(String args[])
	{
		Vector<Integer>v=new Vector<>(3);
		v.addElement(10);
		v.addElement(20);
		v.addElement(30);
		v.addElement(40);
		System.out.println("vector element:"+v);
		System.out.println("size:"+size(3));
		System.out.println("capacity:"+v.capacity(3));
		System.out.println("removed element:"+v.remove(3));
		System.out.println("element at first index:"+