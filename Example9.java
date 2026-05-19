+/*
	-----------------Ex.1-----------------------
1       2       3       4       5
        6       7       8       9
                10      11      12
                        13      14
                                15
-----------------Ex.2-----------------------
15      14      13      12      11
        10      9       8       7
                6       5       4
                        3       2
                                1
-----------------Ex.3-----------------------
5       4       3       2       1
        9       8       7       6
                12      11      10
                        14      13
                                15
-----------------Ex.4-----------------------
11      12      13      14      15
        7       8       9       10
                4       5       6
                        2       3
                                1
-----------------Ex.5-----------------------
1       6       10      13      15
        2       7       11      14
                3       8       12
                        4       9
                                5
-----------------Ex.6-----------------------
5       9       12      14      15
        4       8       11      13
                3       7       10
                        2       6
                                1
-----------------Ex.7-----------------------
15      10      6       3       1
        14      9       5       2
                13      8       4
                        12      7
                                11
-----------------Ex.8-----------------------
11      7       4       2       1
        12      8       5       3
                13      9       6
                        14      10
                                15
-----------------Ex.9-----------------------
1       2       4       7       11
        3       5       8       12
                6       9       13
                        10      14
                                15
-----------------Ex.10-----------------------
1       3       6       10      15
        2       5       9       14
                4       8       13
                        7       12
                                11
-----------------Ex.11-----------------------
15      14      12      9       5
        13      11      8       4
                10      7       3
                        6       2
                                1
-----------------Ex.12-----------------------
15      13      10      6       1
        14      11      7       2
                12      8       3
                        9       4
                                5
-----------------Ex.13-----------------------
                                1
                        2       3
                4       5       6
        7       8       9       10
11      12      13      14      15
-----------------Ex.14-----------------------
                                15
                        14      13
                12      11      10
        9       8       7       6
5       4       3       2       1
-----------------Ex.15-----------------------
                                1
                        3       2
                6       5       4
        10      9       8       7
15      14      13      12      11
-----------------Ex.16-----------------------
                                15
                        13      14
                10      11      12
        6       7       8       9
1       2       3       4       5
-----------------Ex.17-----------------------
                                1
                        2       6
                3       7       10
        4       8       11      13
5       9       12      14      15
-----------------Ex.18-----------------------
                                5
                        4       9
                3       8       12
        2       7       11      14
1       6       10      13      15
-----------------Ex.19-----------------------
                                11
                        12      7
                13      8       4
        14      9       5       2
15      10      6       3       1
-----------------Ex.20-----------------------
                                15
                        14      10
                13      9       6
        12      8       5       3
11      7       4       2       1
-----------------Ex.21-----------------------
                                11
                        7       12
                4       8       13
        2       5       9       14
1       3       6       10      15
-----------------Ex.22-----------------------
                                15
                        10      14
                6       9       13
        3       5       8       12
1       2       4       7       11
-----------------Ex.23-----------------------
                                5
                        9       4
                12      8       3
        14      11      7       2
15      13      10      6       1
-----------------Ex.24-----------------------
                                1
                        6       2
                10      7       3
        13      11      8       4
15      14      12      9       5
*/

