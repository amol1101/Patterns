/*A B C D E
A B C D E
A B C D E
A B C D E
A B C D E
------------------------
A A A A A
B B B B B
C C C C C
D D D D D
E E E E E
------------------------
a a a a a
b b b b b
c c c c c
d d d d d
e e e e e
------------------------
a b c d e
a b c d e
a b c d e
a b c d e
a b c d e
------------------------
e d c b a
e d c b a
e d c b a
e d c b a
e d c b a
------------------------
e e e e e
d d d d d
c c c c c
b b b b b
a a a a a

------------------------
E D C B A
E D C B A
E D C B A
E D C B A
E D C B A
------------------------
e d c b a
e d c b a
e d c b a
e d c b a
e d c b a
*/


 
class Example3 {
	public static void main(String[] args) {
		 
		for(int i =1; i<=5;i++){
			for(int j = 65; j<=69 ; j++){
				System.out.print((char) j + " ");
			}

			System.out.println();
		}
		System.out.println("------------------------");

		for(int i =65; i<=69;i++){
			for(int j =1 ; j<=5 ; j++){
				System.out.print((char) i + " ");
			}

			System.out.println();
		}
		System.out.println("------------------------");
		for(int i =97; i<=101;i++){
			for(int j =1 ; j<=5 ; j++){
				System.out.print((char) i + " ");
			}

			System.out.println();
		}
		System.out.println("------------------------");
		for(int i =1; i<=5;i++){
			for(int j = 97 ; j<=101 ; j++){
				System.out.print((char) j + " ");
			}

			System.out.println();
		}
		System.out.println("------------------------");
		for(int i =1; i<=5;i++){
			for(int j = 101 ; j>=97 ; j--){
				System.out.print((char) j + " ");
			}

			System.out.println();
		}
		System.out.println("------------------------");
		for(int i =101; i>=97;i--){
			for(int j = 1; j<=5 ; j++){
				System.out.print((char) i+ " ");
			}

			System.out.println();
		} 
		System.out.println("------------------------");
		for(int i =1; i<=5;i++){
			for(int j =69; j>=65 ; j--){
				System.out.print((char)j+ " ");
			}

			System.out.println();
		}
		System.out.println("------------------------");
		for(int i =1; i<=5;i++){
			for(int j =101; j>=97 ; j--){
				System.out.print((char)j+ " ");
			}

			System.out.println();
		}
		



	}
}