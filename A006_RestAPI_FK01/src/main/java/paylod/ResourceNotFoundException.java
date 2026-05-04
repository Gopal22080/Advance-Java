package paylod;


public class ResourceNotFoundException extends RuntimeException{

	public ResourceNotFoundException(String resource, String field, int id) {
		
		
	super(String.format("%d whith %d : %id is not found!!!", resource, field, id));
	//yaha pe exception bna diya isko handle karne k liye globle exception
	}
}