class Example9 {
public static void main(String[] args) {
	int n=5;
	int count =1;

    System.out.println("-----------------Ex.1-----------------------");
	   for(int i=n;i>=1;i--){

		for(int sp=i;sp<n;sp++){
			System.out.print("\t");
			}
		for(int j=1;j<=i;j++){
			System.out.print(count++ + "\t");
			}
		System.out.println();
		}

    System.out.println("-----------------Ex.2-----------------------");
    	count = n*(n+1)/2;
    	for(int i=n;i>=1;i--){
    		for(int sp=i;sp<5;sp++){
    			System.out.print("\t");
    		}
    		for(int j=1;j<=i;j++){
    			System.out.print(count-- + "\t");
    		}

    		System.out.println();
    	}
    	System.out.println("-----------------Ex.3-----------------------");

    	count=n;

    	for(int i=n;i>=1;i--){
    		int c=count;
    		for(int sp=i;sp<5;sp++){
    			System.out.print("\t");
    		}

    		for(int j=1;j<=i;j++){
    			System.out.print(c--+"\t");

    		}
    		     count=count+i-1;
    		     System.out.println();
    	}
    	System.out.println("-----------------Ex.4-----------------------");
    	count =n*(n-1)/2+1;
    	for(int i=n;i>=1;i--){
    		for(int sp=i;sp<n;sp++){
    			System.out.print("\t");
    		}

    		int c=count;
    		for(int j=1;j<=i;j++){
    			System.out.print(c++ +"\t");
    		}

    		count=count-i+1;
    		System.out.println();
    	}

    	System.out.println("-----------------Ex.5-----------------------");
    	count =1;

    	for(int i=1;i<=n;i++){
    		int c=count;
    		for(int sp=i;sp>1;sp--){
    			System.out.print("\t");
    		}
    		for(int j=n;j>=i;j--){
    			System.out.print(c+"\t");
    			c=c+j;
    		}
    		count++;
    		System.out.println();
    	}

    	System.out.println("-----------------Ex.6-----------------------");

    	count =n;
    	for(int i=1;i<=n;i++){
    		int c=count;
    		for(int sp=i;sp>1;sp--){
    			System.out.print("\t");
    		}
    		for(int j=n;j>=i;j--){
    			System.out.print(c+"\t");
    			c=c+j-1;
    		}
    		count--;
    		System.out.println();
    	}

    	System.out.println("-----------------Ex.7-----------------------");

    	count =n*(n+1)/2;
    	for(int i=1;i<=n;i++){
    		int c=count;
    		for(int sp=i;sp>1;sp--){
    			System.out.print("\t");
    		}
    		for(int j=n;j>=i;j--){
    			System.out.print(c+"\t");
    			c=c-j;
    		}
    		count--;
    		System.out.println();
    	}
    	System.out.println("-----------------Ex.8-----------------------");
    	count =(n*(n-1)/2)+1;
    	for(int i=1;i<=n;i++){
    		int c=count;
    		for(int sp=i;sp>1;sp--){
    			System.out.print("\t");
    		}
    		for(int j=n;j>=i;j--){
    			System.out.print(c+"\t");
    			c=c-j+1;
    		}
    		count++;
    		System.out.println();
    	}

    	System.out.println("-----------------Ex.9-----------------------");
    	count=1;
    	for(int i=1;i<=n;i++){
    		int c=count;
    		for(int sp=i;sp>1;sp--){
    			System.out.print("\t");
    		}
    		for(int j=i;j<=n;j++){
    			System.out.print(c+"\t");
    			c=c+j;
    		}
    		count=count+i+1;
    		System.out.println();
    	}

    	System.out.println("-----------------Ex.10-----------------------");
    	count=1;
    	for(int i=1;i<=n;i++){
    		int c=count;
    		for(int sp=i;sp>1;sp--){
    			System.out.print("\t");
    		}
    		for(int j=i;j<=n;j++){
    			System.out.print(c+"\t");
    			c=c+j+1;
    		}
    		count=count+i;
    		System.out.println();
    	}
    	
    	System.out.println("-----------------Ex.11-----------------------");
    	count=n*(n+1)/2;
    	for(int i=1;i<=n;i++){
    		int c=count;
    		for(int sp=i;sp>1;sp--){
    			System.out.print("\t");
    		}
    		for(int j=i;j<=n;j++){
    			System.out.print(c+"\t");
    			c=c-j;
    		}
    		count=count-i-1;
    		System.out.println();
    	}
    	
    	System.out.println("-----------------Ex.12-----------------------");
    	count=n*(n+1)/2;
    	for(int i=1;i<=n;i++){
    		int c=count;
    		for(int sp=i;sp>1;sp--){
    			System.out.print("\t");
    		}
    		for(int j=i;j<=n;j++){
    			System.out.print(c+"\t");
    			c=c-j-1;
    		}
    		count=count-i;
    		System.out.println();
    	}

    	System.out.println("-----------------Ex.13-----------------------");
    	count=1;
    	for(int i=1;i<=n;i++){
    		for(int sp=n;sp>i;sp--){
    			System.out.print("\t");
    		}
    		for(int j=i;j>=1;j--){
    			System.out.print(count++ +"\t");
    	    		}
    		
    		System.out.println();
    	}

    	System.out.println("-----------------Ex.14-----------------------");
    	count=n*(n+1)/2;
    	for(int i=1;i<=n;i++){
    		for(int sp=n;sp>i;sp--){
    			System.out.print("\t");
    		}
    		for(int j=i;j>=1;j--){
    			System.out.print(count-- +"\t");
    	    		}
    		
    		System.out.println();
    	}

    	System.out.println("-----------------Ex.15-----------------------");
    	count=1;
    	for(int i=1;i<=n;i++){
    		int c = count;
    		for(int sp=n;sp>i;sp--){
    			System.out.print("\t");
    		}
    		for(int j=i;j>=1;j--){
    			System.out.print(c +"\t");
    			c--;
    	    		}
    		count=count+i+1;
    		System.out.println();

    	}

    	System.out.println("-----------------Ex.16-----------------------");
    	count=n*(n+1)/2;
    	for(int i=1;i<=n;i++){
    		int c = count;
    		for(int sp=n;sp>i;sp--){
    			System.out.print("\t");
    		}
    		for(int j=i;j>=1;j--){
    			System.out.print(c +"\t");
    			c++;
    	    		}
    		count=count-i-1;
    		System.out.println();
    	}

      System.out.println("-----------------Ex.17-----------------------");
    	
    	count=1;
    	for(int i=n;i>=1;i--){
    		int c = count;
    		for(int sp=i;sp>1;sp--){
    			System.out.print("\t");
    		}
    		for(int j=n;j>=i;j--){
    			System.out.print(c +"\t");
    			c=c+j-1;
    	    		}
    		count++;
    		System.out.println();
    	}
    	

      System.out.println("-----------------Ex.18-----------------------");
      	count=n;
      	for(int i=n;i>=1;i--){
      		int c=count;
      		for(int sp=i;sp>1;sp--){
      			System.out.print("\t");
      		}
      		for(int j=n;j>=i;j--){
      			System.out.print(c+"\t");
      			c=c+j;
      		}
      		count--;
      		System.out.println();
      	}

      System.out.println("-----------------Ex.19-----------------------");
      	count=n*(n-1)/2 +1 ;
      	for(int i=n;i>=1;i--){
      		int c=count;
      		for(int sp=i;sp>1;sp--){
      			System.out.print("\t");
      		}
      		for(int j=n;j>=i;j--){
      			System.out.print(c+"\t");
      			c=c-j;
      		}
      		count++;
      		System.out.println();
      	}
      	System.out.println("-----------------Ex.20-----------------------");
      	count=n*(n+1)/2;
      	for(int i=n;i>=1;i--){
      		int c=count;
      		for(int sp=i;sp>1;sp--){
      			System.out.print("\t");
      		}
      		for(int j=n;j>=i;j--){
      			System.out.print(c+"\t");
      			c=c-j+1;
      		}
      		count--;
      		System.out.println();
      	}

      System.out.println("-----------------Ex.21-----------------------");
      	count=n*(n-1)/2+1;
      	for(int i=n;i>=1;i--){
      		int c=count;
      		for(int sp=i;sp>1;sp--){
      			System.out.print("\t");
      		}
      		for(int j=i;j<=n;j++){
      			System.out.print(c+"\t");
      			c=c+j+1;
      		}
      		count=count-i+1;
      		System.out.println();
      	}

      	System.out.println("-----------------Ex.22-----------------------");
      	count=n*(n+1)/2;
      	for(int i=n;i>=1;i--){
      		int c=count;
      		for(int sp=i;sp>1;sp--){
      			System.out.print("\t");
      		}
      		for(int j=i;j<=n;j++){
      			System.out.print(c+"\t");
      			c=c+j;
      		}
      		count=count-i;
      		System.out.println();
      	}

      	System.out.println("-----------------Ex.23-----------------------");
      	count=n;
      	for(int i=n;i>=1;i--){
      		int c=count;
      		for(int sp=i;sp>1;sp--){
      			System.out.print("\t");
      		}
      		for(int j=i;j<=n;j++){
      			System.out.print(c+"\t");
      			c=c-j-1;
      		}
      		count=count+i-1;
      		System.out.println();
      	}

      	System.out.println("-----------------Ex.24-----------------------");
      	count=1;
      	for(int i=n;i>=1;i--){
      		int c=count;
      		for(int sp=i;sp>1;sp--){
      			System.out.print("\t");
      		}
      		for(int j=i;j<=n;j++){
      			System.out.print(c+"\t");
      			c=c-j;
      		}
      		count=count+i;
      		System.out.println();
      	}










    	


}



}