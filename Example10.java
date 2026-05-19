/*
--------------------Ex.1------------------------
ABCDE
FGHI
JKL
MN
O
--------------------Ex.2------------------------
ONMLK
JIHG
FED
CB
A
--------------------Ex.3------------------------
EDCBA
IHGF
LKJ
NM
O
--------------------Ex.4------------------------
KLMNO
GHIJ
DEF
BC
A
--------------------Ex.5------------------------
AFJMO
BGKN
CHL
DI
E
--------------------Ex.6------------------------
EILNO
DHKM
CGJ
BF
A
--------------------Ex.7------------------------
ONLIE
MKHD
JGC
FB
A
*/
class Example10{
	public static void main(String[] args) {
		int n=5;
		System.out.println("--------------------Ex.1------------------------");
		int count=1;
		for(int i=1;i<=n;i++){
			for(int j=i;j<=n;j++){
				System.out.print((char)(count++ +64));
			}
			System.out.println();
		}
		System.out.println("--------------------Ex.2------------------------");
		count =n*(n+1)/2;
		for(int i=1;i<=n;i++){
			for(int j=i;j<=n;j++){
				System.out.print((char)(count-- + 64));
			}
			System.out.println();
		}
		System.out.println("--------------------Ex.3------------------------");
		count =n;
		for(int i=n;i>=1;i--){
			int c=count;
			for(int j=i;j>=1;j--){
				System.out.print((char)(c + 64));
				c--;
			}
			System.out.println();
			count=count+i-1;
		}
		System.out.println("--------------------Ex.4------------------------");
		
		count=n*(n-1)/2+1;
		for(int i=n;i>=1;i--){
				int c=count;
			for(int j=1;j<=i;j++){
				System.out.print((char)(c+64));
				c++;	
				}
			count = count-i+1;
			System.out.println();
		}

		System.out.println("--------------------Ex.5------------------------");
		
		count=1;
		for(int i=1;i<=n;i++){
				int c=count;
			for(int j=n;j>=i;j--){
				System.out.print((char)(c+64));
				c=c+j;;	
				}
			count++;
			System.out.println();
		}

	System.out.println("--------------------Ex.6------------------------");
		
		count=n;
		for(int i=1;i<=n;i++){
				int c=count;
			for(int j=n;j>=i;j--){
				System.out.print((char)(c+64));
				c=c+j-1;;	
				}
			count--;
			System.out.println();
		}

		System.out.println("--------------------Ex.7------------------------");
		
		count=n*(n+1)/2;
		for(int i=1;i<=n;i++){
				int c=count;
			for(int j=i;j<=n;j++){
				System.out.print((char)(c+64));
				c=c-j;;	
				}
			count=count-i-1;
			System.out.println();
		}
	
	}
}