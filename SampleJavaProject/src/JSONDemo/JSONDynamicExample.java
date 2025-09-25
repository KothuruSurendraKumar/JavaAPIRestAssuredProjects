package JSONDemo;

import java.util.Map;

import io.restassured.path.json.JsonPath;

public class JSONDynamicExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String json1 = "{ \"data\": \"Some string\" }";
		String json2 = "{ \"data\": { \"key\": \"value\" } }";
		
		handleDynamicField(json1);
		handleDynamicField(json2);

	}

	private static void handleDynamicField(String json1) {
		// TODO Auto-generated method stub
		JsonPath js = new JsonPath(json1);
		Object data = js.get("data");
		if(data instanceof String) {
			System.out.println("Data"+data);
		}else if(data instanceof Map) {
			System.out.println("Data"+data);
			Map<String,Object> map = (Map<String,Object>)data;
			for(Map.Entry<String,Object> entry : map.entrySet()) {
				System.out.println(entry.getKey() + " "+entry.getValue());
			}
		}else {
			System.out.println("Irrelevent Format");
		}
		
	}

}
