package box1;

public class Test {
	public static void main(String[] args) {
		String a = "java";
		String b = "java";
		
		System.out.println(a==b);
		
		System.out.println(a.equals(b));
		
		System.out.println("------------");
		
		String v1 = new String("java");
		String v2 = new String("java");
		
		System.out.println(v1.equals(v2));
		
		System.out.println(v1 == v2);
		
		System.out.println("------------------");
		
		String s1 = new String("Java");
		String s2 = "Java";
		
		System.out.println(s1.equals(s2));
		System.out.println(s1 == s2);
		
		
		
		
	}
}
