class Example11{
	public static void main(String[] args) {
		int n=5;

	System.out.println("-------------------Ex.1------------------------");
		int count1=n*(n+1)/2;
		int count2=count1;
		for(int i=1;i<=n;i++){
			int c1=count1;
			int c2=count2;
		for(int j1=i,j2=n;j1<=n;j1++,j2--){
			System.out.print((char)(c1+64));
			System.out.print((char)(c2+64)+"\t");
			c1=c1-j1;
			c2=c2-j2;
		}

		count1=count1-i-1;
		count2=count2-1;
		System.out.println();
		}

		System.out.println("-------------------Ex.2------------------------");
		
		
	}
}