/*
-------------------
*****
 ****
  ***
   **
    *
-------------------
11111
 2222
  333
   44
    5
-------------------
12345
 2345
  345
   45
    5
-------------------
55555
 4444
  333
   22
    1
-------------------
54321
 4321
  321
   21
    1
-------------------
aaaaa
 bbbb
  ccc
   dd
    e
-------------------
AAAAA
 BBBB
  CCC
   DD
    E
-------------------
abcde
 bcde
  cde
   de
    e
-------------------
ABCDE
 BCDE
  CDE
   DE
    E
-------------------
edcba
 dcba
  cba
   ba
    a
-------------------
EDCBA
 DCBA
  CBA
   BA
    A
*/
class Example7{
	public static void main(String[] args) {
		System.out.println("-------------------");
		for(int i=1;i<=5;i++){
			for(int sp=i;sp>1;sp--){
				System.out.print(" ");
			}
			for(int j=i;j<=5;j++){
				System.out.print("*");
			}
			System.out.println();
	    }
	    System.out.println("-------------------");
	    for(int i=1;i<=5;i++){
	    	for(int sp=i;sp>1;sp--){
	    		System.out.print(" ");
	    	}
	    	for(int j=i;j<=5;j++){
	    		System.out.print(i);
	    	}
	    	System.out.println();
	    }
	    System.out.println("-------------------");
	    for(int i=1;i<=5;i++){
	    	for(int sp=i;sp>1;sp--){
	    		System.out.print(" ");
	    	}
	    	for(int j=i;j<=5;j++){
	    		System.out.print(j);
	    	}
	    	System.out.println();
	    }
	    System.out.println("-------------------");
	    for(int i=5;i>=1;i--){
	    	for(int sp=i;sp<5;sp++){
	    		System.out.print(" ");
	    	}
	    	for(int j=i;j>=1;j--){
	    		System.out.print(i);
	    	}
	    	System.out.println();
	    }
	    System.out.println("-------------------");
	     for(int i=5;i>=1;i--){
	    	for(int sp=i;sp<5;sp++){
	    		System.out.print(" ");
	    	}
	    	for(int j=i;j>=1;j--){
	    		System.out.print(j);
	    	}
	    	System.out.println();
	    }
	     System.out.println("-------------------");
	     for(int i=1;i<=5;i++){
	     	for(int sp=1;sp<i;sp++){
	     		System.out.print(" ");
	     	}
	     	for(int j=i;j<=5;j++){
	     		System.out.print((char)(96+i));
	     	}
	     	System.out.println();
	     }
	     System.out.println("-------------------");
	     for(int i=1;i<=5;i++){
	     	for(int sp=1;sp<i;sp++){
	     		System.out.print(" ");
	     	}
	     	for(int j=i;j<=5;j++){
	     		System.out.print((char)(64+i));
	     	}
	     	System.out.println();
	     }
	     System.out.println("-------------------");
	     for(int i=1;i<=5;i++){
	     	for(int sp=1;sp<i;sp++){
	     		System.out.print(" ");
	     	}
	     	for(int j=i;j<=5;j++){
	     		System.out.print((char)(96+j));
	     	}
	     	System.out.println();
	     }
	     System.out.println("-------------------");
	     for(int i=1;i<=5;i++){
	     	for(int sp=1;sp<i;sp++){
	     		System.out.print(" ");
	     	}
	     	for(int j=i;j<=5;j++){
	     System.out.print((char)(64+j));
	     	}
	     	System.out.println();
	     }
	     System.out.println("-------------------");
	     for(int i=5;i>=1;i--){
	     	for(int sp=i;sp<5;sp++){
	     		System.out.print(" ");
	     	}
	     	for(int j=i;j>=1;j--){
	     		System.out.print((char)(96+j));
	     	}
	     	System.out.println();
	     }
	      System.out.println("-------------------");
	     for(int i=5;i>=1;i--){
	     	for(int sp=i;sp<5;sp++){
	     		System.out.print(" ");
	     	}
	     	for(int j=i;j>=1;j--){
	     		System.out.print((char)(64+j));
	     	}
	     	System.out.println();
	     }



	}
}
