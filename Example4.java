/* 

*
* *
* * *
* * * *
* * * * *
----------------
1
22
333
4444
55555
----------------
1
12
123
1234
12345
----------------
1
21
321
4321
54321
----------------
5
54
543
5432
54321
----------------
5
45
345
2345
12345
----------------
5
44
333
2222
11111

----------------
A
AB
ABC
ABCD
ABCDE
----------------
A
BB
CCC
DDDD
EEEEE
----------------
a
ab
abc
abcd
abcde
----------------
a
bb
ccc
dddd
eeeee



*/

class Example4 {
	public static void main(String[] args) {
		
		System.out.println("----------------");
		for(int i =1; i<=5;i++){
			for(int j=1;j<=i;j++){
				System.out.print("*"+" ");
			}
			System.out.println("");
		}
		System.out.println("----------------");
	

		for(int i =1;i<=5;i++){
			for(int j=1;j<=i;j++){
				System.out.print(i);
			}
			System.out.println();
		}
		System.out.println("----------------");
		for(int i=1; i<=5 ; i++){
			for(int j =1 ;j<=i;j++){
			System.out.print(j);
			}
			System.out.println();
		}	
		System.out.println("----------------");
		for(int i=1; i<=5 ; i++){
			for(int j =i;j>=1;j--){
			System.out.print(j);
			}
			System.out.println();
		}
		System.out.println("----------------");
		for(int i=5 ;i>=1;i--){
			for(int j=5;j>=i ;j--){
			System.out.print(j);
			}
			System.out.println();

		}
		System.out.println("----------------");
		for(int i =5;i>=1;i--){
			for(int j=i; j<=5;j++)
			{	
			System.out.print(j);
			}
			System.out.println();
		}
		System.out.println("----------------");

		for(int i=5;i>=1;i--){
			for(int j =i;j<=5;j++){
				System.out.print(i);
			}
			System.out.println();
		}
		System.out.println("----------------");

		int num = 64;
		for(int i =1;i<=5;i++){
			for(int j=1;j<=i;j++){
				System.out.print((char)(num+j));
			}
				System.out.println();
		}
		System.out.println("----------------");
		int num1 = 64;
		for(int i =1;i<=5;i++){
			for(int j=1;j<=i;j++){
				System.out.print((char)(num1+i));
			}
				System.out.println();
		}

			System.out.println("----------------");
		int num2 = 96;
		for(int i=1;i<=5;i++){
			for(int j=1;j<=i;j++){
				System.out.print((char)(num2+j));
			}
			System.out.println();
		}
		System.out.println("----------------");
		int num3 = 96;
		for(int i=1;i<=5;i++){
			for(int j=1;j<=i;j++){
				System.out.print((char)(num3+i));
			}
			System.out.println();
		}
	
		System.out.println("----------------");

		for(int i =5;i>=1;i--){
			for(int j =i;j<=5;j++){
				System.out.print((char)(96+i));
			}
			System.out.println();
		}
		System.out.println("----------------");

		for(int i=5;i>=1;i--){
			for(int j=i;j<=5;j++)
			{
				System.out.print((char)(96+j));
			}
			System.out.println();
		}
		
		




	

	}
}