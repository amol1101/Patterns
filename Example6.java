/*
    *
   **
  ***
 ****
*****
-----------------
    5
   45
  345
 2345
12345
-----------------
    5
   44
  333
 2222
11111
-----------------
    1
   12
  123
 1234
12345
-----------------
    1
   21
  321
 4321
54321
-----------------
    1
   22
  333
 4444
55555
-----------------
    5
   54
  543
 5432
54321

-----------------
    5
   54
  543
 5432
54321
-----------------
    A
   BB
  CCC
 DDDD
EEEEE
-----------------
    A
   AB
  ABC
 ABCD
ABCDE
-----------------
    a
   bb
  ccc
 dddd
eeeee
-----------------
    a
   ab
  abc
 abcd
abcde
-----------------
    e
   ed
  edc
 edcb
edcba
-----------------
    e
   de
  cde
 bcde
abcde
-----------------
    E
   ED
  EDC
 EDCB
EDCBA
-----------------
    E
   DE
  CDE
 BCDE
ABCDE

*/
class Example6{
	public static void main(String[] args) {
		int n =5;
	   for(int i=1;i<=5;i++){
	   	for(int sp=i;sp<n;sp++){
	   		System.out.print(" ");
	   	}
	   	for(int j=1;j<=i;j++){
	   		System.out.print("*");
	   	}
	   	System.out.println();
	   }

	   System.out.println("-----------------");
	   for(int i=5;i>=1;i--){
	   	for(int sp=1;sp<i;sp++){
	   		System.out.print(" ");

	   	}
	   	for(int j=i;j<=5;j++){
	   		System.out.print(j);
	   	}
	   	System.out.println(" ");
	   }
	   System.out.println("-----------------");
	   for(int i=5;i>=1;i--){
	   	for(int sp=1;sp<i;sp++){
	   		System.out.print(" ");

	   	}
	   	for(int j=i;j<=5;j++){
	   		System.out.print(i);
	   	}
	   	System.out.println(" ");
	   }
	   System.out.println("-----------------");
	   for(int i=1;i<=5;i++){
	   	for(int sp=i;sp<5;sp++){
	   		System.out.print(" ");

	   	}
	   	for(int j=1;j<=i;j++){
	   		System.out.print(j);
	   	}
	   	System.out.println(" ");
	   }

	    System.out.println("-----------------");
	   for(int i=1;i<=5;i++){
	   	for(int sp=i;sp<5;sp++){
	   		System.out.print(" ");

	   	}
	   	for(int j=i;j>=1;j--){
	   		System.out.print(j);
	   	}
	   	System.out.println(" ");
	   }


	    System.out.println("-----------------");
	   for(int i=1;i<=5;i++){
	   	for(int sp=i;sp<5;sp++){
	   		System.out.print(" ");

	   	}
	   	for(int j=i;j>=1;j--){
	   		System.out.print(i);
	   	}
	   	System.out.println(" ");
	   }


	    System.out.println("-----------------");
	   for(int i=5;i>=1;i--){
	   	for(int sp=1;sp<i;sp++){
	   		System.out.print(" ");

	   	}
	   	for(int j=5;j>=i;j--){
	   		System.out.print(j);
	   	}
	   	System.out.println(" ");
	   }

	   System.out.println("-----------------");
	   for(int i=5;i>=1;i--){
	   	for(int sp=1;sp<i;sp++){
	   		System.out.print(" ");

	   	}
	   	for(int j=5;j>=i;j--){
	   		System.out.print(j);
	   	}
	   	System.out.println(" ");
	   }
	    System.out.println("-----------------");
	    for(int i=1;i<=5;i++){
	    	for(int sp=i;sp<5;sp++){
	    		System.out.print(" ");
	    	}
	    	for(int j=1;j<=i;j++){
	    		System.out.print((char)(64+i));
	    	}
	    		System.out.println();
	    }

	    System.out.println("-----------------");
	    for(int i=1;i<=5;i++){
	    	for(int sp=i;sp<5;sp++){
	    		System.out.print(" ");
	    	}
	    	for(int j=1;j<=i;j++){
	    		System.out.print((char)(64+j));
	    	}
	    		System.out.println();
	    }

	     System.out.println("-----------------");
	    for(int i=1;i<=5;i++){
	    	for(int sp=i;sp<5;sp++){
	    		System.out.print(" ");
	    	}
	    	for(int j=1;j<=i;j++){
	    		System.out.print((char)(96+i));
	    	}
	    		System.out.println();
	    }

	    System.out.println("-----------------");
	    for(int i=1;i<=5;i++){
	    	for(int sp=i;sp<5;sp++){
	    		System.out.print(" ");
	    	}
	    	for(int j=1;j<=i;j++){
	    		System.out.print((char)(96+j));
	    	}
	    		System.out.println();
	    }

	    System.out.println("-----------------");
	    for(int i=5;i>=1;i--){
	    	for(int sp=i;sp>1;sp--){
	    		System.out.print(" ");
	    	}
	    	for(int j=5;j>=i;j--){
	    		System.out.print((char)(96+j));
	    	}
	    		System.out.println();
	    }
	    System.out.println("-----------------");
	    for(int i=5;i>=1;i--){
	    	for(int sp=i;sp>1;sp--){
	    		System.out.print(" ");
	    	}
	    	for(int j=i;j<=5;j++){
	    		System.out.print((char)(96+j));
	    	}
	    		System.out.println();
	    }

	     System.out.println("-----------------");
	    for(int i=5;i>=1;i--){
	    	for(int sp=i;sp>1;sp--){
	    		System.out.print(" ");
	    	}
	    	for(int j=5;j>=i;j--){
	    		System.out.print((char)(64+j));
	    	}
	    		System.out.println();
	    }
	    System.out.println("-----------------");
	    for(int i=5;i>=1;i--){
	    	for(int sp=i;sp>1;sp--){
	    		System.out.print(" ");
	    	}
	    	for(int j=i;j<=5;j++){
	    		System.out.print((char)(64+j));
	    	}
	    		System.out.println();
	    }
	   

	}
}	