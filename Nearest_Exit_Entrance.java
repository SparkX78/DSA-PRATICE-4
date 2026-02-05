import java.util.*;
public class Nearest_Exit_Entrance {
    public static int nearDistance(char[][] maze, int[] entrance){
        int m = maze.length;
        int n = maze[0].length;
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{entrance[0], entrance[1], 0});
        maze[entrance[0]][entrance[1]] = '+';
        int[][] dirs = {{1,0}, {-1,0}, {0,1}, {0,-1}};
        while(!queue.isEmpty()){
            int[] curr = queue.poll();
            int r  = curr[0];
            int c = curr[1];
            int dist = curr[2];
            for(int[] d : dirs){
                int new_row = d[0] + r;
                int new_col = d[1] + c;
                if(new_row < 0 || new_col < 0 || new_row >= m || new_col >= n){
                    continue;
                }
                if(maze[new_row][new_col] == '+'){
                    continue;
                }
                if((new_row == 0 || new_col == 0 || new_row == m-1 || new_col == n-1 ) && !(new_row == entrance[0] && new_col == entrance[1])){
                    return dist+1;
                }
                maze[new_row][new_col] = '+';
                queue.offer(new int[] {new_row, new_col, dist+1});
            }
        }
        return -1;
    }

    public static void main(String[] args){
        char[][] maze = { {'+','+','.','+'},{'.','.','.','+'},{'+','+','+','.'}};
        int[] entrance = {1,2};
        System.out.println(nearDistance(maze, entrance));
    }
}
