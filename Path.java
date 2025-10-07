import java.io.FileNotFoundException;
import java.io.IOException;

public class Path {
	
//define instance variable
	/*this variable will reference the object representing the city map where the drone will be flying*/
	
private DroneMap cityMap;
	
	//Constructor for the class

/*It receives as input the name
of the file containing the description of the city map, and the initial and destination map cells*/

	public Path(String filename) {
		
		
		//initialize the DroneMap using the input file
		
		/*try creating the object and passing the filename paramter, use try and catch to make sure that the compiler 
		prints correct message if error is thrown*/
		
		try {
			
			//create a droneMap object
			//this will read the input and display the map on the screen
			cityMap= new DroneMap(filename);
			
		}
		//Exception e could be either of the possible errors: InvalidMapException, FileNotFoundException, IOException
		//write each error case
		
		catch (InvalidMapException e){
			
			System.out.println("Invalid map file"+ e.getMessage());
			
		}
		
		catch(FileNotFoundException e) {
			System.out.println("Map file not found"+ e.getMessage());
		}
		
		catch(IOException e) {
			System.out.println("Error reading map file"+ e.getMessage());
			
		}
	}	
	
	
	
	
	public static void main (String[] args) {
		
		 if (args.length == 0) {
		        System.out.println("Error: No input file provided!");
		        return; // Exit the program
		    }
		//Create a Path object with the input file
		Path PathObject= new Path(args[0]);
		
		//now compiler has to invoke the findpath method, try and catch method to make sure compiler throws correct message with exceptional errors
		try {
			//calling findPath method on the new PathObject we just created
			
			String result= PathObject.findPath(PathObject);
			//return the string corresponding to the findpath method
			System.out.println(result);
		}
		catch(Exception e) {
			//print corresponding error message
			System.out.println("Error in finding the path of the object: " + e.getMessage());
		}
	}
	
	/*this method finds tries to find the path from the initial cell to the destination*/
	
	public String findPath(Path pathObject){
		
		//compiler has to use a DroneStack, create stack
		 DroneStack<MapCell> stack = new DroneStack<>();
		 //use methods from dronStack class, getstart in this case
		 MapCell currentCell= cityMap.getStart();
		 
		 //first check if currentcell is null before proceeding
		 if(currentCell==null) {
			 System.out.println("No valid start cell found in the map.");
		 }
		 
		 stack.push(currentCell);
		 currentCell.markInStack();
		
		 while(!stack.isEmpty()) {
			 
			 currentCell=stack.peek();
			 //checking if the currentcell is the destination cell, which is the last cell in this case: customer cell
			 if(currentCell.isCustomer()) {
				 //exit the loop since current cell is the destination cell
				 return "Path found of length " + stack.size()+ " cells";
				 
			 }
			 
			 if(nearTower(currentCell)) {
				 stack.pop().markOutStack(); 
				 
			 }
			 
			 else {
				 MapCell next= nextCell(currentCell);
				 //add next by using the push method
				 if(next!=null) {
				 stack.push(next);
				 next.markInStack();}
				 
				 else {
					 stack.pop().markOutStack();
				 }
				 
			 }
			 
			
		 }
		
		 return "No path found";

		
		
	}

	public boolean nearTower(MapCell cell) {
		//the paramater cell tells you where the drone is currently 
		
		//this method returns true if any of the adjacent cells to the current one is a tower cell
		//returns false otherwise
		
		//compiler first check if its near a tower, to do this it will transverse from index 0-5 since there are 5 total cells to transvese through
		for(int i=0; i<6; i++) {
			try {
				MapCell neighbor = cell.getNeighbour(i);
				if(neighbor!=null&&neighbor.isTower()){
					return true;
				}
			}
			
			catch (InvalidNeighbourIndexException e) {
			    System.out.println("Invalid neighbor index: " + e.getMessage());
			}

			
		}
		return false;
		
	}
	
	
	public MapCell nextCell(MapCell cell) {
		//this method returns the best cell for the drone to move to from the current one
		//the logic follows to transverse through cells at index 0 to 5 in order to evalute them
		//options listed to be best: free cells, high altitude cells, last best is theif cells, then cells marked/null are skipped
		MapCell bestCell= null;
		MapCell thiefCell=null;
		
		try {
			for(int i=0; i<6; i++) {
			MapCell neighbor= cell.getNeighbour(i);
			
			if(neighbor==null|| neighbor.isMarked()) {continue;}
			
			if(neighbor.isFree()||neighbor.isCustomer()) {return neighbor;}
			
			if(neighbor.isHighAltitude()&& bestCell==null) {bestCell= neighbor;}
			
			if(neighbor.isThief()&& thiefCell==null) {thiefCell=neighbor;}
			
			}
		}
		
		catch(InvalidNeighbourIndexException e){
			System.out.println("Invalid neighbor index: "+e.getMessage());
			
		}
		if (bestCell != null) {
	        return bestCell;
	    }
		
	    return null; 

	}
	
 
}
