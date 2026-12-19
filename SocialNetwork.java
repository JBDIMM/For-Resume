/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package vanguard.socialnetwork;

/**
 *
 * @author dimmo
 */
import java.util.*;
import java.io.*;
public class SocialNetwork {
    private int numPeople;
    private int numRelate;
    private String[] people;
    private boolean[][] relationships;
    
    public SocialNetwork(String filename){
        try{
            Scanner file = new Scanner(new File(filename));
            
            this.numPeople = Integer.parseInt(file.nextLine());
            this.numRelate = Integer.parseInt(file.nextLine());
            this.people = new String[numPeople];
            for(int i=0; i< numPeople; i++){
                people[i] = file.nextLine();
            }
            
            this.relationships = new boolean[numPeople][numPeople];
            for(int i=0; i < numRelate; i++){
                Scanner r = new Scanner(file.nextLine());
                int p1 = r.nextInt()-1;
                int p2 = r.nextInt()-1;
                this.relationships[p1][p2] = true;
                this.relationships[p2][p1] = true;
            }
            
            System.out.println("Verticies: " + this.numPeople);
            System.out.println("Edges: " + this.numRelate);
            
            
            int minDeg = this.numPeople;
            int maxDeg = 0;
            double degrees = 0;
            int indexMaxDeg = 0;
            
            for(int i=0; i < numPeople; i++){
                int curDeg = 0;
                for(int j=0; j < numPeople; j++){
                    if(relationships[i][j]){
                        curDeg++;
                    }
                }
                degrees += curDeg;
                if(curDeg < minDeg){minDeg = curDeg;}
                else if(curDeg > maxDeg){
                    maxDeg = curDeg;
                    indexMaxDeg = i;
                }
            }
            
           System.out.println("Minimum Degree: " + minDeg);
           System.out.println("Maximum Degree: " + maxDeg);
           System.out.println("Average Degree: " + degrees/numPeople);
           
           int maxMinPath = 0;
           double totalMinPath = 0;
           int numPaths = 0;
           
           for(int i=0; i < numPeople; i++){
               for(int j=0; j < i; j++){
                   
                   ArrayList<Integer> curMinPath = this.findShortestPath(i, j, new ArrayList<>());
                   //System.out.println(i + " " + j);
                   //System.out.println(curMinPath);
                   if(curMinPath != null){
                        totalMinPath += curMinPath.size() - 1;
                        numPaths++;
                        if(maxMinPath < curMinPath.size() - 1){
                            maxMinPath = curMinPath.size() - 1;
                        }
                   }
               }
           }
           
           /*
           System.out.print("{{");
           for(boolean[] friends : relationships){
               for(boolean friend : friends){
                   System.out.print(friend + ", ");
               }
               System.out.println("}");
               System.out.print("{");
           }
           System.out.println("}");
           */
           
           System.out.println("Longest Shortest Path: " + maxMinPath);
           System.out.println("Average Shortest Path: " + totalMinPath/numPaths);
           
           ArrayList<Integer> largestClique = new ArrayList<Integer>();
           largestClique.add(indexMaxDeg);
           largestClique = findLargestClique(indexMaxDeg, largestClique, findPossibleClique(indexMaxDeg));
           
           System.out.println("Size of Largest Clique: " + largestClique.size());
           System.out.println("Largest Clique Memebers: ");
           for(int i : largestClique){
               System.out.println(people[i]);
           }
        }catch(IOException e){
            System.out.println(e);
        }
    }
    
    //helper method that returns the indexes of the nodes in the shortest path between start and end
    private ArrayList<Integer> findShortestPath(int start, int end, ArrayList<Integer> visited){
        //System.out.println(start + " " + end);
        //System.out.println(visited);
        if(start == end){
            visited.add(end);
            //System.out.println("found");
            return visited;
        } else if(visited.contains(start)){
            //System.out.println("looped");
            return null;
        } else{
            visited.add(start);
            boolean[] friends = relationships[start];
            ArrayList<Integer> result = null;
            for(int i=0; i < this.numPeople; i++){
                if(friends[i]){
                    //System.out.println("going to " + i);
                    
                    ArrayList<Integer> path = findShortestPath(i, end, (ArrayList<Integer>)visited.clone());
                    
                    if(path != null && (result == null || path.size() < result.size())){
                        result = path;
                    }
                }
            }
            //System.out.println(result);
            return result;
        }
    }
    
    //helper method for finding the largest clique (heuristic, starting from highest degree node)
    private ArrayList<Integer> findLargestClique(int origin, ArrayList<Integer> clique, ArrayList<Integer> possible){
        if(possible.isEmpty()){
            return clique;
        }
        ArrayList<Integer> biggestClique = clique;
        
        for(int i=0; i < possible.size(); i++){
            int p = possible.get(i);
            ArrayList<Integer> curClique = null;
            boolean works = true;
            for(int j : clique){
                if(!relationships[p][j]){
                    //System.out.println(p + " " + j);
                    works = false;
                    break;
                }
            }
            //System.out.println(clique);
            //System.out.println(p + " " + works);
            //System.out.println(possible);
            if(works){
                ArrayList<Integer> cliqueCln = (ArrayList<Integer>) clique.clone();
                cliqueCln.add(p);
                //System.out.println("argument clique: " + cliqueCln);
                ArrayList<Integer> possibleCln = (ArrayList<Integer>) possible.clone();
                possibleCln.remove(i);
                
                curClique = findLargestClique(origin, cliqueCln, possibleCln);
                //System.out.println("current clique: " + curClique);
                if(curClique.size() > biggestClique.size()){
                    biggestClique = curClique;
                    //System.out.println("updated to " + biggestClique);
                }
            }
            
        }
        //System.out.println("returning " + biggestClique);
        return biggestClique;
    }
    
    //metahelper to set up findLargestClique
    private ArrayList<Integer> findPossibleClique(int origin){
        boolean[] friends = relationships[origin];
        ArrayList<Integer> possible = new ArrayList<Integer>();
        for(int i = 0; i<friends.length; i++){
            if(friends[i]){
                possible.add(i);
            }
        }
        return possible;
    }
    
    
    public static void main(String[] args){
        SocialNetwork sn = new SocialNetwork("C:\\Users\\dimmo\\OneDrive\\Documents\\NetBeansProjects\\SocialNetwork\\src\\main\\java\\vanguard\\socialnetwork\\test.txt");
        SocialNetwork snhidden = new SocialNetwork("C:\\Users\\dimmo\\OneDrive\\Documents\\NetBeansProjects\\SocialNetwork\\src\\main\\java\\vanguard\\socialnetwork\\proj2 hidden input & expected output.txt");
    }
}
