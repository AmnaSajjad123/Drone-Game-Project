
public class DroneStack <T> implements StackADT<T>{
	
	private T[] arrayStack; //defined the array for the data
	private int count; //keeping track of number of elements in array 
	private int top; //defining the top of the stack
	private final int DEFUALT_CAPACITY=10; //define defualt size for the array->will be used in casting later
	private int maximumCapacity; //defines the maximum size of the array that stores the items of the stack
	
	
		public DroneStack() { //need to create an empty stack in this method
			maximumCapacity=1000;
			top=0; //initialize the top of the stack
			arrayStack=(T[])new Object[DEFUALT_CAPACITY]; /*empty stack for array with 
			the defualt capicity*/
		}
		
		public DroneStack(int initialCapacity, int maxCap) { /*create another empty stack with having the length of the array
		to be the same length as the paramter initialCapacity*/
			arrayStack=(T[])(new Object[initialCapacity]); 
			top=0;
	        maximumCapacity = maxCap;

			
		}
		
		public void push(T dataItem)throws OverflowException { //this method adds data item to the top of the stack
			//first compiler needs to check whether the size of the array is equvilant to just a top element
			//if it is, then array size needs to be expanded, use expandcapacity method
			if(top==arrayStack.length) {
				int newSize;
				if(arrayStack.length<50) {
					
					//need to increase the size of the array by 4
					newSize = arrayStack.length * 4;
				}
			
				else {
					
					newSize = arrayStack.length +50;
				}
				
				if (newSize > maximumCapacity) {
		            throw new OverflowException("Cannot push. Stack exceeds maximum capacity.");
		        }
				
				 T[] larger = (T[]) new Object[newSize];
			        System.arraycopy(arrayStack, 0, larger, 0, top);
			        arrayStack = larger;
			    }
			   
				

			arrayStack[top++]=dataItem; //set top index to be eqaul to the new dataItem
			
		}
		
		
		public T pop() throws EmptyStackException{
			
			//compiler first needs to check whether or not the stack is empty
			
			if(isEmpty()==true) {
				throw new EmptyStackException("Stack is empty");
			}
			else {
			//removes and returns the data item at the top of the stack
			//compiler needs to check if stack is empty or not, throws an exceptional message if it is
			
			//first compiler needs to update the top
			top--;
			
			//next it needs to set the value at the index of top to be equvilant to null, then the garbage collector deals with the rest
			T item=arrayStack[top];
			
			arrayStack[top]=null;
			
			return item;}
			
		}
		
		public T peek() throws EmptyStackException{
			
			if(isEmpty()) throw new EmptyStackException("Stack is empty"); //check if stack empty
			return arrayStack[top-1];
			

		}
		
		public boolean isEmpty() {
			
		 return top==0;
		}
		
		public int size() {
			//return number of data items in the stack
			return top;
		}
		
		public String toString() throws EmptyStackException{
			//have to transverse backwards
			String result="";
			for(int i=top-1; i>=0;i--) {
				result=result+arrayStack[i].toString();
				
				if(i>0) {
					
					result=result+",";
				}
				
			}
			return result;
		}
		
	
	}
	
	

