// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;

class myAstar {
    static int g=0;
    
    static void print(int puzzle[]){
        for(int i=0;i<9;i++){
            if(i%3==0) System.out.println("");
            System.out.print((puzzle[i]==-1 ? "_ " : puzzle[i]+" "));
        }
        System.out.println("\n");
    }
    
    static void swap(int arr[], int a, int b){
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
    
    static int heuristic(int curr[], int goal[]){
        int h=0;
        for(int i=0;i<9;i++){
            if(curr[i]==-1) continue;
            for(int j=0;j<9;j++){
                if(curr[i]==goal[j]){
                    h+=Math.abs(i/3 - j/3)+Math.abs(i%3 - j%3);
                }
            }
        }
        
        return h+g;
    }
    
    static void bestmove(int curr[], int goal[]){
        int blank=0;
        for(int i=0;i<9;i++){
            if(curr[i]==-1) blank=i;
        }
        
        int direction[][]={
             {-1,0}, {1,0}, {0,-1}, {0,1}
        };
        
        int bestheu= Integer.MAX_VALUE;
        int move[]=Arrays.copyOf(curr, 9);
        
        for(int dir[]: direction){
            int r=blank/3+dir[0];
            int c=blank%3+dir[1];
            
            if(r>=0 && r<3 && c>=0 && c<3){
                int newPos= r*3+ c;
                int temp[]=Arrays.copyOf(curr, 9);
                swap(temp, blank, newPos);
                int h=heuristic(temp, goal);
                if(h<bestheu){
                    bestheu=h;
                    move=temp;                
                    
                }
            }
        }
        
        System.arraycopy(move, 0, curr, 0, 9);
    }
    
    static boolean isSolved(int curr[], int goal[]){
        return Arrays.equals(curr, goal);
    }
    
    static boolean isSolvable(int start[]){
        int inv=0;
        for(int i=0;i<9;i++){
            if(start[i]==-1) continue;
            for(int j=i+1; j<9; j++){
                if(start[j] !=-1 && start[i] > start[j]) inv++;
            }
        }
        
        return inv%2==0;
    }
    
    public static void main(String args[]){
        
        Scanner sc=new Scanner(System.in);
        int start[]=new int[9];
        int goal[]=new int[9];
        
        System.out.println("enter the start state (use -1 for blank :)");
        for(int i=0;i<9;i++) start[i]=sc.nextInt();
        
        System.out.println("enter the goal state (use -1 for blank :)");
        for(int i=0;i<9;i++) goal[i]=sc.nextInt();
        
        print(start);
        
        if(!isSolvable(start)){
            System.out.println("This puzzle is impossible to solve ");
            return;
        }
        
        while(!isSolved(start, goal)){
            g++;
            bestmove(start, goal);
            print(start);
        }
        
        System.out.println("Solved in "+g+ " moves");
    }
  
}