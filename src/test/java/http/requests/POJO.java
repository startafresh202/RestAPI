package http.requests;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
@JsonPropertyOrder({ "name", "data"})

public class POJO {
	private String name;
	private POJONested data;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public POJONested getData() {
		return data;
	}
	public void setData(POJONested data) {
		this.data = data;
	}
	
		
}