class irregular{
	public static void main(String args[]){
		int [][] y = new int [4][];
		y[0]  = new int [2];
		y[1]  = new int[3];
		y[2]  = new int[2];
		y[3]  = new int [2];
		
		y[0][0] = 10;
		y[0][1] = 15;
		y[1][0] = 20;
		y[1][1] =25;
		y[1][2] = 30;
		y[2][0] = 35;
		y[2][1] = 40;
		y[3][0] = 45;
		y[3][1] = 50;
		
		for(int i = 0; i < y.length; i++){
			for(int j = 0; j < y[i].length; j++){
				System.out.print(y[i][j] + " ");
				
			}System.out.println(" ");
		}
	}
}
		