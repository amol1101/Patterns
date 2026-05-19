/*----------------
*****
****
***
**
*
----------------
11111
2222
333
44
5
----------------
55555
4444
333
22
1
----------------
12345
1234
123
12
1
----------------
12345
2345
345
45
5
----------------
54321
4321
321
21
1
----------------
54321
5432
543
54
5
----------------
AAAAA
BBBB
CCC
DD
E
----------------
ABCDE
ABCD
ABC
AB
A
----------------
ABCDE
BCDE
CDE
DE
E
----------------
edcba
edcb
edc
ed
e
----------------
edcba
dcba
cba
ba
a


*/
class Example5 {
	public static void main(String[] args) {
	
		System.out.println("----------------");
		for(int i=5;i>=1;i--){
			for(int j=i;j>=1;j--){
				System.out.print("*");
			}
			System.out.println();
		}

		System.out.println("----------------");
		for(int i=1;i<=5;i++){
			for(int j=5;j>=i;j--){
				System.out.print(i);
			}
			System.out.println();
		}

		System.out.println("----------------");
		for(int i=5;i>=1;i--){
			for(int j=i;j>=1;j--){
				System.out.print(i);
			}
			System.out.println();
		}

		System.out.println("----------------");
		for(int i=5;i>=1;i--){
			for(int j=1;j<=i;j++){
				System.out.print(j);
			}
			System.out.println();
		}
		System.out.println("----------------");
		for(int i=1;i<=5;i++){
			for(int j=i;j<=5;j++){
				System.out.print(j);
			}
			System.out.println();
		}
		System.out.println("----------------");
		for(int i=5;i>=1;i--){
			for(int j=i;j>=1;j--){
				System.out.print(j);
			}
			System.out.println();
		}

		System.out.println("----------------");
		for(int i=1;i<=5;i++){
			for(int j=5;j>=i;j--){
				System.out.print(j);
			}
			System.out.println();
		}
	 
		System.out.println("----------------");
		for(int i =1;i<=5;i++){
			for(int j=5;j>=i;j--){
				System.out.print((char)(64+i));
			}
			System.out.println();
		}

		System.out.println("----------------");
		for(int i=5;i>=1;i--){
			for(int j=1;j<=i;j++){
				System.out.print((char)(64+j));
			}
			System.out.println();
		}

		System.out.println("----------------");
		for(int i=1;i<=5;i++){
			for(int j=i;j<=5;j++){
				System.out.print((char)(64+j));
			}
			System.out.println();
		}

		System.out.println("----------------");
		for(int i=1;i<=5;i++){
			for(int j=5;j>=i;j--){
				System.out.print((char)(96+j));
			}
			System.out.println();
		}

		System.out.println("----------------");
		for(int i=5;i>=1;i--){
			for(int j=i;j>=1;j--){
				System.out.print((char)(96+j));
			}
			System.out.println();
		}











		


	}
}